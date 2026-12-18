package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class wc implements qk {
    private final ss a;
    private long b;

    public wc(ff ffVar, ss ssVar) {
        wh.p.g(ffVar, "applicationLifecycleService");
        wh.p.g(ssVar, "task");
        this.a = ssVar;
        ffVar.a(this);
        f();
    }

    private final long e() {
        return System.currentTimeMillis() - this.b;
    }

    private final void f() {
        this.b = System.currentTimeMillis();
    }

    @Override // com.ironsource.qk
    public void a() {
    }

    @Override // com.ironsource.qk
    public void b() {
        this.a.a(Long.valueOf(e()));
        this.a.run();
    }

    @Override // com.ironsource.qk
    public void c() {
        f();
    }

    @Override // com.ironsource.qk
    public void d() {
    }
}
