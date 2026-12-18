package com.ironsource;

import com.unity3d.mediation.LevelPlayAdError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class zy implements Runnable {
    public final /* synthetic */ LevelPlayAdError a;
    public final /* synthetic */ gl b;

    public /* synthetic */ zy(LevelPlayAdError levelPlayAdError, gl glVar) {
        this.a = levelPlayAdError;
        this.b = glVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl.h(this.a, this.b);
    }
}
