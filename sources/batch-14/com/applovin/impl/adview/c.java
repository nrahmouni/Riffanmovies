package com.applovin.impl.adview;

import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.MotionEvent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.a2;
import com.applovin.impl.a7;
import com.applovin.impl.b7;
import com.applovin.impl.e7;
import com.applovin.impl.h4;
import com.applovin.impl.l4;
import com.applovin.impl.n7;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.x6;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinAdSize;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class c extends h4 {
    private final com.applovin.impl.sdk.k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.o f68b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f69c;

    public Map a() {
        HashMap mapHashMap = CollectionUtils.hashMap("name", "AdWebViewClient");
        mapHashMap.putAll(a2.a(this.f69c.g()));
        return mapHashMap;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/c;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded("com.applovin", webView, str);
        safedk_c_onLoadResource_1af43fc902fb6865fb0a01b3cce96a24(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/c;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished("com.applovin", webView, str);
        safedk_c_onPageFinished_a44c2ec5ed56e4c2419c3d079c098b25(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
    }

    public boolean safedk_c_shouldOverrideUrlLoading_678f8c4351efae3cc506edb28e260cba(WebView p0, WebResourceRequest p1) {
        Uri url = p1.getUrl();
        if (url != null) {
            return a(p0, url.toString());
        }
        if (!com.applovin.impl.sdk.o.a()) {
            return false;
        }
        this.f68b.b("AdWebView", "No url found for request");
        return false;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.applovin", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.applovin", view, url, super.shouldInterceptRequest(view, url));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/c;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean zSafedk_c_shouldOverrideUrlLoading_678f8c4351efae3cc506edb28e260cba = safedk_c_shouldOverrideUrlLoading_678f8c4351efae3cc506edb28e260cba(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoadingWithHeaders("com.applovin", webView, webResourceRequest, zSafedk_c_shouldOverrideUrlLoading_678f8c4351efae3cc506edb28e260cba);
        return zSafedk_c_shouldOverrideUrlLoading_678f8c4351efae3cc506edb28e260cba;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/c;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_c_shouldOverrideUrlLoading_2ce55369ff10fa536fb839524e517b10 = safedk_c_shouldOverrideUrlLoading_2ce55369ff10fa536fb839524e517b10(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.applovin", webView, str, zSafedk_c_shouldOverrideUrlLoading_2ce55369ff10fa536fb839524e517b10);
        return zSafedk_c_shouldOverrideUrlLoading_2ce55369ff10fa536fb839524e517b10;
    }

    private void b() {
        this.f69c.z();
    }

    private void c() {
        this.f69c.a();
    }

    public a d() {
        return this.f69c;
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.render_process_gone"), null);
        com.applovin.impl.sdk.ad.b bVarG = this.f69c.g();
        com.applovin.impl.sdk.o.h("AdWebView", "Render process gone for ad: " + bVarG + ". Process did crash: " + renderProcessGoneDetail.didCrash());
        boolean zOnRenderProcessGone = super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (((Boolean) this.a.a(l4.q5)).booleanValue()) {
            a(webView, renderProcessGoneDetail, bVarG);
        }
        return zOnRenderProcessGone;
    }

    public c(a aVar, com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.f68b = kVar.O();
        this.f69c = aVar;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        com.applovin.impl.sdk.ad.b bVarG = this.f69c.g();
        String str3 = "Received error with error code: " + i + " with description \\'" + str + "\\' for URL: " + str2;
        if (com.applovin.impl.sdk.o.a()) {
            this.f68b.b("AdWebView", str3 + " for ad: " + bVarG);
        }
        if (a7.a(str2, this.a)) {
            this.a.E().a("adWebViewReceivedError", str2, i, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        com.applovin.impl.sdk.ad.b bVarG = this.f69c.g();
        if (com.applovin.impl.sdk.o.a()) {
            this.f68b.b("AdWebView", "Received HTTP error: " + webResourceResponse + "for url: " + webResourceRequest.getUrl() + " and ad: " + bVarG);
        }
        if (a7.a(webResourceRequest.getUrl().toString(), this.a)) {
            this.a.E().a("adWebViewReceivedHttpError", webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase());
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        com.applovin.impl.sdk.ad.b bVarG = this.f69c.g();
        String str = "Received SSL error: " + sslError;
        if (com.applovin.impl.sdk.o.a()) {
            this.f68b.b("AdWebView", str + " for ad: " + bVarG);
        }
    }

    public void safedk_c_onLoadResource_1af43fc902fb6865fb0a01b3cce96a24(WebView p0, String p1) {
        super.onLoadResource(p0, p1);
        if (com.applovin.impl.sdk.o.a()) {
            this.f68b.d("AdWebView", "Loaded resource: " + p1);
        }
    }

    public void safedk_c_onPageFinished_a44c2ec5ed56e4c2419c3d079c098b25(WebView p0, String p1) {
        super.onPageFinished(p0, p1);
        if (com.applovin.impl.sdk.o.a()) {
            this.f68b.d("AdWebView", "Loaded URL: " + p1);
        }
        this.f69c.a(p0, p1);
    }

    /* JADX WARN: Code duplicated, block: B:153:0x02ce */
    /* JADX WARN: Code duplicated, block: B:78:0x0164 */
    /* JADX WARN: Code duplicated, block: B:98:0x01c1 */
    public boolean a(WebView webView, String str) {
        boolean z;
        if (this.f69c == null) {
            return true;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.f68b.d("AdWebView", "Processing click on ad URL \"" + str + "\"");
        }
        if (str != null && (webView instanceof b)) {
            Uri uri = Uri.parse(str);
            b bVar = (b) webView;
            String scheme = uri.getScheme();
            String host = uri.getHost();
            String path = uri.getPath();
            com.applovin.impl.sdk.ad.b bVarG = this.f69c.g();
            if (bVarG == null) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.f68b.b("AdWebView", "Unable to process click, ad not found!");
                }
                return true;
            }
            boolean zA = bVar.a();
            if ("applovin".equals(scheme) && "com.applovin.sdk".equals(host)) {
                if ("/vibrate".equals(path)) {
                    long j = StringUtils.parseLong(uri.getQueryParameter("duration_ms"), 0L);
                    if (j > 0) {
                        a7.a(StringUtils.parseFloat(uri.getQueryParameter("intensity"), 0.5f), j, this.a.O());
                    }
                } else if ("/adservice/close_ad".equals(path)) {
                    b();
                } else if ("/adservice/expand_ad".equals(path)) {
                    if (a(zA, bVarG, uri)) {
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f68b.b("AdWebView", "Skipping expand command without user interaction");
                        }
                        return true;
                    }
                    a(bVar.getLastClickEvent());
                } else if ("/adservice/contract_ad".equals(path)) {
                    c();
                } else {
                    if ("/adservice/no_op".equals(path)) {
                        return true;
                    }
                    if ("/adservice/load_url".equals(path)) {
                        if (a(zA, bVarG, uri)) {
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f68b.b("AdWebView", "Skipping URL load command without user interaction");
                            }
                            return true;
                        }
                        x6.a(uri, this.f69c, this.a);
                    } else if ("/adservice/track_click_now".equals(path)) {
                        if (a(zA, bVarG, uri)) {
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f68b.b("AdWebView", "Skipping click tracking command without user interaction");
                            }
                            return true;
                        }
                        if (bVarG instanceof b7) {
                            a((b7) bVarG, bVar);
                        } else {
                            a(bVar, Uri.parse("/adservice/track_click_now"));
                        }
                    } else if ("/adservice/deeplink".equals(path)) {
                        if (a(zA, bVarG, uri)) {
                            if (com.applovin.impl.sdk.o.a()) {
                                this.f68b.b("AdWebView", "Skipping deep link plus command without user interaction");
                            }
                            return true;
                        }
                        if (bVarG instanceof b7) {
                            b7 b7Var = (b7) bVarG;
                            if (b7Var.E1()) {
                                a(b7Var, bVar);
                            } else {
                                a(bVar, uri);
                            }
                        } else {
                            a(bVar, uri);
                        }
                    } else if ("/adservice/postback".equals(path)) {
                        x6.a(uri, bVarG, this.a);
                    } else if ("/ga_init".equals(path)) {
                        this.f69c.b(uri);
                    } else if ("/ga_event".equals(path)) {
                        this.f69c.a(uri);
                    } else if ("/playable_event".equals(path)) {
                        a(uri);
                    } else if ("/adservice/direct_download".equals(path)) {
                        Bundle bundleA = x6.a(uri);
                        if (bVarG instanceof b7) {
                            b7 b7Var2 = (b7) bVarG;
                            if (b7Var2.E1()) {
                                a(b7Var2, bVar, bundleA);
                            } else {
                                a(bVar, bVarG.m(), bundleA);
                            }
                        } else {
                            a(bVar, bVarG.m(), bundleA);
                        }
                    } else if ("/save_template_state".equals(path)) {
                        bVarG.b(uri.getQueryParameter("state"));
                    } else if ("/template_error".equals(path)) {
                        x6.c(uri, bVarG, this.a);
                    } else if ("/adservice/fully_watched".equals(path)) {
                        this.f69c.A();
                    } else if ("/adservice/preload".equals(path)) {
                        x6.b(uri, bVarG, this.a);
                    } else if ("/adservice/custom_intent".equals(path)) {
                        x6.a(uri, bVarG, this.f69c.i(), this.a);
                    } else {
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f68b.k("AdWebView", "Unknown URL: " + str);
                        }
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f68b.k("AdWebView", "Path: " + path);
                        }
                    }
                }
            } else {
                Iterator it = bVarG.f0().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    String str2 = (String) it.next();
                    if (StringUtils.isValidString(path) && path.contains(str2)) {
                        z = false;
                        break;
                    }
                }
                if (!zA) {
                    boolean zG1 = bVarG.g1();
                    boolean z2 = zG1 ? false : z;
                    a(uri, zG1, bVarG, this.a);
                    z = z2;
                }
                if (z) {
                    List listA0 = bVarG.A0();
                    List listZ0 = bVarG.z0();
                    if ((!listA0.isEmpty() && !listA0.contains(scheme)) || (!listZ0.isEmpty() && !listZ0.contains(host))) {
                        if (com.applovin.impl.sdk.o.a()) {
                            this.f68b.b("AdWebView", "URL is not whitelisted - bypassing click");
                        }
                    } else if (bVarG instanceof b7) {
                        b7 b7Var3 = (b7) bVarG;
                        if (b7Var3.E1()) {
                            a(b7Var3, bVar);
                        } else {
                            a(bVar, uri);
                        }
                    } else {
                        a(bVar, uri);
                    }
                }
            }
        }
        return true;
    }

    public boolean safedk_c_shouldOverrideUrlLoading_2ce55369ff10fa536fb839524e517b10(WebView p0, String p1) {
        return a(p0, p1);
    }

    private void a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail, com.applovin.impl.sdk.ad.b bVar) {
        if (renderProcessGoneDetail.didCrash() && ((Boolean) this.a.a(l4.w5)).booleanValue()) {
            throw new RuntimeException("Render process crashed. This is likely caused by a crash in an AppLovin ad with ID: " + (bVar != null ? String.valueOf(bVar.getAdIdNumber()) : "null"));
        }
        if (webView == null || !webView.equals(this.f69c.f())) {
            return;
        }
        this.f69c.b();
        AppLovinAdSize appLovinAdSizeK = this.f69c.k();
        if (a7.a(appLovinAdSizeK)) {
            this.f69c.a(appLovinAdSizeK);
            this.f69c.F();
        }
    }

    private boolean a(boolean z, com.applovin.impl.sdk.ad.b bVar, Uri uri) {
        if (z) {
            return false;
        }
        boolean zH1 = bVar.h1();
        a(uri, zH1, bVar, this.a);
        return zH1;
    }

    private static void a(Uri uri, boolean z, com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.k kVar) {
        if (kVar.c(l4.n6).contains(uri.getScheme())) {
            return;
        }
        kVar.E().d(y1.p0, a(bVar, uri, z));
    }

    private static Map a(com.applovin.impl.sdk.ad.b bVar, Uri uri, boolean z) {
        Map mapA = a2.a(bVar);
        CollectionUtils.putStringIfValid("url", uri.toString(), mapA);
        CollectionUtils.putStringIfValid("is_blocked_auto_redirect", String.valueOf(z), mapA);
        return mapA;
    }

    private void a(MotionEvent motionEvent) {
        this.f69c.a(motionEvent);
    }

    private void a(b7 b7Var, b bVar) {
        a(b7Var, bVar, (Bundle) null);
    }

    private void a(b7 b7Var, b bVar, Bundle bundle) {
        e7 e7VarO1 = b7Var.o1();
        if (e7VarO1 != null) {
            n7.a(e7VarO1.b(), this.f69c.j());
            a(bVar, e7VarO1.c(), bundle);
        }
    }

    private void a(b bVar, Uri uri) {
        a(bVar, uri, (Bundle) null);
    }

    private void a(b bVar, Uri uri, Bundle bundle) {
        com.applovin.impl.sdk.ad.b currentAd = bVar.getCurrentAd();
        AppLovinAdView appLovinAdViewI = this.f69c.i();
        if (appLovinAdViewI != null && currentAd != null) {
            if (currentAd instanceof b7) {
                ((b7) currentAd).getAdEventTracker().v();
            }
            this.f69c.a(currentAd, appLovinAdViewI, uri, bVar.getAndClearLastClickEvent(), bundle);
        } else if (com.applovin.impl.sdk.o.a()) {
            this.f68b.b("AdWebView", "Attempting to track click that is null or not an ApplovinAdView instance for clickedUri = " + uri);
        }
    }

    private void a(Uri uri) {
        String str;
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("success", false);
        String queryParameter = uri.getQueryParameter("type");
        if (booleanQueryParameter) {
            str = "Tracked event: " + queryParameter;
        } else {
            str = "Failed to track event: " + queryParameter;
        }
        a7.a(str, com.applovin.impl.sdk.k.o());
    }
}
