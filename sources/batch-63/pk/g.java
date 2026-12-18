package pk;

import java.io.IOException;
import javax.servlet.ServletException;
import nk.i;
import nk.n;
import nk.p;

/* JADX INFO: compiled from: HandlerWrapper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class g extends b {
    public i o;

    public i A0() {
        return this.o;
    }

    @Override // nk.i
    public void L(String str, n nVar, hh.a aVar, hh.c cVar) throws ServletException, IOException {
        if (this.o == null || !isStarted()) {
            return;
        }
        this.o.L(str, nVar, aVar, cVar);
    }

    @Override // nk.j
    public i[] P() {
        i iVar = this.o;
        return iVar == null ? new i[0] : new i[]{iVar};
    }

    @Override // pk.a
    public void d0() throws Exception {
        i iVar = this.o;
        if (iVar != null) {
            iVar.start();
        }
        super.d0();
    }

    @Override // pk.a
    public void e0() throws Exception {
        i iVar = this.o;
        if (iVar != null) {
            iVar.stop();
        }
        super.e0();
    }

    @Override // pk.b
    public Object x0(Object obj, Class cls) {
        return y0(this.o, obj, cls);
    }

    public void B0(i iVar) {
        if (!isStarted()) {
            i iVar2 = this.o;
            this.o = iVar;
            if (iVar != null) {
                iVar.d(b());
            }
            if (b() != null) {
                b().E0().update(this, iVar2, iVar, "handler");
                return;
            }
            return;
        }
        throw new IllegalStateException("STARTED");
    }

    @Override // pk.a, nk.i
    public void d(p pVar) {
        p pVarB = b();
        if (pVar == pVarB) {
            return;
        }
        if (!isStarted()) {
            super.d(pVar);
            i iVarA0 = A0();
            if (iVarA0 != null) {
                iVarA0.d(pVar);
            }
            if (pVar != null && pVar != pVarB) {
                pVar.E0().update(this, null, this.o, "handler");
                return;
            }
            return;
        }
        throw new IllegalStateException("STARTED");
    }

    @Override // pk.a, nk.i
    public void destroy() {
        if (isStopped()) {
            i iVarA0 = A0();
            if (iVarA0 != null) {
                B0(null);
                iVarA0.destroy();
            }
            super.destroy();
            return;
        }
        throw new IllegalStateException("!STOPPED");
    }
}
