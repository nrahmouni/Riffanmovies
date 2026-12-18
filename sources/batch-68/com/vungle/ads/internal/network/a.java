package com.vungle.ads.internal.network;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ TpatSender a;
    public final /* synthetic */ TpatRequest b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ a(TpatSender tpatSender, TpatRequest tpatRequest, String str, boolean z) {
        this.a = tpatSender;
        this.b = tpatRequest;
        this.c = str;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TpatSender.a(this.a, this.b, this.c, this.d);
    }
}
