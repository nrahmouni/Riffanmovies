package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.i;

/* JADX INFO: compiled from: VungleError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class WebViewRenderingProcessGone extends VungleError {
    public WebViewRenderingProcessGone() {
        this(null, 1, null);
    }

    public /* synthetic */ WebViewRenderingProcessGone(String str, int i, i iVar) {
        this((i & 1) != 0 ? null : str);
    }

    public WebViewRenderingProcessGone(String str) {
        super(Sdk.SDKError.Reason.WEBVIEW_ERROR, "WebRenderingProcessGone: " + str, null);
    }
}
