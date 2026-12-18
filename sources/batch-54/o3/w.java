package o3;

import com.google.android.exoplayer2.ParserException;
import java.util.Arrays;

/* JADX INFO: compiled from: VorbisUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class w {
    public static int a(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    public static long b(long j4, long j5) {
        return (long) Math.floor(Math.pow(j4, 1.0d / j5));
    }

    public static void d(v vVar) throws ParserException {
        int iD = vVar.d(6) + 1;
        for (int i = 0; i < iD; i++) {
            int iD2 = vVar.d(16);
            if (iD2 == 0) {
                vVar.e(8);
                vVar.e(16);
                vVar.e(16);
                vVar.e(6);
                vVar.e(8);
                int iD3 = vVar.d(4) + 1;
                for (int i2 = 0; i2 < iD3; i2++) {
                    vVar.e(8);
                }
            } else {
                if (iD2 != 1) {
                    throw new ParserException("floor type greater than 1 not decodable: " + iD2);
                }
                int iD4 = vVar.d(5);
                int i3 = -1;
                int[] iArr = new int[iD4];
                for (int i4 = 0; i4 < iD4; i4++) {
                    int iD5 = vVar.d(4);
                    iArr[i4] = iD5;
                    if (iD5 > i3) {
                        i3 = iD5;
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr2[i6] = vVar.d(3) + 1;
                    int iD6 = vVar.d(2);
                    if (iD6 > 0) {
                        vVar.e(8);
                    }
                    for (int i7 = 0; i7 < (1 << iD6); i7++) {
                        vVar.e(8);
                    }
                }
                vVar.e(2);
                int iD7 = vVar.d(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < iD4; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        vVar.e(iD7);
                        i9++;
                    }
                }
            }
        }
    }

    public static void e(int i, v vVar) throws ParserException {
        int iD = vVar.d(6) + 1;
        for (int i2 = 0; i2 < iD; i2++) {
            int iD2 = vVar.d(16);
            if (iD2 != 0) {
                e5.k.c("VorbisUtil", "mapping type other than 0 not supported: " + iD2);
            } else {
                int iD3 = vVar.c() ? vVar.d(4) + 1 : 1;
                if (vVar.c()) {
                    int iD4 = vVar.d(8) + 1;
                    for (int i3 = 0; i3 < iD4; i3++) {
                        int i4 = i - 1;
                        vVar.e(a(i4));
                        vVar.e(a(i4));
                    }
                }
                if (vVar.d(2) != 0) {
                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                }
                if (iD3 > 1) {
                    for (int i5 = 0; i5 < i; i5++) {
                        vVar.e(4);
                    }
                }
                for (int i6 = 0; i6 < iD3; i6++) {
                    vVar.e(8);
                    vVar.e(8);
                    vVar.e(8);
                }
            }
        }
    }

    public static c[] f(v vVar) {
        int iD = vVar.d(6) + 1;
        c[] cVarArr = new c[iD];
        for (int i = 0; i < iD; i++) {
            cVarArr[i] = new c(vVar.c(), vVar.d(16), vVar.d(16), vVar.d(8));
        }
        return cVarArr;
    }

    public static void g(v vVar) throws ParserException {
        int iD = vVar.d(6) + 1;
        for (int i = 0; i < iD; i++) {
            if (vVar.d(16) > 2) {
                throw new ParserException("residueType greater than 2 is not decodable");
            }
            vVar.e(24);
            vVar.e(24);
            vVar.e(24);
            int iD2 = vVar.d(6) + 1;
            vVar.e(8);
            int[] iArr = new int[iD2];
            for (int i2 = 0; i2 < iD2; i2++) {
                iArr[i2] = ((vVar.c() ? vVar.d(5) : 0) * 8) + vVar.d(3);
            }
            for (int i3 = 0; i3 < iD2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        vVar.e(8);
                    }
                }
            }
        }
    }

    public static b h(e5.r rVar) throws ParserException {
        return i(rVar, true, true);
    }

    public static b i(e5.r rVar, boolean z, boolean z2) throws ParserException {
        if (z) {
            l(3, rVar, false);
        }
        String strV = rVar.v((int) rVar.o());
        int length = 11 + strV.length();
        long jO = rVar.o();
        String[] strArr = new String[(int) jO];
        int length2 = length + 4;
        for (int i = 0; i < jO; i++) {
            String strV2 = rVar.v((int) rVar.o());
            strArr[i] = strV2;
            length2 = length2 + 4 + strV2.length();
        }
        if (z2 && (rVar.y() & 1) == 0) {
            throw new ParserException("framing bit expected to be set");
        }
        return new b(strV, strArr, length2 + 1);
    }

    public static c[] k(e5.r rVar, int i) throws ParserException {
        l(5, rVar, false);
        int iY = rVar.y() + 1;
        v vVar = new v(rVar.a);
        vVar.e(rVar.c() * 8);
        for (int i2 = 0; i2 < iY; i2++) {
            c(vVar);
        }
        int iD = vVar.d(6) + 1;
        for (int i3 = 0; i3 < iD; i3++) {
            if (vVar.d(16) != 0) {
                throw new ParserException("placeholder of time domain transforms not zeroed out");
            }
        }
        d(vVar);
        g(vVar);
        e(i, vVar);
        c[] cVarArrF = f(vVar);
        if (vVar.c()) {
            return cVarArrF;
        }
        throw new ParserException("framing bit after modes not set as expected");
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class a {
        public final int a;
        public final int b;
        public final long[] c;
        public final int d;
        public final boolean e;

        public a(int i, int i2, long[] jArr, int i3, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = jArr;
            this.d = i3;
            this.e = z;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class b {
        public final String a;
        public final String[] b;
        public final int c;

        public b(String str, String[] strArr, int i) {
            this.a = str;
            this.b = strArr;
            this.c = i;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class c {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;

        public c(boolean z, int i, int i2, int i3) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class d {
        public final long a;
        public final int b;
        public final long c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final byte[] f35j;

        public d(long j4, int i, long j5, int i2, int i3, int i4, int i5, int i6, boolean z, byte[] bArr) {
            this.a = j4;
            this.b = i;
            this.c = j5;
            this.d = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.h = i6;
            this.i = z;
            this.f35j = bArr;
        }
    }

    public static a c(v vVar) throws ParserException {
        if (vVar.d(24) != 5653314) {
            throw new ParserException("expected code book to start with [0x56, 0x43, 0x42] at " + vVar.b());
        }
        int iD = vVar.d(16);
        int iD2 = vVar.d(24);
        long[] jArr = new long[iD2];
        boolean zC = vVar.c();
        long jB = 0;
        if (zC) {
            int iD3 = vVar.d(5) + 1;
            int i = 0;
            while (i < iD2) {
                int iD4 = vVar.d(a(iD2 - i));
                for (int i2 = 0; i2 < iD4 && i < iD2; i2++) {
                    jArr[i] = iD3;
                    i++;
                }
                iD3++;
            }
        } else {
            boolean zC2 = vVar.c();
            for (int i3 = 0; i3 < iD2; i3++) {
                if (!zC2) {
                    jArr[i3] = vVar.d(5) + 1;
                } else if (vVar.c()) {
                    jArr[i3] = vVar.d(5) + 1;
                } else {
                    jArr[i3] = 0;
                }
            }
        }
        int iD5 = vVar.d(4);
        if (iD5 > 2) {
            throw new ParserException("lookup type greater than 2 not decodable: " + iD5);
        }
        if (iD5 == 1 || iD5 == 2) {
            vVar.e(32);
            vVar.e(32);
            int iD6 = vVar.d(4) + 1;
            vVar.e(1);
            if (iD5 != 1) {
                jB = ((long) iD2) * ((long) iD);
            } else if (iD != 0) {
                jB = b(iD2, iD);
            }
            vVar.e((int) (jB * ((long) iD6)));
        }
        return new a(iD, iD2, jArr, iD5, zC);
    }

    public static d j(e5.r rVar) throws ParserException {
        l(1, rVar, false);
        long jO = rVar.o();
        int iY = rVar.y();
        long jO2 = rVar.o();
        int iM = rVar.m();
        int iM2 = rVar.m();
        int iM3 = rVar.m();
        int iY2 = rVar.y();
        return new d(jO, iY, jO2, iM, iM2, iM3, (int) Math.pow(2.0d, iY2 & 15), (int) Math.pow(2.0d, (iY2 & 240) >> 4), (rVar.y() & 1) > 0, Arrays.copyOf(rVar.a, rVar.d()));
    }

    public static boolean l(int i, e5.r rVar, boolean z) throws ParserException {
        if (rVar.a() < 7) {
            if (z) {
                return false;
            }
            throw new ParserException("too short header: " + rVar.a());
        }
        if (rVar.y() != i) {
            if (z) {
                return false;
            }
            throw new ParserException("expected header type " + Integer.toHexString(i));
        }
        if (rVar.y() == 118 && rVar.y() == 111 && rVar.y() == 114 && rVar.y() == 98 && rVar.y() == 105 && rVar.y() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw new ParserException("expected characters 'vorbis'");
    }
}
