package com.yk.e.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import g.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class OktWebView extends WebView {
    public IL1Iii IL1Iii;

    public class IL1Iii extends WebViewClient {
        public IL1Iii() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            OktWebView.this.getClass();
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!webView.getSettings().getLoadsImagesAutomatically()) {
                webView.getSettings().setLoadsImagesAutomatically(true);
            }
            OktWebView.this.getClass();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            OktWebView.this.getClass();
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            OktWebView.this.getClass();
        }
    }

    public class ILil {
        public ILil() {
        }

        @JavascriptInterface
        public void adClick(String str) {
            try {
                if (OktWebView.IL1Iii(OktWebView.this) != null) {
                    OktWebView.IL1Iii(OktWebView.this).b();
                }
            } catch (Exception e2) {
                AdLog.e(e2.getMessage(), e2);
            }
        }

        @JavascriptInterface
        public void extendMethod(String str) {
            AdLog.d("extendMethod, jsonStr = " + str);
            if (OktWebView.IL1Iii(OktWebView.this) != null) {
                OktWebView.IL1Iii(OktWebView.this).IL1Iii();
            }
        }

        @JavascriptInterface
        public void finish(String str) {
            try {
                if (OktWebView.IL1Iii(OktWebView.this) != null) {
                    OktWebView.IL1Iii(OktWebView.this).a();
                }
            } catch (Exception e2) {
                AdLog.e(e2.getMessage(), e2);
            }
        }
    }

    public static /* synthetic */ a IL1Iii(OktWebView oktWebView) {
        oktWebView.getClass();
        return null;
    }

    public void setIOktWebViewCallback(a aVar) {
    }

    public final void IL1Iii(Context context, WebView webView) {
        WebSettings settings = webView.getSettings();
        webView.setVerticalScrollBarEnabled(false);
        settings.setSupportZoom(false);
        settings.setSaveFormData(false);
        settings.setJavaScriptEnabled(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setBuiltInZoomControls(false);
        settings.setAppCacheEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setCacheMode(-1);
        settings.setAllowFileAccess(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        webView.getSettings().setLoadsImagesAutomatically(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        setWebViewClient(this.IL1Iii);
        addJavascriptInterface(new ILil(), "OktH5Bridge");
    }

    public OktWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.IL1Iii = new IL1Iii();
        IL1Iii(context, this);
    }
}
