package okhttp3;

import kf.b;
import okio.ByteString;
import wh.p;

/* JADX INFO: compiled from: WebSocketListener.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class WebSocketListener {
    public void onClosed(WebSocket webSocket, int i, String str) {
        p.g(webSocket, "webSocket");
        p.g(str, "reason");
    }

    public void onClosing(WebSocket webSocket, int i, String str) {
        p.g(webSocket, "webSocket");
        p.g(str, "reason");
    }

    public void onFailure(WebSocket webSocket, Throwable th, Response response) {
        p.g(webSocket, "webSocket");
        p.g(th, "t");
    }

    public void onMessage(WebSocket webSocket, String str) {
        p.g(webSocket, "webSocket");
        p.g(str, b.RUBY_TEXT);
    }

    public void onMessage(WebSocket webSocket, ByteString byteString) {
        p.g(webSocket, "webSocket");
        p.g(byteString, "bytes");
    }

    public void onOpen(WebSocket webSocket, Response response) {
        p.g(webSocket, "webSocket");
        p.g(response, "response");
    }
}
