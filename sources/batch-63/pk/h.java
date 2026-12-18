package pk;

import java.io.IOException;
import javax.servlet.ServletException;
import nk.i;
import nk.n;

/* JADX INFO: compiled from: ScopedHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class h extends g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ThreadLocal<h> f40r = new ThreadLocal<>();
    public h p;
    public h q;

    public abstract void C0(String str, n nVar, hh.a aVar, hh.c cVar) throws ServletException, IOException;

    public abstract void D0(String str, n nVar, hh.a aVar, hh.c cVar) throws ServletException, IOException;

    public boolean E0() {
        return false;
    }

    @Override // pk.g, pk.a
    public void d0() throws Exception {
        try {
            ThreadLocal<h> threadLocal = f40r;
            h hVar = threadLocal.get();
            this.p = hVar;
            if (hVar == null) {
                threadLocal.set(this);
            }
            super.d0();
            this.q = (h) z0(h.class);
            if (this.p == null) {
            }
        } finally {
            if (this.p == null) {
                f40r.set(null);
            }
        }
    }

    public final void F0(String str, n nVar, hh.a aVar, hh.c cVar) throws ServletException, IOException {
        h hVar = this.q;
        if (hVar != null && hVar == this.o) {
            hVar.C0(str, nVar, aVar, cVar);
            return;
        }
        i iVar = this.o;
        if (iVar != null) {
            iVar.L(str, nVar, aVar, cVar);
        }
    }

    public final void G0(String str, n nVar, hh.a aVar, hh.c cVar) throws ServletException, IOException {
        h hVar = this.q;
        if (hVar != null) {
            hVar.D0(str, nVar, aVar, cVar);
            return;
        }
        h hVar2 = this.p;
        if (hVar2 != null) {
            hVar2.C0(str, nVar, aVar, cVar);
        } else {
            C0(str, nVar, aVar, cVar);
        }
    }

    @Override // pk.g, nk.i
    public final void L(String str, n nVar, hh.a aVar, hh.c cVar) throws ServletException, IOException {
        if (this.p == null) {
            D0(str, nVar, aVar, cVar);
        } else {
            C0(str, nVar, aVar, cVar);
        }
    }
}
