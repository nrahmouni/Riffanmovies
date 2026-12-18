package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class my implements Runnable {
    public final /* synthetic */ LevelPlayAdInfo a;
    public final /* synthetic */ gl b;

    public /* synthetic */ my(LevelPlayAdInfo levelPlayAdInfo, gl glVar) {
        this.a = levelPlayAdInfo;
        this.b = glVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl.p(this.a, this.b);
    }
}
