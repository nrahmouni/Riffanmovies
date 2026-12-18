package gh;

import java.io.IOException;
import java.io.PrintWriter;

/* JADX INFO: compiled from: ServletResponseWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class u implements t {
    public t a;

    @Override // gh.t
    public boolean a() {
        return this.a.a();
    }

    @Override // gh.t
    public void b() {
        this.a.b();
    }

    @Override // gh.t
    public n e() throws IOException {
        return this.a.e();
    }

    @Override // gh.t
    public String f() {
        return this.a.f();
    }

    @Override // gh.t
    public PrintWriter h() throws IOException {
        return this.a.h();
    }

    @Override // gh.t
    public void l(String str) {
        this.a.l(str);
    }

    @Override // gh.t
    public void p(int i2) {
        this.a.p(i2);
    }

    public t q() {
        return this.a;
    }

    public u(t tVar) {
        if (tVar != null) {
            this.a = tVar;
            return;
        }
        throw new IllegalArgumentException("Response cannot be null");
    }
}
