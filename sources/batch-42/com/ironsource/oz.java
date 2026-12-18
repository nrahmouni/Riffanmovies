package com.ironsource;

import com.unity3d.mediation.rewarded.LevelPlayReward;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class oz implements Runnable {
    public final /* synthetic */ jl a;
    public final /* synthetic */ LevelPlayReward b;

    public /* synthetic */ oz(jl jlVar, LevelPlayReward levelPlayReward) {
        this.a = jlVar;
        this.b = levelPlayReward;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jl.b(this.a, this.b);
    }
}
