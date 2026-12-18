package com.fyber.inneractive.sdk.web;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f0 implements Runnable {
    public final /* synthetic */ j0 a;

    public f0(j0 j0Var) {
        this.a = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = ((i) this.a).b;
        if (mVar != null) {
            mVar.getViewTreeObserver().addOnPreDrawListener(this.a.K);
        }
    }
}
