package com.facebook.login;

import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class e implements View.OnClickListener {
    public final /* synthetic */ DeviceAuthDialog a;

    public /* synthetic */ e(DeviceAuthDialog deviceAuthDialog) {
        this.a = deviceAuthDialog;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        DeviceAuthDialog.g(this.a, view);
    }
}
