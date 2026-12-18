package com.vungle.ads.internal;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class a implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ImpressionTracker a;

    public /* synthetic */ a(ImpressionTracker impressionTracker) {
        this.a = impressionTracker;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        return ImpressionTracker.a(this.a);
    }
}
