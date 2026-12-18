package com.applovin.impl;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class dd implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ com.applovin.impl.sdk.k a;

    public /* synthetic */ dd(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        return r7.b(this.a, view, windowInsets);
    }
}
