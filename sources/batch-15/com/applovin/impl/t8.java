package com.applovin.impl;

import android.webkit.WebView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class t8 implements Runnable {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ String b;

    public /* synthetic */ t8(WebView webView, String str) {
        this.a = webView;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8.d(this.a, this.b);
    }
}
