package com.applovin.impl.adview;

import android.view.MotionEvent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class p implements Runnable {
    public final /* synthetic */ a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f82b;

    public /* synthetic */ p(a aVar, MotionEvent motionEvent) {
        this.a = aVar;
        this.f82b = motionEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.e(this.a, this.f82b);
    }
}
