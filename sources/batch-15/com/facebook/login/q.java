package com.facebook.login;

import android.os.Bundle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class q implements Runnable {
    public final /* synthetic */ NativeAppLoginMethodHandler a;
    public final /* synthetic */ LoginClient.Request b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ q(NativeAppLoginMethodHandler nativeAppLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        this.a = nativeAppLoginMethodHandler;
        this.b = request;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NativeAppLoginMethodHandler.p(this.a, this.b, this.c);
    }
}
