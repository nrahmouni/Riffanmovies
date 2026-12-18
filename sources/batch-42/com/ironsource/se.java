package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class se implements te {
    private final long a;
    private final we b;

    public se(long j, we weVar) {
        wh.p.g(weVar, "recoveryStrategy");
        this.a = j;
        this.b = weVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public se(ve veVar) {
        this(veVar.a(), veVar.b());
        wh.p.g(veVar, "feature");
    }

    @Override // com.ironsource.te
    public long a() {
        return this.a;
    }

    @Override // com.ironsource.te
    public we b() {
        return this.b;
    }
}
