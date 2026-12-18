package u3;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import e5.d0;
import e5.h0;
import e5.r;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import o3.s;
import o3.u;

/* JADX INFO: compiled from: FragmentedMp4Extractor.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class f implements o3.g {
    public static final o3.k I = new o3.k() { // from class: u3.e
        public final o3.g[] createExtractors() {
            return f.k();
        }
    };
    public static final byte[] J = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final Format K = Format.s(null, "application/x-emsg", Long.MAX_VALUE);
    public int A;
    public int B;
    public int C;
    public boolean D;
    public o3.i E;
    public u[] F;
    public u[] G;
    public boolean H;
    public final int a;

    @Nullable
    public final l b;
    public final List<Format> c;
    public final SparseArray<b> d;
    public final r e;
    public final r f;
    public final r g;
    public final byte[] h;
    public final r i;

    @Nullable
    public final d0 j;
    public final b4.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f70l;
    public final ArrayDeque<u3.a.C0038a> m;
    public final ArrayDeque<a> n;

    @Nullable
    public final u o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f71p;
    public int q;
    public long r;
    public int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public r f72t;
    public long u;
    public int v;
    public long w;
    public long x;
    public long y;
    public b z;

    /* JADX INFO: compiled from: FragmentedMp4Extractor.java */
    public static final class b {
        public final u a;
        public l d;
        public c e;
        public int f;
        public int g;
        public int h;
        public int i;
        public final n b = new n();
        public final r c = new r();
        public final r j = new r(1);
        public final r k = new r();

        public final m c() {
            n nVar = this.b;
            int i = nVar.a.a;
            m mVarA = nVar.o;
            if (mVarA == null) {
                mVarA = this.d.a(i);
            }
            if (mVarA == null || !mVarA.a) {
                return null;
            }
            return mVarA;
        }

        public boolean e() {
            this.f++;
            int i = this.g + 1;
            this.g = i;
            int[] iArr = this.b.h;
            int i2 = this.h;
            if (i != iArr[i2]) {
                return true;
            }
            this.h = i2 + 1;
            this.g = 0;
            return false;
        }

        public void g() {
            this.b.f();
            this.f = 0;
            this.h = 0;
            this.g = 0;
            this.i = 0;
        }

        public void h(long j) {
            int i = this.f;
            while (true) {
                n nVar = this.b;
                if (i >= nVar.f || nVar.c(i) >= j) {
                    return;
                }
                if (this.b.f76l[i]) {
                    this.i = i;
                }
                i++;
            }
        }

        public void j(DrmInitData drmInitData) {
            m mVarA = this.d.a(this.b.a.a);
            this.a.a(this.d.f.d(drmInitData.c(mVarA != null ? mVarA.b : null)));
        }

        public b(u uVar) {
            this.a = uVar;
        }

        public void d(l lVar, c cVar) {
            this.d = (l) e5.a.e(lVar);
            this.e = (c) e5.a.e(cVar);
            this.a.a(lVar.f);
            g();
        }

        public int f(int i, int i2) {
            r rVar;
            boolean z;
            int i3;
            m mVarC = c();
            if (mVarC == null) {
                return 0;
            }
            int length = mVarC.d;
            if (length != 0) {
                rVar = this.b.q;
            } else {
                byte[] bArr = mVarC.e;
                this.k.J(bArr, bArr.length);
                r rVar2 = this.k;
                length = bArr.length;
                rVar = rVar2;
            }
            boolean zG = this.b.g(this.f);
            if (!zG && i2 == 0) {
                z = false;
            } else {
                z = true;
            }
            r rVar3 = this.j;
            byte[] bArr2 = rVar3.a;
            if (z) {
                i3 = 128;
            } else {
                i3 = 0;
            }
            bArr2[0] = (byte) (i3 | length);
            rVar3.L(0);
            this.a.d(this.j, 1);
            this.a.d(rVar, length);
            if (!z) {
                return length + 1;
            }
            if (!zG) {
                this.c.H(8);
                r rVar4 = this.c;
                byte[] bArr3 = rVar4.a;
                bArr3[0] = 0;
                bArr3[1] = 1;
                bArr3[2] = (byte) ((i2 >> 8) & 255);
                bArr3[3] = (byte) (i2 & 255);
                bArr3[4] = (byte) ((i >> 24) & 255);
                bArr3[5] = (byte) ((i >> 16) & 255);
                bArr3[6] = (byte) ((i >> 8) & 255);
                bArr3[7] = (byte) (i & 255);
                this.a.d(rVar4, 8);
                return length + 1 + 8;
            }
            r rVar5 = this.b.q;
            int iE = rVar5.E();
            rVar5.M(-2);
            int i4 = (iE * 6) + 2;
            if (i2 != 0) {
                this.c.H(i4);
                this.c.h(rVar5.a, 0, i4);
                rVar5.M(i4);
                rVar5 = this.c;
                byte[] bArr4 = rVar5.a;
                int i5 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
                bArr4[2] = (byte) ((i5 >> 8) & 255);
                bArr4[3] = (byte) (i5 & 255);
            }
            this.a.d(rVar5, i4);
            return length + 1 + i4;
        }

        public final void i() {
            m mVarC = c();
            if (mVarC == null) {
                return;
            }
            r rVar = this.b.q;
            int i = mVarC.d;
            if (i != 0) {
                rVar.M(i);
            }
            if (this.b.g(this.f)) {
                rVar.M(rVar.E() * 6);
            }
        }
    }

    public f() {
        this(0);
    }

    public static void G(u3.a.C0038a c0038a, b bVar, long j, int i) throws ParserException {
        List<u3.a.b> list = c0038a.c;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            u3.a.b bVar2 = list.get(i4);
            if (bVar2.a == 1953658222) {
                r rVar = bVar2.b;
                rVar.L(12);
                int iC = rVar.C();
                if (iC > 0) {
                    i3 += iC;
                    i2++;
                }
            }
        }
        bVar.h = 0;
        bVar.g = 0;
        bVar.f = 0;
        bVar.b.e(i2, i3);
        int i5 = 0;
        int iF = 0;
        for (int i6 = 0; i6 < size; i6++) {
            u3.a.b bVar3 = list.get(i6);
            if (bVar3.a == 1953658222) {
                iF = F(bVar, i5, j, i, bVar3.b, iF);
                i5++;
            }
        }
    }

    public static boolean N(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227;
    }

    public static boolean O(int i) {
        return i == 1751411826 || i == 1835296868 || i == 1836476516 || i == 1936286840 || i == 1937011556 || i == 1952867444 || i == 1952868452 || i == 1953196132 || i == 1953654136 || i == 1953658222 || i == 1886614376 || i == 1935763834 || i == 1935763823 || i == 1936027235 || i == 1970628964 || i == 1935828848 || i == 1936158820 || i == 1701606260 || i == 1835362404 || i == 1701671783;
    }

    public static /* synthetic */ o3.g[] k() {
        return new o3.g[]{new f()};
    }

    public static void y(r rVar, n nVar) throws ParserException {
        x(rVar, 0, nVar);
    }

    public final void f() {
        this.f71p = 0;
        this.s = 0;
    }

    @Nullable
    public l m(@Nullable l lVar) {
        return lVar;
    }

    public void release() {
    }

    /* JADX INFO: compiled from: FragmentedMp4Extractor.java */
    public static final class a {
        public final long a;
        public final int b;

        public a(long j, int i) {
            this.a = j;
            this.b = i;
        }
    }

    public f(int i) {
        this(i, null);
    }

    public static Pair<Long, o3.b> A(r rVar, long j) throws ParserException {
        long jD;
        long jD2;
        rVar.L(8);
        int iC = u3.a.c(rVar.j());
        rVar.M(4);
        long jA = rVar.A();
        if (iC == 0) {
            jD = rVar.A();
            jD2 = rVar.A();
        } else {
            jD = rVar.D();
            jD2 = rVar.D();
        }
        long j2 = jD;
        long j3 = j + jD2;
        long jR0 = h0.r0(j2, 1000000L, jA);
        rVar.M(2);
        int iE = rVar.E();
        int[] iArr = new int[iE];
        long[] jArr = new long[iE];
        long[] jArr2 = new long[iE];
        long[] jArr3 = new long[iE];
        long j4 = jR0;
        int i = 0;
        long j5 = j2;
        while (i < iE) {
            int iJ = rVar.j();
            if ((iJ & Integer.MIN_VALUE) != 0) {
                throw new ParserException("Unhandled indirect reference");
            }
            long jA2 = rVar.A();
            iArr[i] = iJ & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = j4;
            long j6 = j5 + jA2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i2 = iE;
            int[] iArr2 = iArr;
            long jR1 = h0.r0(j6, 1000000L, jA);
            jArr4[i] = jR1 - jArr5[i];
            rVar.M(4);
            j3 += (long) iArr2[i];
            i++;
            iArr = iArr2;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            iE = i2;
            j5 = j6;
            j4 = jR1;
        }
        return Pair.create(Long.valueOf(jR0), new o3.b(iArr, jArr, jArr2, jArr3));
    }

    public static long B(r rVar) {
        rVar.L(8);
        return u3.a.c(rVar.j()) == 1 ? rVar.D() : rVar.A();
    }

    public static b C(r rVar, SparseArray<b> sparseArray) {
        rVar.L(8);
        int iB = u3.a.b(rVar.j());
        b bVarJ = j(sparseArray, rVar.j());
        if (bVarJ == null) {
            return null;
        }
        if ((iB & 1) != 0) {
            long jD = rVar.D();
            n nVar = bVarJ.b;
            nVar.c = jD;
            nVar.d = jD;
        }
        c cVar = bVarJ.e;
        bVarJ.b.a = new c((iB & 2) != 0 ? rVar.j() - 1 : cVar.a, (iB & 8) != 0 ? rVar.j() : cVar.b, (iB & 16) != 0 ? rVar.j() : cVar.c, (iB & 32) != 0 ? rVar.j() : cVar.d);
        return bVarJ;
    }

    public static Pair<Integer, c> E(r rVar) {
        rVar.L(12);
        return Pair.create(Integer.valueOf(rVar.j()), new c(rVar.j() - 1, rVar.j(), rVar.j(), rVar.j()));
    }

    public static int F(b bVar, int i, long j, int i2, r rVar, int i3) throws ParserException {
        int iJ;
        boolean z;
        rVar.L(8);
        int iB = u3.a.b(rVar.j());
        l lVar = bVar.d;
        n nVar = bVar.b;
        c cVar = nVar.a;
        nVar.h[i] = rVar.C();
        long[] jArr = nVar.g;
        long j2 = nVar.c;
        jArr[i] = j2;
        if ((iB & 1) != 0) {
            jArr[i] = j2 + ((long) rVar.j());
        }
        boolean z3 = (iB & 4) != 0;
        int iJ2 = cVar.d;
        if (z3) {
            iJ2 = rVar.j();
        }
        boolean z4 = (iB & 256) != 0;
        boolean z5 = (iB & 512) != 0;
        boolean z7 = (iB & 1024) != 0;
        boolean z8 = (iB & 2048) != 0;
        long[] jArr2 = lVar.h;
        long jR0 = 0;
        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
            jR0 = h0.r0(lVar.i[0], 1000000L, lVar.c);
        }
        int[] iArr = nVar.i;
        int[] iArr2 = nVar.j;
        long[] jArr3 = nVar.k;
        boolean[] zArr = nVar.f76l;
        int i4 = iJ2;
        boolean z10 = lVar.b == 2 && (i2 & 1) != 0;
        int i5 = i3 + nVar.h[i];
        long j3 = lVar.c;
        long j4 = jR0;
        long j5 = i > 0 ? nVar.s : j;
        int i6 = i3;
        while (i6 < i5) {
            int iE = e(z4 ? rVar.j() : cVar.b);
            int iE2 = e(z5 ? rVar.j() : cVar.c);
            if (i6 == 0 && z3) {
                iJ = i4;
            } else {
                iJ = z7 ? rVar.j() : cVar.d;
            }
            if (z8) {
                iArr2[i6] = (int) ((((long) rVar.j()) * 1000000) / j3);
                z = false;
            } else {
                z = false;
                iArr2[i6] = 0;
            }
            jArr3[i6] = h0.r0(j5, 1000000L, j3) - j4;
            iArr[i6] = iE2;
            zArr[i6] = (((iJ >> 16) & 1) != 0 || (z10 && i6 != 0)) ? z : true;
            i6++;
            j5 += (long) iE;
            j3 = j3;
            z4 = z4;
            z3 = z3;
            z8 = z8;
            z5 = z5;
            z7 = z7;
        }
        nVar.s = j5;
        return i5;
    }

    public static void H(r rVar, n nVar, byte[] bArr) throws ParserException {
        rVar.L(8);
        rVar.h(bArr, 0, 16);
        if (Arrays.equals(bArr, J)) {
            x(rVar, 16, nVar);
        }
    }

    public static int e(int i) throws ParserException {
        if (i >= 0) {
            return i;
        }
        throw new ParserException("Unexpected negtive value: " + i);
    }

    public static long t(r rVar) {
        rVar.L(8);
        return u3.a.c(rVar.j()) == 0 ? rVar.A() : rVar.D();
    }

    public static void u(u3.a.C0038a c0038a, SparseArray<b> sparseArray, int i, byte[] bArr) throws ParserException {
        int size = c0038a.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            u3.a.C0038a c0038a2 = c0038a.d.get(i2);
            if (c0038a2.a == 1953653094) {
                D(c0038a2, sparseArray, i, bArr);
            }
        }
    }

    public static void v(r rVar, n nVar) throws ParserException {
        rVar.L(8);
        int iJ = rVar.j();
        if ((u3.a.b(iJ) & 1) == 1) {
            rVar.M(8);
        }
        int iC = rVar.C();
        if (iC == 1) {
            nVar.d += u3.a.c(iJ) == 0 ? rVar.A() : rVar.D();
        } else {
            throw new ParserException("Unexpected saio entry count: " + iC);
        }
    }

    public static void w(m mVar, r rVar, n nVar) throws ParserException {
        int i;
        int i2 = mVar.d;
        rVar.L(8);
        if ((u3.a.b(rVar.j()) & 1) == 1) {
            rVar.M(8);
        }
        int iY = rVar.y();
        int iC = rVar.C();
        if (iC != nVar.f) {
            throw new ParserException("Length mismatch: " + iC + ", " + nVar.f);
        }
        if (iY == 0) {
            boolean[] zArr = nVar.n;
            i = 0;
            for (int i3 = 0; i3 < iC; i3++) {
                int iY2 = rVar.y();
                i += iY2;
                zArr[i3] = iY2 > i2;
            }
        } else {
            i = (iY * iC) + 0;
            Arrays.fill(nVar.n, 0, iC, iY > i2);
        }
        nVar.d(i);
    }

    public static void x(r rVar, int i, n nVar) throws ParserException {
        rVar.L(i + 8);
        int iB = u3.a.b(rVar.j());
        if ((iB & 1) != 0) {
            throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iB & 2) != 0;
        int iC = rVar.C();
        if (iC == nVar.f) {
            Arrays.fill(nVar.n, 0, iC, z);
            nVar.d(rVar.a());
            nVar.a(rVar);
        } else {
            throw new ParserException("Length mismatch: " + iC + ", " + nVar.f);
        }
    }

    public static void z(r rVar, r rVar2, String str, n nVar) throws ParserException {
        byte[] bArr;
        rVar.L(8);
        int iJ = rVar.j();
        if (rVar.j() != 1936025959) {
            return;
        }
        if (u3.a.c(iJ) == 1) {
            rVar.M(4);
        }
        if (rVar.j() != 1) {
            throw new ParserException("Entry count in sbgp != 1 (unsupported).");
        }
        rVar2.L(8);
        int iJ2 = rVar2.j();
        if (rVar2.j() != 1936025959) {
            return;
        }
        int iC = u3.a.c(iJ2);
        if (iC == 1) {
            if (rVar2.A() == 0) {
                throw new ParserException("Variable length description in sgpd found (unsupported)");
            }
        } else if (iC >= 2) {
            rVar2.M(4);
        }
        if (rVar2.A() != 1) {
            throw new ParserException("Entry count in sgpd != 1 (unsupported).");
        }
        rVar2.M(1);
        int iY = rVar2.y();
        int i = (iY & 240) >> 4;
        int i2 = iY & 15;
        boolean z = rVar2.y() == 1;
        if (z) {
            int iY2 = rVar2.y();
            byte[] bArr2 = new byte[16];
            rVar2.h(bArr2, 0, 16);
            if (iY2 == 0) {
                int iY3 = rVar2.y();
                byte[] bArr3 = new byte[iY3];
                rVar2.h(bArr3, 0, iY3);
                bArr = bArr3;
            } else {
                bArr = null;
            }
            nVar.m = true;
            nVar.o = new m(z, str, iY2, bArr2, i, i2, bArr);
        }
    }

    public final void I(long j) throws ParserException {
        while (!this.m.isEmpty() && this.m.peek().b == j) {
            n(this.m.pop());
        }
        f();
    }

    public final boolean J(o3.h hVar) throws InterruptedException, IOException {
        if (this.s == 0) {
            if (!hVar.readFully(this.f70l.a, 0, 8, true)) {
                return false;
            }
            this.s = 8;
            this.f70l.L(0);
            this.r = this.f70l.A();
            this.q = this.f70l.j();
        }
        long j = this.r;
        if (j == 1) {
            hVar.readFully(this.f70l.a, 8, 8);
            this.s += 8;
            this.r = this.f70l.D();
        } else if (j == 0) {
            long length = hVar.getLength();
            if (length == -1 && !this.m.isEmpty()) {
                length = this.m.peek().b;
            }
            if (length != -1) {
                this.r = (length - hVar.getPosition()) + ((long) this.s);
            }
        }
        if (this.r < this.s) {
            throw new ParserException("Atom size less than header length (unsupported).");
        }
        long position = hVar.getPosition() - ((long) this.s);
        if (this.q == 1836019558) {
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                n nVar = this.d.valueAt(i).b;
                nVar.b = position;
                nVar.d = position;
                nVar.c = position;
            }
        }
        int i2 = this.q;
        if (i2 == 1835295092) {
            this.z = null;
            this.u = this.r + position;
            if (!this.H) {
                this.E.c(new s.b(this.x, position));
                this.H = true;
            }
            this.f71p = 2;
            return true;
        }
        if (N(i2)) {
            long position2 = (hVar.getPosition() + this.r) - 8;
            this.m.push(new u3.a.C0038a(this.q, position2));
            if (this.r == this.s) {
                I(position2);
            } else {
                f();
            }
        } else if (O(this.q)) {
            if (this.s != 8) {
                throw new ParserException("Leaf atom defines extended atom size (unsupported).");
            }
            long j2 = this.r;
            if (j2 > 2147483647L) {
                throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
            }
            r rVar = new r((int) j2);
            this.f72t = rVar;
            System.arraycopy(this.f70l.a, 0, rVar.a, 0, 8);
            this.f71p = 1;
        } else {
            if (this.r > 2147483647L) {
                throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f72t = null;
            this.f71p = 1;
        }
        return true;
    }

    public final void K(o3.h hVar) throws InterruptedException, IOException {
        int i = ((int) this.r) - this.s;
        r rVar = this.f72t;
        if (rVar != null) {
            hVar.readFully(rVar.a, 8, i);
            p(new u3.a.b(this.q, this.f72t), hVar.getPosition());
        } else {
            hVar.skipFully(i);
        }
        I(hVar.getPosition());
    }

    public final void L(o3.h hVar) throws InterruptedException, IOException {
        int size = this.d.size();
        b bVarValueAt = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            n nVar = this.d.valueAt(i).b;
            if (nVar.r) {
                long j2 = nVar.d;
                if (j2 < j) {
                    bVarValueAt = this.d.valueAt(i);
                    j = j2;
                }
            }
        }
        if (bVarValueAt == null) {
            this.f71p = 3;
            return;
        }
        int position = (int) (j - hVar.getPosition());
        if (position < 0) {
            throw new ParserException("Offset to encryption data was negative.");
        }
        hVar.skipFully(position);
        bVarValueAt.b.b(hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean M(o3.h hVar) throws InterruptedException, IOException {
        int i;
        u.a aVar;
        int iB;
        int i2 = 4;
        int i3 = 1;
        int i4 = 0;
        if (this.f71p == 3) {
            if (this.z == null) {
                b bVarI = i(this.d);
                if (bVarI == null) {
                    int position = (int) (this.u - hVar.getPosition());
                    if (position < 0) {
                        throw new ParserException("Offset to end of mdat was negative.");
                    }
                    hVar.skipFully(position);
                    f();
                    return false;
                }
                int position2 = (int) (bVarI.b.g[bVarI.h] - hVar.getPosition());
                if (position2 < 0) {
                    e5.k.h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                    position2 = 0;
                }
                hVar.skipFully(position2);
                this.z = bVarI;
            }
            b bVar = this.z;
            int[] iArr = bVar.b.i;
            int i5 = bVar.f;
            int i6 = iArr[i5];
            this.A = i6;
            if (i5 < bVar.i) {
                hVar.skipFully(i6);
                this.z.i();
                if (!this.z.e()) {
                    this.z = null;
                }
                this.f71p = 3;
                return true;
            }
            if (bVar.d.g == 1) {
                this.A = i6 - 8;
                hVar.skipFully(8);
            }
            if ("audio/ac4".equals(this.z.d.f.i)) {
                this.B = this.z.f(this.A, 7);
                l3.b.a(this.A, this.i);
                this.z.a.d(this.i, 7);
                this.B += 7;
            } else {
                this.B = this.z.f(this.A, 0);
            }
            this.A += this.B;
            this.f71p = 4;
            this.C = 0;
        }
        b bVar2 = this.z;
        n nVar = bVar2.b;
        l lVar = bVar2.d;
        u uVar = bVar2.a;
        int i7 = bVar2.f;
        long jC = nVar.c(i7);
        d0 d0Var = this.j;
        if (d0Var != null) {
            jC = d0Var.a(jC);
        }
        long j = jC;
        int i8 = lVar.j;
        if (i8 == 0) {
            while (true) {
                int i9 = this.B;
                int i10 = this.A;
                if (i9 >= i10) {
                    break;
                }
                this.B += uVar.b(hVar, i10 - i9, false);
            }
        } else {
            byte[] bArr = this.f.a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i11 = i8 + 1;
            int i12 = 4 - i8;
            while (this.B < this.A) {
                int i13 = this.C;
                if (i13 == 0) {
                    hVar.readFully(bArr, i12, i11);
                    this.f.L(i4);
                    int iJ = this.f.j();
                    if (iJ < i3) {
                        throw new ParserException("Invalid NAL length");
                    }
                    this.C = iJ - 1;
                    this.e.L(i4);
                    uVar.d(this.e, i2);
                    uVar.d(this.f, i3);
                    this.D = (this.G.length <= 0 || !e5.o.g(lVar.f.i, bArr[i2])) ? i4 : i3;
                    this.B += 5;
                    this.A += i12;
                } else {
                    if (this.D) {
                        this.g.H(i13);
                        hVar.readFully(this.g.a, i4, this.C);
                        uVar.d(this.g, this.C);
                        iB = this.C;
                        r rVar = this.g;
                        int iK = e5.o.k(rVar.a, rVar.d());
                        this.g.L("video/hevc".equals(lVar.f.i) ? 1 : 0);
                        this.g.K(iK);
                        s4.g.a(j, this.g, this.G);
                    } else {
                        iB = uVar.b(hVar, i13, i4);
                    }
                    this.B += iB;
                    this.C -= iB;
                    i2 = 4;
                    i3 = 1;
                    i4 = 0;
                }
            }
        }
        boolean z = nVar.f76l[i7];
        m mVarC = this.z.c();
        if (mVarC != null) {
            i = (z ? 1 : 0) | 1073741824;
            aVar = mVarC.c;
        } else {
            i = z ? 1 : 0;
            aVar = null;
        }
        uVar.c(j, i, this.A, 0, aVar);
        s(j);
        if (!this.z.e()) {
            this.z = null;
        }
        this.f71p = 3;
        return true;
    }

    public int b(o3.h hVar, o3.r rVar) throws InterruptedException, IOException {
        while (true) {
            int i = this.f71p;
            if (i != 0) {
                if (i == 1) {
                    K(hVar);
                } else if (i == 2) {
                    L(hVar);
                } else if (M(hVar)) {
                    return 0;
                }
            } else if (!J(hVar)) {
                return -1;
            }
        }
    }

    public void c(o3.i iVar) {
        this.E = iVar;
        l lVar = this.b;
        if (lVar != null) {
            b bVar = new b(iVar.track(0, lVar.b));
            bVar.d(this.b, new c(0, 0, 0, 0));
            this.d.put(0, bVar);
            l();
            this.E.endTracks();
        }
    }

    public final void l() {
        int i;
        if (this.F == null) {
            u[] uVarArr = new u[2];
            this.F = uVarArr;
            u uVar = this.o;
            if (uVar != null) {
                uVarArr[0] = uVar;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.a & 4) != 0) {
                uVarArr[i] = this.E.track(this.d.size(), 4);
                i++;
            }
            u[] uVarArr2 = (u[]) Arrays.copyOf(this.F, i);
            this.F = uVarArr2;
            for (u uVar2 : uVarArr2) {
                uVar2.a(K);
            }
        }
        if (this.G == null) {
            this.G = new u[this.c.size()];
            for (int i2 = 0; i2 < this.G.length; i2++) {
                u uVarTrack = this.E.track(this.d.size() + 1 + i2, 3);
                uVarTrack.a(this.c.get(i2));
                this.G[i2] = uVarTrack;
            }
        }
    }

    public final void n(u3.a.C0038a c0038a) throws ParserException {
        int i = c0038a.a;
        if (i == 1836019574) {
            r(c0038a);
        } else if (i == 1836019558) {
            q(c0038a);
        } else {
            if (this.m.isEmpty()) {
                return;
            }
            this.m.peek().d(c0038a);
        }
    }

    public final void o(r rVar) {
        long jR0;
        String str;
        long jR1;
        String str2;
        long jA;
        long jA2;
        u[] uVarArr = this.F;
        if (uVarArr == null || uVarArr.length == 0) {
            return;
        }
        rVar.L(8);
        int iC = u3.a.c(rVar.j());
        if (iC == 0) {
            String str3 = (String) e5.a.e(rVar.s());
            String str4 = (String) e5.a.e(rVar.s());
            long jA3 = rVar.A();
            jR0 = h0.r0(rVar.A(), 1000000L, jA3);
            long j = this.y;
            long j2 = j != -9223372036854775807L ? j + jR0 : -9223372036854775807L;
            str = str3;
            jR1 = h0.r0(rVar.A(), 1000L, jA3);
            str2 = str4;
            jA = rVar.A();
            jA2 = j2;
        } else {
            if (iC != 1) {
                e5.k.h("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iC);
                return;
            }
            long jA4 = rVar.A();
            jA2 = h0.r0(rVar.D(), 1000000L, jA4);
            long jR2 = h0.r0(rVar.A(), 1000L, jA4);
            long jA5 = rVar.A();
            str = (String) e5.a.e(rVar.s());
            jR1 = jR2;
            jA = jA5;
            str2 = (String) e5.a.e(rVar.s());
            jR0 = -9223372036854775807L;
        }
        byte[] bArr = new byte[rVar.a()];
        rVar.h(bArr, 0, rVar.a());
        r rVar2 = new r(this.k.a(new EventMessage(str, str2, jR1, jA, bArr)));
        int iA = rVar2.a();
        for (u uVar : this.F) {
            rVar2.L(0);
            uVar.d(rVar2, iA);
        }
        if (jA2 == -9223372036854775807L) {
            this.n.addLast(new a(jR0, iA));
            this.v += iA;
            return;
        }
        d0 d0Var = this.j;
        if (d0Var != null) {
            jA2 = d0Var.a(jA2);
        }
        for (u uVar2 : this.F) {
            uVar2.c(jA2, 1, iA, 0, null);
        }
    }

    public final void p(u3.a.b bVar, long j) throws ParserException {
        if (!this.m.isEmpty()) {
            this.m.peek().e(bVar);
            return;
        }
        int i = bVar.a;
        if (i != 1936286840) {
            if (i == 1701671783) {
                o(bVar.b);
            }
        } else {
            Pair<Long, o3.b> pairA = A(bVar.b, j);
            this.y = ((Long) pairA.first).longValue();
            this.E.c((s) pairA.second);
            this.H = true;
        }
    }

    public final void q(u3.a.C0038a c0038a) throws ParserException {
        u(c0038a, this.d, this.a, this.h);
        DrmInitData drmInitDataH = h(c0038a.c);
        if (drmInitDataH != null) {
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                this.d.valueAt(i).j(drmInitDataH);
            }
        }
        if (this.w != -9223372036854775807L) {
            int size2 = this.d.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.d.valueAt(i2).h(this.w);
            }
            this.w = -9223372036854775807L;
        }
    }

    public final void r(u3.a.C0038a c0038a) throws ParserException {
        int i;
        int i2;
        int i3 = 0;
        e5.a.g(this.b == null, "Unexpected moov box.");
        DrmInitData drmInitDataH = h(c0038a.c);
        u3.a.C0038a c0038aF = c0038a.f(1836475768);
        SparseArray<c> sparseArray = new SparseArray<>();
        int size = c0038aF.c.size();
        long jT = -9223372036854775807L;
        for (int i4 = 0; i4 < size; i4++) {
            u3.a.b bVar = c0038aF.c.get(i4);
            int i5 = bVar.a;
            if (i5 == 1953654136) {
                Pair<Integer, c> pairE = E(bVar.b);
                sparseArray.put(((Integer) pairE.first).intValue(), (c) pairE.second);
            } else if (i5 == 1835362404) {
                jT = t(bVar.b);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = c0038a.d.size();
        int i6 = 0;
        while (i6 < size2) {
            u3.a.C0038a c0038a2 = c0038a.d.get(i6);
            if (c0038a2.a == 1953653099) {
                i = i6;
                i2 = size2;
                l lVarM = m(u3.b.v(c0038a2, c0038a.g(1836476516), jT, drmInitDataH, (this.a & 16) != 0, false));
                if (lVarM != null) {
                    sparseArray2.put(lVarM.a, lVarM);
                }
            } else {
                i = i6;
                i2 = size2;
            }
            i6 = i + 1;
            size2 = i2;
        }
        int size3 = sparseArray2.size();
        if (this.d.size() != 0) {
            e5.a.f(this.d.size() == size3);
            while (i3 < size3) {
                l lVar = (l) sparseArray2.valueAt(i3);
                this.d.get(lVar.a).d(lVar, g(sparseArray, lVar.a));
                i3++;
            }
            return;
        }
        while (i3 < size3) {
            l lVar2 = (l) sparseArray2.valueAt(i3);
            b bVar2 = new b(this.E.track(i3, lVar2.b));
            bVar2.d(lVar2, g(sparseArray, lVar2.a));
            this.d.put(lVar2.a, bVar2);
            this.x = Math.max(this.x, lVar2.e);
            i3++;
        }
        l();
        this.E.endTracks();
    }

    public final void s(long j) {
        while (!this.n.isEmpty()) {
            a aVarRemoveFirst = this.n.removeFirst();
            this.v -= aVarRemoveFirst.b;
            long jA = aVarRemoveFirst.a + j;
            d0 d0Var = this.j;
            if (d0Var != null) {
                jA = d0Var.a(jA);
            }
            for (u uVar : this.F) {
                uVar.c(jA, 1, aVarRemoveFirst.b, this.v, null);
            }
        }
    }

    public void seek(long j, long j2) {
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            this.d.valueAt(i).g();
        }
        this.n.clear();
        this.v = 0;
        this.w = j2;
        this.m.clear();
        f();
    }

    public f(int i, @Nullable d0 d0Var) {
        this(i, d0Var, null, Collections.emptyList());
    }

    public static void D(u3.a.C0038a c0038a, SparseArray<b> sparseArray, int i, byte[] bArr) throws ParserException {
        String str;
        b bVarC = C(c0038a.g(1952868452).b, sparseArray);
        if (bVarC == null) {
            return;
        }
        n nVar = bVarC.b;
        long jB = nVar.s;
        bVarC.g();
        if (c0038a.g(1952867444) != null && (i & 2) == 0) {
            jB = B(c0038a.g(1952867444).b);
        }
        G(c0038a, bVarC, jB, i);
        m mVarA = bVarC.d.a(nVar.a.a);
        u3.a.b bVarG = c0038a.g(1935763834);
        if (bVarG != null) {
            w(mVarA, bVarG.b, nVar);
        }
        u3.a.b bVarG2 = c0038a.g(1935763823);
        if (bVarG2 != null) {
            v(bVarG2.b, nVar);
        }
        u3.a.b bVarG3 = c0038a.g(1936027235);
        if (bVarG3 != null) {
            y(bVarG3.b, nVar);
        }
        u3.a.b bVarG4 = c0038a.g(1935828848);
        u3.a.b bVarG5 = c0038a.g(1936158820);
        if (bVarG4 != null && bVarG5 != null) {
            r rVar = bVarG4.b;
            r rVar2 = bVarG5.b;
            if (mVarA != null) {
                str = mVarA.b;
            } else {
                str = null;
            }
            z(rVar, rVar2, str, nVar);
        }
        int size = c0038a.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            u3.a.b bVar = c0038a.c.get(i2);
            if (bVar.a == 1970628964) {
                H(bVar.b, nVar, bArr);
            }
        }
    }

    @Nullable
    public static DrmInitData h(List<u3.a.b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            u3.a.b bVar = list.get(i);
            if (bVar.a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.b.a;
                UUID uuidD = j.d(bArr);
                if (uuidD == null) {
                    e5.k.h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidD, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    public static b i(SparseArray<b> sparseArray) {
        int size = sparseArray.size();
        b bVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            b bVarValueAt = sparseArray.valueAt(i);
            int i2 = bVarValueAt.h;
            n nVar = bVarValueAt.b;
            if (i2 != nVar.e) {
                long j2 = nVar.g[i2];
                if (j2 < j) {
                    bVar = bVarValueAt;
                    j = j2;
                }
            }
        }
        return bVar;
    }

    @Nullable
    public static b j(SparseArray<b> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i);
    }

    public boolean a(o3.h hVar) throws InterruptedException, IOException {
        return k.b(hVar);
    }

    public final c g(SparseArray<c> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (c) e5.a.e(sparseArray.get(i));
    }

    public f(int i, @Nullable d0 d0Var, @Nullable l lVar) {
        this(i, d0Var, lVar, Collections.emptyList());
    }

    public f(int i, @Nullable d0 d0Var, @Nullable l lVar, List<Format> list) {
        this(i, d0Var, lVar, list, null);
    }

    public f(int i, @Nullable d0 d0Var, @Nullable l lVar, List<Format> list, @Nullable u uVar) {
        this.a = i | (lVar != null ? 8 : 0);
        this.j = d0Var;
        this.b = lVar;
        this.c = Collections.unmodifiableList(list);
        this.o = uVar;
        this.k = new b4.b();
        this.f70l = new r(16);
        this.e = new r(e5.o.a);
        this.f = new r(5);
        this.g = new r();
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new r(bArr);
        this.m = new ArrayDeque<>();
        this.n = new ArrayDeque<>();
        this.d = new SparseArray<>();
        this.x = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.y = -9223372036854775807L;
        f();
    }
}
