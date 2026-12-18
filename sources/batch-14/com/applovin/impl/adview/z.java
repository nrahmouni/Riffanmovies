package com.applovin.impl.adview;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class z implements Runnable {
    public final /* synthetic */ a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f87b;

    public /* synthetic */ z(a aVar, int i) {
        this.a = aVar;
        this.f87b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.f(this.a, this.f87b);
    }
}
