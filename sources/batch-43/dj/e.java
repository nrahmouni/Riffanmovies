package dj;

import android.graphics.Canvas;
import ej.k;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;

/* JADX INFO: compiled from: DrawTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e implements h {
    public final DanmakuContext a;
    public final ej.a b;
    public k c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public hj.a f111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h.a f112e;
    public final ij.a f;
    public ej.e g;
    public boolean i;
    public boolean l;
    public long m;
    public long n;
    public int o;
    public boolean p;
    public ej.c q;
    public k s;
    public boolean t;
    public k h = new fj.e(4);
    public long j = 0L;
    public final ij.a.b k = new ij.a.b();
    public fj.e r = new fj.e(4);
    public DanmakuContext.a u = new a();

    /* JADX INFO: compiled from: DrawTask.java */
    public class a implements DanmakuContext.a {
        public a() {
        }

        public boolean a(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
            return e.this.q(danmakuContext, danmakuConfigTag, objArr);
        }
    }

    /* JADX INFO: compiled from: DrawTask.java */
    public class b implements ij.a.a {
        public b() {
        }

        public void a(ej.c cVar) {
            h.a aVar = e.this.f112e;
            if (aVar != null) {
                aVar.a(cVar);
            }
        }
    }

    /* JADX INFO: compiled from: DrawTask.java */
    public class c extends k.c<ej.c> {
        public long a = kj.b.b();
        public final /* synthetic */ int b;

        public c(int i) {
            this.b = i;
        }

        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public int a(ej.c cVar) {
            boolean zV = cVar.v();
            if (kj.b.b() - this.a > this.b || !zV) {
                return 1;
            }
            e.this.c.f(cVar);
            e.this.r(cVar);
            return 2;
        }
    }

    /* JADX INFO: compiled from: DrawTask.java */
    public class d extends k.c<ej.c> {
        public final /* synthetic */ k a;

        public d(k kVar) {
            this.a = kVar;
        }

        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public int a(ej.c cVar) {
            if (cVar.u() && !cVar.r()) {
                this.a.a(cVar);
                return 0;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: dj.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawTask.java */
    public class C0017e implements hj.a.a {
        public C0017e() {
        }
    }

    public synchronized void a(ej.c cVar) {
        boolean zA;
        h.a aVar;
        boolean zA2;
        if (this.c == null) {
            return;
        }
        if (cVar.y) {
            this.r.a(cVar);
            s(10);
        }
        cVar.r = this.c.size();
        boolean z = true;
        if (this.m <= cVar.b() && cVar.b() <= this.n) {
            synchronized (this.h) {
                zA2 = this.h.a(cVar);
            }
            z = zA2;
        } else if (cVar.y) {
            z = false;
        }
        synchronized (this.c) {
            zA = this.c.a(cVar);
        }
        if (!z || !zA) {
            this.n = 0L;
            this.m = 0L;
        }
        if (zA && (aVar = this.f112e) != null) {
            aVar.c(cVar);
        }
        ej.c cVar2 = this.q;
        if (cVar2 == null || (cVar2 != null && cVar.b() > this.q.b())) {
            this.q = cVar;
        }
    }

    public void d() {
        this.t = true;
    }

    public synchronized ij.a.b g(ej.a aVar) {
        return l(aVar, this.g);
    }

    public void h() {
        this.i = true;
    }

    public void j() {
        this.p = true;
    }

    public boolean n(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object[] objArr) {
        Boolean bool;
        if (danmakuConfigTag == null || DanmakuContext.DanmakuConfigTag.MAXIMUM_NUMS_IN_SCREEN.equals(danmakuConfigTag)) {
            return true;
        }
        if (DanmakuContext.DanmakuConfigTag.DUPLICATE_MERGING_ENABLED.equals(danmakuConfigTag)) {
            Boolean bool2 = (Boolean) objArr[0];
            if (bool2 != null) {
                if (bool2.booleanValue()) {
                    this.a.x.e("1017_Filter");
                    return true;
                }
                this.a.x.h("1017_Filter");
                return true;
            }
        } else if (DanmakuContext.DanmakuConfigTag.SCALE_TEXTSIZE.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.SCROLL_SPEED_FACTOR.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.DANMAKU_MARGIN.equals(danmakuConfigTag)) {
            h();
        } else {
            if (DanmakuContext.DanmakuConfigTag.MAXIMUN_LINES.equals(danmakuConfigTag) || DanmakuContext.DanmakuConfigTag.OVERLAPPING_ENABLE.equals(danmakuConfigTag)) {
                ij.a aVar = this.f;
                if (aVar == null) {
                    return true;
                }
                aVar.b(this.a.g() || this.a.f());
                return true;
            }
            if (DanmakuContext.DanmakuConfigTag.ALIGN_BOTTOM.equals(danmakuConfigTag) && (bool = (Boolean) objArr[0]) != null) {
                ij.a aVar2 = this.f;
                if (aVar2 == null) {
                    return true;
                }
                aVar2.d(bool.booleanValue());
                return true;
            }
        }
        return false;
    }

    public void r(ej.c cVar) {
    }

    public synchronized void s(int i) {
        k kVar = this.c;
        if (kVar != null && !kVar.isEmpty() && !this.r.isEmpty()) {
            this.r.c(new c(i));
        }
    }

    public void b(hj.a aVar) {
        this.f111d = aVar;
        this.l = false;
    }

    public k c(long j) {
        k kVarE;
        long j2 = this.a.y.f;
        long j4 = (j - j2) - 100;
        long j5 = j + j2;
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i >= 3) {
                kVarE = null;
                break;
            }
            try {
                kVarE = this.c.e(j4, j5);
                break;
            } catch (Exception unused) {
                i = i2;
            }
        }
        fj.e eVar = new fj.e();
        if (kVarE != null && !kVarE.isEmpty()) {
            kVarE.c(new d(eVar));
        }
        return eVar;
    }

    public void f() {
        this.n = 0L;
        this.m = 0L;
        this.p = false;
    }

    public void i() {
        this.a.r();
        ij.a aVar = this.f;
        if (aVar != null) {
            aVar.release();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004c */
    /* JADX WARN: Code duplicated, block: B:21:0x0054 */
    public ij.a.b l(ej.a aVar, ej.e eVar) {
        k kVarB;
        long j;
        k kVar;
        if (this.i) {
            this.f.e();
            this.i = false;
        }
        if (this.c == null) {
            return null;
        }
        dj.d.a((Canvas) aVar.u());
        if (this.p && !this.t) {
            return this.k;
        }
        this.t = false;
        ij.a.b bVar = this.k;
        long j2 = eVar.a;
        long j4 = this.a.y.f;
        long j5 = (j2 - j4) - 100;
        long j6 = j4 + j2;
        k kVar2 = this.h;
        long j7 = this.m;
        if (j7 <= j5) {
            j = this.n;
            if (j2 > j) {
                kVarB = this.c.b(j5, j6);
                if (kVarB != null) {
                    this.h = kVarB;
                }
                this.m = j5;
                this.n = j6;
                j = j6;
                j7 = j5;
                kVar = kVarB;
            } else {
                kVar = kVar2;
            }
        } else {
            kVarB = this.c.b(j5, j6);
            if (kVarB != null) {
                this.h = kVarB;
            }
            this.m = j5;
            this.n = j6;
            j = j6;
            j7 = j5;
            kVar = kVarB;
        }
        k kVar3 = this.s;
        k(bVar, kVar3, kVar);
        if (kVar3 != null && !kVar3.isEmpty()) {
            ij.a.b bVar2 = this.k;
            bVar2.a = true;
            this.f.f(aVar, kVar3, 0L, bVar2);
        }
        this.k.a = false;
        if (kVar == null || kVar.isEmpty()) {
            bVar.p = true;
            bVar.n = j7;
            bVar.o = j;
            return bVar;
        }
        this.f.f(this.b, kVar, this.j, bVar);
        m(bVar);
        if (bVar.p) {
            ej.c cVar = this.q;
            if (cVar != null && cVar.v()) {
                this.q = null;
                h.a aVar2 = this.f112e;
                if (aVar2 != null) {
                    aVar2.d();
                }
            }
            if (bVar.n == -1) {
                bVar.n = j7;
            }
            if (bVar.o == -1) {
                bVar.o = j;
            }
        }
        return bVar;
    }

    public final void m(ij.a.b bVar) {
        boolean z = bVar.k == 0;
        bVar.p = z;
        if (z) {
            bVar.n = -1L;
        }
        ej.c cVar = bVar.e;
        bVar.e = null;
        bVar.o = cVar != null ? cVar.b() : -1L;
        bVar.m = bVar.b.update(kj.b.b());
    }

    public void o(ej.e eVar) {
        this.g = eVar;
    }

    public void onPlayStateChanged(int i) {
        this.o = i;
    }

    public void p(hj.a aVar) {
        this.c = aVar.h(this.a).i(this.b).k(this.g).j(new C0017e()).a();
        this.a.w.a();
        k kVar = this.c;
        if (kVar != null) {
            this.q = kVar.last();
        }
    }

    public void prepare() {
        hj.a aVar = this.f111d;
        if (aVar == null) {
            return;
        }
        p(aVar);
        this.n = 0L;
        this.m = 0L;
        h.a aVar2 = this.f112e;
        if (aVar2 != null) {
            aVar2.b();
            this.l = true;
        }
    }

    public void start() {
        this.a.j(this.u);
    }

    public void t() {
        if (this.h != null) {
            this.h = new fj.e();
        }
        ij.a aVar = this.f;
        if (aVar != null) {
            aVar.clear();
        }
    }

    public e(ej.e eVar, DanmakuContext danmakuContext, h.a aVar) {
        boolean z;
        if (danmakuContext != null) {
            this.a = danmakuContext;
            this.b = danmakuContext.b();
            this.f112e = aVar;
            jj.a aVar2 = new jj.a(danmakuContext);
            this.f = aVar2;
            aVar2.a(new b());
            if (!danmakuContext.g() && !danmakuContext.f()) {
                z = false;
            } else {
                z = true;
            }
            aVar2.b(z);
            o(eVar);
            Boolean boolValueOf = Boolean.valueOf(danmakuContext.e());
            if (boolValueOf != null) {
                if (boolValueOf.booleanValue()) {
                    danmakuContext.x.e("1017_Filter");
                    return;
                } else {
                    danmakuContext.x.h("1017_Filter");
                    return;
                }
            }
            return;
        }
        throw new IllegalArgumentException("context is null");
    }

    public void e(long j) {
        t();
        this.a.w.g();
        this.a.w.c();
        this.j = j;
    }

    public final void k(ij.a.b bVar, k kVar, k kVar2) {
        int size;
        bVar.d();
        bVar.b.update(kj.b.b());
        int size2 = 0;
        bVar.c = 0;
        if (kVar != null) {
            size = kVar.size();
        } else {
            size = 0;
        }
        if (kVar2 != null) {
            size2 = kVar2.size();
        }
        bVar.d = size + size2;
    }

    public boolean q(DanmakuContext danmakuContext, DanmakuContext.DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        boolean zN = n(danmakuContext, danmakuConfigTag, objArr);
        h.a aVar = this.f112e;
        if (aVar != null) {
            aVar.e();
        }
        return zN;
    }

    public void seek(long j) {
        ej.c cVarLast;
        t();
        this.a.w.g();
        this.a.w.c();
        this.a.w.f();
        this.a.w.e();
        this.s = new fj.e(4);
        if (j < 1000) {
            j = 0;
        }
        this.j = j;
        this.k.d();
        this.k.o = this.j;
        this.n = 0L;
        this.m = 0L;
        k kVar = this.c;
        if (kVar != null && (cVarLast = kVar.last()) != null && !cVarLast.v()) {
            this.q = cVarLast;
        }
    }
}
