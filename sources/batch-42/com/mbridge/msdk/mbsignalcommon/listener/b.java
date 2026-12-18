package com.mbridge.msdk.mbsignalcommon.listener;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbsignalcommon.windvane.c;

/* JADX INFO: compiled from: DefaultWebViewListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class b implements c {
    public void a(WebView webView, String str, Bitmap bitmap) {
        o0.a("WindVaneWebView", "onPageStarted");
    }

    public boolean b(WebView webView, String str) {
        o0.a("WindVaneWebView", "shouldOverrideUrlLoading");
        return true;
    }

    public void a(WebView webView, int i, String str, String str2) {
        o0.a("WindVaneWebView", "onReceivedError");
    }

    public void b(WebView webView, int i) {
        o0.a("WindVaneWebView", "loadingResourceStatus");
    }

    public void c(WebView webView, int i) {
        o0.a("WindVaneWebView", "onProgressChanged");
    }

    public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        o0.a("WindVaneWebView", "onReceivedSslError");
    }

    public void a(WebView webView, String str) {
        o0.a("WindVaneWebView", "onPageFinished");
    }

    public void a(WebView webView, int i) {
        o0.a("WindVaneWebView", "readyState");
    }

    public void a(WebView webView) {
        o0.a("WindVaneWebView", "onRenderProcessGone");
    }
}
