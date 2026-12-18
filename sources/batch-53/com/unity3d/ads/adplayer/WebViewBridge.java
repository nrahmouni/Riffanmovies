package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.model.WebViewEvent;
import ih.s;
import ki.l;
import mh.c;

/* JADX INFO: compiled from: WebViewBridge.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface WebViewBridge {
    l<Invocation> getOnInvocation();

    void handleCallback(String str, String str2, String str3);

    void handleInvocation(String str);

    Object request(String str, String str2, Object[] objArr, c<? super Object[]> cVar);

    Object sendEvent(WebViewEvent webViewEvent, c<? super s> cVar);
}
