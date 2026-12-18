package com.bytedance.sdk.openadsdk.xF.IlO;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.model.OOq;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.bytedance.sdk.openadsdk.core.widget.DmF;
import com.bytedance.sdk.openadsdk.core.widget.IlO.Cc;
import com.bytedance.sdk.openadsdk.core.widget.NV;
import com.bytedance.sdk.openadsdk.rp.vCE;
import com.bytedance.sdk.openadsdk.utils.xF;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.bytedance.sdk.openadsdk.xF.Bc;
import com.bytedance.sdk.openadsdk.xF.lEW;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class IlO {
    private vSq Bc;
    private final FrameLayout Cc;
    private final String DmF;
    private final oeT EO;

    @Nullable
    private vCE EV;
    public com.bytedance.sdk.component.DmF.vCE IlO;
    private final Context MY;
    private lEW NV;
    private volatile boolean bWL;
    private InterfaceC0016IlO cL;
    private com.bytedance.sdk.openadsdk.core.MY.IlO cl;
    private AtomicBoolean ea;
    private volatile boolean hp;
    private String lEW;
    private boolean rp;
    private final int tV;

    @Nullable
    private NV vCE;
    private DmF zPa;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.xF.IlO.IlO$IlO, reason: collision with other inner class name */
    public interface InterfaceC0016IlO {
        void IlO();
    }

    public IlO(Context context, oeT oet, int i, boolean z, FrameLayout frameLayout) {
        this(context, oet, i, z, frameLayout, false);
    }

    public IlO(Context context, oeT oet, int i, boolean z, FrameLayout frameLayout, boolean z2) {
        this.rp = true;
        this.ea = new AtomicBoolean(false);
        this.MY = context;
        this.EO = oet;
        this.tV = i;
        String strEO = zLG.EO(oet.ssS().getDurationSlotType());
        this.lEW = strEO;
        int iIlO = zLG.IlO(strEO);
        if (z2) {
            this.lEW = zLG.MY(iIlO);
        }
        this.DmF = OOq.hp(oet);
        this.Cc = frameLayout;
        IlO(frameLayout);
        IlO(iIlO);
        EO(z);
        Bc();
    }

    private void Bc() {
        this.IlO.setWebViewClient(new Cc(cl.IlO(), this.Bc, this.EO.ED(), null, true) { // from class: com.bytedance.sdk.openadsdk.xF.IlO.IlO.5
            @Override // com.bytedance.sdk.component.DmF.vCE.IlO, android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded("com.bytedance.sdk", view, url);
            }

            @Override // com.bytedance.sdk.component.DmF.vCE.IlO, android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/xF/IlO/IlO$5;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                CreativeInfoManager.onWebViewPageFinished("com.bytedance.sdk", webView, str);
                safedk_IlO$5_onPageFinished_253841cf574c779cc78d39d26a2a0615(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                IlO.this.rp = false;
                if (IlO.this.NV != null) {
                    IlO.this.NV.vCE(com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(IlO.this.EO));
                    IlO.this.NV.IlO(i, str, str2);
                }
            }

            @Override // com.bytedance.sdk.component.DmF.vCE.IlO, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                return CreativeInfoManager.onWebViewResponseWithHeaders("com.bytedance.sdk", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
            }

            @Override // com.bytedance.sdk.component.DmF.vCE.IlO, android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/xF/IlO/IlO$5;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                return CreativeInfoManager.onWebViewResponse("com.bytedance.sdk", webView, str, safedk_IlO$5_shouldInterceptRequest_28c8c74f54fc42135592b7cb9c990cd8(webView, str));
            }

            public WebResourceResponse safedk_IlO$5_shouldInterceptRequest_28c8c74f54fc42135592b7cb9c990cd8(WebView p0, String p1) {
                try {
                    if (IlO.this.EO.fdM() != null && !TextUtils.isEmpty(IlO.this.EO.fdM().hp())) {
                        if (IlO.this.NV != null) {
                            IlO.this.NV.NV(p1);
                        }
                        String strHp = OOq.hp(IlO.this.EO);
                        WebResourceResponse webResourceResponseIlO = com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(IlO.this.EO.fdM().hp(), strHp, p1);
                        if (webResourceResponseIlO == null) {
                            return super.shouldInterceptRequest(p0, p1);
                        }
                        if (IlO.this.NV != null) {
                            IlO.this.NV.EV(p1);
                        }
                        return webResourceResponseIlO;
                    }
                    return super.shouldInterceptRequest(p0, p1);
                } catch (Throwable unused) {
                    return super.shouldInterceptRequest(p0, p1);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    IlO.this.rp = false;
                    if (IlO.this.NV != null) {
                        IlO.this.NV.vCE(com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(IlO.this.EO));
                        IlO.this.NV.IlO(webResourceRequest.isForMainFrame(), webResourceRequest.getUrl().toString(), webResourceResponse.getStatusCode());
                    }
                }
            }

            public void safedk_IlO$5_onPageFinished_253841cf574c779cc78d39d26a2a0615(WebView p0, String p1) {
                super.onPageFinished(p0, p1);
                if (IlO.this.NV != null) {
                    IlO.this.NV.DmF(p1);
                }
                if (IlO.this.rp) {
                    IlO.this.IlO(0, 0);
                    com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), IlO.this.EO, IlO.this.lEW, "py_loading_success");
                }
            }

            @Override // android.webkit.WebViewClient
            @RequiresApi(api = 23)
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    IlO.this.rp = false;
                    if (IlO.this.NV == null || webResourceError == null) {
                        return;
                    }
                    IlO.this.NV.vCE(com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(IlO.this.EO));
                    IlO.this.NV.IlO(webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), String.valueOf(webResourceRequest.getUrl()));
                }
            }
        });
        this.IlO.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.IlO.tV(this.Bc) { // from class: com.bytedance.sdk.openadsdk.xF.IlO.IlO.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.tV, android.webkit.WebChromeClient
            public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
                return super.onConsoleMessage(consoleMessage);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.IlO.tV, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (IlO.this.vCE != null && IlO.this.vCE.getVisibility() == 0) {
                    IlO.this.vCE.setProgress(i);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.widget.IlO.EO.IlO(this.MY).IlO(false).MY(false).IlO(this.IlO.getWebView());
        com.bytedance.sdk.component.DmF.vCE vce = this.IlO;
        vce.setUserAgentString(xF.IlO(vce.getWebView(), 7206));
        this.IlO.setMixedContentMode(0);
    }

    private void EO(boolean z) {
        com.bytedance.sdk.component.IlO.cl clVarMY;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", this.EO.ED());
            jSONObject.put("log_extra", this.EO.KT());
        } catch (Throwable unused) {
        }
        if (com.bytedance.sdk.openadsdk.core.DmF.MY().es()) {
            Bc.IlO(new Bc.IlO() { // from class: com.bytedance.sdk.openadsdk.xF.IlO.IlO.1
            });
        }
        lEW lewIlO = lEW.IlO(cl.IlO(), this.IlO.getWebView(), new com.bytedance.sdk.openadsdk.xF.EO() { // from class: com.bytedance.sdk.openadsdk.xF.IlO.IlO.2
            public void IlO(String str, JSONObject jSONObject2) {
                if (IlO.this.Bc != null) {
                    IlO.this.Bc.IlO(str, jSONObject2);
                }
            }
        }, new com.bytedance.sdk.openadsdk.xF.IlO() { // from class: com.bytedance.sdk.openadsdk.xF.IlO.IlO.3
            public com.bytedance.sdk.openadsdk.xF.tV IlO() {
                String strVCE = com.bytedance.sdk.openadsdk.common.MY.vCE();
                strVCE.hashCode();
                switch (strVCE) {
                    case "2g":
                        return com.bytedance.sdk.openadsdk.xF.tV.IlO;
                    case "3g":
                        return com.bytedance.sdk.openadsdk.xF.tV.MY;
                    case "4g":
                        return com.bytedance.sdk.openadsdk.xF.tV.EO;
                    case "5g":
                        return com.bytedance.sdk.openadsdk.xF.tV.tV;
                    case "wifi":
                        return com.bytedance.sdk.openadsdk.xF.tV.Cc;
                    default:
                        return com.bytedance.sdk.openadsdk.xF.tV.Bc;
                }
            }

            public void MY() {
                IlO.this.Bc.EO(true);
                if (IlO.this.EV != null) {
                    IlO.this.EV.IlO();
                }
            }

            public void IlO(JSONObject jSONObject2) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("is_new_playable", 1);
                    if (IlO.this.EO.jm()) {
                        jSONObject3.put("is_pre_render", 1);
                    }
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                } catch (JSONException e) {
                    com.bytedance.sdk.component.utils.oeT.EO("PlayableManager", e.getMessage());
                }
                com.bytedance.sdk.openadsdk.tV.EO.MY(IlO.this.EO, IlO.this.lEW, "playable_track", jSONObject2);
            }

            public void IlO(int i, String str) {
                IlO.this.rp = false;
                if (i == 2 || i == 3 || i == 4) {
                    IlO.this.IlO(2, i);
                } else if (i == 5) {
                    IlO.this.IlO(3, i);
                } else {
                    IlO.this.IlO(1, 0);
                }
            }
        });
        this.NV = lewIlO;
        lewIlO.Bc(this.DmF).Cc(com.bytedance.sdk.openadsdk.common.MY.IlO(cl.IlO())).MY(com.bytedance.sdk.openadsdk.common.MY.Cc()).IlO(com.bytedance.sdk.openadsdk.common.MY.IlO()).tV(com.bytedance.sdk.openadsdk.common.MY.tV()).EO(jSONObject).EO(OOq.EV(this.EO)).tV(true).IlO(z).EO(false).IlO(OOq.xF(this.EO)).MY(OOq.xF(this.EO)).IlO("sdkEdition", com.bytedance.sdk.openadsdk.common.MY.EO()).Cc(OOq.vCE(this.EO)).vCE(this.lEW);
        this.NV.IlO(com.bytedance.sdk.openadsdk.xF.Cc.MY(this.MY));
        Set<String> setEV = this.NV.EV();
        final WeakReference weakReference = new WeakReference(this.NV);
        for (String str : setEV) {
            if (!"subscribe_app_ad".equals(str) && !"adInfo".equals(str) && !"webview_time_track".equals(str) && !"download_app_ad".equals(str) && (clVarMY = this.Bc.MY()) != null) {
                clVarMY.IlO(str, new com.bytedance.sdk.component.IlO.Cc<JSONObject, JSONObject>() { // from class: com.bytedance.sdk.openadsdk.xF.IlO.IlO.4
                    public JSONObject IlO(@NonNull JSONObject jSONObject2, @NonNull com.bytedance.sdk.component.IlO.vCE vce) {
                        try {
                            lEW lew = (lEW) weakReference.get();
                            if (lew == null) {
                                return null;
                            }
                            return lew.tV(IlO(), jSONObject2);
                        } catch (Throwable unused2) {
                            return null;
                        }
                    }
                });
            }
        }
    }

    public boolean Cc() {
        return this.hp;
    }

    public void MY() {
        lEW lew;
        if (!this.ea.get() || (lew = this.NV) == null) {
            return;
        }
        lew.EO(true);
    }

    public void tV() {
        lEW lew = this.NV;
        if (lew != null) {
            lew.YA();
        }
        com.bytedance.sdk.component.DmF.vCE vce = this.IlO;
        if (vce != null) {
            vce.zPa();
        }
        vSq vsq = this.Bc;
        if (vsq != null) {
            vsq.rp();
        }
        this.IlO = null;
    }

    public boolean vCE() {
        vSq vsq = this.Bc;
        if (vsq != null) {
            return vsq.vCE();
        }
        return false;
    }

    public static void IlO(oeT oet, JSONObject jSONObject) {
        if (jSONObject == null || oet == null || !OOq.MY(oet) || !oet.nt()) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("is_new_playable", 1);
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException unused) {
        }
    }

    public void MY(boolean z) {
        lEW lew = this.NV;
        if (lew != null) {
            lew.Cc(z);
        }
    }

    private void IlO(FrameLayout frameLayout) {
        com.bytedance.sdk.component.DmF.vCE vce = new com.bytedance.sdk.component.DmF.vCE(this.MY);
        this.IlO = vce;
        vce.Cc();
        this.IlO.setLayerType(2, null);
        this.IlO.setVisibility(4);
        this.IlO.setBackgroundColor(-16777216);
        this.IlO.setEnabled(true);
        this.IlO.setTag(this.lEW);
        this.IlO.setMaterialMeta(this.EO.Ct());
        this.IlO.setLandingPage(true);
        frameLayout.addView(this.IlO, new FrameLayout.LayoutParams(-1, -1));
        DmF dmF = new DmF(this.MY);
        this.zPa = dmF;
        dmF.IlO(this.EO, this.lEW, this.cl);
        frameLayout.addView(this.zPa, new FrameLayout.LayoutParams(-1, -1));
        if (this.EO.VFH()) {
            NV nv = new NV(this.MY);
            this.vCE = nv;
            nv.MY();
            frameLayout.addView(this.vCE, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    private void IlO(int i) {
        HashMap map = new HashMap();
        map.put("click_scence", 3);
        this.Bc = new vSq(this.MY);
        this.Bc.MY(this.IlO).IlO(this.EO).IlO(com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.IlO(this.EO)).EO(this.EO.ED()).tV(this.EO.KT()).MY(i).Cc(this.EO.tcT()).IlO(this.IlO).MY(this.lEW).IlO(map).IlO(new com.bytedance.sdk.openadsdk.tV.cl(3, this.lEW, this.EO));
    }

    public void EO() {
        lEW lew;
        if (!this.ea.get() || (lew = this.NV) == null) {
            return;
        }
        lew.EO(false);
    }

    public void IlO(boolean z, vCE vce) {
        this.EV = vce;
        this.NV.MY(z);
        com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().MY(this.EO);
        this.IlO.a_(this.DmF);
        lEW lew = this.NV;
        if (lew != null) {
            lew.vCE(com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(this.EO));
            this.NV.lEW(this.DmF);
        }
    }

    public void IlO() {
        boolean z;
        NV nv;
        if (this.ea.getAndSet(true)) {
            return;
        }
        FrameLayout frameLayout = this.Cc;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        if (!this.bWL && (nv = this.vCE) != null) {
            nv.MY(this.EO, this.tV);
            lEW lew = this.NV;
            if (lew != null) {
                lew.oc();
            }
            z = true;
        } else {
            this.NV.EO(true);
            z = false;
        }
        if (this.NV != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("webview_state", this.NV.zLG());
                jSONObject2.put("has_loading", z);
                jSONObject2.put("is_new_playable", 1);
                jSONObject.put("pag_json_data", jSONObject2.toString());
                jSONObject.put("playable_event", "start_show_plb");
            } catch (Throwable unused) {
            }
            com.bytedance.sdk.openadsdk.tV.EO.MY(this.EO, this.lEW, "playable_track", jSONObject);
            this.NV.vCE(com.bytedance.sdk.openadsdk.core.rp.EO.IlO.IlO().IlO(this.EO));
        }
        this.IlO.setVisibility(0);
    }

    public void IlO(final int i, final int i2) {
        lEW lew;
        InterfaceC0016IlO interfaceC0016IlO;
        if (this.bWL) {
            return;
        }
        this.bWL = true;
        if (i == 2) {
            this.hp = true;
            this.NV.IlO(3);
        } else if (i == 1) {
            this.hp = true;
            this.NV.IlO(2);
        } else if (i == 3) {
            this.hp = true;
            this.NV.IlO(4);
        } else if (i == 0) {
            this.NV.IlO(1);
        }
        if (this.hp && (interfaceC0016IlO = this.cL) != null) {
            interfaceC0016IlO.IlO();
        }
        if (this.ea.get() && (lew = this.NV) != null) {
            lew.EO(true);
        }
        NV nv = this.vCE;
        if (nv != null) {
            nv.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.xF.IlO.IlO.7
                @Override // java.lang.Runnable
                public void run() {
                    if (IlO.this.hp) {
                        IlO.this.zPa.setVisibility(0);
                        IlO.this.IlO(true);
                    }
                    IlO.this.vCE.EO();
                    if (IlO.this.ea.get()) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("remove_loading_page_type", i);
                            jSONObject2.put("remove_loading_page_reason", i2);
                            jSONObject2.put("playable_url", IlO.this.DmF);
                            jSONObject2.put("duration", IlO.this.vCE.getDisplayDuration());
                            jSONObject2.put("is_new_playable", 1);
                            jSONObject.put("pag_json_data", jSONObject2.toString());
                            jSONObject.put("playable_event", "remove_loading_page");
                        } catch (Throwable unused) {
                        }
                        com.bytedance.sdk.openadsdk.tV.EO.MY(IlO.this.EO, IlO.this.lEW, "playable_track", jSONObject);
                    }
                }
            });
        }
    }

    public void IlO(boolean z) {
        lEW lew = this.NV;
        if (lew != null) {
            lew.IlO(z);
        }
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.MY.IlO ilO) {
        this.cl = ilO;
        NV nv = this.vCE;
        if (nv != null && nv.getDownloadButton() != null) {
            com.bytedance.sdk.openadsdk.core.Cc.lEW downloadButton = this.vCE.getDownloadButton();
            downloadButton.setOnClickListener(ilO);
            downloadButton.setOnTouchListener(ilO);
        }
        DmF dmF = this.zPa;
        if (dmF != null) {
            dmF.setClickListener(ilO);
        }
    }

    public void IlO(InterfaceC0016IlO interfaceC0016IlO) {
        this.cL = interfaceC0016IlO;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.rp.tV.MY my) {
        vSq vsq = this.Bc;
        if (vsq != null) {
            vsq.IlO(my);
        }
    }
}
