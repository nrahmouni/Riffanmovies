package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class el {
    private final m1 a;
    private String b;
    private boolean c;

    public el(m1 m1Var) {
        wh.p.g(m1Var, "adTools");
        this.a = m1Var;
        this.b = "";
    }

    public final m1 a() {
        return this.a;
    }

    public final void a(e1 e1Var) {
        wh.p.g(e1Var, "adProperties");
        this.a.e().a(new a2(this.a, e1Var, null, 4, null));
    }

    public final void a(Runnable runnable) {
        wh.p.g(runnable, "runnable");
        this.a.d(runnable);
    }

    public final void a(String str) {
        wh.p.g(str, "<set-?>");
        this.b = str;
    }

    public final void a(boolean z) {
        this.c = z;
    }

    public final String b() {
        return this.b;
    }

    public final void b(Runnable runnable) {
        wh.p.g(runnable, "callback");
        this.a.e(runnable);
    }

    public final boolean c() {
        return this.c;
    }

    public abstract boolean d();
}
