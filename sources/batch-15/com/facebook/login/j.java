package com.facebook.login;

import android.os.Bundle;
import com.facebook.internal.e0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class j implements e0.b {
    public final /* synthetic */ GetTokenLoginMethodHandler a;
    public final /* synthetic */ LoginClient.Request b;

    public /* synthetic */ j(GetTokenLoginMethodHandler getTokenLoginMethodHandler, LoginClient.Request request) {
        this.a = getTokenLoginMethodHandler;
        this.b = request;
    }

    public final void a(Bundle bundle) {
        GetTokenLoginMethodHandler.p(this.a, this.b, bundle);
    }
}
