package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class k7 implements c2 {
    public final /* synthetic */ t7 a;

    @Override // com.inmobi.media.c2
    public final void a(int i, int i2, int i3, int i4, int i5) {
    }

    @Override // com.inmobi.media.c2
    public final void a(String str, String str2, t6 t6Var) {
        wh.p.g(str, "url");
        wh.p.g(str2, "api");
    }

    @Override // com.inmobi.media.c2
    public final void c() {
    }

    public k7(t7 t7Var) {
        this.a = t7Var;
    }

    @Override // com.inmobi.media.c2
    public final void a(h6 h6Var, t6 t6Var, Integer num) {
        wh.p.g(h6Var, "landingPageFunnelState");
        l6.a(h6Var, t6Var, num, 8);
    }

    @Override // com.inmobi.media.c2
    public final void b() {
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.d();
        }
    }

    @Override // com.inmobi.media.c2
    public final void a() {
        O0 o0 = this.a.w;
        if (o0 != null) {
            o0.b();
        }
        f5 f5Var = this.a.j;
        if (f5Var != null) {
            ((g5) f5Var).a();
        }
    }
}
