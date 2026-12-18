package com.applovin.impl;

import android.app.Activity;
import android.view.ViewGroup;
import com.applovin.adview.AppLovinFullscreenAdViewObserver;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class x9 implements Runnable {
    public final /* synthetic */ h2 a;
    public final /* synthetic */ ViewGroup b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f72c;
    public final /* synthetic */ AppLovinFullscreenAdViewObserver d;

    public /* synthetic */ x9(h2 h2Var, ViewGroup viewGroup, Activity activity, AppLovinFullscreenAdViewObserver appLovinFullscreenAdViewObserver) {
        this.a = h2Var;
        this.b = viewGroup;
        this.f72c = activity;
        this.d = appLovinFullscreenAdViewObserver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h2.a(this.a, this.b, this.f72c, this.d);
    }
}
