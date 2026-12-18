package com.facebook.internal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ FetchedAppSettingsManager.a a;
    public final /* synthetic */ q b;

    public /* synthetic */ t(FetchedAppSettingsManager.a aVar, q qVar) {
        this.a = aVar;
        this.b = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FetchedAppSettingsManager.c(this.a, this.b);
    }
}
