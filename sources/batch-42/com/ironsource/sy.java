package com.ironsource;

import com.unity3d.mediation.LevelPlayAdSize;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class sy implements Runnable {
    public final /* synthetic */ gl a;
    public final /* synthetic */ LevelPlayAdSize b;

    public /* synthetic */ sy(gl glVar, LevelPlayAdSize levelPlayAdSize) {
        this.a = glVar;
        this.b = levelPlayAdSize;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl.j(this.a, this.b);
    }
}
