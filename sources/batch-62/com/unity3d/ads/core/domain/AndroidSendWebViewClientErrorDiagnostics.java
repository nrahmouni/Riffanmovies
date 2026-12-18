package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.model.WebViewClientError;
import ih.i;
import java.util.List;
import java.util.Map;
import jh.k0;
import kotlin.Pair;
import wh.p;

/* JADX INFO: compiled from: AndroidSendWebViewClientErrorDiagnostics.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class AndroidSendWebViewClientErrorDiagnostics implements SendWebViewClientErrorDiagnostics {
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public AndroidSendWebViewClientErrorDiagnostics(SendDiagnosticEvent sendDiagnosticEvent) {
        p.g(sendDiagnosticEvent, "sendDiagnosticEvent");
        this.sendDiagnosticEvent = sendDiagnosticEvent;
    }

    public void invoke(List<WebViewClientError> list) {
        p.g(list, "errors");
        for (WebViewClientError webViewClientError : list) {
            String url = webViewClientError.getUrl();
            Map mapF = !(url == null || url.length() == 0) ? k0.f(i.a("webview_url", webViewClientError.getUrl())) : null;
            Map mapM = kotlin.collections.a.m(new Pair[]{i.a("reason", Integer.valueOf(webViewClientError.getReason().getCode()))});
            if (webViewClientError.getStatusCode() != null) {
                mapM.put("webview_error_code", webViewClientError.getStatusCode());
            }
            SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "webview_error", null, mapF, mapM, null, null, 50, null);
        }
    }
}
