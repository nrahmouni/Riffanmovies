package com.inmobi.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.InMobiNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Za extends W1 {
    public final fb f;
    public final Oa g;
    public boolean h;
    public final String i;

    public final boolean a(WebView webView, String str) {
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("RenderViewClient", g0.a("onShouldOverrideUrlLoading  - url - ", str));
        }
        boolean z = true;
        if (webView instanceof Ya) {
            Ya ya = (Ya) webView;
            if (ya.s) {
                InMobiNetworkBridge.webviewLoadUrl(webView, str);
                return true;
            }
            if (!ya.k()) {
                ya.a(this.i);
                return true;
            }
            f5 f5Var2 = ((W1) this).a;
            if (f5Var2 != null) {
                ((g5) f5Var2).a("RenderViewClient", "Placement type:  " + ((int) ya.getPlacementType()) + "  url:" + str);
            }
            f5 f5Var3 = ((W1) this).a;
            if (f5Var3 != null) {
                ((g5) f5Var3).a("RenderViewClient", g0.a("Override URL loading :", str));
            }
            ya.i();
            m6 m6VarA = o6.a(ya.getLandingPageHandler(), this.i, null, str, null, false, 24);
            f5 f5Var4 = ((W1) this).a;
            if (f5Var4 != null) {
                ((g5) f5Var4).a("RenderViewClient", "Current Index :" + ya.copyBackForwardList().getCurrentIndex() + " Original Url :" + ya.getOriginalUrl() + " URL: " + str);
            }
            f5 f5Var5 = ((W1) this).a;
            if (f5Var5 != null) {
                ((g5) f5Var5).c("RenderViewClient", "landingPage process result - " + m6VarA.a);
            }
        } else {
            z = false;
        }
        f5 f5Var6 = ((W1) this).a;
        if (f5Var6 != null) {
            ((g5) f5Var6).a("RenderViewClient", "Override URL loading :" + str + " returned " + z);
        }
        return z;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/Za;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded("com.inmobi", webView, str);
        safedk_Za_onLoadResource_1d51fd00444f7b719bab6b7f879cafd7(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/Za;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished("com.inmobi", webView, str);
        safedk_Za_onPageFinished_d779b4eed3cf7ef0492efe0c8175ad19(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        wh.p.g(webView, "view");
        wh.p.g(str, "description");
        wh.p.g(str2, "failingUrl");
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).b("RenderViewClient", "OnReceivedError - errorCode - " + i + ", description - " + str + ", url - " + str2);
        }
        super.onReceivedError(webView, i, str, str2);
    }

    public boolean safedk_Za_shouldOverrideUrlLoading_8fc3f7ce50467b8c03197deef10c88e5(WebView p0, WebResourceRequest p1) {
        wh.p.g(p0, "view");
        wh.p.g(p1, "request");
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("RenderViewClient", "shouldOverrideUrlLoading Called");
        }
        if (!E3.G()) {
            return false;
        }
        String string = p1.getUrl().toString();
        wh.p.f(string, "toString(...)");
        return a(p0, string);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/Za;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean zSafedk_Za_shouldOverrideUrlLoading_8fc3f7ce50467b8c03197deef10c88e5 = safedk_Za_shouldOverrideUrlLoading_8fc3f7ce50467b8c03197deef10c88e5(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoadingWithHeaders("com.inmobi", webView, webResourceRequest, zSafedk_Za_shouldOverrideUrlLoading_8fc3f7ce50467b8c03197deef10c88e5);
        return zSafedk_Za_shouldOverrideUrlLoading_8fc3f7ce50467b8c03197deef10c88e5;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/Za;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_Za_shouldOverrideUrlLoading_2567c68494603203c6d3956d6f0677c4 = safedk_Za_shouldOverrideUrlLoading_2567c68494603203c6d3956d6f0677c4(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.inmobi", webView, str, zSafedk_Za_shouldOverrideUrlLoading_2567c68494603203c6d3956d6f0677c4);
        return zSafedk_Za_shouldOverrideUrlLoading_2567c68494603203c6d3956d6f0677c4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Za(fb fbVar, f5 f5Var, Oa oa) {
        super(f5Var);
        wh.p.g(oa, "onRenderViewProcessGone");
        this.f = fbVar;
        this.g = oa;
        this.i = "redirect";
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        fb fbVar = this.f;
        if (fbVar != null) {
            Map mapA = fbVar.a();
            long j = fbVar.b;
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            ic icVar = ic.a;
            ic.b("PageStarted", mapA, mc.a);
        }
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("RenderViewClient", g0.a("Page load started:", str));
        }
        if (webView instanceof Ya) {
            f5 f5Var2 = ((W1) this).a;
            if (f5Var2 != null) {
                ((g5) f5Var2).a("RenderViewClient", "Page load started renderview: " + ((Ya) webView).getMarkupType());
            }
            Ya ya = (Ya) webView;
            a(ya);
            ya.setAndUpdateViewState("Loading");
        }
        f5 f5Var3 = ((W1) this).a;
        if (f5Var3 != null) {
            ((g5) f5Var3).a("RenderViewClient", "==== CHECKPOINT REACHED - PAGE STARTED ====");
        }
        f5 f5Var4 = ((W1) this).a;
        if (f5Var4 != null) {
            ((g5) f5Var4).b();
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        wh.p.g(webView, "view");
        wh.p.g(renderProcessGoneDetail, "detail");
        if (Build.VERSION.SDK_INT >= 26) {
            f5 f5Var = ((W1) this).a;
            if (f5Var != null) {
                ((g5) f5Var).c("RenderViewClient", "onRenderProcessGone detail did crash- " + renderProcessGoneDetail.didCrash() + " priority - " + renderProcessGoneDetail.rendererPriorityAtExit());
            }
            this.g.invoke(Boolean.valueOf(renderProcessGoneDetail.didCrash()));
        } else {
            f5 f5Var2 = ((W1) this).a;
            if (f5Var2 != null) {
                ((g5) f5Var2).c("RenderViewClient", "onRenderProcessGone");
            }
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public void safedk_Za_onLoadResource_1d51fd00444f7b719bab6b7f879cafd7(WebView p0, String p1) {
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("RenderViewClient", g0.a("Resource loading:", p1));
        }
        if (p0 instanceof Ya) {
            Ya ya = (Ya) p0;
            String url = ya.getUrl();
            if (p1 == null || url == null || fi.y.O(url, "file:", false, 2, null)) {
                return;
            }
            a(ya);
        }
    }

    public void safedk_Za_onPageFinished_d779b4eed3cf7ef0492efe0c8175ad19(WebView p0, String p1) {
        fb fbVar = this.f;
        if (fbVar != null) {
            Map mapA = fbVar.a();
            long j = fbVar.b;
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            ic icVar = ic.a;
            ic.b("WebViewLoadFinished", mapA, mc.a);
        }
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("RenderViewClient", g0.a("Page load finished:", p1));
        }
        if (p0 instanceof Ya) {
            Ya ya = (Ya) p0;
            a(ya);
            String p2 = ya.o;
            if (wh.p.b("Loading", p2)) {
                ya.b("window.imaiview.broadcastEvent('ready');");
                ya.b("window.mraidview.broadcastEvent('ready');");
                ya.y();
            }
        }
        f5 f5Var2 = ((W1) this).a;
        if (f5Var2 != null) {
            ((g5) f5Var2).a("RenderViewClient", "==== CHECKPOINT REACHED - PAGE FINISHED ====");
        }
        f5 f5Var3 = ((W1) this).a;
        if (f5Var3 != null) {
            ((g5) f5Var3).b();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String reasonPhrase;
        Integer numValueOf;
        Uri url;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            StringBuilder sb = new StringBuilder("ReceivedHttpError - error - ");
            Boolean boolValueOf = null;
            if (webResourceResponse != null) {
                reasonPhrase = webResourceResponse.getReasonPhrase();
            } else {
                reasonPhrase = null;
            }
            sb.append(reasonPhrase);
            sb.append(", statusCode - ");
            if (webResourceResponse != null) {
                numValueOf = Integer.valueOf(webResourceResponse.getStatusCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" url - ");
            if (webResourceRequest != null) {
                url = webResourceRequest.getUrl();
            } else {
                url = null;
            }
            sb.append(url);
            sb.append(" isMainFrame - ");
            if (webResourceRequest != null) {
                boolValueOf = Boolean.valueOf(webResourceRequest.isForMainFrame());
            }
            sb.append(boolValueOf);
            ((g5) f5Var).b("RenderViewClient", sb.toString());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Integer numValueOf;
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            StringBuilder sb = new StringBuilder("onReceivedSSLError - error - ");
            String url = null;
            if (sslError != null) {
                numValueOf = Integer.valueOf(sslError.getPrimaryError());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(" - url - ");
            if (sslError != null) {
                url = sslError.getUrl();
            }
            sb.append(url);
            ((g5) f5Var).b("RenderViewClient", sb.toString());
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        wh.p.g(webView, "view");
        wh.p.g(webResourceRequest, "request");
        wh.p.g(webResourceError, "error");
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).b("RenderViewClient", "OnReceivedError - errorCode - " + webResourceError.getErrorCode() + ", description - " + ((Object) webResourceError.getDescription()) + ", url - " + webResourceRequest.getUrl() + ", method - " + webResourceRequest.getMethod() + ", isMainFrame - " + webResourceRequest.isForMainFrame());
        }
    }

    public boolean safedk_Za_shouldOverrideUrlLoading_2567c68494603203c6d3956d6f0677c4(WebView p0, String p1) {
        wh.p.g(p0, "view");
        wh.p.g(p1, com.ironsource.a9.h.H);
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("RenderViewClient", g0.a("shouldOverrideUrlLoading Called ", p1));
        }
        return a(p0, p1);
    }

    public final void a(Ya ya) {
        if (this.h || ya.e) {
            return;
        }
        this.h = true;
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("RenderViewClient", "Injecting MRAID javascript for two piece creatives.");
        }
        ya.b(ya.getMraidJsString());
    }
}
