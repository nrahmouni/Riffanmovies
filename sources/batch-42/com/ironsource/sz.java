package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class sz implements Runnable {
    public final /* synthetic */ jl a;
    public final /* synthetic */ LevelPlayAdError b;
    public final /* synthetic */ LevelPlayAdInfo c;

    public /* synthetic */ sz(jl jlVar, LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
        this.a = jlVar;
        this.b = levelPlayAdError;
        this.c = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jl.t(this.a, this.b, this.c);
    }
}
