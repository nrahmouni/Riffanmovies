package fj;

import ej.m;

/* JADX INFO: compiled from: DrawingCache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class f implements m<g>, gj.c<f> {
    public f c;
    public boolean d;
    public int b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56e = 0;
    public final g a = new g();

    public synchronized void c() {
        this.f56e--;
    }

    public synchronized boolean h() {
        return this.f56e > 0;
    }

    public synchronized void l() {
        this.f56e++;
    }

    public int a() {
        return this.a.f58f;
    }

    public int d() {
        return this.a.f57e;
    }

    public void destroy() {
        g gVar = this.a;
        if (gVar != null) {
            gVar.c();
        }
        this.b = 0;
        this.f56e = 0;
    }

    public void f(boolean z) {
        this.d = z;
    }

    public boolean g() {
        return this.d;
    }

    public void i(int i, int i2, int i3, boolean z, int i5) {
        this.a.a(i, i2, i3, z, i5);
        this.b = this.a.b.getRowBytes() * this.a.b.getHeight();
    }

    /* JADX INFO: renamed from: j, reason: from bridge method before code generation */
    public g get() {
        g gVar = this.a;
        if (gVar.b == null) {
            return null;
        }
        return gVar;
    }

    /* JADX INFO: renamed from: k, reason: from bridge method before code generation */
    public f b() {
        return this.c;
    }

    /* JADX INFO: renamed from: m, reason: from bridge method before code generation */
    public void e(f fVar) {
        this.c = fVar;
    }

    public int size() {
        return this.b;
    }
}
