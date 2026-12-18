package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class e10 implements Runnable {
    public final /* synthetic */ sl a;
    public final /* synthetic */ LevelPlayAdInfo b;

    public /* synthetic */ e10(sl slVar, LevelPlayAdInfo levelPlayAdInfo) {
        this.a = slVar;
        this.b = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sl.f(this.a, this.b);
    }
}
