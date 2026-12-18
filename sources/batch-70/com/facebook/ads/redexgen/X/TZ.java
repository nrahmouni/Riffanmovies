package com.facebook.ads.redexgen.X;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class TZ extends WebViewClient {
    public final /* synthetic */ CallableC0282Ta A00;

    public TZ(CallableC0282Ta callableC0282Ta) {
        this.A00 = callableC0282Ta;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Ze.A0D(AbstractC0277Sv.A2j);
        return true;
    }
}
