package com.vungle.ads.internal.presenter;

import android.content.DialogInterface;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class f implements DialogInterface.OnClickListener {
    public final /* synthetic */ NativeAdPresenter a;

    public /* synthetic */ f(NativeAdPresenter nativeAdPresenter) {
        this.a = nativeAdPresenter;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        NativeAdPresenter.a(this.a, dialogInterface, i2);
    }
}
