package u3;

import e5.r;
import java.io.IOException;

/* JADX INFO: compiled from: TrackFragment.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class n {
    public c a;
    public long b;
    public long c;
    public long d;
    public int e;
    public int f;
    public long[] g;
    public int[] h;
    public int[] i;
    public int[] j;
    public long[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean[] f76l;
    public boolean m;
    public boolean[] n;
    public m o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f77p;
    public r q;
    public boolean r;
    public long s;

    public void f() {
        this.e = 0;
        this.s = 0L;
        this.m = false;
        this.r = false;
        this.o = null;
    }

    public void a(r rVar) {
        rVar.h(this.q.a, 0, this.f77p);
        this.q.L(0);
        this.r = false;
    }

    public void b(o3.h hVar) throws InterruptedException, IOException {
        hVar.readFully(this.q.a, 0, this.f77p);
        this.q.L(0);
        this.r = false;
    }

    public long c(int i) {
        return this.k[i] + ((long) this.j[i]);
    }

    public void d(int i) {
        r rVar = this.q;
        if (rVar == null || rVar.d() < i) {
            this.q = new r(i);
        }
        this.f77p = i;
        this.m = true;
        this.r = true;
    }

    public void e(int i, int i2) {
        this.e = i;
        this.f = i2;
        int[] iArr = this.h;
        if (iArr == null || iArr.length < i) {
            this.g = new long[i];
            this.h = new int[i];
        }
        int[] iArr2 = this.i;
        if (iArr2 == null || iArr2.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.i = new int[i3];
            this.j = new int[i3];
            this.k = new long[i3];
            this.f76l = new boolean[i3];
            this.n = new boolean[i3];
        }
    }

    public boolean g(int i) {
        return this.m && this.n[i];
    }
}
