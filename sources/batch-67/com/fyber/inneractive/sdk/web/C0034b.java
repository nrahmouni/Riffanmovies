package com.fyber.inneractive.sdk.web;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.web.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C0034b extends j0 {
    public final com.fyber.inneractive.sdk.flow.endcard.q N;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.fyber.inneractive.sdk.web.AbstractC0041i
    public final boolean a(String str, com.fyber.inneractive.sdk.util.g0 g0Var) {
        String str2;
        if (str != null) {
            Locale locale = Locale.US;
            if (str.toLowerCase(locale).startsWith("fmpendcard://".toLowerCase(locale))) {
                com.fyber.inneractive.sdk.flow.endcard.q qVar = this.N;
                if (qVar != null) {
                    InterfaceC0039g interfaceC0039g = this.f;
                    k0 k0Var = this.g;
                    Uri uri = Uri.parse(str);
                    String authority = uri != null ? uri.getAuthority() : null;
                    if (!TextUtils.isEmpty(authority)) {
                        authority.getClass();
                        switch (authority) {
                            case "success":
                                String queryParameter = uri.getQueryParameter("version");
                                if (!TextUtils.isEmpty(queryParameter)) {
                                    qVar.c = queryParameter;
                                }
                                InterfaceC0039g interfaceC0039g2 = this.f;
                                if (interfaceC0039g2 != null) {
                                    interfaceC0039g2.a(this);
                                    break;
                                }
                                break;
                            case "failure":
                                String queryParameter2 = uri.getQueryParameter("version");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    qVar.c = queryParameter2;
                                }
                                String queryParameter3 = uri.getQueryParameter("error");
                                if (interfaceC0039g != null) {
                                    InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.i.COULD_NOT_LOAD_FMP_ENDCARD_TO_WEBVIEW);
                                    if (!TextUtils.isEmpty(queryParameter3)) {
                                        inneractiveInfrastructureError.setCause(new Exception(queryParameter3));
                                    }
                                    interfaceC0039g.a(inneractiveInfrastructureError);
                                    break;
                                }
                                break;
                            case "click":
                                if (k0Var != null) {
                                    com.fyber.inneractive.sdk.model.vast.b bVar = qVar.b;
                                    com.fyber.inneractive.sdk.flow.endcard.j jVar = bVar.o;
                                    if (jVar != null) {
                                        com.fyber.inneractive.sdk.flow.endcard.b bVarA = jVar.b.a();
                                        str2 = jVar.a.e.b;
                                        com.fyber.inneractive.sdk.flow.endcard.c cVar = (com.fyber.inneractive.sdk.flow.endcard.c) jVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Other);
                                        if (cVar == null && (cVar = (com.fyber.inneractive.sdk.flow.endcard.c) jVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Html)) == null && (cVar = (com.fyber.inneractive.sdk.flow.endcard.c) jVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Iframe)) == null) {
                                            cVar = (com.fyber.inneractive.sdk.flow.endcard.c) jVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Static);
                                        }
                                        if (bVarA != null && bVarA.i() && cVar != null) {
                                            String str3 = cVar.g.g;
                                            if (!TextUtils.isEmpty(str3)) {
                                                str2 = str3;
                                            }
                                        }
                                    } else {
                                        str2 = bVar.b;
                                    }
                                    k0Var.a(str2, g0Var);
                                    break;
                                }
                                break;
                        }
                    } else if (interfaceC0039g != null) {
                        InneractiveInfrastructureError inneractiveInfrastructureError2 = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.i.COULD_NOT_LOAD_FMP_ENDCARD_TO_WEBVIEW);
                        if (!TextUtils.isEmpty("empty type")) {
                            inneractiveInfrastructureError2.setCause(new Exception("empty type"));
                        }
                        interfaceC0039g.a(inneractiveInfrastructureError2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0044l
    public final void b() {
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0044l
    public final void c() {
    }

    @Override // com.fyber.inneractive.sdk.web.AbstractC0041i
    public final com.fyber.inneractive.sdk.measurement.tracker.f f() {
        return null;
    }

    public C0034b(com.fyber.inneractive.sdk.flow.endcard.q qVar, boolean z) {
        super(z, C.INTERSTITIAL, null);
        this.N = qVar;
    }

    @Override // com.fyber.inneractive.sdk.web.AbstractC0041i, com.fyber.inneractive.sdk.web.InterfaceC0042j
    public final void d() {
        if (this.N == null || this.f == null) {
            return;
        }
        this.f.a(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.i.WEBVIEW_FMP_ENDCARD_ERROR));
    }

    @Override // com.fyber.inneractive.sdk.web.AbstractC0041i, com.fyber.inneractive.sdk.web.InterfaceC0042j
    public final void a(WebView webView) {
        String string;
        if (webView == null || this.N == null) {
            return;
        }
        webView.setLongClickable(false);
        webView.setOnLongClickListener(new com.fyber.inneractive.sdk.util.O());
        com.fyber.inneractive.sdk.flow.endcard.q qVar = this.N;
        com.fyber.inneractive.sdk.flow.endcard.p pVar = (com.fyber.inneractive.sdk.flow.endcard.p) qVar.d.f();
        pVar.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            com.fyber.inneractive.sdk.util.c0.a(jSONObject, "name", pVar.i);
            JSONArray jSONArray = new JSONArray();
            String str = pVar.j;
            if (!TextUtils.isEmpty(str)) {
                jSONArray.put(str);
            }
            com.fyber.inneractive.sdk.util.c0.a(jSONObject, "icons", jSONArray);
            string = jSONObject.toString();
        } catch (Exception e) {
            IAlog.a("%s FMP End-Card JSON error: %s", e, new Object[]{((com.fyber.inneractive.sdk.flow.endcard.a) pVar).a, e.getMessage()});
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            IAlog.f("%s FMP End-Card JSON required", new Object[]{qVar.a});
            return;
        }
        com.fyber.inneractive.sdk.util.P.a(webView, "loadAssets(" + string + ");");
    }

    @Override // com.fyber.inneractive.sdk.web.AbstractC0041i, com.fyber.inneractive.sdk.web.InterfaceC0042j
    public final void a() {
        super.a();
        if (this.f != null) {
            this.f.a(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.i.WEBVIEW_FMP_ENDCARD_ERROR, new WebViewRendererProcessHasGoneError()));
        }
    }
}
