package com.fyber.inneractive.sdk.web;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g0 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ j0 a;

    public g0(j0 j0Var) {
        this.a = j0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        m mVar;
        m mVar2 = ((i) this.a).b;
        if (mVar2 == null) {
            return false;
        }
        mVar2.getViewTreeObserver().removeOnPreDrawListener(this);
        this.a.k();
        j0 j0Var = this.a;
        j0Var.a(new com.fyber.inneractive.sdk.mraid.B(j0Var.G));
        j0 j0Var2 = this.a;
        if (j0Var2.G == C.INTERSTITIAL && (mVar = ((i) j0Var2).b) != null) {
            mVar.a("if (window.showInterstitial) { showInterstitial(); }");
        }
        this.a.j();
        j0 j0Var3 = this.a;
        j0Var3.a(com.fyber.inneractive.sdk.util.o.a(((i) j0Var3).b), true);
        this.a.n();
        com.fyber.inneractive.sdk.util.r.b.postDelayed(this.a.L, 100L);
        return false;
    }
}
