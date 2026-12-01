"""Explicit user-approved outbound call API; run behind HTTPS, no signup changes."""
import asyncio
import hmac
import os
import re
import uuid
from fastapi import FastAPI, Header, HTTPException, Depends
from pydantic import BaseModel, ConfigDict, Field
import journal
from phone_engine import DEFAULT_BACKEND, PhoneControls
from livekit_phone import LiveKitPhoneControl

app=FastAPI(docs_url=None,redoc_url=None,openapi_url=None)
TOKEN=os.environ["DOMINION_PHONE_TOKEN"]
if len(TOKEN)<40:
    raise RuntimeError("Use a randomly generated token of at least 40 characters")
ALLOWED={s.strip() for s in os.environ["DOMINION_PHONE_ALLOWED_NUMBERS"].split(",") if s.strip()}
if not ALLOWED or any(not re.fullmatch(r"\+82[1-9][0-9]{7,10}", n) for n in ALLOWED):
    raise RuntimeError("Configure explicitly authorized Korean business phone numbers in E.164")
CONTROLS=PhoneControls(DEFAULT_BACKEND,{DEFAULT_BACKEND:LiveKitPhoneControl()})

async def auth(authorization:str=Header(default="")):
    if not hmac.compare_digest(authorization, "Bearer "+TOKEN):
        raise HTTPException(401,"unauthorized")

class CallRequest(BaseModel):
    model_config=ConfigDict(extra="forbid")
    id:uuid.UUID
    number:str=Field(min_length=10,max_length=14)
    goal:str=Field(min_length=3,max_length=800)
    approved:bool

def public(row):
    if not row: raise HTTPException(404,"call_not_found")
    return {k:row[k] for k in ("id","status","created","updated","answered","consent","summary","evidence","reason","utterances")}

@app.get("/v1/health", dependencies=[Depends(auth)])
async def health():
    # Authenticated configuration check only. Never reveals numbers, goals or
    # call records and never dispatches a billable outbound call.
    return {"status":"ok","approved_numbers":len(ALLOWED)}


@app.get("/v1/calls/{call_id}", dependencies=[Depends(auth)])
async def status(call_id:uuid.UUID):
    return public(journal.get(str(call_id)))

@app.post("/v1/calls", dependencies=[Depends(auth)])
async def start(request:CallRequest):
    call_id=str(request.id)
    if not request.approved or request.number not in ALLOWED or not request.goal.strip():
        raise HTTPException(400,"unapproved_destination_or_goal")
    if any(ord(c)<32 and c!="\n" for c in request.goal):
        raise HTTPException(400,"invalid_goal")
    try:
        fresh=journal.create(call_id,request.number,request.goal.strip(),CONTROLS.selected)
    except ValueError as exc:
        raise HTTPException(409,str(exc)) from None
    if fresh:
        # Dispatch contains only a journal ID. Worker verifies room and claims
        # the row atomically before making any billable outbound call.
        try:
            backend=journal.get(call_id)["backend_id"]
            await asyncio.wait_for(CONTROLS.resolve(backend).dispatch(call_id,journal.room(call_id)),20)
        except Exception:
            journal.transition(call_id,("queued",),"unknown",reason="dispatch_unconfirmed_no_replay")
    return public(journal.get(call_id))

@app.post("/v1/calls/{call_id}/instruction", dependencies=[Depends(auth)])
async def instruction(call_id:uuid.UUID, request:dict):
    row=journal.get(str(call_id))
    if not row: raise HTTPException(404,"call_not_found")
    if row["status"] not in ("connected","dialing"):
        raise HTTPException(409,"call_not_active")
    text=str(request.get("text","")).strip()
    if not journal.add_instruction(str(call_id),text):
        raise HTTPException(400,"invalid_instruction")
    return {"ok":True,"queued":True}


@app.post("/v1/calls/{call_id}/cancel",dependencies=[Depends(auth)])
async def cancel(call_id:uuid.UUID):
    key=str(call_id)
    row=journal.get(key)
    if not row: raise HTTPException(404,"call_not_found")
    if row["status"] in journal.TERMINAL:return public(row)
    if journal.transition(key,("queued",),"cancelled",reason="cancelled_before_claim"):
        return public(journal.get(key))
    journal.transition(key,("dialing","connected"),"cancel_requested",reason="owner_cancelled")
    try:
        await asyncio.wait_for(CONTROLS.resolve(row["backend_id"]).hangup(journal.room(key)),15)
    except Exception:
        pass  # Cancellation stays requested; never reroute or claim successful hangup.
    return public(journal.get(key))
