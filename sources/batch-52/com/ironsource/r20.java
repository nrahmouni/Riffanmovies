package com.ironsource;

import com.unity3d.mediation.LevelPlayInitListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class r20 implements Runnable {
    public final /* synthetic */ qr a;
    public final /* synthetic */ LevelPlayInitListener b;

    public /* synthetic */ r20(qr qrVar, LevelPlayInitListener levelPlayInitListener) {
        this.a = qrVar;
        this.b = levelPlayInitListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yl.f(this.a, this.b);
    }
}
