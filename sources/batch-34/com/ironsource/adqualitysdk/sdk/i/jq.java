package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Bitmap;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import com.ironsource.ve;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class jq implements jk {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Map<WebView, jq> f153 = new WeakHashMap();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f154;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Set<jk> f155 = new HashSet();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private js f156;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jq$3, reason: invalid class name */
    public class AnonymousClass3 extends WebViewClient {

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private boolean f158 = false;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private boolean f159 = false;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private String f160 = null;

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private boolean m194(WebView webView) {
            if (this.f158 && this.f159) {
                return true;
            }
            return (webView.getOriginalUrl() == null || this.f160 == null || webView.getOriginalUrl().equals(this.f160)) ? false : true;
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.supersonicads", view, url);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/jq$3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished("com.supersonicads", webView, str);
            safedk_jq$3_onPageFinished_9b75a423c708f3b67bd53fb506c3caa3(webView, str);
        }

        public boolean safedk_jq$3_shouldOverrideUrlLoading_14a21079a609a9332ab84f12404c40ec(WebView p0, String p1) {
            if (m195(p0, p1)) {
                return true;
            }
            if (this.f160 == null) {
                this.f160 = p0.getOriginalUrl();
            }
            jq.this.m184(p0, p1, m194(p0));
            this.f159 = true;
            this.f158 = false;
            return false;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders("com.supersonicads", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.supersonicads", view, url, super.shouldInterceptRequest(view, url));
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi(api = ve.a.d)
        public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/jq$3;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
            boolean zSafedk_jq$3_shouldOverrideUrlLoading_353412f924ee1dd0ca925295de94f956 = safedk_jq$3_shouldOverrideUrlLoading_353412f924ee1dd0ca925295de94f956(webView, webResourceRequest);
            BrandSafetyUtils.onShouldOverrideUrlLoadingWithHeaders("com.supersonicads", webView, webResourceRequest, zSafedk_jq$3_shouldOverrideUrlLoading_353412f924ee1dd0ca925295de94f956);
            return zSafedk_jq$3_shouldOverrideUrlLoading_353412f924ee1dd0ca925295de94f956;
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.d("IronSource|SafeDK: Execution> Lcom/ironsource/adqualitysdk/sdk/i/jq$3;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean zSafedk_jq$3_shouldOverrideUrlLoading_14a21079a609a9332ab84f12404c40ec = safedk_jq$3_shouldOverrideUrlLoading_14a21079a609a9332ab84f12404c40ec(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading("com.supersonicads", webView, str, zSafedk_jq$3_shouldOverrideUrlLoading_14a21079a609a9332ab84f12404c40ec);
            return zSafedk_jq$3_shouldOverrideUrlLoading_14a21079a609a9332ab84f12404c40ec;
        }

        public AnonymousClass3() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            jq.this.m188(webView);
            this.f158 = true;
        }

        public void safedk_jq$3_onPageFinished_9b75a423c708f3b67bd53fb506c3caa3(WebView p0, String p1) {
            jq.this.m188(p0);
            this.f158 = false;
            this.f159 = true;
            String p2 = this.f160;
            if (p2 == null) {
                this.f160 = p0.getOriginalUrl();
            }
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private boolean m195(WebView webView, String str) {
            if (!str.startsWith(jq.this.f154)) {
                return false;
            }
            this.f160 = webView.getOriginalUrl();
            String strSubstring = str.substring(jq.this.f154.length());
            jq jqVar = jq.this;
            jqVar.m189(webView, jqVar.f154, strSubstring);
            return true;
        }

        @RequiresApi(api = ve.a.d)
        public boolean safedk_jq$3_shouldOverrideUrlLoading_353412f924ee1dd0ca925295de94f956(WebView p0, WebResourceRequest p1) {
            return shouldOverrideUrlLoading(p0, p1.getUrl().toString());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jq$4, reason: invalid class name */
    public class AnonymousClass4 extends WebChromeClient {

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private boolean f162 = false;

        public AnonymousClass4() {
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            jq.this.m193(webView, str2);
            return false;
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i) {
            if (i != 100 || this.f162) {
                return;
            }
            this.f162 = true;
            jq.this.m188(webView);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m190(jk jkVar) {
        this.f155.add(jkVar);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m192() {
        this.f156.m207(new AnonymousClass4());
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static jq m181(WebView webView, String str) {
        jq jqVar = f153.get(webView);
        if (jqVar != null) {
            return jqVar;
        }
        jq jqVar2 = new jq(webView, str);
        f153.put(webView, jqVar2);
        return jqVar2;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m186() {
        this.f156.m204(new AnonymousClass3());
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final WebView m187() {
        return this.f156.m206();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean m191() {
        return this.f156.m205();
    }

    private jq(WebView webView, String str) {
        this.f154 = str;
        js jsVar = new js(webView);
        this.f156 = jsVar;
        jsVar.m204(new AnonymousClass3());
        this.f156.m207(new AnonymousClass4());
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m188(WebView webView) {
        for (jk jkVar : new HashSet(this.f155)) {
            if (jkVar != null) {
                jkVar.ﾇ(webView);
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m193(WebView webView, String str) {
        for (jk jkVar : new HashSet(this.f155)) {
            if (jkVar != null) {
                jkVar.ﾒ(webView, str);
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m185(jk jkVar) {
        this.f155.remove(jkVar);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final bb.e m183() {
        return this.f156.m203();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m189(WebView webView, String str, String str2) {
        for (jk jkVar : new HashSet(this.f155)) {
            if (jkVar != null) {
                jkVar.ﾇ(webView, str, str2);
            }
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m184(WebView webView, String str, boolean z) {
        for (jk jkVar : new HashSet(this.f155)) {
            if (jkVar != null) {
                jkVar.ﻐ(webView, str, z);
            }
        }
    }
}
