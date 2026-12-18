package gh;

import java.io.IOException;

/* JADX INFO: compiled from: ServletRequestWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class s implements p {
    public p a;

    @Override // gh.p
    public void a(String str, Object obj) {
        this.a.a(str, obj);
    }

    @Override // gh.p
    public m b() throws IOException {
        return this.a.b();
    }

    @Override // gh.p
    public boolean c() {
        return this.a.c();
    }

    @Override // gh.p
    public h d(String str) {
        return this.a.d(str);
    }

    @Override // gh.p
    public String f() {
        return this.a.f();
    }

    @Override // gh.p
    public Object getAttribute(String str) {
        return this.a.getAttribute(str);
    }

    @Override // gh.p
    public String getContentType() {
        return this.a.getContentType();
    }

    @Override // gh.p
    public String getParameter(String str) {
        return this.a.getParameter(str);
    }

    @Override // gh.p
    public String getProtocol() {
        return this.a.getProtocol();
    }

    @Override // gh.p
    public k getServletContext() {
        return this.a.getServletContext();
    }

    @Override // gh.p
    public boolean h() {
        return this.a.h();
    }

    @Override // gh.p
    public a i() {
        return this.a.i();
    }

    @Override // gh.p
    public a q() throws IllegalStateException {
        return this.a.q();
    }

    @Override // gh.p
    public String s() {
        return this.a.s();
    }

    public p w() {
        return this.a;
    }

    public s(p pVar) {
        if (pVar != null) {
            this.a = pVar;
            return;
        }
        throw new IllegalArgumentException("Request cannot be null");
    }
}
