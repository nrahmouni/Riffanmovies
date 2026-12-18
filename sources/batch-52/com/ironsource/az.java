package com.ironsource;

import com.unity3d.mediation.LevelPlayAdInfo;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class az implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ LevelPlayAdInfo b;
    public final /* synthetic */ gl c;

    public /* synthetic */ az(boolean z, LevelPlayAdInfo levelPlayAdInfo, gl glVar) {
        this.a = z;
        this.b = levelPlayAdInfo;
        this.c = glVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl.s(this.a, this.b, this.c);
    }
}
