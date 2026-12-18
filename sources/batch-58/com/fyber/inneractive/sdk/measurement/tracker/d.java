package com.fyber.inneractive.sdk.measurement.tracker;

import android.webkit.WebView;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class d implements Runnable {
    public final /* synthetic */ f a;

    @Override // java.lang.Runnable
    public final void run() {
        IAlog.a("clearing webview", new Object[0]);
        WebView webView = this.a.f;
        if (webView != null) {
            webView.destroy();
            this.a.f = null;
        }
    }

    public d(f fVar) {
        this.a = fVar;
    }
}
