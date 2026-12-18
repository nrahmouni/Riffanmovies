package com.fyber.inneractive.sdk.web;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class P implements o0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f252a;
    public final /* synthetic */ String b;
    public final /* synthetic */ W c;

    public final void a() {
        W w = this.c;
        w.b.a(w.c, new com.fyber.inneractive.sdk.ignite.g(w.f, w.d, w.h.a));
        this.c.d("onShowInstallStarted();");
    }

    public P(W w, String str, String str2) {
        this.c = w;
        this.f252a = str;
        this.b = str2;
    }

    public final void a(String str) {
        W w = this.c;
        w.b.m();
        w.d("onInstallationFailed();");
        W w2 = this.c;
        w2.h.a(com.fyber.inneractive.sdk.network.t.IGNITE_FLOW_FAILED_TO_INSTALL_APP, this.f252a, this.b, w2.d);
    }
}
