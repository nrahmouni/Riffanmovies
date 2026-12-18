package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class F implements InterfaceC0038f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.mraid.e f246a;
    public final /* synthetic */ I b;

    public F(I i, com.fyber.inneractive.sdk.mraid.e eVar) {
        this.b = i;
        this.f246a = eVar;
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0038f
    public final String a() {
        return this.f246a.c();
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0038f
    public final void b() {
        com.fyber.inneractive.sdk.mraid.e eVar = this.f246a;
        if (eVar != null) {
            eVar.d();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0038f
    public final String c() {
        return ((com.fyber.inneractive.sdk.mraid.f) this.f246a).a;
    }

    @Override // com.fyber.inneractive.sdk.web.InterfaceC0038f
    public final void d() {
        com.fyber.inneractive.sdk.measurement.tracker.f fVar = ((j0) ((IAmraidWebViewController) this.b)).I;
        if (fVar != null) {
            fVar.a();
        }
        this.f246a.a();
    }

    public final String toString() {
        return "action = " + ((com.fyber.inneractive.sdk.mraid.f) this.f246a).a + " url = " + this.f246a.c();
    }
}
