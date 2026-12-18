package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class cp {
    private final long a;
    private final l8 b;

    public cp(long j, l8 l8Var) {
        wh.p.g(l8Var, "unit");
        this.a = j;
        this.b = l8Var;
    }

    public /* synthetic */ cp(long j, l8 l8Var, int i, wh.i iVar) {
        this(j, (i & 2) != 0 ? l8.f : l8Var);
    }

    public final long a() {
        return this.a;
    }

    public final l8 b() {
        return this.b;
    }

    public String toString() {
        return "PacingCappingConfig(timeInterval=" + this.a + " unit=" + this.b + ')';
    }
}
