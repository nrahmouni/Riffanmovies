package com.ironsource;

import com.unity3d.mediation.LevelPlayInitListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class q20 implements Runnable {
    public final /* synthetic */ LevelPlayInitListener a;
    public final /* synthetic */ hl b;

    public /* synthetic */ q20(LevelPlayInitListener levelPlayInitListener, hl hlVar) {
        this.a = levelPlayInitListener;
        this.b = hlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yl.e(this.a, this.b);
    }
}
