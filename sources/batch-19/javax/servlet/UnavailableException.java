package javax.servlet;

import gh.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class UnavailableException extends ServletException {
    private boolean permanent;
    private int seconds;
    private i servlet;

    public UnavailableException(i iVar, String str) {
        super(str);
        this.servlet = iVar;
        this.permanent = true;
    }

    public i getServlet() {
        return this.servlet;
    }

    public int getUnavailableSeconds() {
        if (this.permanent) {
            return -1;
        }
        return this.seconds;
    }

    public boolean isPermanent() {
        return this.permanent;
    }

    public UnavailableException(int i, i iVar, String str) {
        super(str);
        this.servlet = iVar;
        if (i <= 0) {
            this.seconds = -1;
        } else {
            this.seconds = i;
        }
        this.permanent = false;
    }

    public UnavailableException(String str) {
        super(str);
        this.permanent = true;
    }

    public UnavailableException(String str, int i) {
        super(str);
        if (i <= 0) {
            this.seconds = -1;
        } else {
            this.seconds = i;
        }
        this.permanent = false;
    }
}
