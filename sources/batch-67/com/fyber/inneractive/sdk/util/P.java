package com.fyber.inneractive.sdk.util;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.web.C0045m;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class P {
    public static void a(C0045m c0045m, String str, ValueCallback valueCallback) {
        c0045m.evaluateJavascript(str, valueCallback);
    }

    public static void a(WebView webView, String str) {
        webView.evaluateJavascript(str, null);
    }
}
