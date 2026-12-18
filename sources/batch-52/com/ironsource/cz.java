package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class cz implements Runnable {
    public final /* synthetic */ hd a;
    public final /* synthetic */ LevelPlayAdInfo b;

    public /* synthetic */ cz(hd hdVar, LevelPlayAdInfo levelPlayAdInfo) {
        this.a = hdVar;
        this.b = levelPlayAdInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hd.b(this.a, this.b);
    }
}
