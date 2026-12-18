package com.ironsource;

import com.unity3d.mediation.banner.LevelPlayBannerAdViewListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class ry implements Runnable {
    public final /* synthetic */ gl a;
    public final /* synthetic */ LevelPlayBannerAdViewListener b;

    public /* synthetic */ ry(gl glVar, LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        this.a = glVar;
        this.b = levelPlayBannerAdViewListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl.l(this.a, this.b);
    }
}
