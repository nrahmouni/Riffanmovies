package okio;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import wh.p;

/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class SocketAsyncTimeout extends AsyncTimeout {
    private final Socket socket;

    public SocketAsyncTimeout(Socket socket) {
        p.g(socket, "socket");
        this.socket = socket;
    }

    public IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    public void timedOut() {
        try {
            this.socket.close();
        } catch (AssertionError e) {
            if (!Okio.isAndroidGetsocknameError(e)) {
                throw e;
            }
            Okio__JvmOkioKt.access$getLogger$p().log(Level.WARNING, p.p("Failed to close timed out socket ", this.socket), (Throwable) e);
        } catch (Exception e2) {
            Okio__JvmOkioKt.access$getLogger$p().log(Level.WARNING, p.p("Failed to close timed out socket ", this.socket), (Throwable) e2);
        }
    }
}
