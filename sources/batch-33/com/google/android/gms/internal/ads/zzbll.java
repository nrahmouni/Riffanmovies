package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.gms.ads.h5.H5AdsRequestHandler;
import com.google.android.gms.ads.h5.OnH5AdsEventListener;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbll extends zzbky {
    public static final /* synthetic */ int zza = 0;

    @Nullable
    private WebViewClient zzb;
    private final H5AdsRequestHandler zzc;
    private final WebView zzd;

    @Override // com.google.android.gms.internal.ads.zzbky
    @Nullable
    public final WebViewClient getDelegate() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbky, android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        Logger.d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzbll;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded("com.google.ads", webView, str);
        safedk_zzbll_onLoadResource_31aee33793e39f2c33dcc8c00112399f(webView, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbky, android.webkit.WebViewClient
    public void onPageFinished(WebView view, String url) {
        super.onPageFinished(view, url);
        CreativeInfoManager.onWebViewPageFinished("com.google.ads", view, url);
    }

    @RequiresApi(api = 24)
    public boolean safedk_zzbll_shouldOverrideUrlLoading_77393a5d6b3a0e450242fb44aff81a4f(WebView p0, WebResourceRequest p1) {
        if (!zzc(this.zzd)) {
            return false;
        }
        if (this.zzc.handleH5AdsRequest(p1.getUrl().toString())) {
            return true;
        }
        return super.shouldOverrideUrlLoading(p0, p1);
    }

    @Override // com.google.android.gms.internal.ads.zzbky, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.google.ads", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
    }

    @Override // com.google.android.gms.internal.ads.zzbky, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
        return CreativeInfoManager.onWebViewResponse("com.google.ads", view, url, super.shouldInterceptRequest(view, url));
    }

    @Override // com.google.android.gms.internal.ads.zzbky, android.webkit.WebViewClient
    @RequiresApi(api = 24)
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzbll;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Z");
        boolean zSafedk_zzbll_shouldOverrideUrlLoading_77393a5d6b3a0e450242fb44aff81a4f = safedk_zzbll_shouldOverrideUrlLoading_77393a5d6b3a0e450242fb44aff81a4f(webView, webResourceRequest);
        BrandSafetyUtils.onShouldOverrideUrlLoadingWithHeaders("com.google.ads", webView, webResourceRequest, zSafedk_zzbll_shouldOverrideUrlLoading_77393a5d6b3a0e450242fb44aff81a4f);
        return zSafedk_zzbll_shouldOverrideUrlLoading_77393a5d6b3a0e450242fb44aff81a4f;
    }

    @Override // com.google.android.gms.internal.ads.zzbky, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("AdMob|SafeDK: Execution> Lcom/google/android/gms/internal/ads/zzbll;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_zzbll_shouldOverrideUrlLoading_153cc30a9a1fe7a8a6e275fb3b6defcf = safedk_zzbll_shouldOverrideUrlLoading_153cc30a9a1fe7a8a6e275fb3b6defcf(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.google.ads", webView, str, zSafedk_zzbll_shouldOverrideUrlLoading_153cc30a9a1fe7a8a6e275fb3b6defcf);
        return zSafedk_zzbll_shouldOverrideUrlLoading_153cc30a9a1fe7a8a6e275fb3b6defcf;
    }

    private final boolean zzc(WebView webView) {
        if (this.zzd.equals(webView)) {
            return true;
        }
        com.google.android.gms.ads.internal.util.client.zzo.zzg("H5AdsWebViewClient must be attached to the same WebVew which was passed in the constructor.");
        return false;
    }

    public final void zza() {
        this.zzc.clearAdObjects();
    }

    public final void zzb(@Nullable WebViewClient webViewClient) {
        zzfve.zzf(webViewClient != this, "Delegate cannot be itself.");
        this.zzb = webViewClient;
    }

    public zzbll(Context context, final WebView webView) {
        context.getClass();
        webView.getClass();
        zzfve.zzf(webView.getSettings().getJavaScriptEnabled(), "JavaScript must be enabled on the WebView.");
        this.zzd = webView;
        this.zzc = new H5AdsRequestHandler(context, new OnH5AdsEventListener() { // from class: com.google.android.gms.internal.ads.zzblk
            public final void onH5AdsEvent(String str) {
                int i = zzbll.zza;
                webView.evaluateJavascript(str, null);
            }
        });
    }

    public void safedk_zzbll_onLoadResource_31aee33793e39f2c33dcc8c00112399f(WebView p0, String p1) {
        if (zzc(p0) && !this.zzc.handleH5AdsRequest(p1)) {
            super.onLoadResource(p0, p1);
        }
    }

    public boolean safedk_zzbll_shouldOverrideUrlLoading_153cc30a9a1fe7a8a6e275fb3b6defcf(WebView p0, String p1) {
        if (!zzc(p0)) {
            return false;
        }
        if (this.zzc.handleH5AdsRequest(p1)) {
            return true;
        }
        return super.shouldOverrideUrlLoading(p0, p1);
    }
}
