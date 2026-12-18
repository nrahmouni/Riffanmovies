package com.fyber.inneractive.sdk.web;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.web.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class C0040h implements InterfaceC0038f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f264a;
    public final com.fyber.inneractive.sdk.util.g0 b;
    public final /* synthetic */ AbstractC0041i c;

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0038f
    public final String a() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0038f
    public final void b() {
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0038f
    public final String c() {
        return "open";
    }

    public C0040h(AbstractC0041i abstractC0041i, String str, com.fyber.inneractive.sdk.util.g0 g0Var) {
        this.c = abstractC0041i;
        this.b = g0Var;
        this.f264a = str;
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0038f
    public final void d() {
        AbstractC0041i abstractC0041i = this.c;
        String str = this.f264a;
        com.fyber.inneractive.sdk.util.g0 g0Var = this.b;
        k0 k0Var = abstractC0041i.g;
        if (k0Var != null) {
            com.fyber.inneractive.sdk.util.F f = k0Var.a(str, g0Var).f217a;
        }
    }

    public final String toString() {
        return "action: open url: " + this.f264a;
    }
}
