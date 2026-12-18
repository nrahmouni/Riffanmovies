package hh;

import gh.n;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.ResourceBundle;

/* JADX INFO: compiled from: HttpServlet.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class l extends d {
    public static final ResourceBundle f = ResourceBundle.getBundle("javax.servlet.http.LocalStrings");
    public k b;
    public PrintWriter c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f62e;

    @Override // gh.u, gh.t
    public n e() throws IOException {
        if (this.c != null) {
            throw new IllegalStateException(f.getString("err.ise.getOutputStream"));
        }
        this.f62e = true;
        return this.b;
    }

    @Override // gh.u, gh.t
    public PrintWriter h() throws UnsupportedEncodingException {
        if (this.f62e) {
            throw new IllegalStateException(f.getString("err.ise.getWriter"));
        }
        if (this.c == null) {
            this.c = new PrintWriter(new OutputStreamWriter(this.b, f()));
        }
        return this.c;
    }

    public final void s(String str) {
        if ("content-length".equalsIgnoreCase(str)) {
            this.d = true;
        }
    }

    public void t() {
        if (this.d) {
            return;
        }
        PrintWriter printWriter = this.c;
        if (printWriter != null) {
            printWriter.flush();
        }
        p(this.b.d());
    }

    public l(c cVar) {
        super(cVar);
        this.b = new k();
    }

    @Override // hh.d, hh.c
    public void c(String str, String str2) {
        super.c(str, str2);
        s(str);
    }

    @Override // hh.d, hh.c
    public void j(String str, String str2) {
        super.j(str, str2);
        s(str);
    }

    @Override // gh.u, gh.t
    public void p(int i2) {
        super.p(i2);
        this.d = true;
    }
}
