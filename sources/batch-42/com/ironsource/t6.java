package com.ironsource;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class t6 {
    private static final int p = 0;
    private f4 a;
    private int b;
    private long c;
    private boolean d;
    private ArrayList<g7> e;
    private g7 f;
    private int g;
    private int h;
    private n5 i;
    private boolean j;
    private long k;
    private boolean l;
    private boolean m;
    private boolean n;
    private long o;

    public t6() {
        this.a = new f4();
        this.e = new ArrayList<>();
    }

    public t6(int i, long j, boolean z, f4 f4Var, int i2, n5 n5Var, int i3, boolean z2, long j2, boolean z3, boolean z4, boolean z5, long j3) {
        this.e = new ArrayList<>();
        this.b = i;
        this.c = j;
        this.d = z;
        this.a = f4Var;
        this.g = i2;
        this.h = i3;
        this.i = n5Var;
        this.j = z2;
        this.k = j2;
        this.l = z3;
        this.m = z4;
        this.n = z5;
        this.o = j3;
    }

    public int a() {
        return this.b;
    }

    public g7 a(String str) {
        for (g7 g7Var : this.e) {
            if (g7Var.getPlacementName().equals(str)) {
                return g7Var;
            }
        }
        return null;
    }

    public void a(g7 g7Var) {
        if (g7Var != null) {
            this.e.add(g7Var);
            if (this.f == null || g7Var.isPlacementId(0)) {
                this.f = g7Var;
            }
        }
    }

    public long b() {
        return this.c;
    }

    public boolean c() {
        return this.d;
    }

    public n5 d() {
        return this.i;
    }

    public long e() {
        return this.k;
    }

    public int f() {
        return this.h;
    }

    public f4 g() {
        return this.a;
    }

    public int h() {
        return this.g;
    }

    public g7 i() {
        for (g7 g7Var : this.e) {
            if (g7Var.isDefault()) {
                return g7Var;
            }
        }
        g7 g7Var2 = this.f;
        return g7Var2 != null ? g7Var2 : new ib();
    }

    public long j() {
        return this.o;
    }

    public boolean k() {
        return this.j;
    }

    public boolean l() {
        return this.l;
    }

    public boolean m() {
        return this.n;
    }

    public boolean n() {
        return this.m;
    }

    public String toString() {
        return "BannerConfigurations{parallelLoad=" + this.b + ", bidderExclusive=" + this.d + '}';
    }
}
