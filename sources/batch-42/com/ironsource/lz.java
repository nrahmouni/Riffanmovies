package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class lz implements Runnable {
    public final /* synthetic */ jl a;
    public final /* synthetic */ LevelPlayAdInfo b;

    public /* synthetic */ lz(jl jlVar, LevelPlayAdInfo levelPlayAdInfo) {
        this.a = jlVar;
        this.b = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jl.j(this.a, this.b);
    }
}
