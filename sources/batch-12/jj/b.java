package jj;

import ej.k;
import ej.l;

/* JADX INFO: compiled from: DanmakusRetainer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class b {
    public e a = null;
    public e b = null;
    public e c = null;
    public e d = null;

    /* JADX INFO: renamed from: jj.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DanmakusRetainer.java */
    public static class C0004b extends d {
        public a d;
        public fj.e e;

        /* JADX INFO: renamed from: jj.b$b$a */
        /* JADX INFO: compiled from: DanmakusRetainer.java */
        public class a extends k.b<ej.c, f> {
            public l a;
            public int b = 0;
            public ej.c c = null;
            public ej.c d = null;
            public ej.c e = null;
            public boolean f = false;
            public float g;

            public void c() {
                this.b = 0;
                this.d = null;
                this.c = null;
                this.f = false;
            }

            public a() {
            }

            /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
            public int a(ej.c cVar) {
                if (C0004b.this.b) {
                    return 1;
                }
                this.b++;
                if (cVar == this.e) {
                    this.c = null;
                    this.f = false;
                    return 1;
                }
                if (this.d == null) {
                    this.d = cVar;
                    if (cVar.d() != this.a.getHeight()) {
                        return 1;
                    }
                }
                if (this.g < this.a.m()) {
                    this.c = null;
                    return 1;
                }
                l lVar = this.a;
                ej.c cVar2 = this.e;
                boolean zH = kj.a.h(lVar, cVar, cVar2, cVar2.f(), this.e.k().a);
                this.f = zH;
                if (zH) {
                    this.g = (cVar.l() - this.a.getMargin()) - this.e.p;
                    return 0;
                }
                this.c = cVar;
                return 1;
            }

            /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
            public f d() {
                f fVar = new f();
                fVar.a = this.b;
                fVar.c = this.d;
                fVar.f = this.c;
                fVar.i = this.f;
                return fVar;
            }
        }

        public C0004b() {
            super();
            this.d = new a();
            this.e = new fj.e(2);
        }

        @Override // jj.b.c, jj.b.e
        public void clear() {
            this.b = true;
            this.e.clear();
        }

        @Override // jj.b.c, jj.b.e
        public void a(ej.c cVar, l lVar, g gVar) {
            boolean z;
            boolean z2;
            ej.c cVar2;
            ej.c cVar3;
            int i;
            if (cVar.r()) {
                return;
            }
            boolean zU = cVar.u();
            float fL = zU ? cVar.l() : -1.0f;
            int i2 = 1;
            boolean zB = false;
            boolean z3 = (zU || this.e.isEmpty()) ? false : true;
            if (fL < lVar.m()) {
                fL = lVar.getHeight() - cVar.p;
            }
            ej.c cVar4 = null;
            if (zU) {
                i2 = 0;
            } else {
                this.b = false;
                a aVar = this.d;
                aVar.g = fL;
                aVar.a = lVar;
                aVar.e = cVar;
                this.e.c(aVar);
                f fVarD = this.d.d();
                float f = this.d.g;
                if (fVarD != null) {
                    int i3 = fVarD.a;
                    ej.c cVar5 = fVarD.c;
                    ej.c cVar6 = fVarD.f;
                    boolean z4 = fVarD.h;
                    i = i3;
                    z2 = fVarD.i;
                    cVar2 = cVar5;
                    cVar3 = cVar6;
                    z = z4;
                } else {
                    z = zU;
                    z2 = z3;
                    cVar2 = null;
                    cVar3 = null;
                    i = 0;
                }
                zB = b(false, cVar, lVar, f, cVar2, null);
                if (zB) {
                    fL = lVar.getHeight() - cVar.p;
                    z3 = true;
                } else {
                    boolean z5 = f >= ((float) lVar.m()) ? false : z2;
                    if (cVar3 != null) {
                        zB = zB;
                        z3 = z5;
                        zU = z;
                        cVar4 = cVar3;
                        i2 = i - 1;
                        fL = f;
                    } else {
                        z3 = z5;
                        fL = f;
                        i2 = i;
                    }
                }
                zU = z;
                cVar4 = cVar3;
            }
            if (gVar == null || !gVar.a(cVar, fL, i2, z3)) {
                if (zB) {
                    clear();
                }
                cVar.x(lVar, cVar.g(), fL);
                if (zU) {
                    return;
                }
                this.e.f(cVar4);
                this.e.a(cVar);
            }
        }

        @Override // jj.b.d, jj.b.c
        public boolean b(boolean z, ej.c cVar, l lVar, float f, ej.c cVar2, ej.c cVar3) {
            if (f >= lVar.m()) {
                if (cVar2 == null || cVar2.d() == lVar.getHeight()) {
                    return false;
                }
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: DanmakusRetainer.java */
    public static class c implements e {
        public fj.e a;
        public boolean b;
        public a c;

        /* JADX INFO: compiled from: DanmakusRetainer.java */
        public class a extends k.b<ej.c, f> {
            public l a;
            public int b = 0;
            public ej.c c = null;
            public ej.c d = null;
            public ej.c e = null;
            public ej.c f = null;
            public ej.c g = null;
            public boolean h = false;
            public boolean i = false;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public boolean f7j = false;

            public void c() {
                this.b = 0;
                this.f = null;
                this.e = null;
                this.d = null;
                this.c = null;
                this.f7j = false;
                this.i = false;
                this.h = false;
            }

            public a() {
            }

            /* JADX INFO: renamed from: e, reason: from bridge method before code generation */
            public int a(ej.c cVar) {
                if (c.this.b) {
                    return 1;
                }
                this.b++;
                ej.c cVar2 = this.g;
                if (cVar == cVar2) {
                    this.c = cVar;
                    this.e = null;
                    this.i = true;
                    this.f7j = false;
                    return 1;
                }
                if (this.d == null) {
                    this.d = cVar;
                }
                if (cVar2.p + cVar.l() > this.a.getHeight()) {
                    this.h = true;
                    return 1;
                }
                ej.c cVar3 = this.f;
                if (cVar3 == null || cVar3.i() >= cVar.i()) {
                    this.f = cVar;
                }
                l lVar = this.a;
                ej.c cVar4 = this.g;
                boolean zH = kj.a.h(lVar, cVar, cVar4, cVar4.f(), this.g.k().a);
                this.f7j = zH;
                if (zH) {
                    this.e = cVar;
                    return 0;
                }
                this.c = cVar;
                return 1;
            }

            /* JADX INFO: renamed from: f, reason: from bridge method before code generation */
            public f d() {
                f fVar = new f();
                fVar.a = this.b;
                fVar.c = this.d;
                fVar.b = this.c;
                fVar.d = this.e;
                fVar.e = this.f;
                fVar.g = this.h;
                fVar.h = this.i;
                fVar.i = this.f7j;
                return fVar;
            }
        }

        public c() {
            this.a = new fj.e(1);
            this.b = false;
            this.c = new a();
        }

        @Override // jj.b.e
        public void clear() {
            this.b = true;
            this.a.clear();
        }

        @Override // jj.b.e
        public void a(ej.c cVar, l lVar, g gVar) {
            boolean z;
            boolean z2;
            boolean z3;
            ej.c cVar2;
            ej.c cVar3;
            ej.c cVar4;
            ej.c cVar5;
            boolean z4;
            int i;
            float fM;
            ej.c cVar6;
            boolean z5;
            float fD;
            boolean z7;
            if (cVar.r()) {
                return;
            }
            float fM2 = lVar.m();
            boolean zU = cVar.u();
            int i2 = 1;
            int i3 = 0;
            boolean z8 = (zU || this.a.isEmpty()) ? false : true;
            int margin = lVar.getMargin();
            ej.c cVar7 = null;
            if (zU) {
                z = false;
            } else {
                this.b = false;
                a aVar = this.c;
                aVar.a = lVar;
                aVar.g = cVar;
                this.a.c(aVar);
                f fVarD = this.c.d();
                if (fVarD != null) {
                    int i4 = fVarD.a;
                    cVar2 = fVarD.b;
                    cVar3 = fVarD.c;
                    cVar4 = fVarD.d;
                    ej.c cVar8 = fVarD.e;
                    boolean z9 = fVarD.g;
                    z2 = fVarD.h;
                    z3 = fVarD.i;
                    i = i4;
                    z4 = z9;
                    cVar5 = cVar8;
                } else {
                    z2 = zU;
                    z3 = z8;
                    cVar2 = null;
                    cVar3 = null;
                    cVar4 = null;
                    cVar5 = null;
                    z4 = false;
                    i = 0;
                }
                if (cVar2 != null) {
                    fM = cVar4 != null ? cVar4.d() + margin : cVar2.l();
                    if (cVar2 != cVar) {
                        cVar6 = cVar2;
                        z2 = false;
                    } else {
                        cVar6 = null;
                    }
                    fD = fM;
                    z7 = z3;
                    z5 = true;
                } else if (z4 && cVar5 != null) {
                    cVar6 = null;
                    z2 = false;
                    fD = cVar5.l();
                    z7 = z3;
                    z5 = false;
                } else if (cVar4 != null) {
                    cVar6 = null;
                    z5 = true;
                    fD = cVar4.d() + margin;
                    z7 = false;
                } else if (cVar3 != null) {
                    fM = cVar3.l();
                    cVar6 = cVar3;
                    z2 = false;
                    fD = fM;
                    z7 = z3;
                    z5 = true;
                } else {
                    fM = lVar.m();
                    cVar6 = null;
                    fD = fM;
                    z7 = z3;
                    z5 = true;
                }
                boolean zB = z5 ? b(z4, cVar, lVar, fD, cVar3, cVar4) : false;
                if (zB) {
                    fD = lVar.m();
                    z7 = true;
                } else {
                    i2 = cVar6 != null ? i - 1 : i;
                }
                z = zB;
                if (fD == lVar.m()) {
                    zU = false;
                    z8 = z7;
                    cVar7 = cVar6;
                    fM2 = fD;
                    i3 = i2;
                } else {
                    i3 = i2;
                    z8 = z7;
                    zU = z2;
                    cVar7 = cVar6;
                    fM2 = fD;
                }
            }
            if (gVar == null || !gVar.a(cVar, fM2, i3, z8)) {
                if (z) {
                    clear();
                }
                cVar.x(lVar, cVar.g(), fM2);
                if (zU) {
                    return;
                }
                this.a.f(cVar7);
                this.a.a(cVar);
            }
        }

        public boolean b(boolean z, ej.c cVar, l lVar, float f, ej.c cVar2, ej.c cVar3) {
            if (f >= lVar.m()) {
                if ((cVar2 == null || cVar2.l() <= 0.0f) && f + cVar.p <= lVar.getHeight()) {
                    return false;
                }
                return true;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: DanmakusRetainer.java */
    public static class d extends c {
        public d() {
            super();
        }

        @Override // jj.b.c
        public boolean b(boolean z, ej.c cVar, l lVar, float f, ej.c cVar2, ej.c cVar3) {
            return f + cVar.p > ((float) lVar.getHeight());
        }
    }

    /* JADX INFO: compiled from: DanmakusRetainer.java */
    public interface e {
        void a(ej.c cVar, l lVar, g gVar);

        void clear();
    }

    /* JADX INFO: compiled from: DanmakusRetainer.java */
    public static class f {
        public int a;
        public ej.c b;
        public ej.c c;
        public ej.c d;
        public ej.c e;
        public ej.c f;
        public boolean g;
        public boolean h;
        public boolean i;

        public f() {
            this.a = 0;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = false;
            this.h = false;
            this.i = false;
        }
    }

    /* JADX INFO: compiled from: DanmakusRetainer.java */
    public interface g {
        boolean a(ej.c cVar, float f, int i, boolean z);
    }

    public void a(boolean z) {
        this.a = z ? new C0004b() : new c();
        this.b = z ? new C0004b() : new c();
        if (this.c == null) {
            this.c = new d();
        }
        if (this.d == null) {
            this.d = new C0004b();
        }
    }

    public void b() {
        e eVar = this.a;
        if (eVar != null) {
            eVar.clear();
        }
        e eVar2 = this.b;
        if (eVar2 != null) {
            eVar2.clear();
        }
        e eVar3 = this.c;
        if (eVar3 != null) {
            eVar3.clear();
        }
        e eVar4 = this.d;
        if (eVar4 != null) {
            eVar4.clear();
        }
    }

    public b(boolean z) {
        a(z);
    }

    public void c(ej.c cVar, l lVar, g gVar) {
        int type = cVar.getType();
        if (type != 1) {
            if (type != 4) {
                if (type != 5) {
                    if (type != 6) {
                        if (type == 7) {
                            cVar.x(lVar, 0.0f, 0.0f);
                            return;
                        }
                        return;
                    }
                    this.b.a(cVar, lVar, gVar);
                    return;
                }
                this.c.a(cVar, lVar, gVar);
                return;
            }
            this.d.a(cVar, lVar, gVar);
            return;
        }
        this.a.a(cVar, lVar, gVar);
    }

    public void d() {
        b();
    }
}
