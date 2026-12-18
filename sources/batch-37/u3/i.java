package u3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import e5.r;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import o3.s;
import o3.t;
import o3.u;

/* JADX INFO: compiled from: Mp4Extractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i implements o3.g, s {
    public static final o3.k v = new o3.k() { // from class: u3.h
        public final o3.g[] createExtractors() {
            return i.j();
        }
    };
    public final int a;
    public final r b;
    public final r c;
    public final r d;
    public final r e;
    public final ArrayDeque<u3.a.C0038a> f;
    public int g;
    public int h;
    public long i;
    public int j;
    public r k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f73l;
    public int m;
    public int n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public o3.i f74p;
    public a[] q;
    public long[][] r;
    public int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f75t;
    public boolean u;

    public i() {
        this(0);
    }

    public static long[][] e(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i = 0; i < aVarArr.length; i++) {
            jArr[i] = new long[aVarArr[i].b.b];
            jArr2[i] = aVarArr[i].b.f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < aVarArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < aVarArr.length; i4++) {
                if (!zArr[i4]) {
                    long j3 = jArr2[i4];
                    if (j3 <= j2) {
                        i3 = i4;
                        j2 = j3;
                    }
                }
            }
            int i5 = iArr[i3];
            long[] jArr3 = jArr[i3];
            jArr3[i5] = j;
            o oVar = aVarArr[i3].b;
            j += (long) oVar.d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr3.length) {
                jArr2[i3] = oVar.f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    public static /* synthetic */ o3.g[] j() {
        return new o3.g[]{new i()};
    }

    public static boolean s(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473;
    }

    public static boolean t(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    public final void f() {
        this.g = 0;
        this.j = 0;
    }

    public boolean isSeekable() {
        return true;
    }

    public void release() {
    }

    /* JADX INFO: compiled from: Mp4Extractor.java */
    public static final class a {
        public final l a;
        public final o b;
        public final u c;
        public int d;

        public a(l lVar, o oVar, u uVar) {
            this.a = lVar;
            this.b = oVar;
            this.c = uVar;
        }
    }

    public i(int i) {
        this.a = i;
        this.e = new r(16);
        this.f = new ArrayDeque<>();
        this.b = new r(e5.o.a);
        this.c = new r(4);
        this.d = new r();
        this.f73l = -1;
    }

    public static boolean n(r rVar) {
        rVar.L(8);
        if (rVar.j() == 1903435808) {
            return true;
        }
        rVar.M(4);
        while (rVar.a() > 0) {
            if (rVar.j() == 1903435808) {
                return true;
            }
        }
        return false;
    }

    public int b(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        while (true) {
            int i = this.g;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return r(hVar, rVar);
                    }
                    throw new IllegalStateException();
                }
                if (q(hVar, rVar)) {
                    return 1;
                }
            } else if (!p(hVar)) {
                return -1;
            }
        }
    }

    public void c(o3.i iVar) {
        this.f74p = iVar;
    }

    public long getDurationUs() {
        return this.f75t;
    }

    public s.a getSeekPoints(long j) {
        long j2;
        long jK;
        long j3;
        long j4;
        int iB;
        a[] aVarArr = this.q;
        if (aVarArr.length == 0) {
            return new s.a(t.c);
        }
        int i = this.s;
        if (i != -1) {
            o oVar = aVarArr[i].b;
            int iG = g(oVar, j);
            if (iG == -1) {
                return new s.a(t.c);
            }
            long j5 = oVar.f[iG];
            j2 = oVar.c[iG];
            if (j5 >= j || iG >= oVar.b - 1 || (iB = oVar.b(j)) == -1 || iB == iG) {
                j4 = -1;
                j3 = -9223372036854775807L;
            } else {
                j3 = oVar.f[iB];
                j4 = oVar.c[iB];
            }
            jK = j4;
            j = j5;
        } else {
            j2 = Long.MAX_VALUE;
            jK = -1;
            j3 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            a[] aVarArr2 = this.q;
            if (i2 >= aVarArr2.length) {
                break;
            }
            if (i2 != this.s) {
                o oVar2 = aVarArr2[i2].b;
                long jK2 = k(oVar2, j, j2);
                if (j3 != -9223372036854775807L) {
                    jK = k(oVar2, j3, jK);
                }
                j2 = jK2;
            }
            i2++;
        }
        t tVar = new t(j, j2);
        return j3 == -9223372036854775807L ? new s.a(tVar) : new s.a(tVar, new t(j3, jK));
    }

    public final int h(long j) {
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        boolean z3 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            a[] aVarArr = this.q;
            if (i3 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i3];
            int i4 = aVar.d;
            o oVar = aVar.b;
            if (i4 != oVar.b) {
                long j5 = oVar.c[i4];
                long j6 = this.r[i3][i4];
                long j7 = j5 - j;
                boolean z4 = j7 < 0 || j7 >= 262144;
                if ((!z4 && z3) || (z4 == z3 && j7 < j4)) {
                    z3 = z4;
                    j4 = j7;
                    i2 = i3;
                    j3 = j6;
                }
                if (j6 < j2) {
                    z = z4;
                    i = i3;
                    j2 = j6;
                }
            }
            i3++;
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + 10485760) ? i2 : i;
    }

    public final ArrayList<o> i(u3.a.C0038a c0038a, o3.o oVar, boolean z) throws ParserException {
        l lVarV;
        ArrayList<o> arrayList = new ArrayList<>();
        for (int i = 0; i < c0038a.d.size(); i++) {
            u3.a.C0038a c0038a2 = c0038a.d.get(i);
            if (c0038a2.a == 1953653099 && (lVarV = b.v(c0038a2, c0038a.g(1836476516), -9223372036854775807L, null, z, this.u)) != null) {
                o oVarR = b.r(lVarV, c0038a2.f(1835297121).f(1835626086).f(1937007212), oVar);
                if (oVarR.b != 0) {
                    arrayList.add(oVarR);
                }
            }
        }
        return arrayList;
    }

    public final void l(o3.h hVar) throws InterruptedException, IOException {
        this.d.H(8);
        hVar.peekFully(this.d.a, 0, 8);
        this.d.M(4);
        if (this.d.j() == 1751411826) {
            hVar.resetPeekPosition();
        } else {
            hVar.skipFully(4);
        }
    }

    public final void m(long j) throws ParserException {
        while (!this.f.isEmpty() && this.f.peek().b == j) {
            u3.a.C0038a c0038aPop = this.f.pop();
            if (c0038aPop.a == 1836019574) {
                o(c0038aPop);
                this.f.clear();
                this.g = 2;
            } else if (!this.f.isEmpty()) {
                this.f.peek().d(c0038aPop);
            }
        }
        if (this.g != 2) {
            f();
        }
    }

    public final void o(u3.a.C0038a c0038a) throws ParserException {
        Metadata metadataW;
        o oVar;
        long j;
        ArrayList arrayList = new ArrayList();
        o3.o oVar2 = new o3.o();
        u3.a.b bVarG = c0038a.g(1969517665);
        if (bVarG != null) {
            metadataW = b.w(bVarG, this.u);
            if (metadataW != null) {
                oVar2.c(metadataW);
            }
        } else {
            metadataW = null;
        }
        u3.a.C0038a c0038aF = c0038a.f(1835365473);
        Metadata metadataL = c0038aF != null ? b.l(c0038aF) : null;
        ArrayList<o> arrayListI = i(c0038a, oVar2, (this.a & 1) != 0);
        int size = arrayListI.size();
        long j2 = -9223372036854775807L;
        long j3 = -9223372036854775807L;
        int i = 0;
        int size2 = -1;
        while (i < size) {
            o oVar3 = arrayListI.get(i);
            l lVar = oVar3.a;
            long j4 = lVar.e;
            if (j4 != j2) {
                j = j4;
                oVar = oVar3;
            } else {
                oVar = oVar3;
                j = oVar.h;
            }
            long jMax = Math.max(j3, j);
            ArrayList<o> arrayList2 = arrayListI;
            int i2 = size;
            a aVar = new a(lVar, oVar, this.f74p.track(i, lVar.b));
            Format formatJ = lVar.f.j(oVar.e + 30);
            if (lVar.b == 2 && j > 0) {
                int i3 = oVar.b;
                if (i3 > 1) {
                    formatJ = formatJ.f(i3 / (j / 1000000.0f));
                }
            }
            aVar.c.a(g.a(lVar.b, formatJ, metadataW, metadataL, oVar2));
            if (lVar.b == 2 && size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(aVar);
            i++;
            arrayListI = arrayList2;
            size = i2;
            j3 = jMax;
            j2 = -9223372036854775807L;
        }
        this.s = size2;
        this.f75t = j3;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        this.q = aVarArr;
        this.r = e(aVarArr);
        this.f74p.endTracks();
        this.f74p.c(this);
    }

    public final boolean p(o3.h hVar) throws InterruptedException, IOException {
        if (this.j == 0) {
            if (!hVar.readFully(this.e.a, 0, 8, true)) {
                return false;
            }
            this.j = 8;
            this.e.L(0);
            this.i = this.e.A();
            this.h = this.e.j();
        }
        long j = this.i;
        if (j == 1) {
            hVar.readFully(this.e.a, 8, 8);
            this.j += 8;
            this.i = this.e.D();
        } else if (j == 0) {
            long length = hVar.getLength();
            if (length == -1 && !this.f.isEmpty()) {
                length = this.f.peek().b;
            }
            if (length != -1) {
                this.i = (length - hVar.getPosition()) + ((long) this.j);
            }
        }
        if (this.i < this.j) {
            throw new ParserException("Atom size less than header length (unsupported).");
        }
        if (s(this.h)) {
            long position = hVar.getPosition();
            long j2 = this.i;
            int i = this.j;
            long j3 = (position + j2) - ((long) i);
            if (j2 != i && this.h == 1835365473) {
                l(hVar);
            }
            this.f.push(new u3.a.C0038a(this.h, j3));
            if (this.i == this.j) {
                m(j3);
            } else {
                f();
            }
        } else if (t(this.h)) {
            e5.a.f(this.j == 8);
            e5.a.f(this.i <= 2147483647L);
            r rVar = new r((int) this.i);
            this.k = rVar;
            System.arraycopy(this.e.a, 0, rVar.a, 0, 8);
            this.g = 1;
        } else {
            this.k = null;
            this.g = 1;
        }
        return true;
    }

    public final boolean q(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        boolean z;
        long j = this.i - ((long) this.j);
        long position = hVar.getPosition() + j;
        r rVar2 = this.k;
        if (rVar2 == null) {
            if (j < 262144) {
                hVar.skipFully((int) j);
            } else {
                rVar.a = hVar.getPosition() + j;
                z = true;
            }
            m(position);
            return (z || this.g == 2) ? false : true;
        }
        hVar.readFully(rVar2.a, this.j, (int) j);
        if (this.h == 1718909296) {
            this.u = n(this.k);
        } else if (!this.f.isEmpty()) {
            this.f.peek().e(new u3.a.b(this.h, this.k));
        }
        z = false;
        m(position);
        if (z) {
        }
    }

    public final int r(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        long position = hVar.getPosition();
        if (this.f73l == -1) {
            int iH = h(position);
            this.f73l = iH;
            if (iH == -1) {
                return -1;
            }
        }
        a aVar = this.q[this.f73l];
        u uVar = aVar.c;
        int i = aVar.d;
        o oVar = aVar.b;
        long j = oVar.c[i];
        int i2 = oVar.d[i];
        long j2 = (j - position) + ((long) this.m);
        if (j2 < 0 || j2 >= 262144) {
            rVar.a = j;
            return 1;
        }
        if (aVar.a.g == 1) {
            j2 += 8;
            i2 -= 8;
        }
        hVar.skipFully((int) j2);
        l lVar = aVar.a;
        int i3 = lVar.j;
        if (i3 == 0) {
            if ("audio/ac4".equals(lVar.f.i)) {
                if (this.n == 0) {
                    l3.b.a(i2, this.d);
                    uVar.d(this.d, 7);
                    this.n += 7;
                }
                i2 += 7;
            }
            while (true) {
                int i4 = this.n;
                if (i4 >= i2) {
                    break;
                }
                int iB = uVar.b(hVar, i2 - i4, false);
                this.m += iB;
                this.n += iB;
                this.o -= iB;
            }
        } else {
            byte[] bArr = this.c.a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i5 = 4 - i3;
            while (this.n < i2) {
                int i6 = this.o;
                if (i6 == 0) {
                    hVar.readFully(bArr, i5, i3);
                    this.m += i3;
                    this.c.L(0);
                    int iJ = this.c.j();
                    if (iJ < 0) {
                        throw new ParserException("Invalid NAL length");
                    }
                    this.o = iJ;
                    this.b.L(0);
                    uVar.d(this.b, 4);
                    this.n += 4;
                    i2 += i5;
                } else {
                    int iB2 = uVar.b(hVar, i6, false);
                    this.m += iB2;
                    this.n += iB2;
                    this.o -= iB2;
                }
            }
        }
        o oVar2 = aVar.b;
        uVar.c(oVar2.f[i], oVar2.g[i], i2, 0, null);
        aVar.d++;
        this.f73l = -1;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        return 0;
    }

    public void seek(long j, long j2) {
        this.f.clear();
        this.j = 0;
        this.f73l = -1;
        this.m = 0;
        this.n = 0;
        this.o = 0;
        if (j == 0) {
            f();
        } else if (this.q != null) {
            u(j2);
        }
    }

    public final void u(long j) {
        for (a aVar : this.q) {
            o oVar = aVar.b;
            int iA = oVar.a(j);
            if (iA == -1) {
                iA = oVar.b(j);
            }
            aVar.d = iA;
        }
    }

    public static int g(o oVar, long j) {
        int iA = oVar.a(j);
        if (iA == -1) {
            return oVar.b(j);
        }
        return iA;
    }

    public static long k(o oVar, long j, long j2) {
        int iG = g(oVar, j);
        if (iG == -1) {
            return j2;
        }
        return Math.min(oVar.c[iG], j2);
    }

    public boolean a(o3.h hVar) throws InterruptedException, IOException {
        return k.d(hVar);
    }
}
