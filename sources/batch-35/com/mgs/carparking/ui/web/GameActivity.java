package com.mgs.carparking.ui.web;

import ak.n;
import ak.o;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.mgs.carparking.basecommon.ui.BarActivity;
import com.vungle.mediation.R;
import da.l0;
import wh.p;

/* JADX INFO: compiled from: GameActivity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class GameActivity extends BarActivity {
    public WebView h;
    public ProgressBar i;

    /* JADX INFO: compiled from: GameActivity.kt */
    public final class a {
        public a() {
        }

        @JavascriptInterface
        public final void gotoBrowser(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    da.a.a(GameActivity.this, str);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: GameActivity.kt */
    public static final class b extends WebChromeClient {
        public b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            p.g(webView, "view");
            if (i == 100) {
                ProgressBar progressBar = GameActivity.this.i;
                p.d(progressBar);
                progressBar.setVisibility(8);
            } else {
                ProgressBar progressBar2 = GameActivity.this.i;
                p.d(progressBar2);
                progressBar2.setProgress(i);
            }
            super.onProgressChanged(webView, i);
        }
    }

    public final void initWebView() {
        WebView webView = this.h;
        p.d(webView);
        WebSettings settings = webView.getSettings();
        p.f(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("GBK");
        WebView webView2 = this.h;
        p.d(webView2);
        webView2.setVerticalScrollbarOverlay(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setDisplayZoomControls(false);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setDomStorageEnabled(true);
        WebView webView3 = this.h;
        p.d(webView3);
        webView3.addJavascriptInterface(new a(), "Netandroid");
        WebView webView4 = this.h;
        p.d(webView4);
        webView4.setWebViewClient(new WebViewClient());
        settings.setMixedContentMode(0);
        if (!o.c(l0.D())) {
            WebView webView5 = this.h;
            p.d(webView5);
            String strD = l0.D();
            p.d(strD);
            webView5.loadUrl(strD);
        }
        WebView webView6 = this.h;
        p.d(webView6);
        webView6.setWebChromeClient(new b());
    }

    public final void i() {
        this.h = (WebView) findViewById(R.id.webView);
        this.i = (ProgressBar) findViewById(R.id.progressBar1);
    }

    public final void initData(Intent intent) {
        initWebView();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
        setContentView(R.layout.activity_web_game, false);
        i();
        initData(getIntent());
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WebView webView = this.h;
        if (webView != null) {
            p.d(webView);
            webView.setWebChromeClient(null);
            WebView webView2 = this.h;
            p.d(webView2);
            webView2.getSettings().setJavaScriptEnabled(false);
            WebView webView3 = this.h;
            p.d(webView3);
            webView3.clearCache(true);
            this.h = null;
        }
    }
}
