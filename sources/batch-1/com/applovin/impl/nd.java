package com.applovin.impl;

import android.webkit.WebView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class nd implements Runnable {
    public final /* synthetic */ s3 a;
    public final /* synthetic */ WebView b;

    public /* synthetic */ nd(s3 s3Var, WebView webView) {
        this.a = s3Var;
        this.b = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s3.e(this.a, this.b);
    }
}
