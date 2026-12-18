package hh;

import gh.u;
import java.io.IOException;

/* JADX INFO: compiled from: HttpServletResponseWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class d extends u implements c {
    public d(c cVar) {
        super(cVar);
    }

    @Override // hh.c
    public void c(String str, String str2) {
        r().c(str, str2);
    }

    @Override // hh.c
    public void d(String str, long j) {
        r().d(str, j);
    }

    @Override // hh.c
    public void g(String str) throws IOException {
        r().g(str);
    }

    @Override // hh.c
    public boolean i(String str) {
        return r().i(str);
    }

    @Override // hh.c
    public void j(String str, String str2) {
        r().j(str, str2);
    }

    @Override // hh.c
    public void k(int i2) {
        r().k(i2);
    }

    @Override // hh.c
    public void m(int i2, String str) throws IOException {
        r().m(i2, str);
    }

    @Override // hh.c
    public String n(String str) {
        return r().n(str);
    }

    @Override // hh.c
    public void o(int i2) throws IOException {
        r().o(i2);
    }

    public final c r() {
        return (c) super.q();
    }
}
