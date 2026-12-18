package com.mbridge.msdk.mbsignalcommon.listener;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbsignalcommon.windvane.c;

/* JADX INFO: compiled from: DefaultRVWebViewListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a implements c {
    public void a(Object obj) {
        o0.a("RVWindVaneWebView", "getEndScreenInfo");
    }

    public boolean b(WebView webView, String str) {
        o0.a("RVWindVaneWebView", "shouldOverrideUrlLoading");
        return true;
    }

    public void a(WebView webView, String str, String str2, int i, int i2) {
        o0.a("RVWindVaneWebView", "loadAds");
    }

    public void b(WebView webView, int i) {
        o0.a("RVWindVaneWebView", "loadingResourceStatus");
    }

    public void c(WebView webView, int i) {
        o0.a("RVWindVaneWebView", "onProgressChanged");
    }

    public void a(Object obj, String str) {
        o0.a("RVWindVaneWebView", "operateComponent");
    }

    public void a(WebView webView, String str, Bitmap bitmap) {
        o0.a("RVWindVaneWebView", "onPageStarted");
    }

    public void a(WebView webView, int i, String str, String str2) {
        o0.a("RVWindVaneWebView", "onReceivedError");
    }

    public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        o0.a("RVWindVaneWebView", "onReceivedSslError");
    }

    public void a(WebView webView, String str) {
        o0.a("RVWindVaneWebView", "onPageFinished");
    }

    public void a(WebView webView, int i) {
        o0.a("RVWindVaneWebView", "readyState");
    }

    public void a(WebView webView) {
        o0.a("RVWindVaneWebView", "onRenderProcessGone");
    }
}
