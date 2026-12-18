package com.bytedance.sdk.component.IlO;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.safedk.android.internal.partials.PangleNetworkBridge;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class tl extends IlO {
    public static final /* synthetic */ boolean NV = true;
    public WebView DmF;
    public String lEW;

    @Override // com.bytedance.sdk.component.IlO.IlO
    public Context IlO(NV nv) {
        Context context = nv.Cc;
        if (context != null) {
            return context;
        }
        WebView webView = nv.IlO;
        if (webView != null) {
            return webView.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    public void MY(NV nv) {
        this.DmF = nv.IlO;
        this.lEW = nv.EO;
        if (nv.bWL) {
            return;
        }
        EO();
    }

    @SuppressLint({"AddJavascriptInterface"})
    public void EO() {
        if (!NV && this.DmF == null) {
            throw new AssertionError();
        }
        PangleNetworkBridge.onAddedJavascriptInterface(this.DmF, this, this.lEW);
    }

    public void tV() {
        this.DmF.removeJavascriptInterface(this.lEW);
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    public String IlO() {
        return this.DmF.getUrl();
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    public void MY() {
        super.MY();
        tV();
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    public void IlO(String str, zPa zpa) {
        if (zpa != null && !TextUtils.isEmpty(zpa.lEW)) {
            String str2 = zpa.lEW;
            IlO(str, String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        super.IlO(str, zpa);
    }

    @Override // com.bytedance.sdk.component.IlO.IlO
    public void IlO(String str) {
        IlO(str, "javascript:" + this.lEW + "._handleMessageFromToutiao(" + str + ")");
    }

    private void IlO(String str, final String str2) {
        if (this.vCE || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.IlO.tl.1
            @Override // java.lang.Runnable
            public void run() {
                if (tl.this.vCE) {
                    return;
                }
                try {
                    tl.this.DmF.evaluateJavascript(str2, null);
                } catch (Throwable unused) {
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.tV.post(runnable);
        } else {
            runnable.run();
        }
    }
}
