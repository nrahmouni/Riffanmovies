package fj;

import ej.l;
import ej.n;
import ej.o;
import ej.p;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;

/* JADX INFO: compiled from: DanmakuFactory.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d {
    public int a = 0;
    public int b = 0;
    public p.c c = null;
    public float d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f52e = 3800L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f53f = 4000L;
    public ej.f g;
    public ej.f h;
    public ej.f i;
    public l j;
    public DanmakuContext k;

    public ej.c d(int i, int i2, int i3, float f2, float f3) {
        return c(i, i2, i3, f2, f3);
    }

    public void g() {
        this.j = null;
        this.b = 0;
        this.a = 0;
        this.g = null;
        this.h = null;
        this.i = null;
        this.f53f = 4000L;
    }

    public final synchronized void k(int i, int i2, float f2, float f3) {
        p.c cVar = this.c;
        if (cVar != null) {
            cVar.update(i, i2, f2, f3);
        }
    }

    public static d a() {
        return new d();
    }

    public ej.c b(int i) {
        return e(i, this.k);
    }

    public ej.c c(int i, float f2, float f3, float f4, float f5) {
        float f6;
        int i2 = this.a;
        int i3 = this.b;
        boolean zL = l(f2, f3, f4);
        ej.f fVar = this.g;
        if (fVar == null) {
            ej.f fVar2 = new ej.f(this.f52e);
            this.g = fVar2;
            fVar2.a(f5);
        } else if (zL) {
            fVar.b(this.f52e);
        }
        if (this.h == null) {
            this.h = new ej.f(3800L);
        }
        float f7 = 1.0f;
        if (!zL || f2 <= 0.0f) {
            f6 = 1.0f;
        } else {
            i();
            if (i2 <= 0 || i3 <= 0) {
                f6 = 1.0f;
            } else {
                f7 = f2 / i2;
                f6 = f3 / i3;
            }
            int i5 = (int) f2;
            int i6 = (int) f3;
            j(i5, i6, f7, f6);
            if (f3 > 0.0f) {
                k(i5, i6, f7, f6);
            }
        }
        if (i == 1) {
            return new o(this.g);
        }
        if (i == 4) {
            return new ej.g(this.h);
        }
        if (i == 5) {
            return new ej.h(this.h);
        }
        if (i == 6) {
            return new n(this.g);
        }
        if (i != 7) {
            return null;
        }
        p pVar = new p();
        j((int) f2, (int) f3, f7, f6);
        pVar.F(this.c);
        return pVar;
    }

    public ej.c e(int i, DanmakuContext danmakuContext) {
        if (danmakuContext == null) {
            return null;
        }
        this.k = danmakuContext;
        ej.a aVarB = danmakuContext.b();
        this.j = aVarB;
        return d(i, aVarB.getWidth(), this.j.getHeight(), this.d, danmakuContext.l);
    }

    public void f(DanmakuContext danmakuContext) {
        this.k = danmakuContext;
        this.j = danmakuContext.b();
        e(1, danmakuContext);
    }

    public void h(float f2) {
        ej.f fVar = this.g;
        if (fVar == null || this.h == null) {
            return;
        }
        fVar.a(f2);
        i();
    }

    public void i() {
        ej.f fVar = this.g;
        long j = fVar == null ? 0L : fVar.c;
        ej.f fVar2 = this.h;
        long j2 = fVar2 == null ? 0L : fVar2.c;
        ej.f fVar3 = this.i;
        long j3 = fVar3 != null ? fVar3.c : 0L;
        long jMax = Math.max(j, j2);
        this.f53f = jMax;
        long jMax2 = Math.max(jMax, j3);
        this.f53f = jMax2;
        long jMax3 = Math.max(3800L, jMax2);
        this.f53f = jMax3;
        this.f53f = Math.max(this.f52e, jMax3);
    }

    public final void j(int i, int i2, float f2, float f3) {
        if (this.c == null) {
            this.c = new p.c(i, i2, f2, f3);
        }
        this.c.update(i, i2, f2, f3);
    }

    public boolean l(float f2, float f3, float f4) {
        int i = (int) f2;
        if (this.a == i && this.b == ((int) f3) && this.d == f4) {
            return false;
        }
        long j = (long) (((f2 * f4) / 682.0f) * 3800.0f);
        this.f52e = j;
        long jMin = Math.min(9000L, j);
        this.f52e = jMin;
        this.f52e = Math.max(4000L, jMin);
        this.a = i;
        this.b = (int) f3;
        this.d = f4;
        return true;
    }
}
