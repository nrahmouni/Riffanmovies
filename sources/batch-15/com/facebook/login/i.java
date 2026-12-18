package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import com.facebook.internal.e0;

/* JADX INFO: compiled from: GetTokenClient.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class i extends e0 {
    public void o(Bundle bundle) {
        wh.p.g(bundle, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, LoginClient.Request request) {
        super(context, 65536, 65537, 20121101, request.a(), request.m());
        wh.p.g(context, "context");
        wh.p.g(request, "request");
    }
}
