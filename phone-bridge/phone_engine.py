"""Server-side phone provider contract. No SDK imports or credentials."""
from typing import Protocol, Callable, Awaitable
from dataclasses import dataclass

DEFAULT_BACKEND = "livekit-v1"


class PhoneControl(Protocol):
    async def dispatch(self, call_id: str, room: str) -> None: ...
    async def hangup(self, room: str) -> None: ...


class PhoneSession(Protocol):
    """One claimed call; dial returns only after the intended callee answers."""
    async def connect(self) -> None: ...
    async def dial(self, number: str, on_end: Callable[[], None]) -> bool: ...
    async def start(self, instructions: str, on_ai: Callable[[str], None],
                    on_callee: Callable[[str], None], on_end: Callable[[], None]) -> None: ...
    async def say(self, text: str) -> None: ...
    def set_inquiry(self, instructions: str,
                    report: Callable[[str, str], Awaitable[str]]) -> None: ...
    async def reply(self, instructions: str) -> None: ...
    async def close(self) -> None: ...
    async def hangup(self) -> None: ...


@dataclass(frozen=True)
class PhoneControls:
    selected: str
    providers: dict[str, PhoneControl]

    def __post_init__(self):
        object.__setattr__(self, "providers", dict(self.providers))
        if DEFAULT_BACKEND not in self.providers or self.selected not in self.providers:
            raise ValueError("phone_backend_unavailable")

    def resolve(self, backend: str) -> PhoneControl:
        if backend not in self.providers:
            raise ValueError("recorded_phone_backend_unavailable")
        return self.providers[backend]
