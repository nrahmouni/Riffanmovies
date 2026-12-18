package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class f10 implements Runnable {
    public final /* synthetic */ sl a;
    public final /* synthetic */ LevelPlayAdError b;

    public /* synthetic */ f10(sl slVar, LevelPlayAdError levelPlayAdError) {
        this.a = slVar;
        this.b = levelPlayAdError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sl.g(this.a, this.b);
    }
}
