package com.applovin.impl.mediation.ads;

import com.applovin.mediation.MaxError;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ MaxFullscreenAdImpl.b a;
    public final /* synthetic */ String b;
    public final /* synthetic */ MaxError c;

    public /* synthetic */ t(MaxFullscreenAdImpl.b bVar, String str, MaxError maxError) {
        this.a = bVar;
        this.b = str;
        this.c = maxError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxFullscreenAdImpl.b.b(this.a, this.b, this.c);
    }
}
