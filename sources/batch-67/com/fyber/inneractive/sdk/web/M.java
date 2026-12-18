package com.fyber.inneractive.sdk.web;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.fyber.inneractive.sdk.util.AbstractC0026t;
import com.fyber.inneractive.sdk.util.IAlog;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class M extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W f249a;

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.inneractive", view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        super.onPageFinished(view, url);
        CreativeInfoManager.onWebViewPageFinished("com.inneractive", view, url);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.inneractive", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.inneractive", view, url, super.shouldInterceptRequest(view, url));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/web/M;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_M_shouldOverrideUrlLoading_730ca4065efdf216ff386a01164b0d30 = safedk_M_shouldOverrideUrlLoading_730ca4065efdf216ff386a01164b0d30(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.inneractive", webView, str, zSafedk_M_shouldOverrideUrlLoading_730ca4065efdf216ff386a01164b0d30);
        return zSafedk_M_shouldOverrideUrlLoading_730ca4065efdf216ff386a01164b0d30;
    }

    public M(W w) {
        this.f249a = w;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Activity activity = (Activity) AbstractC0026t.a(this.f249a.q);
        if (activity != null) {
            activity.finish();
        }
        com.fyber.inneractive.sdk.util.r.b.postDelayed(new L(this), 1000L);
        return true;
    }

    public boolean safedk_M_shouldOverrideUrlLoading_730ca4065efdf216ff386a01164b0d30(WebView p0, String p1) {
        if (p1.endsWith("success")) {
            W w = this.f249a;
            N n = w.p;
            if (n != null) {
                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(n);
                w.p = null;
            }
            W w2 = this.f249a;
            w2.getClass();
            IAlog.a("%sInternalStoreWebpageController: onWebviewLoaded - load took %d msec", new Object[]{IAlog.a(w2), Long.valueOf(System.currentTimeMillis() - this.f249a.o)});
            this.f249a.l = true;
            return true;
        }
        if (!p1.startsWith("exit")) {
            return false;
        }
        Activity activity = (Activity) AbstractC0026t.a(this.f249a.q);
        if (activity == null) {
            return true;
        }
        try {
            Uri uri = Uri.parse(p1);
            String queryParameter = uri.getQueryParameter("target");
            boolean zEquals = TextUtils.equals("mail", uri.getAuthority());
            Intent intent = new Intent(zEquals ? "android.intent.action.SENDTO" : "android.intent.action.VIEW", Uri.parse(queryParameter));
            if (zEquals) {
                intent = Intent.createChooser(intent, "Choose an application");
            }
            com.fyber.inneractive.sdk.util.G.a(activity, intent);
        } catch (Throwable th) {
            com.fyber.inneractive.sdk.network.z.a(th, null, null);
        }
        return true;
    }
}
