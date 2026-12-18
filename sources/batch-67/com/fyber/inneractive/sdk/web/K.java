package com.fyber.inneractive.sdk.web;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.fyber.inneractive.sdk.util.AbstractC0025s;
import com.fyber.inneractive.sdk.util.AbstractC0026t;
import com.fyber.inneractive.sdk.util.C0013f;
import com.fyber.inneractive.sdk.util.IAlog;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.DTExchangeNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class K extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f247a;
    public final int b;
    public final int c;
    public final int d;
    public InterfaceC0042j e;

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/web/K;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded("com.inneractive", webView, str);
        safedk_K_onLoadResource_698f40d3eb02d283b3b1dc715b54d65d(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/web/K;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished("com.inneractive", webView, str);
        safedk_K_onPageFinished_b5f34205ac80c64bfaca708d8d7ebb24(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        IAlog.a("onWebViewRenderProcessGone called for web view! %s", new Object[]{webView});
        if (webView != null) {
            AbstractC0026t.a(webView);
            webView.destroy();
        }
        InterfaceC0042j interfaceC0042j = this.e;
        if (interfaceC0042j != null) {
            interfaceC0042j.a();
        }
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/web/K;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.inneractive", webView, webResourceRequest, safedk_K_shouldInterceptRequest_bd154f52f2f01dde4c0425f95db1b44c(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.inneractive", view, url, super.shouldInterceptRequest(view, url));
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("DTExchange|SafeDK: Execution> Lcom/fyber/inneractive/sdk/web/K;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_K_shouldOverrideUrlLoading_8a76c1c804ffa87fedcf944b95459d41 = safedk_K_shouldOverrideUrlLoading_8a76c1c804ffa87fedcf944b95459d41(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.inneractive", webView, str, zSafedk_K_shouldOverrideUrlLoading_8a76c1c804ffa87fedcf944b95459d41);
        return zSafedk_K_shouldOverrideUrlLoading_8a76c1c804ffa87fedcf944b95459d41;
    }

    public WebResourceResponse safedk_K_shouldInterceptRequest_bd154f52f2f01dde4c0425f95db1b44c(WebView p0, WebResourceRequest p1) {
        URL url;
        HttpURLConnection httpURLConnection;
        if (this.f247a && p1 != null) {
            IAlog.e("shouldInterceptRequest, method = %s", new Object[]{p1.getMethod()});
            c0 c0Var = c0.c;
            int i = this.b;
            int i2 = this.c;
            int i3 = this.d;
            c0Var.getClass();
            WebResourceResponse webResourceResponse = null;
            if (p1.getUrl() != null && p1.getUrl().getScheme() != null && p1.getUrl().getScheme().startsWith("http") && TextUtils.equals(p1.getMethod(), "GET")) {
                d0 d0Var = (d0) c0Var.a.get(new e0(p1));
                if (d0Var != null) {
                    webResourceResponse = new WebResourceResponse(d0Var.c, d0Var.d, d0Var.e, d0Var.f, d0Var.b, new ByteArrayInputStream(d0Var.a));
                } else {
                    try {
                        url = new URL(p1.getUrl().toString());
                    } catch (MalformedURLException unused) {
                        url = null;
                    }
                    if (url != null) {
                        ByteBuffer byteBufferAllocateDirect = (ByteBuffer) C0013f.b.f232a.poll();
                        if (byteBufferAllocateDirect == null) {
                            byteBufferAllocateDirect = ByteBuffer.allocateDirect(16384);
                        }
                        try {
                            httpURLConnection = (HttpURLConnection) url.openConnection();
                            try {
                                httpURLConnection.setRequestMethod(p1.getMethod());
                                httpURLConnection.setInstanceFollowRedirects(false);
                                c0.a(p1, httpURLConnection);
                            } catch (Throwable unused2) {
                            }
                        } catch (Throwable unused3) {
                            httpURLConnection = null;
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.setConnectTimeout(i);
                            httpURLConnection.setReadTimeout(i2);
                            d0 d0VarA = null;
                            while (i3 > 0) {
                                try {
                                    d0VarA = c0.a(httpURLConnection, byteBufferAllocateDirect);
                                } catch (SocketTimeoutException | UnknownHostException unused4) {
                                } catch (Throwable unused5) {
                                    i3 = 0;
                                }
                                if (d0VarA != null) {
                                    break;
                                }
                                i3--;
                            }
                            if (d0VarA != null) {
                                try {
                                    if (d0VarA.a()) {
                                        c0Var.a.put(new e0(p1), d0VarA);
                                    }
                                    WebResourceResponse webResourceResponse2 = new WebResourceResponse(d0VarA.c, d0VarA.d, d0VarA.e, d0VarA.f, d0VarA.b, new ByteArrayInputStream(d0VarA.a));
                                    DTExchangeNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                    C0013f.b.f232a.offer(byteBufferAllocateDirect);
                                    webResourceResponse = webResourceResponse2;
                                } catch (Throwable unused6) {
                                    DTExchangeNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                    C0013f.b.f232a.offer(byteBufferAllocateDirect);
                                }
                            } else {
                                DTExchangeNetworkBridge.httpUrlConnectionDisconnect(httpURLConnection);
                                C0013f.b.f232a.offer(byteBufferAllocateDirect);
                            }
                        }
                    }
                }
            }
            if (webResourceResponse != null) {
                return webResourceResponse;
            }
            IAlog.e("shouldInterceptRequest did not intercept %s", new Object[]{p1.getUrl()});
        }
        return super.shouldInterceptRequest(p0, p1);
    }

    public K(InterfaceC0042j interfaceC0042j, boolean z, int i, int i2, int i3) {
        this.e = interfaceC0042j;
        this.f247a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        IAlog.e("onPageStarted - url: %s", new Object[]{str});
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        IAlog.e("%sError: code = %d text = %s WebView = %s", new Object[]{IAlog.a(this), Integer.valueOf(i), str, webView});
        super.onReceivedError(webView, i, str, str2);
        InterfaceC0042j interfaceC0042j = this.e;
        if (interfaceC0042j != null) {
            interfaceC0042j.d();
        }
    }

    public void safedk_K_onLoadResource_698f40d3eb02d283b3b1dc715b54d65d(WebView p0, String p1) {
        super.onLoadResource(p0, p1);
        IAlog.e("Resources to load: %s", new Object[]{p1});
        IAlog.d("%s %s", new Object[]{"RESOURCES", p1});
        InterfaceC0042j interfaceC0042j = this.e;
        if (interfaceC0042j != null) {
            AbstractC0041i abstractC0041i = (AbstractC0041i) interfaceC0042j;
            if (!TextUtils.isEmpty(p1) && p1.startsWith("http://") && !AbstractC0025s.a()) {
                IAlog.a("%s Found a portential unsecure resource url: %s", new Object[]{IAlog.a(abstractC0041i), p1});
            }
        }
    }

    public void safedk_K_onPageFinished_b5f34205ac80c64bfaca708d8d7ebb24(WebView p0, String p1) {
        super.onPageFinished(p0, p1);
        IAlog.e("onPageFinished - url: %s", new Object[]{p1});
        InterfaceC0042j interfaceC0042j = this.e;
        if (interfaceC0042j != null) {
            interfaceC0042j.a(p0);
        }
    }

    public boolean safedk_K_shouldOverrideUrlLoading_8a76c1c804ffa87fedcf944b95459d41(WebView p0, String p1) {
        super.shouldOverrideUrlLoading(p0, p1);
        InterfaceC0042j interfaceC0042j = this.e;
        if (interfaceC0042j != null && interfaceC0042j.a(p0, p1)) {
            return true;
        }
        return false;
    }
}
