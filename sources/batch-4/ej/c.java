package ej;

import android.util.SparseArray;

/* JADX INFO: compiled from: BaseDanmaku.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class c {
    public String B;
    public boolean C;
    public e D;
    public long a;
    public long b;
    public CharSequence c;
    public String[] d;
    public Object e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18f;
    public float g;
    public float h;
    public int i;
    public f q;
    public int r;
    public int s;
    public m<?> x;
    public boolean y;
    public boolean z;
    public int j = 0;
    public float k = -1.0f;
    public int l = 0;
    public int m = 0;
    public byte n = (byte) 0;
    public float o = -1.0f;
    public float p = -1.0f;
    public int t = 0;
    public int u = 0;
    public int v = 0;
    public int w = -1;
    public int A = 0;
    public int E = b.a;
    public int F = 0;
    public int G = -1;
    public i H = null;
    public int I = 0;
    public int J = -1;
    public SparseArray<Object> K = new SparseArray<>();

    public abstract float d();

    public abstract float g();

    public abstract int getType();

    public abstract float[] h(l lVar, long j);

    public abstract float i();

    public abstract float l();

    public abstract void x(l lVar, float f2, float f3);

    public void A(long j) {
        this.a = j;
        this.b = 0L;
    }

    public void B(e eVar) {
        this.D = eVar;
    }

    public void C(boolean z) {
        if (!z) {
            this.s = 0;
        } else {
            this.t = this.H.b;
            this.s = 1;
        }
    }

    public long b() {
        i iVar = this.H;
        if (iVar != null && iVar.e == this.v) {
            return this.a + this.b;
        }
        this.b = 0L;
        return this.a;
    }

    public int c() {
        return this.E;
    }

    public m<?> e() {
        return this.x;
    }

    public long f() {
        return this.q.c;
    }

    public long j() {
        return this.a;
    }

    public e k() {
        return this.D;
    }

    public boolean m() {
        if (this.G == this.H.c) {
            return true;
        }
        this.F = 0;
        return false;
    }

    public boolean n() {
        return this.G == this.H.c && this.F != 0;
    }

    public boolean o() {
        e eVar = this.D;
        return eVar == null || eVar.a < b();
    }

    public boolean p() {
        return this.o > -1.0f && this.p > -1.0f && this.u == this.H.a;
    }

    public boolean q() {
        i iVar = this.H;
        if (iVar != null && iVar.e == this.v) {
            return this.b != 0;
        }
        this.b = 0L;
        return false;
    }

    public boolean r() {
        e eVar = this.D;
        return eVar == null || s(eVar.a);
    }

    public boolean t() {
        return this.w == this.H.f19f;
    }

    public boolean u() {
        return this.s == 1 && this.t == this.H.b;
    }

    public boolean v() {
        e eVar = this.D;
        return eVar == null || w(eVar.a);
    }

    public int a(l lVar) {
        return lVar.e(this);
    }

    public boolean s(long j) {
        long jB = j - b();
        if (jB > 0 && jB < this.q.c) {
            return false;
        }
        return true;
    }

    public boolean w(long j) {
        if (j - b() >= this.q.c) {
            return true;
        }
        return false;
    }

    public void y(l lVar, boolean z) {
        lVar.o(this, z);
        this.u = this.H.a;
    }

    public void z(l lVar, boolean z) {
        lVar.b(this, z);
        this.w = this.H.f19f;
    }
}
