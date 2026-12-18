package jj;

import ej.c;
import ej.e;
import ej.j;
import ej.k;
import ej.l;
import ej.m;
import master.flame.danmaku.danmaku.model.android.DanmakuContext;

/* JADX INFO: compiled from: DanmakuRenderer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class a extends ij.b {
    public e a;
    public final DanmakuContext b;
    public jj.b.g c;
    public final jj.b e;
    public j f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ij.a.a f112g;
    public final jj.b.g d = new C0016a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f113h = new b(this, null);

    /* JADX INFO: renamed from: jj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DanmakuRenderer.java */
    public class C0016a implements jj.b.g {
        public C0016a() {
        }

        public boolean a(c cVar, float f, int i, boolean z) {
            if (cVar.n != 0 || !a.this.b.x.c(cVar, i, 0, a.this.a, z, a.this.b)) {
                return false;
            }
            cVar.C(false);
            return true;
        }
    }

    /* JADX INFO: compiled from: DanmakuRenderer.java */
    public class b extends k.c<c> {
        public c a;
        public l b;
        public ij.a.b c;
        public long d;

        public b() {
        }

        public /* synthetic */ b(a aVar, C0016a c0016a) {
            this();
        }

        public void b() {
            this.c.e = this.a;
            super.b();
        }

        /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
        public int a(c cVar) {
            this.a = cVar;
            if (cVar.v()) {
                this.b.i(cVar);
                return this.c.a ? 2 : 0;
            }
            if (!this.c.a && cVar.q()) {
                return 0;
            }
            if (!cVar.m()) {
                dj.b bVar = a.this.b.x;
                ij.a.b bVar2 = this.c;
                bVar.b(cVar, bVar2.c, bVar2.d, bVar2.b, false, a.this.b);
            }
            if (cVar.b() >= this.d && (cVar.n != 0 || !cVar.n())) {
                if (cVar.o()) {
                    m mVarE = cVar.e();
                    if (a.this.f != null && (mVarE == null || mVarE.get() == null)) {
                        a.this.f.a(cVar);
                    }
                    return 1;
                }
                if (cVar.getType() == 1) {
                    this.c.c++;
                }
                if (!cVar.p()) {
                    cVar.y(this.b, false);
                }
                if (!cVar.t()) {
                    cVar.z(this.b, false);
                }
                a.this.e.c(cVar, this.b, a.this.c);
                if (!cVar.u() || (cVar.d == null && cVar.d() > this.b.getHeight())) {
                    return 0;
                }
                int iA = cVar.a(this.b);
                if (iA == 1) {
                    this.c.r++;
                } else if (iA == 2) {
                    this.c.s++;
                    if (a.this.f != null) {
                        a.this.f.a(cVar);
                    }
                }
                this.c.a(cVar.getType(), 1);
                this.c.b(1);
                this.c.c(cVar);
                if (a.this.f112g != null && cVar.J != a.this.b.w.d) {
                    cVar.J = a.this.b.w.d;
                    a.this.f112g.a(cVar);
                }
            }
            return 0;
        }
    }

    public void a(ij.a.a aVar) {
        this.f112g = aVar;
    }

    public void b(boolean z) {
        this.c = z ? this.d : null;
    }

    public void c(j jVar) {
        this.f = jVar;
    }

    public void d(boolean z) {
        jj.b bVar = this.e;
        if (bVar != null) {
            bVar.a(z);
        }
    }

    public void e() {
        this.e.b();
    }

    public void f(l lVar, k kVar, long j2, ij.a.b bVar) {
        this.a = bVar.b;
        b bVar2 = this.f113h;
        bVar2.b = lVar;
        bVar2.c = bVar;
        bVar2.d = j2;
        kVar.c(bVar2);
    }

    public void release() {
        this.e.d();
        this.b.x.a();
    }

    public a(DanmakuContext danmakuContext) {
        this.b = danmakuContext;
        this.e = new jj.b(danmakuContext.c());
    }

    public void clear() {
        e();
        this.b.x.a();
    }
}
