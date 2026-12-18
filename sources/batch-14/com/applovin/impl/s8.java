package com.applovin.impl;

import android.webkit.WebView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class s8 implements Runnable {
    public final /* synthetic */ WebView a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f181b;

    public /* synthetic */ s8(WebView webView, String str) {
        this.a = webView;
        this.f181b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8.e(this.a, this.f181b);
    }
}
