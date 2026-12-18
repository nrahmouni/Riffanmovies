package com.applovin.impl;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class pf implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ z0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f105c;

    public /* synthetic */ pf(z0 z0Var, View view, FrameLayout frameLayout) {
        this.a = z0Var;
        this.f104b = view;
        this.f105c = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        z0.i(this.a, this.f104b, this.f105c);
    }
}
