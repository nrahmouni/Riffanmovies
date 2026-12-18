package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class wy implements Runnable {
    public final /* synthetic */ LevelPlayAdInfo a;
    public final /* synthetic */ LevelPlayAdError b;
    public final /* synthetic */ gl c;

    public /* synthetic */ wy(LevelPlayAdInfo levelPlayAdInfo, LevelPlayAdError levelPlayAdError, gl glVar) {
        this.a = levelPlayAdInfo;
        this.b = levelPlayAdError;
        this.c = glVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl.i(this.a, this.b, this.c);
    }
}
