package com.applovin.impl.adview;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f83b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f84c;

    public /* synthetic */ r(a aVar, String str, String str2) {
        this.a = aVar;
        this.f83b = str;
        this.f84c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.n(this.a, this.f83b, this.f84c);
    }
}
