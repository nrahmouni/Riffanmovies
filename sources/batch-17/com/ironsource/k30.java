package com.ironsource;

import android.view.Choreographer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class k30 implements Choreographer.FrameCallback {
    public final /* synthetic */ zl a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ k30(zl zlVar, Runnable runnable) {
        this.a = zlVar;
        this.b = runnable;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        zl.d(this.a, this.b, j);
    }
}
