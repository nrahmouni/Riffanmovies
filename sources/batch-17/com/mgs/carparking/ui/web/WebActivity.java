package com.mgs.carparking.ui.web;

import ak.n;
import ak.r;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.esmoviecine.movie_es.R;
import com.mgs.carparking.basecommon.ui.BarActivity;
import da.e;
import da.l0;
import java.util.HashMap;
import java.util.Locale;
import me.goldze.mvvmhabit.base.BaseApplication;
import wh.p;

/* JADX INFO: compiled from: WebActivity.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class WebActivity extends BarActivity {
    public String h;
    public String i;
    public WebView j;
    public ProgressBar k;
    public TextView l;

    /* JADX INFO: compiled from: WebActivity.kt */
    public final class a {
        public a() {
        }

        @JavascriptInterface
        public final void close() {
            WebActivity.this.finish();
        }

        @JavascriptInterface
        public final void payResult(int i, int i2) {
            Log.e("payResult:", i + "price" + i2);
        }
    }

    /* JADX INFO: compiled from: WebActivity.kt */
    public static final class b extends WebChromeClient {
        public b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            p.g(webView, "view");
            if (i == 100) {
                ProgressBar progressBar = WebActivity.this.k;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
            } else {
                ProgressBar progressBar2 = WebActivity.this.k;
                if (progressBar2 != null) {
                    progressBar2.setProgress(i);
                }
            }
            super.onProgressChanged(webView, i);
        }
    }

    public final void initData(Intent intent) {
        p.g(intent, "intent");
        if (intent.getExtras() != null) {
            this.h = intent.getStringExtra("web_url");
            this.i = intent.getStringExtra("web_title");
        }
        TextView textView = this.l;
        if (textView != null) {
            textView.setText(this.i);
        }
        initWebView();
    }

    public final void initWebView() {
        WebView webView;
        WebView webView2 = this.j;
        p.d(webView2);
        WebSettings settings = webView2.getSettings();
        p.f(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setDefaultTextEncodingName("GBK");
        WebView webView3 = this.j;
        if (webView3 != null) {
            webView3.setVerticalScrollbarOverlay(true);
        }
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setDisplayZoomControls(false);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setDomStorageEnabled(true);
        WebView webView4 = this.j;
        if (webView4 != null) {
            webView4.addJavascriptInterface(new a(), "Netandroid");
        }
        WebView webView5 = this.j;
        if (webView5 != null) {
            webView5.setWebViewClient(new WebViewClient());
        }
        settings.setMixedContentMode(0);
        f9.b.f("链接为：" + this.h);
        String str = System.currentTimeMillis() + "";
        HashMap map = new HashMap();
        map.put("app_id", "moviees");
        map.put("version", "30000");
        map.put("sys_platform", "2");
        String str2 = Build.MANUFACTURER;
        p.f(str2, "MANUFACTURER");
        Locale locale = Locale.getDefault();
        p.f(locale, "getDefault(...)");
        String lowerCase = str2.toLowerCase(locale);
        p.f(lowerCase, "toLowerCase(...)");
        map.put("mob_mfr", lowerCase);
        map.put("mobmodel", Build.MODEL);
        map.put("sysrelease", Build.VERSION.RELEASE);
        map.put("device_id", f9.a.a(r.a()));
        map.put("channel_code", e.f(BaseApplication.getInstance()));
        map.put("cur_time", str + "");
        String strO = l0.O();
        p.d(strO);
        map.put("token", strO);
        String strX = e.x(e.y(str + ""));
        p.f(strX, "md5(...)");
        Locale locale2 = Locale.getDefault();
        p.f(locale2, "getDefault(...)");
        String upperCase = strX.toUpperCase(locale2);
        p.f(upperCase, "toUpperCase(...)");
        map.put("sign", upperCase);
        String str3 = this.h;
        if (str3 != null && (webView = this.j) != null) {
            webView.loadUrl(str3, map);
        }
        WebView webView6 = this.j;
        if (webView6 != null) {
            webView6.setWebChromeClient(new b());
        }
    }

    public static final void k(WebActivity webActivity, View view) {
        webActivity.finish();
    }

    public final void j() {
        this.j = (WebView) findViewById(R.id.webView);
        this.k = (ProgressBar) findViewById(R.id.progressBar1);
        ((ImageView) findViewById(R.id.web_left)).setOnClickListener(new ca.a(this));
        this.l = (TextView) findViewById(R.id.web_title);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n.a(this);
        setContentView(R.layout.activity_web, false);
        j();
        Intent intent = getIntent();
        p.f(intent, "getIntent(...)");
        initData(intent);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        WebSettings settings;
        super.onDestroy();
        WebView webView = this.j;
        if (webView != null) {
            if (webView != null) {
                webView.setWebChromeClient(null);
            }
            WebView webView2 = this.j;
            if (webView2 != null && (settings = webView2.getSettings()) != null) {
                settings.setJavaScriptEnabled(false);
            }
            WebView webView3 = this.j;
            if (webView3 != null) {
                webView3.clearCache(true);
            }
            this.j = null;
        }
    }
}
