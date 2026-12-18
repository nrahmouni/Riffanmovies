package com.applovin.impl.adview;

import android.webkit.WebView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class w implements Runnable {
    public final /* synthetic */ a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WebView f86b;

    public /* synthetic */ w(a aVar, WebView webView) {
        this.a = aVar;
        this.f86b = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.o(this.a, this.f86b);
    }
}
