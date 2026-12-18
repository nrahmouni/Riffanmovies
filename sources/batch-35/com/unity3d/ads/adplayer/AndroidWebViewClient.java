package com.unity3d.ads.adplayer;

import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import androidx.webkit.WebResourceErrorCompat;
import androidx.webkit.WebViewClientCompat;
import androidx.webkit.WebViewFeature;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.adplayer.model.ErrorReason;
import com.unity3d.ads.adplayer.model.WebViewClientError;
import com.unity3d.ads.core.domain.GetCachedAsset;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.IntExtensionKt;
import com.unity3d.ads.core.extensions.ViewExtensionsKt;
import hi.m0;
import hi.w;
import hi.y;
import java.util.List;
import java.util.Map;
import jh.b0;
import jh.k0;
import jh.s;
import ki.d;
import ki.h;
import ki.q;
import ki.r;
import kotlin.Result;
import kotlin.c;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: AndroidWebViewClient.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class AndroidWebViewClient extends WebViewClientCompat {
    public static final String BLANK_PAGE = "about:blank";
    public static final Companion Companion = new Companion(null);
    private final h<Boolean> _isRenderProcessGone;
    private final w<List<WebViewClientError>> _onLoadFinished;
    private final GetCachedAsset getCachedAsset;
    private final q<Boolean> isRenderProcessGone;
    private final h<List<WebViewClientError>> loadErrors;
    private final m0<List<WebViewClientError>> onLoadFinished;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final h<String> webviewType;

    /* JADX INFO: compiled from: AndroidWebViewClient.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.unity3d.ads", view, url);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adplayer/AndroidWebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished("com.unity3d.ads", webView, str);
        safedk_AndroidWebViewClient_onPageFinished_c32d877a4f6d9be00042295319f45cf6(webView, str);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adplayer/AndroidWebViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.unity3d.ads", webView, webResourceRequest, safedk_AndroidWebViewClient_shouldInterceptRequest_1bf4791435f30a5bff2fd7f264c747a0(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.unity3d.ads", view, url, super.shouldInterceptRequest(view, url));
    }

    public AndroidWebViewClient(GetCachedAsset getCachedAsset, SendDiagnosticEvent sendDiagnosticEvent) {
        p.g(getCachedAsset, "getCachedAsset");
        p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.getCachedAsset = getCachedAsset;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.loadErrors = r.a(s.h());
        w<List<WebViewClientError>> wVarB = y.b(null, 1, null);
        this._onLoadFinished = wVarB;
        this.onLoadFinished = wVarB;
        h<Boolean> hVarA = r.a(Boolean.FALSE);
        this._isRenderProcessGone = hVarA;
        this.isRenderProcessGone = d.b(hVarA);
        this.webviewType = r.a("");
    }

    public final m0<List<WebViewClientError>> getOnLoadFinished() {
        return this.onLoadFinished;
    }

    public final q<Boolean> isRenderProcessGone() {
        return this.isRenderProcessGone;
    }

    @RequiresApi(21)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceErrorCompat webResourceErrorCompat) {
        Object value;
        p.g(webView, "view");
        p.g(webResourceRequest, "request");
        p.g(webResourceErrorCompat, "error");
        super.onReceivedError(webView, webResourceRequest, webResourceErrorCompat);
        ErrorReason errorReasonWebResourceToErrorReason = WebViewFeature.isFeatureSupported("WEB_RESOURCE_ERROR_GET_CODE") ? IntExtensionKt.webResourceToErrorReason(webResourceErrorCompat.getErrorCode()) : ErrorReason.REASON_UNKNOWN;
        h<List<WebViewClientError>> hVar = this.loadErrors;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, b0.o0((List) value, new WebViewClientError(webResourceRequest.getUrl().toString(), errorReasonWebResourceToErrorReason, null, 4, null))));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Object value;
        p.g(webView, "view");
        p.g(webResourceRequest, "request");
        p.g(webResourceResponse, "errorResponse");
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        WebViewClientError webViewClientError = new WebViewClientError(webResourceRequest.getUrl().toString(), ErrorReason.REASON_WEB_ERROR_RECEIVED_HTTP, Integer.valueOf(webResourceResponse.getStatusCode()));
        h<List<WebViewClientError>> hVar = this.loadErrors;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, b0.o0((List) value, webViewClientError)));
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Object value;
        p.g(webView, "view");
        p.g(renderProcessGoneDetail, "detail");
        ViewExtensionsKt.removeViewFromParent(webView);
        webView.destroy();
        if (this._onLoadFinished.d()) {
            this._isRenderProcessGone.setValue(Boolean.TRUE);
            return true;
        }
        h<List<WebViewClientError>> hVar = this.loadErrors;
        do {
            value = hVar.getValue();
        } while (!hVar.a(value, b0.o0((List) value, new WebViewClientError(String.valueOf(webView.getUrl()), ErrorReason.REASON_WEBVIEW_RENDER_PROCESS_GONE, null, 4, null))));
        this._onLoadFinished.m(this.loadErrors.getValue());
        return true;
    }

    public void safedk_AndroidWebViewClient_onPageFinished_c32d877a4f6d9be00042295319f45cf6(WebView p0, String p1) {
        Object value;
        p.g(p0, "view");
        p.g(p1, "url");
        if (p.b(p1, BLANK_PAGE)) {
            h<List<WebViewClientError>> hVar = this.loadErrors;
            do {
                value = hVar.getValue();
            } while (!hVar.a(value, b0.o0((List) value, new WebViewClientError(p1, ErrorReason.REASON_WEB_BLANK, null, 4, null))));
        }
        super.onPageFinished(p0, p1);
        this._onLoadFinished.m(this.loadErrors.getValue());
    }

    public WebResourceResponse safedk_AndroidWebViewClient_shouldInterceptRequest_1bf4791435f30a5bff2fd7f264c747a0(WebView p0, WebResourceRequest p1) {
        Map mapH;
        Object obj;
        p.g(p0, "view");
        p.g(p1, "request");
        Uri url = p1.getUrl();
        try {
            if (url == null) {
                return super.shouldInterceptRequest(p0, p1);
            }
            try {
                Result.a aVar = Result.Companion;
                obj = Result.constructor-impl(url.getQueryParameter("webviewType"));
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(c.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            if (!(str == null || fi.b0.k0(str))) {
                this.webviewType.setValue(str);
            }
            if (p.b(url.getLastPathSegment(), "favicon.ico")) {
                return new WebResourceResponse("image/png", null, null);
            }
            GetCachedAsset getCachedAsset = this.getCachedAsset;
            Uri url2 = p1.getUrl();
            p.f(url2, "request.url");
            return getCachedAsset.invoke(url2, (String) this.webviewType.getValue());
        } catch (Throwable th2) {
            String message = th2.getMessage();
            if (message == null || (mapH = k0.f(ih.i.a("reason", message))) == null) {
                mapH = kotlin.collections.a.h();
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "webview_could_not_handle_intercepted_url", null, mapH, null, null, null, 58, null);
            return super.shouldInterceptRequest(p0, p1);
        }
    }
}
