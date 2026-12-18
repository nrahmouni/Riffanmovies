package com.fyber.inneractive.sdk.util;

import android.webkit.WebView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class N implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WebView f221a;

    public N(WebView webView) {
        this.f221a = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f221a.getSettings().setDisplayZoomControls(false);
    }
}
