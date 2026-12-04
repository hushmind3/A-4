package defpackage

import kotlinx.coroutines.launch
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import okio.ByteString

/** Original z2b listener, mapped onto the public OkHttp listener API. */
class z2b(@JvmField val a: a3b) : WebSocketListener() {
    override fun onClosing(webSocket: WebSocket, code: Int, reason: String) {
        a.a(w14("close $code $reason".trim(), !a3b.m.contains(code), false))
    }
    override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
        a.a(w14("close $code $reason".trim(), !a3b.m.contains(code), false))
    }
    override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
        val code = response?.code
        val end = if (code == null || code !in 400..599) {
            w14(if (a.l.isCompleted) "receive" else "open_failed", true, false)
        } else w14("http $code", we9.a.contains(code), false)
        a.a(end)
    }
    override fun onMessage(webSocket: WebSocket, bytes: ByteString) {
        val text = bytes.utf8()
        a.b.launch { y2b(a, text, 1).dispatch() }
    }
    override fun onMessage(webSocket: WebSocket, text: String) {
        a.b.launch { y2b(a, text, 0).dispatch() }
    }
    override fun onOpen(webSocket: WebSocket, response: Response) {
        a.l.complete(null)
    }
}
