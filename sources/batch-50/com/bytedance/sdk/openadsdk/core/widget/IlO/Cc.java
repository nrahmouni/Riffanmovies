package com.bytedance.sdk.openadsdk.core.widget.IlO;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.core.model.NV;
import com.bytedance.sdk.openadsdk.core.model.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.bytedance.sdk.openadsdk.tV.EV;
import com.bytedance.sdk.openadsdk.utils.vAh;
import com.bytedance.sdk.openadsdk.utils.xF;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Cc extends com.bytedance.sdk.component.DmF.vCE.IlO {
    private static final HashSet<String> AXM;
    public boolean Bc;
    public final String Cc;
    public boolean DmF;
    public final vSq EO;
    private Map<String, Object> EV;
    private final boolean IlO;
    private String MY;
    private NV NV;
    private String bWL;
    private com.bytedance.sdk.openadsdk.core.rp.tV.MY cL;
    private TTCeilingLandingPageActivity.IlO cl;
    private final Stack<String> ea;
    private JSONObject es;
    private com.bytedance.sdk.openadsdk.common.tV hp;
    public boolean lEW;
    private boolean rp;
    public final Context tV;
    public EV vCE;
    private oeT xF;
    private boolean zPa;

    public Cc(Context context, vSq vsq, String str, com.bytedance.sdk.openadsdk.common.tV tVVar, EV ev, boolean z, boolean z2, TTCeilingLandingPageActivity.IlO ilO) {
        this(context, vsq, str, tVVar, ev, z);
        this.zPa = z2;
        this.cl = ilO;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.bytedance.sdk");
        p0.startActivity(p1);
    }

    public static String tV(String str) {
        int iLastIndexOf;
        String strSubstring;
        if (str == null || (iLastIndexOf = str.lastIndexOf(46)) < 0 || iLastIndexOf == str.length() - 1 || (strSubstring = str.substring(iLastIndexOf)) == null || !AXM.contains(strSubstring.toLowerCase(Locale.getDefault()))) {
            return null;
        }
        return "image/".concat(strSubstring);
    }

    public void EO() {
        if (TextUtils.isEmpty(this.MY) || !es.Bc(this.xF) || this.rp) {
            return;
        }
        NV nv = this.NV;
        if (nv != null) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO("click", this.xF, nv, this.MY, true, this.EV, 1);
            this.rp = true;
            return;
        }
        JSONObject jSONObject = this.es;
        if (jSONObject != null) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(this.xF, this.MY, "click", jSONObject);
            this.rp = true;
        }
    }

    public EV MY() {
        return this.vCE;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/IlO/Cc;->onLoadResource(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onResourceLoaded("com.bytedance.sdk", webView, str);
        safedk_Cc_onLoadResource_d25d405916dd72a1f541833b4623972d(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/IlO/Cc;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished("com.bytedance.sdk", webView, str);
        safedk_Cc_onPageFinished_cc4b2498754ddb9051242fe2bcf7b04d(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
    }

    @RequiresApi(api = 21)
    public WebResourceResponse safedk_Cc_shouldInterceptRequest_c9aac0dcf33b5f3dcc4f1a81b6564cce(WebView p0, WebResourceRequest p1) {
        return super.shouldInterceptRequest(p0, p1);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/IlO/Cc;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.bytedance.sdk", webView, webResourceRequest, safedk_Cc_shouldInterceptRequest_c9aac0dcf33b5f3dcc4f1a81b6564cce(webView, webResourceRequest));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/IlO/Cc;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse("com.bytedance.sdk", webView, str, safedk_Cc_shouldInterceptRequest_67b6b22e3dd1c2c498d1725ff977aa3e(webView, str));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/widget/IlO/Cc;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_Cc_shouldOverrideUrlLoading_1e57c54144579d662df4ff3166739570 = safedk_Cc_shouldOverrideUrlLoading_1e57c54144579d662df4ff3166739570(webView, str);
        BrandSafetyUtils.onShouldOverrideUrlLoading("com.bytedance.sdk", webView, str, zSafedk_Cc_shouldOverrideUrlLoading_1e57c54144579d662df4ff3166739570);
        return zSafedk_Cc_shouldOverrideUrlLoading_1e57c54144579d662df4ff3166739570;
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        AXM = hashSet;
        hashSet.add("png");
        hashSet.add("ico");
        hashSet.add("jpg");
        hashSet.add("gif");
        hashSet.add("svg");
        hashSet.add("jpeg");
    }

    private boolean Cc(String str) {
        if (es.lEW(this.xF)) {
            return TextUtils.equals(this.xF.qIK(), str);
        }
        return false;
    }

    public void IlO(NV nv) {
        this.NV = nv;
    }

    public boolean MY(String str) {
        String strIlO;
        if (this.tV == null) {
            return false;
        }
        oeT oet = this.xF;
        String strEO = "";
        if (oet == null || oet.VH() == null) {
            strIlO = "";
        } else {
            strEO = this.xF.VH().EO();
            strIlO = this.xF.VH().IlO();
        }
        if (!com.bytedance.sdk.openadsdk.es.IlO.IlO.EO.IlO()) {
            return com.bytedance.sdk.openadsdk.es.IlO.IlO.IlO.IlO(str, this.tV, this.MY, this.xF, null) || com.bytedance.sdk.openadsdk.es.IlO.IlO.IlO.IlO(this.xF, strEO, this.tV, this.MY, null) || com.bytedance.sdk.openadsdk.es.IlO.IlO.tV.IlO(this.tV, strIlO, strEO, this.MY, this.xF);
        }
        Context context = this.tV;
        oeT oet2 = this.xF;
        return com.bytedance.sdk.openadsdk.es.IlO.IlO.EO.IlO(context, str, oet2, zLG.MY(oet2), null, true) || com.bytedance.sdk.openadsdk.es.IlO.IlO.Cc.IlO(this.xF, strEO, this.tV, this.MY, null) || com.bytedance.sdk.openadsdk.es.IlO.IlO.Cc.IlO(this.tV, strIlO, strEO, this.MY, this.xF);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        if (this.vCE == null || webResourceError == null) {
            return;
        }
        Uri url = webResourceRequest.getUrl();
        String string = url != null ? url.toString() : "";
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        this.vCE.IlO(webView, webResourceError.getErrorCode(), String.valueOf(webResourceError.getDescription()), string, requestHeaders.containsKey("accept") ? requestHeaders.get("accept") : "", webResourceRequest.isForMainFrame());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            try {
                sslErrorHandler.cancel();
            } catch (Throwable unused) {
            }
        }
        if (this.vCE != null) {
            int primaryError = 0;
            String strConcat = "SslError: unknown";
            String url = null;
            if (sslError != null) {
                try {
                    primaryError = sslError.getPrimaryError();
                    strConcat = "SslError: ".concat(String.valueOf(sslError));
                    url = sslError.getUrl();
                } catch (Throwable unused2) {
                }
            }
            String str = url;
            this.vCE.IlO(webView, primaryError, strConcat, str, tV(str), true);
        }
    }

    public void safedk_Cc_onPageFinished_cc4b2498754ddb9051242fe2bcf7b04d(WebView p0, String p1) {
        EV ev = this.vCE;
        if (ev != null) {
            ev.IlO(p0, p1, this.IlO);
        }
        com.bytedance.sdk.openadsdk.common.tV tVVar = this.hp;
        if (tVVar != null) {
            tVVar.MY(p0, p1, this.IlO);
        }
        super.onPageFinished(p0, p1);
    }

    public WebResourceResponse safedk_Cc_shouldInterceptRequest_67b6b22e3dd1c2c498d1725ff977aa3e(WebView p0, String p1) {
        EV ev = this.vCE;
        if (ev != null) {
            ev.MY(p0, p1, this.IlO);
        }
        com.bytedance.sdk.openadsdk.common.tV tVVar = this.hp;
        if (tVVar != null) {
            tVVar.IlO(p0, p1);
        }
        return super.shouldInterceptRequest(p0, p1);
    }

    public boolean safedk_Cc_shouldOverrideUrlLoading_1e57c54144579d662df4ff3166739570(WebView p0, final String p1) {
        Intent uri;
        EV ev = this.vCE;
        if (ev != null) {
            ev.IlO(p1, this.IlO);
        }
        com.bytedance.sdk.openadsdk.common.tV tVVar = this.hp;
        if (tVVar != null) {
            tVVar.IlO(p0, p1, this.IlO);
        }
        if (IlO(p0, p1)) {
            return true;
        }
        oeT oet = this.xF;
        if (oet != null && oet.DmF() == 1 && ((com.bytedance.sdk.openadsdk.es.IlO.IlO.Cc.IlO(p1, this.xF) || com.bytedance.sdk.openadsdk.es.IlO.IlO.Cc.IlO(this.xF, p1)) && com.bytedance.sdk.openadsdk.es.IlO.IlO.Cc.MY(this.xF, this.tV, true))) {
            return true;
        }
        try {
            Uri uri2 = Uri.parse(p1);
            final String lowerCase = uri2.getScheme().toLowerCase();
            if ("bytedance".equals(lowerCase)) {
                xF.IlO(uri2, this.EO);
                return true;
            }
            if (EO(p1)) {
                return true;
            }
            if (!com.bytedance.sdk.component.utils.xF.IlO(p1)) {
                if (es.lEW(this.xF)) {
                    IlO(lowerCase, p1);
                    return true;
                }
                try {
                    if (p1.startsWith("intent:")) {
                        uri = Intent.parseUri(p1, 1);
                    } else if (p1.startsWith("android-app:")) {
                        uri = Intent.parseUri(p1, 2);
                    } else {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(uri2);
                        uri = intent;
                    }
                    uri.addFlags(268435456);
                    com.bytedance.sdk.component.utils.MY.IlO(this.tV, uri, new com.bytedance.sdk.component.utils.MY.MY() { // from class: com.bytedance.sdk.openadsdk.core.widget.IlO.Cc.1
                        public void IlO() {
                            Cc.this.IlO(lowerCase, true, 0, "", p1);
                        }

                        public void IlO(Throwable th) {
                            Cc.this.IlO(lowerCase, false, 2, th.getMessage(), p1);
                        }
                    });
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.IlO("WebChromeClient", "parseUri", th);
                    IlO(lowerCase, false, 1, th.getMessage(), p1);
                }
                com.bytedance.sdk.openadsdk.core.rp.tV.MY my = this.cL;
                if (my != null) {
                    my.EV();
                }
                return true;
            }
        } catch (Throwable unused) {
            vSq vsq = this.EO;
            if (vsq != null && vsq.Cc()) {
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(p0, p1);
    }

    public void IlO(Map<String, Object> map) {
        this.EV = map;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        int iIlO;
        oeT oet;
        super.onPageStarted(webView, str, bitmap);
        oeT oet2 = this.xF;
        if (oet2 != null && oet2.nm() && com.bytedance.sdk.openadsdk.AXM.IlO.IlO("opt_web_index", false)) {
            iIlO = zLG.IlO(webView);
        } else {
            iIlO = -1;
        }
        int i = iIlO;
        EV ev = this.vCE;
        if (ev != null) {
            ev.IlO(webView, str, bitmap, this.IlO, i);
        }
        com.bytedance.sdk.openadsdk.common.tV tVVar = this.hp;
        if (tVVar != null) {
            tVVar.EO(webView, str, this.IlO);
        }
        if (this.IlO && (oet = this.xF) != null && oet.nm() && this.xF.cl().IlO() >= 2) {
            if (!TextUtils.isEmpty(str) && !str.equals(this.bWL)) {
                if (this.ea.contains(str)) {
                    while (!str.equals(this.ea.peek())) {
                        this.ea.pop();
                    }
                } else {
                    this.ea.push(str);
                }
            }
            this.bWL = str;
        }
        if (this.lEW && !this.DmF) {
            this.DmF = true;
            EO.IlO(this.tV).IlO(true).MY(webView.getSettings().getBuiltInZoomControls()).IlO(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        String string;
        boolean z;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (this.vCE != null && webResourceResponse != null) {
            Uri url = webResourceRequest.getUrl();
            String str = "";
            if (url == null) {
                string = "";
            } else {
                string = url.toString();
            }
            Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
            if (requestHeaders.containsKey("accept")) {
                str = requestHeaders.get("accept");
            }
            String str2 = str;
            if (webResourceRequest.isForMainFrame()) {
                z = true;
            } else {
                z = false;
            }
            this.vCE.IlO(webView, webResourceResponse.getStatusCode(), String.valueOf(webResourceResponse.getReasonPhrase()), string, str2, z);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            com.bytedance.sdk.component.adexpress.Cc.Cc.IlO().MY();
        } catch (Exception unused) {
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    public void safedk_Cc_onLoadResource_d25d405916dd72a1f541833b4623972d(WebView p0, String p1) {
        super.onLoadResource(p0, p1);
    }

    public Cc(Context context, vSq vsq, String str, com.bytedance.sdk.openadsdk.common.tV tVVar, EV ev, boolean z) {
        this(context, vsq, str, ev, z);
        this.hp = tVVar;
    }

    public void IlO(JSONObject jSONObject) {
        this.es = jSONObject;
    }

    public void IlO(String str) {
        this.MY = str;
    }

    public Cc(Context context, vSq vsq, String str, EV ev, boolean z) {
        this.Bc = true;
        this.lEW = true;
        this.DmF = false;
        this.tV = context;
        this.EO = vsq;
        this.Cc = str;
        this.vCE = ev;
        this.IlO = z;
        this.ea = new Stack<>();
    }

    public void IlO(oeT oet) {
        this.xF = oet;
    }

    private void IlO(String str, String str2) {
        if ((Cc(str) || "market".equals(str)) && ((this.NV != null || this.es != null) && MY(str2))) {
            EO();
        }
        this.NV = null;
        this.es = null;
    }

    public boolean EO(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if ("play.google.com".equals(uri.getHost())) {
                if (es.lEW(this.xF) && this.es == null && this.NV == null) {
                    return true;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                if (!(this.tV instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                intent.setData(uri);
                intent.setPackage("com.android.vending");
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.tV, intent);
                EO();
                this.es = null;
                this.NV = null;
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private boolean IlO(WebView webView, String str) {
        if (!zLG.tV(this.xF) || this.xF.cl() == null || webView == null) {
            return false;
        }
        int iIlO = this.xF.cl().IlO();
        int size = this.ea.size();
        if (this.zPa) {
            size++;
        }
        if (size + 1 != iIlO) {
            return false;
        }
        vAh.IlO(this.tV, str, this.xF, com.bytedance.sdk.openadsdk.tV.MY.IlO.tV);
        TTCeilingLandingPageActivity.IlO ilO = this.cl;
        if (ilO != null) {
            ilO.IlO();
        }
        return true;
    }

    public void IlO(com.bytedance.sdk.openadsdk.core.rp.tV.MY my) {
        this.cL = my;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO(final String str, final boolean z, final int i, final String str2, final String str3) {
        com.bytedance.sdk.openadsdk.tV.EO.IlO(System.currentTimeMillis(), this.xF, this.MY, "lp_not_http_open", new com.bytedance.sdk.openadsdk.ea.EO.IlO() { // from class: com.bytedance.sdk.openadsdk.core.widget.IlO.Cc.2
            public JSONObject IlO() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("schema", str);
                    jSONObject3.put("jump_url", str3);
                    jSONObject3.put("success", z);
                    jSONObject3.put("error_type", i);
                    jSONObject3.put("error_reason", str2);
                    jSONObject2.put("pag_json_data", jSONObject3.toString());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.oeT.IlO("WebChromeClient", "onLpNotHttpLpOpen", th);
                }
                return jSONObject;
            }
        });
    }
}
