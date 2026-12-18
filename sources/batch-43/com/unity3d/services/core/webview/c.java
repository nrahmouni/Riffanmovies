package com.unity3d.services.core.webview;

import android.webkit.ValueCallback;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ WebView a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ValueCallback c;

    public /* synthetic */ c(WebView webView, String str, ValueCallback valueCallback) {
        this.a = webView;
        this.b = str;
        this.c = valueCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView.b(this.a, this.b, this.c);
    }
}
