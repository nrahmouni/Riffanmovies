package x3;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: TsExtractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class g0 implements o3.g {
    public static final o3.k s = new o3.k() { // from class: x3.f0
        public final o3.g[] createExtractors() {
            return g0.v();
        }
    };
    public final int a;
    public final List<e5.d0> b;
    public final e5.r c;
    public final SparseIntArray d;
    public final h0.c e;
    public final SparseArray<h0> f;
    public final SparseBooleanArray g;
    public final SparseBooleanArray h;
    public final e0 i;
    public d0 j;
    public o3.i k;
    public int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public h0 p;
    public int q;
    public int r;

    /* JADX INFO: compiled from: TsExtractor.java */
    public class a implements z {
        public final e5.q a = new e5.q(new byte[4]);

        public void b(e5.d0 d0Var, o3.i iVar, h0.d dVar) {
        }

        public a() {
        }

        public void a(e5.r rVar) {
            if (rVar.y() != 0 || (rVar.y() & 128) == 0) {
                return;
            }
            rVar.M(6);
            int iA = rVar.a() / 4;
            for (int i = 0; i < iA; i++) {
                rVar.g(this.a, 4);
                int iH = this.a.h(16);
                this.a.q(3);
                if (iH == 0) {
                    this.a.q(13);
                } else {
                    int iH2 = this.a.h(13);
                    g0.this.f.put(iH2, new a0(g0.this.new b(iH2)));
                    g0.j(g0.this);
                }
            }
            if (g0.this.a != 2) {
                g0.this.f.remove(0);
            }
        }
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    public class b implements z {
        public final e5.q a = new e5.q(new byte[5]);
        public final SparseArray<h0> b = new SparseArray<>();
        public final SparseIntArray c = new SparseIntArray();
        public final int d;

        public void b(e5.d0 d0Var, o3.i iVar, h0.d dVar) {
        }

        public b(int i) {
            this.d = i;
        }

        public void a(e5.r rVar) {
            e5.d0 d0Var;
            if (rVar.y() != 2) {
                return;
            }
            if (g0.this.a == 1 || g0.this.a == 2 || g0.this.l == 1) {
                d0Var = (e5.d0) g0.this.b.get(0);
            } else {
                d0Var = new e5.d0(((e5.d0) g0.this.b.get(0)).c());
                g0.this.b.add(d0Var);
            }
            if ((rVar.y() & 128) == 0) {
                return;
            }
            rVar.M(1);
            int iE = rVar.E();
            int i = 3;
            rVar.M(3);
            rVar.g(this.a, 2);
            this.a.q(3);
            int i2 = 13;
            g0.this.r = this.a.h(13);
            rVar.g(this.a, 2);
            int i3 = 4;
            this.a.q(4);
            rVar.M(this.a.h(12));
            if (g0.this.a == 2 && g0.this.p == null) {
                h0.b bVar = new h0.b(21, null, null, e5.h0.f);
                g0 g0Var = g0.this;
                g0Var.p = g0Var.e.a(21, bVar);
                g0.this.p.b(d0Var, g0.this.k, new h0.d(iE, 21, 8192));
            }
            this.b.clear();
            this.c.clear();
            int iA = rVar.a();
            while (iA > 0) {
                rVar.g(this.a, 5);
                int iH = this.a.h(8);
                this.a.q(i);
                int iH2 = this.a.h(i2);
                this.a.q(i3);
                int iH3 = this.a.h(12);
                h0.b bVarC = c(rVar, iH3);
                if (iH == 6) {
                    iH = bVarC.a;
                }
                iA -= iH3 + 5;
                int i4 = g0.this.a == 2 ? iH : iH2;
                if (!g0.this.g.get(i4)) {
                    h0 h0VarA = (g0.this.a == 2 && iH == 21) ? g0.this.p : g0.this.e.a(iH, bVarC);
                    if (g0.this.a != 2 || iH2 < this.c.get(i4, 8192)) {
                        this.c.put(i4, iH2);
                        this.b.put(i4, h0VarA);
                    }
                }
                i = 3;
                i3 = 4;
                i2 = 13;
            }
            int size = this.c.size();
            for (int i5 = 0; i5 < size; i5++) {
                int iKeyAt = this.c.keyAt(i5);
                int iValueAt = this.c.valueAt(i5);
                g0.this.g.put(iKeyAt, true);
                g0.this.h.put(iValueAt, true);
                h0 h0VarValueAt = this.b.valueAt(i5);
                if (h0VarValueAt != null) {
                    if (h0VarValueAt != g0.this.p) {
                        h0VarValueAt.b(d0Var, g0.this.k, new h0.d(iE, iKeyAt, 8192));
                    }
                    g0.this.f.put(iValueAt, h0VarValueAt);
                }
            }
            if (g0.this.a == 2) {
                if (g0.this.m) {
                    return;
                }
                g0.this.k.endTracks();
                g0.this.l = 0;
                g0.this.m = true;
                return;
            }
            g0.this.f.remove(this.d);
            g0 g0Var2 = g0.this;
            g0Var2.l = g0Var2.a != 1 ? g0.this.l - 1 : 0;
            if (g0.this.l == 0) {
                g0.this.k.endTracks();
                g0.this.m = true;
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0042 */
        /* JADX WARN: Code duplicated, block: B:21:0x0053 */
        /* JADX WARN: Code duplicated, block: B:24:0x0059 */
        public final h0.b c(e5.r rVar, int i) {
            int iC = rVar.c();
            int i2 = i + iC;
            String strTrim = null;
            int i3 = -1;
            ArrayList arrayList = null;
            while (rVar.c() < i2) {
                int iY = rVar.y();
                int iC2 = rVar.c() + rVar.y();
                if (iY == 5) {
                    long jA = rVar.A();
                    if (jA != 1094921523) {
                        if (jA != 1161904947) {
                            if (jA == 1094921524) {
                                i3 = 172;
                            } else if (jA == 1212503619) {
                                i3 = 36;
                            }
                        } else {
                            i3 = 135;
                        }
                    } else {
                        i3 = 129;
                    }
                } else if (iY == 106) {
                    i3 = 129;
                } else if (iY == 122) {
                    i3 = 135;
                } else if (iY == 127) {
                    if (rVar.y() == 21) {
                        i3 = 172;
                    }
                } else if (iY == 123) {
                    i3 = 138;
                } else if (iY == 10) {
                    strTrim = rVar.v(3).trim();
                } else if (iY == 89) {
                    arrayList = new ArrayList();
                    while (rVar.c() < iC2) {
                        String strTrim2 = rVar.v(3).trim();
                        int iY2 = rVar.y();
                        byte[] bArr = new byte[4];
                        rVar.h(bArr, 0, 4);
                        arrayList.add(new h0.a(strTrim2, iY2, bArr));
                    }
                    i3 = 89;
                }
                rVar.M(iC2 - rVar.c());
            }
            rVar.L(i2);
            return new h0.b(i3, strTrim, arrayList, Arrays.copyOfRange(rVar.a, iC, i2));
        }
    }

    public g0() {
        this(0);
    }

    public static /* synthetic */ o3.g[] v() {
        return new o3.g[]{new g0()};
    }

    public void release() {
    }

    public g0(int i) {
        this(1, i);
    }

    public static /* synthetic */ int j(g0 g0Var) {
        int i = g0Var.l;
        g0Var.l = i + 1;
        return i;
    }

    public boolean a(o3.h hVar) throws InterruptedException, IOException {
        boolean z;
        byte[] bArr = this.c.a;
        hVar.peekFully(bArr, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    z = true;
                    break;
                }
                if (bArr[(i2 * 188) + i] != 71) {
                    z = false;
                    break;
                }
                i2++;
            }
            if (z) {
                hVar.skipFully(i);
                return true;
            }
        }
        return false;
    }

    public int b(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        long length = hVar.getLength();
        if (this.m) {
            if (((length == -1 || this.a == 2) ? false : true) && !this.i.d()) {
                return this.i.e(hVar, rVar, this.r);
            }
            w(length);
            if (this.o) {
                this.o = false;
                seek(0L, 0L);
                if (hVar.getPosition() != 0) {
                    rVar.a = 0L;
                    return 1;
                }
            }
            d0 d0Var = this.j;
            if (d0Var != null && d0Var.d()) {
                return this.j.c(hVar, rVar);
            }
        }
        if (!t(hVar)) {
            return -1;
        }
        int iU = u();
        int iD = this.c.d();
        if (iU > iD) {
            return 0;
        }
        int iJ = this.c.j();
        if ((8388608 & iJ) != 0) {
            this.c.L(iU);
            return 0;
        }
        int i = ((4194304 & iJ) != 0 ? 1 : 0) | 0;
        int i2 = (2096896 & iJ) >> 8;
        boolean z = (iJ & 32) != 0;
        h0 h0Var = (iJ & 16) != 0 ? this.f.get(i2) : null;
        if (h0Var == null) {
            this.c.L(iU);
            return 0;
        }
        if (this.a != 2) {
            int i3 = iJ & 15;
            int i4 = this.d.get(i2, i3 - 1);
            this.d.put(i2, i3);
            if (i4 == i3) {
                this.c.L(iU);
                return 0;
            }
            if (i3 != ((i4 + 1) & 15)) {
                h0Var.seek();
            }
        }
        if (z) {
            int iY = this.c.y();
            i |= (this.c.y() & 64) != 0 ? 2 : 0;
            this.c.M(iY - 1);
        }
        boolean z2 = this.m;
        if (y(i2)) {
            this.c.K(iU);
            h0Var.a(this.c, i);
            this.c.K(iD);
        }
        if (this.a != 2 && !z2 && this.m && length != -1) {
            this.o = true;
        }
        this.c.L(iU);
        return 0;
    }

    public void c(o3.i iVar) {
        this.k = iVar;
    }

    public void seek(long j, long j2) {
        d0 d0Var;
        e5.a.f(this.a != 2);
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            e5.d0 d0Var2 = this.b.get(i);
            if ((d0Var2.e() == -9223372036854775807L) || (d0Var2.e() != 0 && d0Var2.c() != j2)) {
                d0Var2.g();
                d0Var2.h(j2);
            }
        }
        if (j2 != 0 && (d0Var = this.j) != null) {
            d0Var.h(j2);
        }
        this.c.G();
        this.d.clear();
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            this.f.valueAt(i2).seek();
        }
        this.q = 0;
    }

    public final boolean t(o3.h hVar) throws InterruptedException, IOException {
        e5.r rVar = this.c;
        byte[] bArr = rVar.a;
        if (9400 - rVar.c() < 188) {
            int iA = this.c.a();
            if (iA > 0) {
                System.arraycopy(bArr, this.c.c(), bArr, 0, iA);
            }
            this.c.J(bArr, iA);
        }
        while (this.c.a() < 188) {
            int iD = this.c.d();
            int i = hVar.read(bArr, iD, 9400 - iD);
            if (i == -1) {
                return false;
            }
            this.c.K(iD + i);
        }
        return true;
    }

    public final int u() throws ParserException {
        int iC = this.c.c();
        int iD = this.c.d();
        int iA = i0.a(this.c.a, iC, iD);
        this.c.L(iA);
        int i = iA + 188;
        if (i > iD) {
            int i2 = this.q + (iA - iC);
            this.q = i2;
            if (this.a == 2 && i2 > 376) {
                throw new ParserException("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            this.q = 0;
        }
        return i;
    }

    public final void w(long j) {
        if (this.n) {
            return;
        }
        this.n = true;
        if (this.i.b() == -9223372036854775807L) {
            this.k.c(new o3.s.b(this.i.b()));
            return;
        }
        d0 d0Var = new d0(this.i.c(), this.i.b(), j, this.r);
        this.j = d0Var;
        this.k.c(d0Var.b());
    }

    public final void x() {
        this.g.clear();
        this.f.clear();
        SparseArray<h0> sparseArrayCreateInitialPayloadReaders = this.e.createInitialPayloadReaders();
        int size = sparseArrayCreateInitialPayloadReaders.size();
        for (int i = 0; i < size; i++) {
            this.f.put(sparseArrayCreateInitialPayloadReaders.keyAt(i), sparseArrayCreateInitialPayloadReaders.valueAt(i));
        }
        this.f.put(0, new a0(new a()));
        this.p = null;
    }

    public final boolean y(int i) {
        return this.a == 2 || this.m || !this.h.get(i, false);
    }

    public g0(int i, int i2) {
        this(i, new e5.d0(0L), new j(i2));
    }

    public g0(int i, e5.d0 d0Var, h0.c cVar) {
        this.e = (h0.c) e5.a.e(cVar);
        this.a = i;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(d0Var);
        } else {
            this.b = Collections.singletonList(d0Var);
        }
        this.c = new e5.r(new byte[9400], 0);
        this.g = new SparseBooleanArray();
        this.h = new SparseBooleanArray();
        this.f = new SparseArray<>();
        this.d = new SparseIntArray();
        this.i = new e0();
        this.r = -1;
        x();
    }
}
