package com.applovin.impl;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class qf implements Runnable {
    public final /* synthetic */ z0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f151c;
    public final /* synthetic */ ViewTreeObserver d;
    public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener e;

    public /* synthetic */ qf(z0 z0Var, View view, FrameLayout frameLayout, ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        this.a = z0Var;
        this.f150b = view;
        this.f151c = frameLayout;
        this.d = viewTreeObserver;
        this.e = onGlobalLayoutListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z0.g(this.a, this.f150b, this.f151c, this.d, this.e);
    }
}
