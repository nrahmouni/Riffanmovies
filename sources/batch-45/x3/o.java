package x3;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: H264Reader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o implements m {
    public final b0 a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public o3.u j;
    public b k;
    public boolean l;
    public long m;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final t d = new t(7, 128);
    public final t e = new t(8, 128);
    public final t f = new t(6, 128);
    public final e5.r o = new e5.r();

    /* JADX INFO: compiled from: H264Reader.java */
    public static final class b {
        public final o3.u a;
        public final boolean b;
        public final boolean c;
        public final SparseArray<e5.o.b> d = new SparseArray<>();
        public final SparseArray<e5.o.a> e = new SparseArray<>();
        public final e5.s f;
        public byte[] g;
        public int h;
        public int i;
        public long j;
        public boolean k;
        public long l;
        public a m;
        public a n;
        public boolean o;
        public long p;
        public long q;
        public boolean r;

        /* JADX INFO: compiled from: H264Reader.java */
        public static final class a {
            public boolean a;
            public boolean b;
            public e5.o.b c;
            public int d;
            public int e;
            public int f;
            public int g;
            public boolean h;
            public boolean i;
            public boolean j;
            public boolean k;
            public int l;
            public int m;
            public int n;
            public int o;
            public int p;

            public a() {
            }

            public void b() {
                this.b = false;
                this.a = false;
            }

            public final boolean c(a aVar) {
                boolean z;
                boolean z2;
                if (this.a) {
                    if (!aVar.a || this.f != aVar.f || this.g != aVar.g || this.h != aVar.h) {
                        return true;
                    }
                    if (this.i && aVar.i && this.j != aVar.j) {
                        return true;
                    }
                    int i = this.d;
                    int i2 = aVar.d;
                    if (i != i2 && (i == 0 || i2 == 0)) {
                        return true;
                    }
                    int i3 = this.c.k;
                    if (i3 == 0 && aVar.c.k == 0 && (this.m != aVar.m || this.n != aVar.n)) {
                        return true;
                    }
                    if ((i3 == 1 && aVar.c.k == 1 && (this.o != aVar.o || this.p != aVar.p)) || (z = this.k) != (z2 = aVar.k)) {
                        return true;
                    }
                    if (z && z2 && this.l != aVar.l) {
                        return true;
                    }
                }
                return false;
            }

            public boolean d() {
                int i;
                return this.b && ((i = this.e) == 7 || i == 2);
            }

            public void e(e5.o.b bVar, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z6, int i5, int i6, int i7, int i8, int i9) {
                this.c = bVar;
                this.d = i;
                this.e = i2;
                this.f = i3;
                this.g = i4;
                this.h = z;
                this.i = z2;
                this.j = z3;
                this.k = z6;
                this.l = i5;
                this.m = i6;
                this.n = i7;
                this.o = i8;
                this.p = i9;
                this.a = true;
                this.b = true;
            }

            public void f(int i) {
                this.e = i;
                this.b = true;
            }
        }

        public void g() {
            this.k = false;
            this.o = false;
            this.n.b();
        }

        /* JADX WARN: Code duplicated, block: B:53:0x00ff */
        /* JADX WARN: Code duplicated, block: B:54:0x0102 */
        /* JADX WARN: Code duplicated, block: B:56:0x0106 */
        /* JADX WARN: Code duplicated, block: B:58:0x010e */
        /* JADX WARN: Code duplicated, block: B:59:0x010f */
        /* JADX WARN: Code duplicated, block: B:60:0x0118 */
        /* JADX WARN: Code duplicated, block: B:63:0x011e */
        /* JADX WARN: Code duplicated, block: B:65:0x0128 */
        /* JADX WARN: Code duplicated, block: B:66:0x0129 */
        /* JADX WARN: Code duplicated, block: B:74:0x0152 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class c5g5rj.w888ba$znv64g
        	at c5g5rj.w888ba.v3uzmn(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:17)
        	at usa6cy.vk34n7.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
        	at rk6g8a.aq9rv5.ur5k65(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:14)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.xp45qt(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:102)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.k9tktj(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:74)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.sy8xg2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:21)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.agw53h(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
        	at hxx7mf.aq9rv5.apply(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:44)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:32)
         */
        public void a(byte[] bArr, int i, int i2) {
            boolean z;
            boolean zD;
            boolean z2;
            int iH;
            int i3;
            int i4;
            int iG;
            int iE;
            if (this.k) {
                int i5 = i2 - i;
                byte[] bArr2 = this.g;
                int length = bArr2.length;
                int i6 = this.h;
                if (length < i6 + i5) {
                    this.g = Arrays.copyOf(bArr2, (i6 + i5) * 2);
                }
                System.arraycopy(bArr, i, this.g, this.h, i5);
                int i7 = this.h + i5;
                this.h = i7;
                int iG2 = 0;
                int i8 = 0;
                boolean z3 = false;
                this.f.i(this.g, 0, i7);
                if (this.f.b(8)) {
                    this.f.k();
                    int iE2 = this.f.e(2);
                    this.f.l(5);
                    if (this.f.c()) {
                        this.f.h();
                        if (this.f.c()) {
                            int iH2 = this.f.h();
                            if (!this.c) {
                                this.k = false;
                                this.n.f(iH2);
                                return;
                            }
                            if (this.f.c()) {
                                int iH3 = this.f.h();
                                if (this.e.indexOfKey(iH3) < 0) {
                                    this.k = false;
                                    return;
                                }
                                e5.o.a aVar = this.e.get(iH3);
                                e5.o.b bVar = this.d.get(aVar.b);
                                if (bVar.h) {
                                    if (!this.f.b(2)) {
                                        return;
                                    } else {
                                        this.f.l(2);
                                    }
                                }
                                if (this.f.b(bVar.j)) {
                                    int iE3 = this.f.e(bVar.j);
                                    if (!bVar.i) {
                                        if (this.f.b(1)) {
                                            boolean zD2 = this.f.d();
                                            if (!zD2) {
                                                z = zD2;
                                            } else {
                                                if (!this.f.b(1)) {
                                                    return;
                                                }
                                                z = zD2;
                                                z3 = true;
                                                zD = this.f.d();
                                            }
                                            if (this.i == 5) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                iH = 0;
                                            } else if (!this.f.c()) {
                                                return;
                                            } else {
                                                iH = this.f.h();
                                            }
                                            i3 = bVar.k;
                                            if (i3 != 0) {
                                                if (this.f.b(bVar.l)) {
                                                    iE = this.f.e(bVar.l);
                                                    if (aVar.c || z) {
                                                        i4 = iE;
                                                    } else {
                                                        if (!this.f.c()) {
                                                            return;
                                                        }
                                                        iG2 = this.f.g();
                                                        i4 = iE;
                                                    }
                                                    iG = 0;
                                                    this.n.e(bVar, iE2, iH2, iE3, iH3, z, z3, zD, z2, iH, i4, iG2, i8, iG);
                                                    this.k = false;
                                                }
                                                return;
                                            }
                                            if (i3 == 1 || bVar.m) {
                                                i4 = 0;
                                            } else {
                                                if (!this.f.c()) {
                                                    return;
                                                }
                                                int iG3 = this.f.g();
                                                if (!aVar.c || z) {
                                                    i8 = iG3;
                                                    i4 = 0;
                                                    iG2 = 0;
                                                    iG = 0;
                                                } else {
                                                    if (!this.f.c()) {
                                                        return;
                                                    }
                                                    iG = this.f.g();
                                                    i8 = iG3;
                                                    i4 = 0;
                                                    iG2 = 0;
                                                }
                                            }
                                            this.n.e(bVar, iE2, iH2, iE3, iH3, z, z3, zD, z2, iH, i4, iG2, i8, iG);
                                            this.k = false;
                                            iG = 0;
                                            this.n.e(bVar, iE2, iH2, iE3, iH3, z, z3, zD, z2, iH, i4, iG2, i8, iG);
                                            this.k = false;
                                        }
                                        return;
                                    }
                                    z = false;
                                    zD = false;
                                    if (this.i == 5) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        iH = 0;
                                    } else if (!this.f.c()) {
                                        return;
                                    } else {
                                        iH = this.f.h();
                                    }
                                    i3 = bVar.k;
                                    if (i3 != 0) {
                                        if (i3 == 1) {
                                        }
                                        i4 = 0;
                                    } else {
                                        if (this.f.b(bVar.l)) {
                                            return;
                                        }
                                        iE = this.f.e(bVar.l);
                                        if (aVar.c) {
                                        }
                                        i4 = iE;
                                    }
                                    iG = 0;
                                    this.n.e(bVar, iE2, iH2, iE3, iH3, z, z3, zD, z2, iH, i4, iG2, i8, iG);
                                    this.k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public boolean b(long j, int i, boolean z, boolean z2) {
            boolean z3 = false;
            if (this.i == 9 || (this.c && this.n.c(this.m))) {
                if (z && this.o) {
                    d(i + ((int) (j - this.j)));
                }
                this.p = this.j;
                this.q = this.l;
                this.r = false;
                this.o = true;
            }
            if (this.b) {
                z2 = this.n.d();
            }
            boolean z6 = this.r;
            int i2 = this.i;
            if (i2 == 5 || (z2 && i2 == 1)) {
                z3 = true;
            }
            boolean z7 = z6 | z3;
            this.r = z7;
            return z7;
        }

        public boolean c() {
            return this.c;
        }

        public final void d(int i) {
            boolean z = this.r;
            this.a.c(this.q, z ? 1 : 0, (int) (this.j - this.p), i, null);
        }

        public void e(e5.o.a aVar) {
            this.e.append(aVar.a, aVar);
        }

        public void f(e5.o.b bVar) {
            this.d.append(bVar.d, bVar);
        }

        public void h(long j, int i, long j2) {
            this.i = i;
            this.l = j2;
            this.j = j;
            if (!this.b || i != 1) {
                if (!this.c) {
                    return;
                }
                if (i != 5 && i != 1 && i != 2) {
                    return;
                }
            }
            a aVar = this.m;
            this.m = this.n;
            this.n = aVar;
            aVar.b();
            this.h = 0;
            this.k = true;
        }

        public b(o3.u uVar, boolean z, boolean z2) {
            this.a = uVar;
            this.b = z;
            this.c = z2;
            this.m = new a();
            this.n = new a();
            byte[] bArr = new byte[128];
            this.g = bArr;
            this.f = new e5.s(bArr, 0, 0);
            g();
        }
    }

    public void packetFinished() {
    }

    public final void c(long j, int i, int i2, long j2) {
        if (!this.l || this.k.c()) {
            this.d.b(i2);
            this.e.b(i2);
            if (this.l) {
                if (this.d.c()) {
                    t tVar = this.d;
                    this.k.f(e5.o.i(tVar.d, 3, tVar.e));
                    this.d.d();
                } else if (this.e.c()) {
                    t tVar2 = this.e;
                    this.k.e(e5.o.h(tVar2.d, 3, tVar2.e));
                    this.e.d();
                }
            } else if (this.d.c() && this.e.c()) {
                ArrayList arrayList = new ArrayList();
                t tVar3 = this.d;
                arrayList.add(Arrays.copyOf(tVar3.d, tVar3.e));
                t tVar4 = this.e;
                arrayList.add(Arrays.copyOf(tVar4.d, tVar4.e));
                t tVar5 = this.d;
                e5.o.b bVarI = e5.o.i(tVar5.d, 3, tVar5.e);
                t tVar6 = this.e;
                e5.o.a aVarH = e5.o.h(tVar6.d, 3, tVar6.e);
                this.j.a(Format.B(this.i, "video/avc", e5.c.c(bVarI.a, bVarI.b, bVarI.c), -1, -1, bVarI.e, bVarI.f, -1.0f, arrayList, -1, bVarI.g, null));
                this.l = true;
                this.k.f(bVarI);
                this.k.e(aVarH);
                this.d.d();
                this.e.d();
            }
        }
        if (this.f.b(i2)) {
            t tVar7 = this.f;
            this.o.J(this.f.d, e5.o.k(tVar7.d, tVar7.e));
            this.o.L(4);
            this.a.a(j2, this.o);
        }
        if (this.k.b(j, i, this.l, this.n)) {
            this.n = false;
        }
    }

    public final void d(byte[] bArr, int i, int i2) {
        if (!this.l || this.k.c()) {
            this.d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }

    public final void e(long j, int i, long j2) {
        if (!this.l || this.k.c()) {
            this.d.e(i);
            this.e.e(i);
        }
        this.f.e(i);
        this.k.h(j, i, j2);
    }

    public void packetStarted(long j, int i) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    public void seek() {
        e5.o.a(this.h);
        this.d.d();
        this.e.d();
        this.f.d();
        this.k.g();
        this.g = 0L;
        this.n = false;
    }

    public o(b0 b0Var, boolean z, boolean z2) {
        this.a = b0Var;
        this.b = z;
        this.c = z2;
    }

    public void a(e5.r rVar) {
        int i;
        int iC = rVar.c();
        int iD = rVar.d();
        byte[] bArr = rVar.a;
        this.g += (long) rVar.a();
        this.j.d(rVar, rVar.a());
        while (true) {
            int iC2 = e5.o.c(bArr, iC, iD, this.h);
            if (iC2 == iD) {
                d(bArr, iC, iD);
                return;
            }
            int iF = e5.o.f(bArr, iC2);
            int i2 = iC2 - iC;
            if (i2 > 0) {
                d(bArr, iC, iC2);
            }
            int i3 = iD - iC2;
            long j = this.g - ((long) i3);
            if (i2 < 0) {
                i = -i2;
            } else {
                i = 0;
            }
            c(j, i3, i, this.m);
            e(j, iF, this.m);
            iC = iC2 + 3;
        }
    }

    public void b(o3.i iVar, h0.d dVar) {
        dVar.a();
        this.i = dVar.b();
        o3.u uVarTrack = iVar.track(dVar.c(), 2);
        this.j = uVarTrack;
        this.k = new b(uVarTrack, this.b, this.c);
        this.a.b(iVar, dVar);
    }
}
