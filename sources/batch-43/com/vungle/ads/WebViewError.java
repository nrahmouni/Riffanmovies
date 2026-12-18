package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk;
import wh.i;

/* JADX INFO: compiled from: VungleError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class WebViewError extends VungleError {
    public WebViewError() {
        this(null, 1, null);
    }

    public /* synthetic */ WebViewError(String str, int i, i iVar) {
        this((i & 1) != 0 ? null : str);
    }

    public WebViewError(String str) {
        super(Sdk.SDKError.Reason.WEBVIEW_ERROR, "WebViewError: " + str, null);
    }
}
