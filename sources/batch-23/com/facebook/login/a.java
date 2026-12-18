package com.facebook.login;

import android.os.Bundle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ CustomTabLoginMethodHandler a;
    public final /* synthetic */ LoginClient.Request b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ a(CustomTabLoginMethodHandler customTabLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        this.a = customTabLoginMethodHandler;
        this.b = request;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CustomTabLoginMethodHandler.w(this.a, this.b, this.c);
    }
}
