package com.fyber.inneractive.sdk.web;

import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.web.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class ViewTreeObserverOnPreDrawListenerC0048p implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f269a;

    public ViewTreeObserverOnPreDrawListenerC0048p(I i) {
        this.f269a = i;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C0045m c0045m = this.f269a.b;
        if (c0045m == null) {
            return false;
        }
        c0045m.getViewTreeObserver().removeOnPreDrawListener(this);
        I i = this.f269a;
        i.a(i.b.getContext(), true);
        return false;
    }
}
