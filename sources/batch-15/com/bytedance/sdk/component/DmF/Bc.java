package com.bytedance.sdk.component.DmF;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class Bc extends WebViewClient {
    private final List<String> EO;
    private final WebViewClient IlO;
    private final IlO.IlO MY;

    private int IlO(WebView webView) {
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
            if (webBackForwardListCopyBackForwardList != null) {
                return webBackForwardListCopyBackForwardList.getCurrentIndex() + 1;
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.bytedance.sdk", view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/component/DmF/Bc;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished("com.bytedance.sdk", webView, str);
        safedk_Bc_onPageFinished_53f5844412a74e5e7464bae65901aa3b(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        this.IlO.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    public WebResourceResponse safedk_Bc_shouldInterceptRequest_0706e4a601048e45a827c2deb3c40a67(WebView p0, String p1) {
        return this.IlO.shouldInterceptRequest(p0, p1);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/component/DmF/Bc;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.bytedance.sdk", webView, webResourceRequest, safedk_Bc_shouldInterceptRequest_57713fe972d5df3ac4629e69cd7176fe(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/component/DmF/Bc;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse("com.bytedance.sdk", webView, str, safedk_Bc_shouldInterceptRequest_0706e4a601048e45a827c2deb3c40a67(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/component/DmF/Bc;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_Bc_shouldOverrideUrlLoading_b0145fdc203aeb25cdc7aa080d9c3cfa = safedk_Bc_shouldOverrideUrlLoading_b0145fdc203aeb25cdc7aa080d9c3cfa(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.bytedance.sdk", webView, str, zSafedk_Bc_shouldOverrideUrlLoading_b0145fdc203aeb25cdc7aa080d9c3cfa);
        return zSafedk_Bc_shouldOverrideUrlLoading_b0145fdc203aeb25cdc7aa080d9c3cfa;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        IlO.IlO ilO = this.MY;
        if (ilO != null) {
            ilO.IlO(IlO(webView));
        }
        this.IlO.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.IlO.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        this.IlO.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.IlO.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return Build.VERSION.SDK_INT >= 26 ? a.a(this.IlO, webView, renderProcessGoneDetail) : super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public void safedk_Bc_onPageFinished_53f5844412a74e5e7464bae65901aa3b(WebView p0, String p1) {
        this.IlO.onPageFinished(p0, p1);
    }

    public WebResourceResponse safedk_Bc_shouldInterceptRequest_57713fe972d5df3ac4629e69cd7176fe(WebView p0, WebResourceRequest p1) {
        IlO.IlO ilO;
        if (MY.IlO(this.EO, p1.getUrl().toString()) && (ilO = this.MY) != null) {
            ilO.IlO();
        }
        return this.IlO.shouldInterceptRequest(p0, p1);
    }

    public boolean safedk_Bc_shouldOverrideUrlLoading_b0145fdc203aeb25cdc7aa080d9c3cfa(WebView p0, String p1) {
        IlO.IlO ilO = this.MY;
        if (ilO != null) {
            ilO.IlO();
        }
        return this.IlO.shouldOverrideUrlLoading(p0, p1);
    }

    public Bc(IlO.IlO ilO, WebViewClient webViewClient, List<String> list) {
        this.MY = ilO;
        this.IlO = webViewClient;
        this.EO = list;
    }
}
