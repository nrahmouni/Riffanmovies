package pk;

import java.io.IOException;
import nk.i;
import nk.p;

/* JADX INFO: compiled from: AbstractHandler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a extends uk.b implements i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final vk.c f36n = vk.b.a(a.class);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p f37m;

    @Override // nk.i
    public p b() {
        return this.f37m;
    }

    @Override // nk.i
    public void d(p pVar) {
        p pVar2 = this.f37m;
        if (pVar2 != null && pVar2 != pVar) {
            pVar2.E0().d(this);
        }
        this.f37m = pVar;
        if (pVar == null || pVar == pVar2) {
            return;
        }
        pVar.E0().b(this);
    }

    public void d0() throws Exception {
        f36n.i("starting {}", new Object[]{this});
        super.d0();
    }

    public void e0() throws Exception {
        f36n.i("stopping {}", new Object[]{this});
        super.e0();
    }

    @Override // nk.i
    public void destroy() {
        if (isStopped()) {
            super.destroy();
            p pVar = this.f37m;
            if (pVar != null) {
                pVar.E0().d(this);
                return;
            }
            return;
        }
        throw new IllegalStateException("!STOPPED");
    }

    public void s0(Appendable appendable) throws IOException {
        appendable.append(toString()).append(" - ").append(f0()).append('\n');
    }
}
