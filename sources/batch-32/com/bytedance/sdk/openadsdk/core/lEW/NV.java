package com.bytedance.sdk.openadsdk.core.lEW;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.vSq;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.Logger;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class NV extends com.bytedance.sdk.openadsdk.core.widget.IlO.Cc {
    public ArrayList<Integer> IlO;
    private final com.bytedance.sdk.openadsdk.core.model.oeT MY;
    private com.bytedance.sdk.component.adexpress.MY.hp NV;

    private WebResourceResponse Cc() {
        InputStream inputStreamOpenRawResource;
        int iDmF = com.bytedance.sdk.openadsdk.core.DmF.MY().DmF();
        if (iDmF == 0) {
            return null;
        }
        Resources resources = com.bytedance.sdk.openadsdk.core.cl.IlO().getResources();
        if (resources != null) {
            try {
                inputStreamOpenRawResource = resources.openRawResource(iDmF);
            } catch (Resources.NotFoundException e) {
                com.bytedance.sdk.component.utils.oeT.EO("ExpressClient", e.toString());
                inputStreamOpenRawResource = null;
            }
        } else {
            inputStreamOpenRawResource = null;
        }
        if (inputStreamOpenRawResource != null) {
            return new WebResourceResponse(com.bytedance.sdk.component.adexpress.tV.DmF.IlO.tV.IlO(), "UTF-8", inputStreamOpenRawResource);
        }
        return null;
    }

    public int IlO() {
        for (Integer num : this.IlO) {
            if (num.intValue() == 3 || num.intValue() == 2 || num.intValue() == -1) {
                return num.intValue();
            }
        }
        return TextUtils.isEmpty(tV()) ? -1 : 1;
    }

    @Override // com.bytedance.sdk.component.DmF.vCE.IlO, android.webkit.WebViewClient
    public void onLoadResource(WebView view, String url) {
        super.onLoadResource(view, url);
        CreativeInfoManager.onResourceLoaded("com.bytedance.sdk", view, url);
    }

    @Override // com.bytedance.sdk.component.DmF.vCE.IlO, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/lEW/NV;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        CreativeInfoManager.onWebViewPageFinished("com.bytedance.sdk", webView, str);
        safedk_NV_onPageFinished_2dbe1991c47663872c1d6c64b5190651(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        ((com.bytedance.sdk.openadsdk.core.widget.IlO.Cc) this).lEW = false;
        super.onPageStarted(webView, str, bitmap);
    }

    public void safedk_NV_onPageFinished_2dbe1991c47663872c1d6c64b5190651(WebView p0, String p1) {
        ((com.bytedance.sdk.openadsdk.core.widget.IlO.Cc) this).Bc = false;
        super.onPageFinished(p0, p1);
    }

    @TargetApi(21)
    public WebResourceResponse safedk_NV_shouldInterceptRequest_a55435b1949537ce35cf625b6b16e22e(WebView p0, WebResourceRequest p1) {
        try {
            return shouldInterceptRequest(p0, p1.getUrl().toString());
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(p0, p1);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.bytedance.sdk.component.DmF.vCE.IlO, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/lEW/NV;->shouldInterceptRequest(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponseWithHeaders("com.bytedance.sdk", webView, webResourceRequest, safedk_NV_shouldInterceptRequest_a55435b1949537ce35cf625b6b16e22e(webView, webResourceRequest));
    }

    @Override // com.bytedance.sdk.component.DmF.vCE.IlO, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        Logger.d("Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/core/lEW/NV;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
        return CreativeInfoManager.onWebViewResponse("com.bytedance.sdk", webView, str, safedk_NV_shouldInterceptRequest_11ee553025ebd26c16cf1ea438f98d6a(webView, str));
    }

    private String tV() {
        com.bytedance.sdk.openadsdk.core.model.oeT oet = this.MY;
        if (oet == null) {
            return null;
        }
        if (oet.uvo() != null) {
            return this.MY.uvo().hp();
        }
        if (this.MY.Ea() != null) {
            return "v3";
        }
        return null;
    }

    public NV(Context context, vSq vsq, com.bytedance.sdk.openadsdk.core.model.oeT oet, com.bytedance.sdk.openadsdk.tV.EV ev, com.bytedance.sdk.component.adexpress.MY.hp hpVar) {
        super(context, vsq, oet.ED(), ev, false);
        this.IlO = new ArrayList<>();
        this.MY = oet;
        this.NV = hpVar;
    }

    public WebResourceResponse safedk_NV_shouldInterceptRequest_11ee553025ebd26c16cf1ea438f98d6a(WebView p0, String p1) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.adexpress.IlO.MY.IlO IlO = IlO(p0, p1);
            IlO(jCurrentTimeMillis, System.currentTimeMillis(), p1, (IlO == null || IlO.IlO() == null) ? 2 : 1);
            if (IlO != null && IlO.MY() != 5) {
                IlO.MY();
                this.IlO.add(Integer.valueOf(IlO.MY()));
            }
            if (IlO != null && IlO.IlO() != null) {
                return IlO.IlO();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(p0, p1);
    }

    private WebResourceResponse Cc(String str) {
        InputStream inputStreamIlO;
        if (TextUtils.isEmpty(str) || (inputStreamIlO = com.bytedance.sdk.openadsdk.core.tV.IlO.IlO().IlO(str)) == null) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("audio/*", "UTF-8", inputStreamIlO);
        IlO(webResourceResponse);
        return webResourceResponse;
    }

    private com.bytedance.sdk.component.adexpress.IlO.MY.IlO IlO(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.model.zPa zpa = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.equals("local://pag_open_icon_id") && !str.equals(com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.IlO)) {
            com.bytedance.sdk.openadsdk.core.model.oeT.IlO ilOUvo = this.MY.uvo();
            if (ilOUvo != null && !TextUtils.isEmpty(str) && str.equals(ilOUvo.tV())) {
                com.bytedance.sdk.component.adexpress.IlO.MY.IlO ilO = new com.bytedance.sdk.component.adexpress.IlO.MY.IlO();
                ilO.IlO(5);
                WebResourceResponse webResourceResponseCc = Cc(str);
                ilO.IlO(webResourceResponseCc);
                com.bytedance.sdk.openadsdk.core.tV.IlO.IlO().IlO(webResourceResponseCc != null);
                return ilO;
            }
            com.bytedance.sdk.component.adexpress.tV.DmF.IlO IlO = com.bytedance.sdk.component.adexpress.tV.DmF.IlO(str);
            if (IlO != com.bytedance.sdk.component.adexpress.tV.DmF.IlO.tV) {
                for (com.bytedance.sdk.openadsdk.core.model.zPa zpa2 : this.MY.Hg()) {
                    if (!TextUtils.isEmpty(zpa2.IlO()) && !TextUtils.isEmpty(str)) {
                        String strIlO = zpa2.IlO();
                        if (strIlO.startsWith("https")) {
                            strIlO = strIlO.replaceFirst("https", "http");
                        }
                        if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(strIlO)) {
                            zpa = zpa2;
                            break;
                        }
                    }
                }
            }
            if (IlO != com.bytedance.sdk.component.adexpress.tV.DmF.IlO.tV && zpa == null) {
                return com.bytedance.sdk.component.adexpress.IlO.MY.MY.IlO(str, IlO, "", tV());
            }
            com.bytedance.sdk.component.adexpress.IlO.MY.IlO ilO2 = new com.bytedance.sdk.component.adexpress.IlO.MY.IlO();
            ilO2.IlO(5);
            ilO2.IlO(IlO(str, com.bytedance.sdk.openadsdk.core.lEW.IlO.MY.IlO(this.MY, str)));
            return ilO2;
        }
        com.bytedance.sdk.component.adexpress.IlO.MY.IlO ilO3 = new com.bytedance.sdk.component.adexpress.IlO.MY.IlO();
        ilO3.IlO(5);
        ilO3.IlO(Cc());
        return ilO3;
    }

    private WebResourceResponse IlO(String str, String str2) {
        Throwable th;
        WebResourceResponse webResourceResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            InputStream inputStreamIlO = com.bytedance.sdk.openadsdk.DmF.tV.IlO(str, str2);
            if (inputStreamIlO == null) {
                return null;
            }
            WebResourceResponse webResourceResponse2 = new WebResourceResponse(com.bytedance.sdk.component.adexpress.tV.DmF.IlO.tV.IlO(), "utf-8", inputStreamIlO);
            try {
                IlO(webResourceResponse2);
                return webResourceResponse2;
            } catch (Throwable th2) {
                th = th2;
                webResourceResponse = webResourceResponse2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        com.bytedance.sdk.component.utils.oeT.IlO("ExpressClient", "get image WebResourceResponse error", th);
        return webResourceResponse;
    }

    private void IlO(long j, long j2, String str, int i) {
        com.bytedance.sdk.openadsdk.tV.EV ev = ((com.bytedance.sdk.openadsdk.core.widget.IlO.Cc) this).vCE;
        if (ev == null || ev.MY() == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.tV.DmF.IlO IlO = com.bytedance.sdk.component.adexpress.tV.DmF.IlO(str);
        if (IlO == com.bytedance.sdk.component.adexpress.tV.DmF.IlO.IlO) {
            ((com.bytedance.sdk.openadsdk.core.widget.IlO.Cc) this).vCE.MY().IlO(str, j, j2, i);
        } else if (IlO == com.bytedance.sdk.component.adexpress.tV.DmF.IlO.EO) {
            ((com.bytedance.sdk.openadsdk.core.widget.IlO.Cc) this).vCE.MY().MY(str, j, j2, i);
        }
    }

    private void IlO(WebResourceResponse webResourceResponse) {
        if (webResourceResponse == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("Access-Control-Allow-Origin", "*");
        webResourceResponse.setResponseHeaders(map);
    }
}
