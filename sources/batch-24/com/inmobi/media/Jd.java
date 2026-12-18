package com.inmobi.media;

import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class Jd {
    public static boolean a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail, String str) {
        wh.p.g(webView, "view");
        wh.p.g(str, "source");
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        Map mapM = kotlin.collections.a.m(new Pair[]{ih.i.a("source", str), ih.i.a("isCrashed", Boolean.valueOf(renderProcessGoneDetail != null ? renderProcessGoneDetail.didCrash() : false))});
        ic icVar = ic.a;
        ic.b("WebViewRenderProcessGoneEvent", mapM, mc.a);
        webView.destroy();
        return true;
    }
}
