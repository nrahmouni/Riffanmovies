package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Sa implements InterfaceC0037w {
    public final /* synthetic */ Ya a;

    @Override // com.inmobi.media.InterfaceC0037w
    public final void a() {
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            wh.p.f(str, "access$getTAG$cp(...)");
            ((g5) f5Var).a(str, "onAdScreenDisplayFailed");
        }
        this.a.getListener().c();
    }

    public Sa(Ya ya) {
        this.a = ya;
    }

    @Override // com.inmobi.media.InterfaceC0037w
    public final void b(Object obj) {
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            wh.p.f(str, "access$getTAG$cp(...)");
            ((g5) f5Var).a(str, "onAdScreenDismissed");
        }
        if (wh.p.b("Default", this.a.getViewState())) {
            this.a.setAndUpdateViewState("Hidden");
        }
        this.a.w();
    }

    @Override // com.inmobi.media.InterfaceC0037w
    public final void a(Object obj) {
        f5 f5Var = this.a.i;
        if (f5Var != null) {
            String str = Ya.P0;
            wh.p.f(str, "access$getTAG$cp(...)");
            ((g5) f5Var).a(str, "onAdScreenDisplayed");
        }
        Ya ya = this.a;
        if (ya.b == 0) {
            ya.G = false;
        }
        ya.getListener().e(this.a);
    }
}
