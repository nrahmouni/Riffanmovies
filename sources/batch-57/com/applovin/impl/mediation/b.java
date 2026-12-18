package com.applovin.impl.mediation;

import com.applovin.impl.l2;
import com.applovin.impl.t2;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class b implements a.a, c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f144a;
    private final a b;
    private final c c;

    public void a() {
        this.c.a();
        this.b.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void c(t2 t2Var) {
        h hVarA;
        if (t2Var == null || (hVarA = t2Var.A()) == null || !t2Var.w().compareAndSet(false, true)) {
            return;
        }
        l2.e(hVarA.c(), t2Var);
    }

    public b(com.applovin.impl.sdk.k kVar) {
        this.f144a = kVar;
        this.b = new a(kVar);
        this.c = new c(kVar, this);
    }

    public void a(final t2 t2Var) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f164a.c(t2Var);
            }
        }, t2Var.f0());
    }

    @Override // com.applovin.impl.mediation.c.a
    public void b(t2 t2Var) {
        c(t2Var);
    }

    public void e(t2 t2Var) {
        long jG0 = t2Var.g0();
        if (jG0 >= 0) {
            this.c.a(t2Var, jG0);
        }
        if (t2Var.o0() || t2Var.p0()) {
            this.b.a(t2Var, this);
        }
    }
}
