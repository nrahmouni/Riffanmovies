package javax.servlet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ServletException extends Exception {
    private Throwable rootCause;

    public ServletException() {
    }

    public ServletException(String str) {
        super(str);
    }

    public Throwable getRootCause() {
        return this.rootCause;
    }

    public ServletException(String str, Throwable th) {
        super(str, th);
        this.rootCause = th;
    }

    public ServletException(Throwable th) {
        super(th);
        this.rootCause = th;
    }
}
