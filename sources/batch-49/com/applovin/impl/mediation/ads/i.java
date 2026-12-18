package com.applovin.impl.mediation.ads;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ MaxFullscreenAdImpl a;
    public final /* synthetic */ String b;

    public /* synthetic */ i(MaxFullscreenAdImpl maxFullscreenAdImpl, String str) {
        this.a = maxFullscreenAdImpl;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxFullscreenAdImpl.d(this.a, this.b);
    }
}
