package com.unity3d.ads.adplayer;

import android.view.InputEvent;
import ih.s;
import ki.q;
import mh.c;

/* JADX INFO: compiled from: WebViewContainer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public interface WebViewContainer {
    Object addJavascriptInterface(WebViewBridge webViewBridge, String str, c<? super s> cVar);

    Object destroy(c<? super s> cVar);

    Object evaluateJavascript(String str, c<? super s> cVar);

    q<InputEvent> getLastInputEvent();

    Object loadUrl(String str, c<? super s> cVar);
}
