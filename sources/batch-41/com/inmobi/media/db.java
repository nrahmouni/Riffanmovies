package com.inmobi.media;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class db extends WebViewRenderProcessClient {
    public final f5 a;
    public final fb b;

    @Override // android.webkit.WebViewRenderProcessClient
    public final void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        wh.p.g(webView, "view");
        f5 f5Var = this.a;
        if (f5Var != null) {
            ((g5) f5Var).a("RenderViewRenderProcessClient", "onRenderProcessResponsive " + webView + ' ' + webViewRenderProcess);
        }
        fb fbVar = this.b;
        if (fbVar != null) {
            Map mapA = fbVar.a();
            mapA.put("creativeId", fbVar.a.f);
            int i = fbVar.d + 1;
            fbVar.d = i;
            mapA.put("count", Integer.valueOf(i));
            ic icVar = ic.a;
            ic.b("RenderProcessResponsive", mapA, mc.SDK);
        }
    }

    @Override // android.webkit.WebViewRenderProcessClient
    public final void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        wh.p.g(webView, "view");
        f5 f5Var = this.a;
        if (f5Var != null) {
            ((g5) f5Var).a("RenderViewRenderProcessClient", "onRenderProcessUnresponsive " + webView + ' ' + webViewRenderProcess);
        }
        fb fbVar = this.b;
        if (fbVar != null) {
            Map mapA = fbVar.a();
            mapA.put("creativeId", fbVar.a.f);
            int i = fbVar.c + 1;
            fbVar.c = i;
            mapA.put("count", Integer.valueOf(i));
            ic icVar = ic.a;
            ic.b("RenderProcessUnResponsive", mapA, mc.SDK);
        }
    }

    public db(f5 f5Var, fb fbVar) {
        this.a = f5Var;
        this.b = fbVar;
    }
}
