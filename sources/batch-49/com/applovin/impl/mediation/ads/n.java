package com.applovin.impl.mediation.ads;

import android.app.Activity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ MaxFullscreenAdImpl a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Activity d;

    public /* synthetic */ n(MaxFullscreenAdImpl maxFullscreenAdImpl, String str, String str2, Activity activity) {
        this.a = maxFullscreenAdImpl;
        this.b = str;
        this.c = str2;
        this.d = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxFullscreenAdImpl.c(this.a, this.b, this.c, this.d);
    }
}
