package com.bytedance.sdk.component.DmF;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkDiscovery;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.SafeDKWebAppInterface;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class Cc extends WebView {
    private boolean Cc;
    private boolean EO;
    public long IlO;
    private final HashSet<String> MY;
    private boolean tV;
    private EO vCE;

    public Cc(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.MY = new HashSet<>();
        this.IlO = System.currentTimeMillis();
        IlO();
    }

    @SuppressLint({"AddJavascriptInterface", "JavascriptInterface"})
    private void safedk_webview_Cc_onAddedJavascriptInterface_d5cc8fe3a6f29e536613b996bf4ad6eb(Object p1, String p2) {
        Logger.d("PangleNetwork|SafeDK: Partial-Network> Lcom/bytedance/sdk/component/DmF/Cc;->safedk_webview_Cc_onAddedJavascriptInterface_d5cc8fe3a6f29e536613b996bf4ad6eb(Ljava/lang/Object;Ljava/lang/String;)V");
        Logger.d("SafeDKNetwork", "onAddedJavascriptInterface invoked, WebView address: " + this + ", SDK_PACKAGE_NAME: com.bytedance.sdk object is: " + p1 + " and name: " + p2);
        AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h("com.bytedance.sdk");
        if (adNetworkDiscoveryH != null) {
            adNetworkDiscoveryH.a(this, p1);
        }
        super.addJavascriptInterface(p1, p2);
    }

    private void safedk_webview_Cc_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(String p1, String p2, String p3, String p4, String p5) {
        Logger.d("PangleNetwork|SafeDK: Partial-Network> Lcom/bytedance/sdk/component/DmF/Cc;->safedk_webview_Cc_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (SafeDK.getInstance() != null && SafeDK.getInstance().o()) {
            Logger.d("SafeDKNetwork", "webviewLoadDataWithBaseURL: " + p1 + ", WebView address : " + toString() + ", isOnUiThread = " + k.c() + ", SDK_PACKAGE_NAME = com.bytedance.sdk");
            CreativeInfoManager.a(p1, p2, this, "com.bytedance.sdk");
            SafeDKWebAppInterface.a("com.bytedance.sdk", this, p2);
        }
        super.loadDataWithBaseURL(p1, p2, p3, p4, p5);
    }

    private void safedk_webview_Cc_webviewLoadUrl_9734b466488e157cba9b069557de2b55(String p1, Map p2) {
        Logger.d("PangleNetwork|SafeDK: Partial-Network> Lcom/bytedance/sdk/component/DmF/Cc;->safedk_webview_Cc_webviewLoadUrl_9734b466488e157cba9b069557de2b55(Ljava/lang/String;Ljava/util/Map;)V");
        if (SafeDK.getInstance() != null && SafeDK.getInstance().o()) {
            Logger.d("SafeDKNetwork", "webviewLoadUrl. url: " + p1 + ", WebView address : " + toString() + "  SDK_PACKAGE_NAME = com.bytedance.sdk");
            NetworkBridge.logWebviewLoadURLRequest("com.bytedance.sdk", this, p1);
            AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h("com.bytedance.sdk");
            if (adNetworkDiscoveryH != null && adNetworkDiscoveryH.d().b(AdNetworkConfiguration.C)) {
                CreativeInfoManager.a(p1, null, this, "com.bytedance.sdk");
            }
            SafeDKWebAppInterface.a("com.bytedance.sdk", this, p1);
        }
        super.loadUrl(p1, p2);
    }

    private void safedk_webview_Cc_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(String p1) {
        Logger.d("PangleNetwork|SafeDK: Partial-Network> Lcom/bytedance/sdk/component/DmF/Cc;->safedk_webview_Cc_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(Ljava/lang/String;)V");
        if (SafeDK.getInstance() != null && SafeDK.getInstance().o()) {
            Logger.d("SafeDKNetwork", "webviewLoadUrl2. url: " + p1 + ", WebView address : " + toString() + "  SDK_PACKAGE_NAME = com.bytedance.sdk");
            NetworkBridge.logWebviewLoadURLRequest("com.bytedance.sdk", this, p1);
            AdNetworkDiscovery adNetworkDiscoveryH = CreativeInfoManager.h("com.bytedance.sdk");
            if (adNetworkDiscoveryH != null && adNetworkDiscoveryH.d().b(AdNetworkConfiguration.C)) {
                CreativeInfoManager.a(p1, null, this, "com.bytedance.sdk");
            }
            SafeDKWebAppInterface.a("com.bytedance.sdk", this, p1);
        }
        super.loadUrl(p1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (this.EO || this.Cc) {
            return;
        }
        try {
            safedk_webview_Cc_webviewLoadUrl_e3177bcd2c23ea94d3766e04b80fd51e(str);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError unused) {
        }
    }

    private void MY() {
        if (this.EO) {
            return;
        }
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        setOnClickListener(null);
        setOnTouchListener(null);
        Iterator<String> it = this.MY.iterator();
        while (it.hasNext()) {
            super.removeJavascriptInterface(it.next());
        }
    }

    @Override // android.webkit.WebView
    public void clearCache(boolean z) {
        if (this.EO || this.Cc) {
            return;
        }
        super.clearCache(z);
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (!this.EO && !this.Cc) {
            super.evaluateJavascript(str, valueCallback);
        } else if (valueCallback != null) {
            valueCallback.onReceiveValue("");
        }
    }

    @Override // android.webkit.WebView
    public void goBack() {
        if (this.EO || this.Cc) {
            return;
        }
        super.goBack();
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int i) {
        if (this.EO || this.Cc) {
            return;
        }
        super.goBackOrForward(i);
    }

    @Override // android.webkit.WebView
    public void goForward() {
        if (this.EO || this.Cc) {
            return;
        }
        super.goForward();
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (this.EO || this.Cc) {
            return;
        }
        safedk_webview_Cc_webviewLoadDataWithBaseURL_558df8468e7a3606a3ca6ea19e01a100(str, str2, str3, str4, str5);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.EO || this.Cc) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.EO || this.Cc) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.webkit.WebView
    public void onPause() {
        if (this.EO || this.Cc) {
            return;
        }
        try {
            super.onPause();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void onResume() {
        if (this.EO || this.Cc) {
            return;
        }
        try {
            super.onResume();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void pauseTimers() {
        if (this.EO || this.Cc) {
            return;
        }
        super.pauseTimers();
    }

    @Override // android.webkit.WebView
    public void reload() {
        if (this.EO || this.Cc) {
            return;
        }
        super.reload();
    }

    @Override // android.webkit.WebView
    public void removeJavascriptInterface(String str) {
        if (this.EO || this.Cc) {
            return;
        }
        super.removeJavascriptInterface(str);
        this.MY.remove(str);
    }

    @Override // android.webkit.WebView
    public void resumeTimers() {
        if (this.EO || this.Cc) {
            return;
        }
        super.resumeTimers();
    }

    public void setDestroyOnDetached(boolean z) {
        this.tV = z;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        EO eo = this.vCE;
        if (eo == null) {
            super.setOnTouchListener(onTouchListener);
        } else {
            eo.IlO(onTouchListener);
            super.setOnTouchListener(this.vCE);
        }
    }

    public void setRecycler(boolean z) {
        this.Cc = z;
    }

    public void setTouchListenerProxy(EO eo) {
        this.vCE = eo;
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        if (this.EO || this.Cc) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception unused) {
        }
    }

    private void IlO() {
        WebSettings settings = getSettings();
        settings.setSupportZoom(false);
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(false);
        settings.setSupportMultipleWindows(false);
        settings.setAllowFileAccess(false);
        settings.setSavePassword(false);
        setWebViewClient(new vCE.IlO());
    }

    @Override // android.webkit.WebView
    public void addJavascriptInterface(Object obj, String str) {
        toString();
        if (!this.EO && !this.Cc) {
            safedk_webview_Cc_onAddedJavascriptInterface_d5cc8fe3a6f29e536613b996bf4ad6eb(obj, str);
            this.MY.add(str);
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        toString();
        if (this.EO) {
            return;
        }
        this.EO = true;
        MY();
        super.destroy();
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        if (this.EO || this.Cc) {
            return;
        }
        try {
            safedk_webview_Cc_webviewLoadUrl_9734b466488e157cba9b069557de2b55(str, map);
        } catch (Exception | IncompatibleClassChangeError | NoClassDefFoundError unused) {
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        toString();
        if (this.tV) {
            destroy();
        }
    }

    public Cc(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.MY = new HashSet<>();
        this.IlO = System.currentTimeMillis();
        IlO();
    }
}
