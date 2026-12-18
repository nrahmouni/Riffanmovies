package com.bytedance.sdk.openadsdk.hp;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.DmF.vCE;
import com.bytedance.sdk.openadsdk.Bc.MY;
import com.bytedance.sdk.openadsdk.core.ea;
import com.bytedance.sdk.openadsdk.core.model.cl;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.model.wPn;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.bytedance.sdk.openadsdk.core.widget.IlO.Cc;
import com.bytedance.sdk.openadsdk.core.widget.IlO.EO;
import com.bytedance.sdk.openadsdk.core.widget.IlO.tV;
import com.bytedance.sdk.openadsdk.tV.EV;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.mmj;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class IlO {
    private static int EO = 2;
    private static volatile IlO IlO = null;
    private static long tV = 3600000;
    private LinkedHashMap<Integer, SoftReference<vCE>> Cc;
    private final Handler MY;

    public static boolean EO(oeT oet) {
        return es.vCE(oet) || es.MY(oet) || es.EO(oet);
    }

    public IlO() {
        EO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("pre_render_count", 2);
        long jIlO = com.bytedance.sdk.openadsdk.AXM.IlO.IlO("pre_render_duration", 3600000);
        tV = jIlO;
        if (EO <= 0) {
            EO = 2;
        }
        if (jIlO <= 0) {
            tV = 3600000L;
        }
        this.Cc = new LinkedHashMap<>();
        this.MY = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.hp.IlO.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(@NonNull Message message) {
                SoftReference softReference;
                int i = message.what;
                if (IlO.this.Cc == null || (softReference = (SoftReference) IlO.this.Cc.get(Integer.valueOf(i))) == null) {
                    return false;
                }
                vCE vce = (vCE) softReference.get();
                IlO.this.IlO(i, 2, new wPn(), vce == null ? "" : vce.getTag());
                return false;
            }
        });
    }

    public vCE MY(oeT oet) {
        if (oet == null || TextUtils.isEmpty(oet.pFe())) {
            return null;
        }
        String strPFe = oet.pFe();
        if (TextUtils.isEmpty(strPFe)) {
            return null;
        }
        int iHashCode = strPFe.hashCode();
        SoftReference<vCE> softReference = this.Cc.get(Integer.valueOf(iHashCode));
        if (softReference == null || softReference.get() == null) {
            return null;
        }
        vCE vce = softReference.get();
        IlO(oet, vce.getTag(), Double.valueOf((System.currentTimeMillis() / 1000) - oet.ZUt()).floatValue(), "web_use_pre_render");
        IlO(iHashCode, 3, oet, vce.getTag());
        return vce;
    }

    public static IlO IlO() {
        if (IlO == null) {
            synchronized (IlO.class) {
                if (IlO == null) {
                    IlO = new IlO();
                }
            }
        }
        return IlO;
    }

    public void IlO(final oeT oet) {
        final String str;
        if (oet == null || !EO(oet)) {
            return;
        }
        cl clVarZPa = oet.zPa();
        if (clVarZPa == null) {
            clVarZPa = new cl();
        }
        oet.CuC();
        if (oet.CuC()) {
            String strPFe = oet.pFe();
            if (TextUtils.isEmpty(strPFe)) {
                return;
            }
            final int iHashCode = strPFe.hashCode();
            if (es.MY(oet)) {
                str = "landingpage_split_screen";
            } else if (es.tV(oet)) {
                str = "landingpage_direct";
            } else {
                str = es.EO(oet) ? "landingpage_split_ceiling" : "";
            }
            LinkedHashMap<Integer, SoftReference<vCE>> linkedHashMap = this.Cc;
            if (linkedHashMap == null || !linkedHashMap.containsKey(Integer.valueOf(iHashCode))) {
                HashMap map = new HashMap();
                map.put(oet.tU(), oet);
                if (clVarZPa.MY() == 2) {
                    MY.IlO().IlO(map, new MY.IlO() { // from class: com.bytedance.sdk.openadsdk.hp.IlO.2
                        public void IlO() {
                            IlO.this.IlO(iHashCode, oet, str, true);
                        }
                    }, true);
                    return;
                }
                if (clVarZPa.MY() == 1) {
                    MY.IlO().IlO(map, null, true);
                    IlO(iHashCode, oet, str, true);
                } else if (clVarZPa.MY() == 0) {
                    IlO(iHashCode, oet, str, false);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final int i, final oeT oet, final String str, final boolean z) {
        mmj.IlO(new Runnable() { // from class: com.bytedance.sdk.openadsdk.hp.IlO.3
            private Cc IlO(@NonNull final vCE vce, EV ev) {
                Cc cc = new Cc(com.bytedance.sdk.openadsdk.core.cl.IlO(), null, oet.ED(), ev, true) { // from class: com.bytedance.sdk.openadsdk.hp.IlO.3.3
                    @Override // android.webkit.WebViewClient
                    public void onLoadResource(WebView view, String url) {
                        super.onLoadResource(view, url);
                        CreativeInfoManager.onResourceLoaded("com.bytedance.sdk", view, url);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onPageFinished(WebView webView, String str2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/hp/IlO$3$3;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                        CreativeInfoManager.onWebViewPageFinished("com.bytedance.sdk", webView, str2);
                        safedk_IlO$3$3_onPageFinished_ed6ebb0354dbdb36134f6daba3e11276(webView, str2);
                    }

                    @Override // android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest webResourceRequest) {
                        return CreativeInfoManager.onWebViewResponseWithHeaders("com.bytedance.sdk", view, webResourceRequest, super.shouldInterceptRequest(view, webResourceRequest));
                    }

                    @Override // android.webkit.WebViewClient
                    public WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/hp/IlO$3$3;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
                        return CreativeInfoManager.onWebViewResponse("com.bytedance.sdk", webView, str2, safedk_IlO$3$3_shouldInterceptRequest_db3348edc659855240796a7dddd39a2d(webView, str2));
                    }

                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/hp/IlO$3$3;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
                        boolean zSafedk_IlO$3$3_shouldOverrideUrlLoading_222097b7e549990d52872ead80b2c423 = safedk_IlO$3$3_shouldOverrideUrlLoading_222097b7e549990d52872ead80b2c423(webView, str2);
                        BrandSafetyUtils.onShouldOverrideUrlLoading("com.bytedance.sdk", webView, str2, zSafedk_IlO$3$3_shouldOverrideUrlLoading_222097b7e549990d52872ead80b2c423);
                        return zSafedk_IlO$3$3_shouldOverrideUrlLoading_222097b7e549990d52872ead80b2c423;
                    }

                    @Override // android.webkit.WebViewClient
                    public void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                        vCE vce2 = vce;
                        if (vce2 != null) {
                            vce2.setPreStart(true);
                        }
                        super.onPageStarted(webView, str2, bitmap);
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        if (sslErrorHandler != null) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            IlO.this.IlO(i, 4, oet, str);
                        }
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    }

                    public void safedk_IlO$3$3_onPageFinished_ed6ebb0354dbdb36134f6daba3e11276(WebView p0, String p1) {
                        vCE vce2 = vce;
                        if (vce2 != null) {
                            vce2.setPreFinish(true);
                        }
                        super.onPageFinished(p0, p1);
                    }

                    public WebResourceResponse safedk_IlO$3$3_shouldInterceptRequest_db3348edc659855240796a7dddd39a2d(WebView p0, String p1) {
                        try {
                            if (!z) {
                                return super.shouldInterceptRequest(p0, p1);
                            }
                            vCE vce2 = vce;
                            if (vce2 != null) {
                                vce2.IlO++;
                            }
                            WebResourceResponseModel webResourceResponseModelIlO = MY.IlO().IlO(MY.IlO().MY(), oet.tU(), p1);
                            if (webResourceResponseModelIlO != null && webResourceResponseModelIlO.getWebResourceResponse() != null) {
                                vCE vce3 = vce;
                                if (vce3 != null) {
                                    vce3.MY++;
                                }
                                return webResourceResponseModelIlO.getWebResourceResponse();
                            }
                            if (vce != null && webResourceResponseModelIlO != null && webResourceResponseModelIlO.getMsg() == 2) {
                                vce.EO++;
                            }
                            return super.shouldInterceptRequest(p0, p1);
                        } catch (Throwable unused) {
                            return super.shouldInterceptRequest(p0, p1);
                        }
                    }

                    @Override // android.webkit.WebViewClient
                    public void onReceivedError(WebView webView, int i2, String str2, String str3) {
                        boolean z2;
                        String strTV = Cc.tV(str3);
                        boolean z3 = true;
                        if (strTV != null && strTV.startsWith("image")) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (strTV == null || !strTV.startsWith("mp4")) {
                            z3 = false;
                        }
                        if (!z2 && !z3 && !vce.EO()) {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            IlO.this.IlO(i, 4, oet, str);
                        }
                        super.onReceivedError(webView, i2, str2, str3);
                    }

                    public boolean safedk_IlO$3$3_shouldOverrideUrlLoading_222097b7e549990d52872ead80b2c423(WebView p0, String p1) {
                        return super.shouldOverrideUrlLoading(p0, p1);
                    }
                };
                cc.IlO(oet);
                cc.IlO(str);
                return cc;
            }

            /* JADX WARN: Code duplicated, block: B:30:0x00d0 */
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.utils.IlO ilOCc;
                Activity activityMY;
                if (IlO.this.Cc != null && IlO.this.Cc.size() >= IlO.EO) {
                    Map.Entry entry = (Map.Entry) IlO.this.Cc.entrySet().iterator().next();
                    SoftReference softReference = (SoftReference) entry.getValue();
                    if (softReference != null) {
                        vCE vce = (vCE) softReference.get();
                        IlO.this.IlO(((Integer) entry.getKey()).intValue(), 1, oet, vce == null ? "" : vce.getTag());
                    }
                }
                if (IlO.this.MY != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    IlO.this.MY.sendMessageDelayed(messageObtain, IlO.tV);
                }
                SoftReference softReference2 = new SoftReference(new vCE(com.bytedance.sdk.openadsdk.core.cl.IlO(), false));
                final vCE vce2 = (vCE) softReference2.get();
                if (vce2 == null) {
                    return;
                }
                vSq vsq = null;
                vce2.setLayerType(2, null);
                BS.IlO(vce2, 4);
                vce2.setTag(str);
                vce2.setLandingPage(true);
                cl clVarZPa = oet.zPa();
                int iIlO = clVarZPa != null ? clVarZPa.IlO() : 3;
                if (iIlO == 2) {
                    int iEO = BS.EO(com.bytedance.sdk.openadsdk.core.cl.IlO());
                    int iCc = BS.Cc(com.bytedance.sdk.openadsdk.core.cl.IlO());
                    int iBES = oet.BES();
                    if (iBES == 1) {
                        if (iEO >= iCc) {
                            vce2.layout(0, 0, iCc, iEO);
                        } else {
                            vce2.layout(0, 0, iEO, iCc);
                        }
                    } else if (iBES == 2) {
                        if (iEO < iCc) {
                            vce2.layout(0, 0, iCc, iEO);
                        } else {
                            vce2.layout(0, 0, iEO, iCc);
                        }
                    }
                } else if (iIlO == 1 && (ilOCc = ea.IlO().Cc()) != null && (activityMY = ilOCc.MY()) != null) {
                    final int iHashCode = activityMY.hashCode();
                    ilOCc.IlO(new com.bytedance.sdk.component.adexpress.IlO() { // from class: com.bytedance.sdk.openadsdk.hp.IlO.3.1
                        @Override // com.bytedance.sdk.component.adexpress.IlO
                        public void IlO(Activity activity) {
                            int i2 = iHashCode;
                            if (i2 == 0 || activity == null || i2 != activity.hashCode() || vce2.EO()) {
                                return;
                            }
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            IlO.this.IlO(i, 5, oet, str);
                        }
                    });
                    FrameLayout frameLayout = (FrameLayout) activityMY.findViewById(R.id.content);
                    if (frameLayout != null) {
                        frameLayout.addView(vce2);
                    }
                }
                int iIlO2 = MY.IlO().IlO(MY.IlO().MY(), oet.tU());
                EV ev = new EV(oet, vce2.getWebView());
                ev.IlO(iIlO2 > 0 ? 2 : 0);
                ev.IlO(true);
                ev.MY(true);
                vce2.setWebViewClient(IlO(vce2, ev));
                vce2.setWebChromeClient(new tV(vsq, ev) { // from class: com.bytedance.sdk.openadsdk.hp.IlO.3.2
                    @Override // android.webkit.WebChromeClient
                    public void onProgressChanged(WebView webView, int i2) {
                        super.onProgressChanged(webView, i2);
                        if (i2 == 100) {
                            vce2.setPreProgressHundred(true);
                        }
                    }
                });
                IlO.this.IlO(vce2, oet.pFe());
                IlO.IlO(oet, str, Double.valueOf((System.currentTimeMillis() / 1000) - oet.ZUt()).floatValue(), "web_start_pre_render");
                if (IlO.this.Cc != null) {
                    IlO.this.Cc.put(Integer.valueOf(i), softReference2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(int i, int i2, oeT oet, String str) {
        LinkedHashMap<Integer, SoftReference<vCE>> linkedHashMap = this.Cc;
        if (linkedHashMap != null && linkedHashMap.containsKey(Integer.valueOf(i))) {
            this.Cc.remove(Integer.valueOf(i));
        }
        Handler handler = this.MY;
        if (handler != null) {
            handler.removeMessages(i);
        }
        IlO(oet, str, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(vCE vce, String str) {
        if (vce == null) {
            return;
        }
        EO.IlO(com.bytedance.sdk.openadsdk.core.cl.IlO()).IlO(false).MY(false).IlO(vce.getWebView());
        vce.setMixedContentMode(0);
        com.bytedance.sdk.openadsdk.utils.oeT.IlO(vce, str);
    }

    public static void IlO(oeT oet, String str, final float f, String str2) {
        com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), oet, str, str2, new com.bytedance.sdk.openadsdk.ea.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.hp.IlO.4
            public JSONObject IlO() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", f);
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void IlO(oeT oet, final String str, final int i) {
        com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), oet, str, "web_delete_pre_render", new com.bytedance.sdk.openadsdk.ea.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.hp.IlO.5
            public JSONObject IlO() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("reason", i);
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                jSONObject2.toString();
                return jSONObject;
            }
        });
    }
}
