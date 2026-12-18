package com.inmobi.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.inmobi.commons.core.configs.RootConfig;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeBaitClickView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class U3 extends W1 {
    public final String f;
    public final Lambda g;
    public final Lambda h;
    public t6 i;
    public q6 j;

    public final boolean a(WebView webView, String str) {
        Integer num;
        int i;
        T3 t3;
        Vc userLeftApplicationListener;
        if (((W1) this).e.get()) {
            return true;
        }
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("EmbeddedBrowserViewClient", g0.a("onShouldOverrideUrlLoading: ", str));
        }
        if (webView instanceof V1) {
            m6 m6VarA = o6.a(((V1) webView).getLandingPageHandler(), this.f, null, str, this.i, false, 16);
            num = m6VarA.b;
            i = m6VarA.a;
        } else {
            num = null;
            i = 0;
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                return false;
            }
            a(3, false, str, Integer.valueOf(num != null ? num.intValue() : 10));
            return true;
        }
        if (webView instanceof Y3) {
            ViewParent parent = ((Y3) webView).getParent();
            if ((parent instanceof Q3) && (userLeftApplicationListener = ((Q3) parent).getUserLeftApplicationListener()) != null) {
                userLeftApplicationListener.a();
            }
        }
        a(webView);
        if (!w2.a(str)) {
            if (webView.canGoBack()) {
                webView.goBack();
            } else if (webView instanceof Y3) {
                ViewParent parent2 = ((Y3) webView).getParent();
                if ((parent2 instanceof Q3) && (t3 = ((Q3) parent2).d) != null) {
                    P4.a(((O4) t3).a);
                }
            }
        }
        a(this, 2, false, str, 8);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.inmobi", view, url);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/U3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished("com.inmobi", webView, str);
        safedk_U3_onPageFinished_9ef0fcc56abdd64d0aaf4dd702ca82f6(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        wh.p.g(webView, "view");
        wh.p.g(str, "description");
        wh.p.g(str2, "failingUrl");
        a(3, false, str2, Integer.valueOf(i));
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("EmbeddedBrowserViewClient", g0.a("onReceivedError: ", str2));
        }
    }

    public boolean safedk_U3_shouldOverrideUrlLoading_c6b7fd87e754bd200b8c92ded85e6f0f(WebView p0, WebResourceRequest p1) {
        String string;
        Uri url;
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        if (!E3.G()) {
            return false;
        }
        if (p1 == null || (url = p1.getUrl()) == null || (string = url.toString()) == null) {
            string = RootConfig.DEFAULT_URL;
        }
        if (p0 == null || string.length() <= 0) {
            return false;
        }
        return a(p0, string);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/U3;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean zSafedk_U3_shouldOverrideUrlLoading_c6b7fd87e754bd200b8c92ded85e6f0f = safedk_U3_shouldOverrideUrlLoading_c6b7fd87e754bd200b8c92ded85e6f0f(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoadingWithHeaders("com.inmobi", webView, webResourceRequest, zSafedk_U3_shouldOverrideUrlLoading_c6b7fd87e754bd200b8c92ded85e6f0f);
        return zSafedk_U3_shouldOverrideUrlLoading_c6b7fd87e754bd200b8c92ded85e6f0f;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("InMobi|SafeDK: Execution> Lcom/inmobi/media/U3;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_U3_shouldOverrideUrlLoading_964f9a4c79b57c5c97742df66cbda200 = safedk_U3_shouldOverrideUrlLoading_964f9a4c79b57c5c97742df66cbda200(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.inmobi", webView, str, zSafedk_U3_shouldOverrideUrlLoading_964f9a4c79b57c5c97742df66cbda200);
        return zSafedk_U3_shouldOverrideUrlLoading_964f9a4c79b57c5c97742df66cbda200;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public U3(String str, vh.a aVar, vh.p pVar, f5 f5Var) {
        super(f5Var);
        wh.p.g(str, "api");
        wh.p.g(aVar, "onUserLandingCompleted");
        wh.p.g(pVar, "fireLandingPageTracker");
        this.f = str;
        this.g = (Lambda) aVar;
        this.h = (Lambda) pVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("EmbeddedBrowserViewClient", g0.a("onPageCommitVisible: ", str));
        }
        a(this, 4, true, str, 8);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        wh.p.g(webView, "view");
        wh.p.g(renderProcessGoneDetail, "detail");
        boolean zOnRenderProcessGone = super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (Build.VERSION.SDK_INT >= 26) {
            a(3, true, null, 8007);
            Map mapM = kotlin.collections.a.m(new Pair[]{ih.i.a("source", "embedded_browser"), ih.i.a("isCrashed", Boolean.valueOf(renderProcessGoneDetail.didCrash()))});
            ic icVar = ic.a;
            ic.b("WebViewRenderProcessGoneEvent", mapM, mc.a);
        }
        return zOnRenderProcessGone;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("EmbeddedBrowserViewClient", g0.a("onPageStarted: ", str));
        }
        a(this, 1, true, str, 8);
    }

    public void safedk_U3_onPageFinished_9ef0fcc56abdd64d0aaf4dd702ca82f6(WebView p0, String p1) {
        super.onPageFinished(p0, p1);
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("EmbeddedBrowserViewClient", g0.a("onPageFinished: ", p1));
        }
        a(this, 2, true, p1, 8);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        wh.p.g(webView, "view");
        wh.p.g(webResourceRequest, "request");
        wh.p.g(webResourceError, "error");
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("EmbeddedBrowserViewClient", "onReceivedError: " + webResourceRequest.getUrl());
        }
        if (webResourceRequest.isForMainFrame()) {
            a(3, true, webResourceRequest.getUrl().toString(), Integer.valueOf(webResourceError.getErrorCode()));
        }
    }

    public boolean safedk_U3_shouldOverrideUrlLoading_964f9a4c79b57c5c97742df66cbda200(WebView p0, String p1) {
        f5 f5Var = ((W1) this).a;
        if (f5Var != null) {
            ((g5) f5Var).a("EmbeddedBrowserViewClient", "shouldOverrideUrlLoading Called");
        }
        if (p0 == null || p1 == null) {
            return false;
        }
        return a(p0, p1);
    }

    public static /* synthetic */ void a(U3 u3, int i, boolean z, String str, int i2) {
        if ((i2 & 4) != 0) {
            str = null;
        }
        u3.a(i, z, str, null);
    }

    /* JADX WARN: Type inference failed for: r9v11, types: [kotlin.jvm.internal.Lambda, vh.p] */
    /* JADX WARN: Type inference failed for: r9v15, types: [kotlin.jvm.internal.Lambda, vh.p] */
    /* JADX WARN: Type inference failed for: r9v17, types: [kotlin.jvm.internal.Lambda, vh.p] */
    /* JADX WARN: Type inference failed for: r9v23, types: [kotlin.jvm.internal.Lambda, vh.p] */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlin.jvm.internal.Lambda, vh.p] */
    /* JADX WARN: Type inference failed for: r9v7, types: [kotlin.jvm.internal.Lambda, vh.a] */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlin.jvm.internal.Lambda, vh.p] */
    public final void a(int i, boolean z, String str, Integer num) {
        q6 q6Var = this.j;
        if (q6Var != null) {
            try {
                if (q6Var.e) {
                    return;
                }
                t6 t6Var = q6Var.a;
                if (t6Var != null) {
                    t6Var.g = "IN_CUSTOM";
                }
                int i2 = 8100;
                switch (i) {
                    case 1:
                        if (z) {
                            q6Var.d = str;
                            U3 u3 = q6Var.b;
                            h6 h6Var = h6.h;
                            u3.getClass();
                            wh.p.g(h6Var, "funnelState");
                            l6.a(h6Var, t6Var, null, u3.h);
                        }
                        break;
                    case 2:
                        if (z) {
                            q6Var.d = str;
                            q6Var.e = true;
                            if (!q6Var.c.contains(1)) {
                                U3 u4 = q6Var.b;
                                h6 h6Var2 = h6.h;
                                t6 t6Var2 = q6Var.a;
                                u4.getClass();
                                wh.p.g(h6Var2, "funnelState");
                                l6.a(h6Var2, t6Var2, 8006, u4.h);
                            }
                            q6Var.b.g.invoke();
                            U3 u5 = q6Var.b;
                            h6 h6Var3 = h6.i;
                            t6 t6Var3 = q6Var.a;
                            u5.getClass();
                            wh.p.g(h6Var3, "funnelState");
                            l6.a(h6Var3, t6Var3, null, u5.h);
                        }
                        break;
                    case 3:
                        if (z || (str != null && wh.p.b(str, q6Var.d))) {
                            q6Var.e = true;
                            if (!q6Var.c.contains(1)) {
                                U3 u6 = q6Var.b;
                                h6 h6Var4 = h6.h;
                                t6 t6Var4 = q6Var.a;
                                u6.getClass();
                                wh.p.g(h6Var4, "funnelState");
                                l6.a(h6Var4, t6Var4, 8006, u6.h);
                            }
                            U3 u7 = q6Var.b;
                            h6 h6Var5 = h6.j;
                            t6 t6Var5 = q6Var.a;
                            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 8100);
                            u7.getClass();
                            wh.p.g(h6Var5, "funnelState");
                            l6.a(h6Var5, t6Var5, numValueOf, u7.h);
                        }
                        break;
                    case MBridgeBaitClickView.ANIMATION_TYPE_DOUBLE_CLICK /* 4 */:
                        if (z) {
                            q6Var.d = str;
                        }
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        q6Var.e = true;
                        switch (i) {
                            case 5:
                                i2 = 8200;
                                break;
                            case 6:
                                i2 = 8300;
                                break;
                            case 7:
                                i2 = 8400;
                                break;
                            case 8:
                                i2 = 8600;
                                break;
                            case 9:
                                i2 = 8500;
                                break;
                        }
                        int i3 = 4;
                        if (!q6Var.c.contains(4)) {
                            i3 = 0;
                        }
                        int i4 = i2 + i3;
                        U3 u8 = q6Var.b;
                        h6 h6Var6 = h6.j;
                        t6 t6Var6 = q6Var.a;
                        Integer numValueOf2 = Integer.valueOf(i4);
                        u8.getClass();
                        wh.p.g(h6Var6, "funnelState");
                        l6.a(h6Var6, t6Var6, numValueOf2, u8.h);
                        break;
                }
                q6Var.c.add(Integer.valueOf(i));
            } catch (Exception e) {
                e.toString();
            }
        }
    }
}
