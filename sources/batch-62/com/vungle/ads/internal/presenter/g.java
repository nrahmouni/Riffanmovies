package com.vungle.ads.internal.presenter;

import android.content.DialogInterface;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class g implements DialogInterface.OnDismissListener {
    public final /* synthetic */ NativeAdPresenter a;

    public /* synthetic */ g(NativeAdPresenter nativeAdPresenter) {
        this.a = nativeAdPresenter;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        NativeAdPresenter.b(this.a, dialogInterface);
    }
}
