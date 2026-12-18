package com.applovin.impl;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.applovin.sdk.AppLovinAd;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class w9 implements Runnable {
    public final /* synthetic */ h2 a;
    public final /* synthetic */ Lifecycle b;
    public final /* synthetic */ AppLovinAd c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ Activity e;

    public /* synthetic */ w9(h2 h2Var, Lifecycle lifecycle, AppLovinAd appLovinAd, ViewGroup viewGroup, Activity activity) {
        this.a = h2Var;
        this.b = lifecycle;
        this.c = appLovinAd;
        this.d = viewGroup;
        this.e = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h2.b(this.a, this.b, this.c, this.d, this.e);
    }
}
