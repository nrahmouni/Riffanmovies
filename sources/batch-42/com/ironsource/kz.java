package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class kz implements Runnable {
    public final /* synthetic */ jl a;
    public final /* synthetic */ LevelPlayAdError b;

    public /* synthetic */ kz(jl jlVar, LevelPlayAdError levelPlayAdError) {
        this.a = jlVar;
        this.b = levelPlayAdError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jl.q(this.a, this.b);
    }
}
