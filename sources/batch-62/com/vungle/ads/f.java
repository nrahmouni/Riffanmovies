package com.vungle.ads;

import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class f implements View.OnClickListener {
    public final /* synthetic */ NativeAd a;

    public /* synthetic */ f(NativeAd nativeAd) {
        this.a = nativeAd;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NativeAd.a(this.a, view);
    }
}
