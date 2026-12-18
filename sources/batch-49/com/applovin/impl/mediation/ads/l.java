package com.applovin.impl.mediation.ads;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ MaxFullscreenAdImpl a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ com.applovin.impl.h d;

    public /* synthetic */ l(MaxFullscreenAdImpl maxFullscreenAdImpl, Activity activity, Context context, com.applovin.impl.h hVar) {
        this.a = maxFullscreenAdImpl;
        this.b = activity;
        this.c = context;
        this.d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxFullscreenAdImpl.e(this.a, this.b, this.c, this.d);
    }
}
