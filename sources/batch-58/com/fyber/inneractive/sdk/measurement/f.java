package com.fyber.inneractive.sdk.measurement;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.t;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class f extends WebViewClient {
    public final /* synthetic */ g a;

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/measurement/f;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded("com.inneractive", webView, str);
        safedk_f_onLoadResource_a1fb294f79176979300bbe02ed198f7c(webView, str);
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

    public f(g gVar) {
        this.a = gVar;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        g gVar = this.a;
        if (gVar.a != null) {
            IAlog.a("%s destroy", new Object[]{"OMVideo"});
            try {
                gVar.a.finish();
            } catch (Throwable th) {
                gVar.a(th);
            }
        }
        gVar.b = null;
        gVar.a = null;
        gVar.c = null;
        if (webView != null) {
            t.a(webView);
            webView.destroy();
        }
        return true;
    }

    public void safedk_f_onLoadResource_a1fb294f79176979300bbe02ed198f7c(WebView p0, String p1) {
        super.onLoadResource(p0, p1);
        IAlog.e("%s Resources to load: %s", new Object[]{"OMVideo", p1});
        IAlog.d("%s %s", new Object[]{"RESOURCES", p1});
    }
}
