package com.ironsource;

import com.unity3d.mediation.LevelPlayInitListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class v20 implements Runnable {
    public final /* synthetic */ LevelPlayInitListener a;
    public final /* synthetic */ fb b;
    public final /* synthetic */ qr c;

    public /* synthetic */ v20(LevelPlayInitListener levelPlayInitListener, fb fbVar, qr qrVar) {
        this.a = levelPlayInitListener;
        this.b = fbVar;
        this.c = qrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yl.b.b(this.a, this.b, this.c);
    }
}
