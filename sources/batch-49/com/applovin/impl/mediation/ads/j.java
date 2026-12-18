package com.applovin.impl.mediation.ads;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ MaxFullscreenAdImpl a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Activity d;
    public final /* synthetic */ ViewGroup e;
    public final /* synthetic */ Lifecycle f;

    public /* synthetic */ j(MaxFullscreenAdImpl maxFullscreenAdImpl, String str, String str2, Activity activity, ViewGroup viewGroup, Lifecycle lifecycle) {
        this.a = maxFullscreenAdImpl;
        this.b = str;
        this.c = str2;
        this.d = activity;
        this.e = viewGroup;
        this.f = lifecycle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MaxFullscreenAdImpl.g(this.a, this.b, this.c, this.d, this.e, this.f);
    }
}
