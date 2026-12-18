package com.inmobi.media;

import android.graphics.Bitmap;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.inmobi.commons.core.configs.AdConfig;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class n2 extends WebViewClient {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public boolean b;
    public final /* synthetic */ i2 c;
    public final /* synthetic */ Handler d;
    public final /* synthetic */ o2 e;

    public static final void a(n2 n2Var, i2 i2Var, Handler handler, o2 o2Var, WebView webView) {
        wh.p.g(n2Var, "this$0");
        wh.p.g(i2Var, "$click");
        wh.p.g(handler, "$handler");
        wh.p.g(o2Var, "this$1");
        try {
            AdConfig.ImaiConfig imaiConfigC = u2.c();
            Thread.sleep((imaiConfigC != null ? imaiConfigC.getPingInterval() : 0) * 1000);
        } catch (InterruptedException unused) {
        }
        if (n2Var.a.get()) {
            return;
        }
        wh.p.f(u2.f(), "access$getTAG$p(...)");
        String str = i2Var.b;
        i2Var.i.set(true);
        handler.post(new z6.t5(webView));
        o2Var.a.a(i2Var, c4.e);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.inmobi", view, url);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/n2;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished("com.inmobi", webView, str);
        safedk_n2_onPageFinished_b32463608a7ce1afb3928c1f558c5057(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.b = false;
        ((ScheduledThreadPoolExecutor) m4.b.getValue()).submit(new z6.s5(this, this.c, this.d, this.e, webView));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        wh.p.g(webView, "view");
        wh.p.g(str, "description");
        wh.p.g(str2, "failingUrl");
        this.b = true;
        this.e.a.a(this.c, c4.e);
    }

    public boolean safedk_n2_shouldOverrideUrlLoading_2c04d7111af1ef202285628329044f62(WebView p0, WebResourceRequest p1) {
        wh.p.g(p0, "view");
        wh.p.g(p1, "request");
        return (this.c.d || wh.p.b(p1.getUrl().toString(), this.c.b)) ? false : true;
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.inmobi", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.inmobi", view, url, super.shouldInterceptRequest(view, url));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/n2;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean zSafedk_n2_shouldOverrideUrlLoading_2c04d7111af1ef202285628329044f62 = safedk_n2_shouldOverrideUrlLoading_2c04d7111af1ef202285628329044f62(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoadingWithHeaders("com.inmobi", webView, webResourceRequest, zSafedk_n2_shouldOverrideUrlLoading_2c04d7111af1ef202285628329044f62);
        return zSafedk_n2_shouldOverrideUrlLoading_2c04d7111af1ef202285628329044f62;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/n2;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_n2_shouldOverrideUrlLoading_79952ad7c10d25c9f0a3ddf00e08d08f = safedk_n2_shouldOverrideUrlLoading_79952ad7c10d25c9f0a3ddf00e08d08f(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.inmobi", webView, str, zSafedk_n2_shouldOverrideUrlLoading_79952ad7c10d25c9f0a3ddf00e08d08f);
        return zSafedk_n2_shouldOverrideUrlLoading_79952ad7c10d25c9f0a3ddf00e08d08f;
    }

    public n2(i2 i2Var, o2 o2Var, Handler handler) {
        this.c = i2Var;
        this.d = handler;
        this.e = o2Var;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        wh.p.g(webView, "view");
        wh.p.g(webResourceRequest, "request");
        wh.p.g(webResourceResponse, "errorResponse");
        this.b = true;
        this.e.a.a(this.c, c4.e);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        wh.p.g(webView, "view");
        wh.p.g(renderProcessGoneDetail, "detail");
        return Jd.a(webView, renderProcessGoneDetail, "click_mgr");
    }

    public void safedk_n2_onPageFinished_b32463608a7ce1afb3928c1f558c5057(WebView p0, String p1) {
        this.a.set(true);
        if (this.b || this.c.i.get()) {
            return;
        }
        this.e.a.a(this.c);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        wh.p.g(webView, "view");
        wh.p.g(webResourceRequest, "request");
        wh.p.g(webResourceError, "error");
        this.b = true;
        this.e.a.a(this.c, c4.e);
    }

    public boolean safedk_n2_shouldOverrideUrlLoading_79952ad7c10d25c9f0a3ddf00e08d08f(WebView p0, String p1) {
        wh.p.g(p0, "view");
        wh.p.g(p1, "url");
        i2 i2Var = this.c;
        return (i2Var.d || wh.p.b(p1, i2Var.b)) ? false : true;
    }

    public static final void a(WebView webView) {
        try {
            Gd gd = webView instanceof Gd ? (Gd) webView : null;
            if (gd == null || gd.a) {
                return;
            }
            ((Gd) webView).stopLoading();
        } catch (Throwable th) {
            w5 w5Var = w5.a;
            d2 d2Var = new d2(th);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
        }
    }
}
