package com.facebook.login;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ DeviceAuthDialog a;

    public /* synthetic */ b(DeviceAuthDialog deviceAuthDialog) {
        this.a = deviceAuthDialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceAuthDialog.i(this.a);
    }
}
