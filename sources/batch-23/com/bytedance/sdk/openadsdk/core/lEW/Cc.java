package com.bytedance.sdk.openadsdk.core.lEW;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.lMM;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class Cc extends com.bytedance.sdk.component.DmF.vCE implements com.bytedance.sdk.openadsdk.core.lEW.EO.InterfaceC0014EO {
    public AtomicBoolean Bc;
    public boolean Cc;
    private EO DmF;
    private String EV;
    private com.bytedance.sdk.openadsdk.core.model.oeT NV;
    private MY bWL;
    private int ea;
    private List<String> hp;
    private vAh lEW;
    private int rp;
    public boolean tV;
    public AtomicBoolean vCE;
    private long zPa;

    public static class IlO extends com.bytedance.sdk.component.DmF.vCE.IlO {
        public static final Set<String> IlO = new HashSet<String>() { // from class: com.bytedance.sdk.openadsdk.core.lEW.Cc.IlO.1
            {
                add(".jpeg");
                add(".png");
                add(".bmp");
                add(".gif");
                add(".jpg");
                add(".webp");
            }
        };
        public com.bytedance.sdk.openadsdk.core.lEW.EO.InterfaceC0014EO MY;

        private void IlO(String str) {
            int iLastIndexOf;
            com.bytedance.sdk.openadsdk.core.lEW.EO.InterfaceC0014EO interfaceC0014EO;
            if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf(".")) > 0) {
                if (!IlO.contains(str.substring(iLastIndexOf).toLowerCase()) || (interfaceC0014EO = this.MY) == null) {
                    return;
                }
                interfaceC0014EO.MY(str);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.bytedance.sdk", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/lEW/Cc$IlO;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            CreativeInfoManager.onWebViewPageFinished("com.bytedance.sdk", webView, str);
            safedk_Cc$IlO_onPageFinished_65d94aef1f5adb2e9bea9e6cf87e2776(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
            return CreativeInfoManager.onWebViewResponseWithHeaders("com.bytedance.sdk", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.bytedance.sdk", view, url, super.shouldInterceptRequest(view, url));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/lEW/Cc$IlO;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
            boolean zSafedk_Cc$IlO_shouldOverrideUrlLoading_e0a6e7d736abd4050c00303783e3ae33 = safedk_Cc$IlO_shouldOverrideUrlLoading_e0a6e7d736abd4050c00303783e3ae33(webView, str);
            BrandSafetyUtils.onShouldOverrideUrlLoading("com.bytedance.sdk", webView, str, zSafedk_Cc$IlO_shouldOverrideUrlLoading_e0a6e7d736abd4050c00303783e3ae33);
            return zSafedk_Cc$IlO_shouldOverrideUrlLoading_e0a6e7d736abd4050c00303783e3ae33;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
                return;
            }
            IlO(webResourceRequest.getUrl().toString());
        }

        public boolean safedk_Cc$IlO_shouldOverrideUrlLoading_e0a6e7d736abd4050c00303783e3ae33(WebView p0, String p1) {
            this.MY.IlO(p1);
            return true;
        }

        public IlO(com.bytedance.sdk.openadsdk.core.lEW.EO.InterfaceC0014EO interfaceC0014EO) {
            this.MY = interfaceC0014EO;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            if (webResourceRequest != null && webResourceResponse != null && webResourceRequest.getUrl() != null) {
                if (webResourceRequest.isForMainFrame()) {
                    IlO(webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode(), "");
                }
                IlO(webResourceRequest.getUrl().toString());
            }
        }

        public void safedk_Cc$IlO_onPageFinished_65d94aef1f5adb2e9bea9e6cf87e2776(WebView p0, String p1) {
            super.onPageFinished(p0, p1);
            com.bytedance.sdk.openadsdk.core.lEW.EO.InterfaceC0014EO interfaceC0014EO = this.MY;
            if (interfaceC0014EO != null) {
                interfaceC0014EO.IlO();
            }
        }

        private void IlO(String str, int i, String str2) {
            com.bytedance.sdk.openadsdk.core.lEW.EO.InterfaceC0014EO interfaceC0014EO = this.MY;
            if (interfaceC0014EO != null) {
                interfaceC0014EO.IlO(106, i);
            }
        }
    }

    public interface MY {
        View IlO();

        void IlO(int i, int i2);

        void IlO(View view, int i);

        View MY();

        void i_();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public static class EO {
        public int IlO = 0;
        private com.bytedance.sdk.openadsdk.core.EV.vCE MY = com.bytedance.sdk.openadsdk.core.EV.vCE.IlO();

        public void IlO(WebView webView) {
            if (webView != null && this.IlO == 0) {
                if (this.MY == null) {
                    this.MY = com.bytedance.sdk.openadsdk.core.EV.vCE.IlO();
                }
                this.MY.IlO(webView);
                this.MY.MY();
                this.IlO = 1;
            }
        }

        public void MY() {
            IlO();
        }

        public void IlO(boolean z) {
            com.bytedance.sdk.openadsdk.core.EV.vCE vce;
            if (this.IlO == 1 && z && (vce = this.MY) != null) {
                vce.EO();
                this.IlO = 3;
            }
        }

        public void IlO(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
            com.bytedance.sdk.openadsdk.core.EV.vCE vce = this.MY;
            if (vce != null) {
                vce.IlO(view, friendlyObstructionPurpose);
            }
        }

        public void IlO() {
            com.bytedance.sdk.openadsdk.core.EV.vCE vce;
            int i = this.IlO;
            if (i != 0 && i != 4 && (vce = this.MY) != null) {
                vce.tV();
            }
            this.IlO = 4;
            this.MY = null;
        }
    }

    private void AXM() {
        if (this.hp == null) {
            com.bytedance.sdk.openadsdk.tV.EO.MY(this.NV, this.EV, "dsp_html_success_url", null);
        } else {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(new com.bytedance.sdk.component.lEW.lEW("dsp_html_error_url") { // from class: com.bytedance.sdk.openadsdk.core.lEW.Cc.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (Cc.this.hp != null && Cc.this.Bc.compareAndSet(false, true)) {
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray = new JSONArray();
                            Iterator it = Cc.this.hp.iterator();
                            while (it.hasNext()) {
                                jSONArray.put((String) it.next());
                            }
                            jSONObject.put("url", jSONArray);
                            com.bytedance.sdk.openadsdk.tV.EO.MY(Cc.this.NV, Cc.this.EV, "dsp_html_error_url", jSONObject);
                            Cc.this.hp = null;
                        }
                    } catch (Exception unused) {
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.EO.InterfaceC0014EO
    public void MY(String str) {
        if (this.hp == null) {
            this.hp = new ArrayList();
        }
        this.hp.add(str);
    }

    public void es() {
        MY my = this.bWL;
        if (my != null) {
            my.i_();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.zPa);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.tV.EO.MY(this.NV, this.EV, "render_html_success", jSONObject);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.DmF.IlO();
        super.onDetachedFromWindow();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", this.ea / 100.0f);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.tV.EO.MY(this.NV, this.EV, "load_rate", jSONObject);
    }

    public void xF() {
        this.vCE.set(false);
        String strKS = this.NV.KS();
        if (TextUtils.isEmpty(strKS)) {
            return;
        }
        String strIlO = com.bytedance.sdk.openadsdk.core.EV.Cc.IlO(strKS);
        String str = TextUtils.isEmpty(strIlO) ? strKS : strIlO;
        this.rp = 0;
        IlO(null, str, "text/html", "UTF-8", null);
        this.zPa = SystemClock.elapsedRealtime();
    }

    public void zPa() {
        this.DmF.MY();
        super.zPa();
    }

    public Cc(Context context) {
        super(context);
        this.tV = false;
        this.Cc = false;
        this.vCE = new AtomicBoolean(false);
        this.Bc = new AtomicBoolean(false);
        this.rp = 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.tV) {
            this.DmF.IlO(getWebView());
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        boolean z;
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.Cc = z;
        this.DmF.IlO(z);
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet, MY my, String str) {
        this.bWL = my;
        this.NV = oet;
        this.EV = str;
        this.DmF = new EO();
        this.lEW = new vAh(getContext());
        setWebViewClient(new IlO(this));
        setWebChromeClient(new WebChromeClient() { // from class: com.bytedance.sdk.openadsdk.core.lEW.Cc.1
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                Cc.this.ea = i;
                super.onProgressChanged(webView, i);
                if (i >= 100) {
                    Cc.this.IlO();
                }
            }
        });
        com.bytedance.sdk.component.utils.DmF.MY().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.lEW.Cc.2
            @Override // java.lang.Runnable
            @SuppressLint({"ClickableViewAccessibility"})
            public void run() {
                WebView webView = Cc.this.getWebView();
                if (webView != null) {
                    webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.lEW.Cc.2.1
                        @Override // android.view.View.OnTouchListener
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/lEW/Cc$2$1;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
                            CreativeInfoManager.onViewTouched("com.bytedance.sdk", view, motionEvent);
                            return safedk_Cc$2$1_onTouch_d73faa2b59a05b93ef866cc94207ce88(view, motionEvent);
                        }

                        public boolean safedk_Cc$2$1_onTouch_d73faa2b59a05b93ef866cc94207ce88(View p0, MotionEvent p1) {
                            Cc.this.lEW.onTouchEvent(p1);
                            return false;
                        }
                    });
                }
            }
        });
    }

    public void IlO(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        this.DmF.IlO(view, friendlyObstructionPurpose);
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.EO.InterfaceC0014EO
    public void IlO(String str) {
        String str2;
        String str3;
        View view;
        if (TextUtils.isEmpty(str) || this.NV == null || !this.lEW.MY()) {
            return;
        }
        int iIlO = zLG.IlO(this.EV);
        View view2 = null;
        if (com.bytedance.sdk.component.utils.xF.IlO(str) || !(this.NV.zTS() == null || TextUtils.isEmpty(this.NV.zTS().IlO()))) {
            str2 = str;
        } else {
            com.bytedance.sdk.openadsdk.core.model.EV ev = new com.bytedance.sdk.openadsdk.core.model.EV();
            ev.IlO(str);
            this.NV.IlO(ev);
            str2 = null;
        }
        this.NV.IlO(true);
        boolean zIlO = false;
        com.bytedance.sdk.openadsdk.core.model.oeT oet = this.NV;
        if (oet == null || oet.zTS() == null || TextUtils.isEmpty(this.NV.zTS().IlO()) || (zIlO = lMM.IlO(getContext(), this.NV, iIlO, this.EV, true, null)) || TextUtils.isEmpty(this.NV.zTS().MY())) {
            str3 = str2;
        } else {
            String strMY = this.NV.zTS().MY();
            com.bytedance.sdk.openadsdk.tV.EO.IlO(this.NV, this.EV, "open_fallback_url", null);
            str3 = strMY;
        }
        if (!zIlO) {
            if (TextUtils.isEmpty(str3)) {
                return;
            } else {
                lMM.IlO(getContext(), this.NV, iIlO, null, null, this.EV, true, str3);
            }
        }
        if (this.lEW != null) {
            MY my = this.bWL;
            if (my != null) {
                View viewIlO = my.IlO();
                View viewMY = this.bWL.MY();
                this.bWL.IlO(this, 2);
                view2 = viewMY;
                view = viewIlO;
            } else {
                view = null;
            }
            com.bytedance.sdk.openadsdk.core.model.NV nvIlO = this.lEW.IlO(getContext(), view2, view);
            HashMap map = new HashMap();
            map.put("click_scence", 1);
            com.bytedance.sdk.openadsdk.tV.EO.IlO("click", this.NV, nvIlO, this.EV, true, map, this.lEW.MY() ? 1 : 2);
        }
        vAh vah = this.lEW;
        if (vah != null) {
            vah.IlO();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.EO.InterfaceC0014EO
    public void IlO(int i, int i2) {
        MY my = this.bWL;
        if (my != null) {
            my.IlO(i, i2);
        }
        this.rp = i2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", i2);
            jSONObject.put("render_duration", SystemClock.elapsedRealtime() - this.zPa);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.tV.EO.MY(this.NV, this.EV, "render_html_fail", jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.lEW.EO.InterfaceC0014EO
    public void IlO() {
        if (this.vCE.compareAndSet(false, true)) {
            this.tV = true;
            this.DmF.IlO(getWebView());
            this.DmF.IlO(this.Cc);
            es();
            AXM();
        }
    }
}
