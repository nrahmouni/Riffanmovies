package com.bytedance.sdk.openadsdk.core.widget.IlO;

import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.MessageQueue;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.bytedance.sdk.openadsdk.utils.xF;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MY implements IlO {
    private final boolean Cc;
    private final AtomicInteger EO;
    public vSq IlO;
    private com.bytedance.sdk.component.DmF.vCE MY;
    private final MessageQueue tV;

    private void IlO(com.bytedance.sdk.component.DmF.vCE vce) {
        if (vce == null || vce.getWebView() == null) {
            return;
        }
        try {
            EO.IlO(cl.IlO()).IlO(false).IlO(vce.getWebView());
            vce.setVerticalScrollBarEnabled(false);
            vce.setHorizontalScrollBarEnabled(false);
            EO.IlO(vce);
            vce.bWL();
            vce.setUserAgentString(xF.IlO(vce.getWebView(), 7206));
            vce.setMixedContentMode(0);
            vce.setJavaScriptEnabled(true);
            vce.setJavaScriptCanOpenWindowsAutomatically(true);
            vce.setDomStorageEnabled(true);
            vce.setDatabaseEnabled(true);
            vce.setCacheMode(-1);
            vce.setAllowFileAccess(false);
            vce.setSupportZoom(true);
            vce.setBuiltInZoomControls(true);
            vce.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            vce.setUseWideViewPort(true);
        } catch (Throwable th) {
            oeT.EO("WebViewPool", th.toString());
        }
    }

    public void MY() {
        if (this.EO.get() <= 0) {
            return;
        }
        Objects.toString(this.EO);
        String strTV = com.bytedance.sdk.component.adexpress.IlO.MY.MY.tV(null);
        if (this.Cc) {
            String strTV2 = com.bytedance.sdk.component.adexpress.IlO.MY.MY.tV("v3");
            if (strTV != null && strTV.equals(strTV2)) {
                return;
            } else {
                strTV = strTV2;
            }
        }
        if (TextUtils.isEmpty(strTV)) {
            return;
        }
        try {
            com.bytedance.sdk.component.DmF.vCE vce = new com.bytedance.sdk.component.DmF.vCE(new MutableContextWrapper(cl.IlO()));
            this.MY = vce;
            if (vce.getWebView() == null) {
                return;
            }
            this.MY.setWebViewClient(new WebViewClient() { // from class: com.bytedance.sdk.openadsdk.core.widget.IlO.MY.1
                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded("com.bytedance.sdk", view, url);
                }

                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    CreativeInfoManager.onWebViewPageFinished("com.bytedance.sdk", view, url);
                }

                @Override // android.webkit.WebViewClient
                public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                    return CreativeInfoManager.onWebViewResponseWithHeaders("com.bytedance.sdk", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse("com.bytedance.sdk", view, url, super.shouldInterceptRequest(view, url));
                }
            });
            IlO(this.MY);
            Uri uriBuild = Uri.parse(strTV).buildUpon().appendQueryParameter("isPreLoad", "1").build();
            vSq vsq = new vSq(this.MY.getContext());
            this.IlO = vsq;
            vsq.MY(this.MY).IlO(this).IlO(this.MY);
            com.bytedance.sdk.component.adexpress.Cc.Cc.IlO().IlO(this.MY, this.IlO);
            this.MY.a_(uriBuild.toString());
        } catch (Exception unused) {
        }
    }

    public MY(int i, boolean z, MessageQueue messageQueue) {
        this.EO = new AtomicInteger(i);
        this.Cc = z;
        this.tV = messageQueue;
    }

    public void IlO() {
        MessageQueue messageQueue;
        if (this.Cc) {
            com.bytedance.sdk.component.adexpress.Cc.Cc.IlO().MY(this.MY);
        } else {
            com.bytedance.sdk.component.adexpress.Cc.Cc.IlO().EO(this.MY);
        }
        try {
            this.EO.get();
            this.EO.decrementAndGet();
            if (this.EO.get() <= 0 || (messageQueue = this.tV) == null) {
                return;
            }
            messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.widget.IlO.MY.2
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    new MY(MY.this.EO.get(), MY.this.Cc, MY.this.tV).MY();
                    return false;
                }
            });
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
