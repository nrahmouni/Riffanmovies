package ji;

import hi.h0;
import ih.s;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i<E> extends b<E> implements j<E> {
    public i(kotlin.coroutines.d dVar, a<E> aVar) {
        super(dVar, aVar, true, true);
    }

    public void T0(Throwable th, boolean z) {
        if (!W0().J(th) && !z) {
            h0.a(getContext(), th);
        }
    }

    /* JADX INFO: renamed from: X0, reason: from bridge method before code generation */
    public void U0(s sVar) {
        m.a.a(W0(), null, 1, null);
    }

    public boolean isActive() {
        return super.isActive();
    }
}
