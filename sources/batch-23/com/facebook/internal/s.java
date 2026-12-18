package com.facebook.internal;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class s implements Runnable {
    public final /* synthetic */ FetchedAppSettingsManager.a a;

    public /* synthetic */ s(FetchedAppSettingsManager.a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FetchedAppSettingsManager.b(this.a);
    }
}
