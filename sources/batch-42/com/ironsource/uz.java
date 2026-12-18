package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class uz implements Runnable {
    public final /* synthetic */ jl a;
    public final /* synthetic */ LevelPlayAdInfo b;

    public /* synthetic */ uz(jl jlVar, LevelPlayAdInfo levelPlayAdInfo) {
        this.a = jlVar;
        this.b = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jl.u(this.a, this.b);
    }
}
