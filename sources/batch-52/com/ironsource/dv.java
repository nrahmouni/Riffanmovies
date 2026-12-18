package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class dv {
    public long a;
    public long b;
    public long c;

    public long a() {
        return Math.max(0L, this.a - System.currentTimeMillis());
    }

    public void a(long j) {
        this.a = System.currentTimeMillis() + j;
    }

    public void b() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
    }

    public void b(long j) {
        this.c = j;
        this.a += j - this.b;
    }

    public void c(long j) {
        this.b = j;
        this.c = 0L;
    }
}
