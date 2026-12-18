package com.unity3d.services.core.webview;

import android.net.Uri;
import androidx.webkit.JavaScriptReplyProxy;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebViewCompat;
import com.unity3d.services.core.webview.bridge.WebViewBridgeInterface;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class a implements WebViewCompat.WebMessageListener {
    public final /* synthetic */ WebViewBridgeInterface a;

    public /* synthetic */ a(WebViewBridgeInterface webViewBridgeInterface) {
        this.a = webViewBridgeInterface;
    }

    public final void onPostMessage(android.webkit.WebView webView, WebMessageCompat webMessageCompat, Uri uri, boolean z, JavaScriptReplyProxy javaScriptReplyProxy) {
        this.a.onHandleInvocation(webView, webMessageCompat, uri, z, javaScriptReplyProxy);
    }
}
