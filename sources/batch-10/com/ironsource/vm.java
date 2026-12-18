package com.ironsource;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vm {
    public static final a m = new a(null);
    private static final int n = 0;
    private final boolean a;
    private f4 b;
    private int c;
    private long d;
    private boolean e;
    private final ArrayList<gn> f;
    private gn g;
    private int h;
    private n5 i;
    private long j;
    private boolean k;
    private boolean l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public vm(int i, long j, boolean z, f4 f4Var, n5 n5Var, int i2, long j2, boolean z2, boolean z3, boolean z4) {
        wh.p.g(f4Var, "events");
        wh.p.g(n5Var, "auctionSettings");
        this.a = z4;
        this.f = new ArrayList<>();
        this.c = i;
        this.d = j;
        this.e = z;
        this.b = f4Var;
        this.h = i2;
        this.i = n5Var;
        this.j = j2;
        this.k = z2;
        this.l = z3;
    }

    public final gn a(String str) {
        wh.p.g(str, "placementName");
        for (gn gnVar : this.f) {
            if (wh.p.b(gnVar.getPlacementName(), str)) {
                return gnVar;
            }
        }
        return null;
    }

    public final void a(int i) {
        this.c = i;
    }

    public final void a(long j) {
        this.d = j;
    }

    public final void a(f4 f4Var) {
        wh.p.g(f4Var, "<set-?>");
        this.b = f4Var;
    }

    public final void a(gn gnVar) {
        if (gnVar != null) {
            this.f.add(gnVar);
            if (this.g == null || gnVar.getPlacementId() == 0) {
                this.g = gnVar;
            }
        }
    }

    public final void a(n5 n5Var) {
        wh.p.g(n5Var, "<set-?>");
        this.i = n5Var;
    }

    public final void a(boolean z) {
        this.e = z;
    }

    public final boolean a() {
        return this.e;
    }

    public final int b() {
        return this.c;
    }

    public final void b(int i) {
        this.h = i;
    }

    public final void b(long j) {
        this.j = j;
    }

    public final void b(boolean z) {
        this.k = z;
    }

    public final long c() {
        return this.d;
    }

    public final void c(boolean z) {
        this.l = z;
    }

    public final n5 d() {
        return this.i;
    }

    public final gn e() {
        for (gn gnVar : this.f) {
            if (gnVar.isDefault()) {
                return gnVar;
            }
        }
        return this.g;
    }

    public final int f() {
        return this.h;
    }

    public final f4 g() {
        return this.b;
    }

    public final long h() {
        return this.j;
    }

    public final boolean i() {
        return this.k;
    }

    public final boolean j() {
        return this.a;
    }

    public final boolean k() {
        return this.l;
    }

    public String toString() {
        return "NativeAdConfigurations{parallelLoad=" + this.c + ", bidderExclusive=" + this.e + '}';
    }
}
