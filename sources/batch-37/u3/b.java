package u3;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.Metadata;
import e5.h0;
import e5.r;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: AtomParsers.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b {
    public static final byte[] a = h0.W("OpusHead");

    /* JADX INFO: compiled from: AtomParsers.java */
    public static final class a {
        public final int a;
        public int b;
        public int c;
        public long d;
        public final boolean e;
        public final r f;
        public final r g;
        public int h;
        public int i;

        public boolean a() {
            int i = this.b + 1;
            this.b = i;
            if (i == this.a) {
                return false;
            }
            this.d = this.e ? this.f.D() : this.f.A();
            if (this.b == this.h) {
                this.c = this.g.C();
                this.g.M(4);
                int i2 = this.i - 1;
                this.i = i2;
                this.h = i2 > 0 ? this.g.C() - 1 : -1;
            }
            return true;
        }

        public a(r rVar, r rVar2, boolean z) {
            this.g = rVar;
            this.f = rVar2;
            this.e = z;
            rVar2.L(12);
            this.a = rVar2.C();
            rVar.L(12);
            this.i = rVar.C();
            e5.a.g(rVar.j() == 1, "first_chunk must be 1");
            this.b = -1;
        }
    }

    /* JADX INFO: renamed from: u3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AtomParsers.java */
    public interface InterfaceC0039b {
        int getSampleCount();

        boolean isFixedSampleSize();

        int readNextSampleSize();
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    public static final class d implements InterfaceC0039b {
        public final int a;
        public final int b;
        public final r c;

        @Override // u3.b.InterfaceC0039b
        public int getSampleCount() {
            return this.b;
        }

        @Override // u3.b.InterfaceC0039b
        public boolean isFixedSampleSize() {
            return this.a != 0;
        }

        @Override // u3.b.InterfaceC0039b
        public int readNextSampleSize() {
            int i = this.a;
            return i == 0 ? this.c.C() : i;
        }

        public d(u3.a.b bVar) {
            r rVar = bVar.b;
            this.c = rVar;
            rVar.L(12);
            this.a = rVar.C();
            this.b = rVar.C();
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    public static final class e implements InterfaceC0039b {
        public final r a;
        public final int b;
        public final int c;
        public int d;
        public int e;

        @Override // u3.b.InterfaceC0039b
        public boolean isFixedSampleSize() {
            return false;
        }

        @Override // u3.b.InterfaceC0039b
        public int getSampleCount() {
            return this.b;
        }

        @Override // u3.b.InterfaceC0039b
        public int readNextSampleSize() {
            int i = this.c;
            if (i == 8) {
                return this.a.y();
            }
            if (i == 16) {
                return this.a.E();
            }
            int i2 = this.d;
            this.d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.e & 15;
            }
            int iY = this.a.y();
            this.e = iY;
            return (iY & 240) >> 4;
        }

        public e(u3.a.b bVar) {
            r rVar = bVar.b;
            this.a = rVar;
            rVar.L(12);
            this.c = rVar.C() & 255;
            this.b = rVar.C();
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    public static final class f {
        public final int a;
        public final long b;
        public final int c;

        public f(int i, long j, int i2) {
            this.a = i;
            this.b = j;
            this.c = i2;
        }
    }

    public static boolean a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[h0.q(4, 0, length)] && jArr[h0.q(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }

    public static int c(int i) {
        if (i == 1936684398) {
            return 1;
        }
        if (i == 1986618469) {
            return 2;
        }
        if (i == 1952807028 || i == 1935832172 || i == 1937072756 || i == 1668047728) {
            return 3;
        }
        return i == 1835365473 ? 4 : -1;
    }

    @Nullable
    public static Metadata w(u3.a.b bVar, boolean z) {
        if (z) {
            return null;
        }
        r rVar = bVar.b;
        rVar.L(8);
        while (rVar.a() >= 8) {
            int iC = rVar.c();
            int iJ = rVar.j();
            if (rVar.j() == 1835365473) {
                rVar.L(iC);
                return x(rVar, iC + iJ);
            }
            rVar.L(iC + iJ);
        }
        return null;
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    public static final class c {
        public final m[] a;
        public Format b;
        public int c;
        public int d = 0;

        public c(int i) {
            this.a = new m[i];
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0264 */
    /* JADX WARN: Code duplicated, block: B:121:0x0270 */
    /* JADX WARN: Code duplicated, block: B:122:0x0272 */
    /* JADX WARN: Code duplicated, block: B:125:0x0279 */
    /* JADX WARN: Code duplicated, block: B:127:0x028f */
    /* JADX WARN: Code duplicated, block: B:143:0x02a5 */
    /* JADX WARN: Code duplicated, block: B:85:0x0136 */
    /* JADX WARN: Code duplicated, block: B:87:0x013f */
    /* JADX WARN: Code duplicated, block: B:88:0x0141 */
    /* JADX WARN: Multi-variable type inference failed */
    public static void d(r rVar, int i, int i2, int i3, int i4, String str, boolean z, DrmInitData drmInitData, c cVar, int i5) throws ParserException {
        int iE;
        int iZ;
        int iC;
        int i6;
        int iIntValue;
        int iIntValue2;
        int i7;
        String str2;
        byte[] bArr;
        int iJ;
        boolean z3;
        int iJ2;
        int i8;
        int i9;
        char c2;
        DrmInitData drmInitData2;
        char c3;
        int i10;
        int iB;
        byte b;
        String str3;
        int i11 = i2;
        DrmInitData drmInitDataC = drmInitData;
        rVar.L(i11 + 8 + 8);
        int i12 = 0;
        if (z) {
            iE = rVar.E();
            rVar.M(6);
        } else {
            rVar.M(8);
            iE = 0;
        }
        char c4 = 1;
        if (iE == 0 || iE == 1) {
            int iE2 = rVar.E();
            rVar.M(6);
            iZ = rVar.z();
            if (iE == 1) {
                rVar.M(16);
            }
            iC = iE2;
        } else {
            if (iE != 2) {
                return;
            }
            rVar.M(16);
            iZ = (int) Math.round(rVar.i());
            iC = rVar.C();
            rVar.M(20);
        }
        int iC2 = rVar.c();
        int iIntValue3 = i;
        if (iIntValue3 == 1701733217) {
            Pair<Integer, m> pairP = p(rVar, i11, i3);
            if (pairP != null) {
                iIntValue3 = ((Integer) pairP.first).intValue();
                drmInitDataC = drmInitDataC == null ? null : drmInitDataC.c(((m) pairP.second).b);
                cVar.a[i5] = (m) pairP.second;
            }
            rVar.L(iC2);
        }
        DrmInitData drmInitData3 = drmInitDataC;
        char c5 = 24931;
        String str4 = "audio/raw";
        if (iIntValue3 == 1633889587) {
            str4 = "audio/ac3";
        } else if (iIntValue3 == 1700998451) {
            str4 = "audio/eac3";
        } else if (iIntValue3 == 1633889588) {
            str4 = "audio/ac4";
        } else if (iIntValue3 == 1685353315) {
            str4 = "audio/vnd.dts";
        } else if (iIntValue3 == 1685353320 || iIntValue3 == 1685353324) {
            str4 = "audio/vnd.dts.hd";
        } else if (iIntValue3 == 1685353317) {
            str4 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue3 == 1935764850) {
            str4 = "audio/3gpp";
        } else {
            if (iIntValue3 != 1935767394) {
                if (iIntValue3 == 1819304813 || iIntValue3 == 1936684916) {
                    i6 = 2;
                } else if (iIntValue3 == 1953984371) {
                    i6 = 268435456;
                } else if (iIntValue3 == 778924083) {
                    str4 = "audio/mpeg";
                } else if (iIntValue3 == 1634492771) {
                    str4 = "audio/alac";
                } else if (iIntValue3 == 1634492791) {
                    str4 = "audio/g711-alaw";
                } else if (iIntValue3 == 1970037111) {
                    str4 = "audio/g711-mlaw";
                } else if (iIntValue3 == 1332770163) {
                    str4 = "audio/opus";
                } else if (iIntValue3 == 1716281667) {
                    str4 = "audio/flac";
                } else {
                    i6 = -1;
                    str4 = null;
                }
                iIntValue = iZ;
                iIntValue2 = iC;
                i7 = iC2;
                str2 = str4;
                bArr = null;
                while (i7 - i11 < i3) {
                    rVar.L(i7);
                    iJ = rVar.j();
                    if (iJ > 0) {
                        z3 = c4;
                    } else {
                        z3 = i12;
                    }
                    e5.a.b(z3, "childAtomSize should be positive");
                    iJ2 = rVar.j();
                    if (iJ2 != 1702061171 || (z && iJ2 == 2002876005)) {
                        i8 = iJ;
                        i9 = i7;
                        c2 = c5;
                        drmInitData2 = drmInitData3;
                        c3 = c4;
                        i10 = i12;
                        if (iJ2 == 1702061171) {
                            iB = i9;
                        } else {
                            iB = b(rVar, i9, i8);
                        }
                        b = -1;
                        if (iB != -1) {
                            Pair<String, byte[]> pairG = g(rVar, iB);
                            str3 = (String) pairG.first;
                            bArr = (byte[]) pairG.second;
                            if ("audio/mp4a-latm".equals(str3)) {
                                Pair pairJ = e5.c.j(bArr);
                                iIntValue = ((Integer) pairJ.first).intValue();
                                iIntValue2 = ((Integer) pairJ.second).intValue();
                            }
                            str2 = str3;
                        }
                    } else {
                        if (iJ2 == 1684103987) {
                            rVar.L(i7 + 8);
                            cVar.b = l3.a.c(rVar, Integer.toString(i4), str, drmInitData3);
                        } else if (iJ2 == 1684366131) {
                            rVar.L(i7 + 8);
                            cVar.b = l3.a.g(rVar, Integer.toString(i4), str, drmInitData3);
                        } else if (iJ2 == 1684103988) {
                            rVar.L(i7 + 8);
                            cVar.b = l3.b.b(rVar, Integer.toString(i4), str, drmInitData3);
                        } else {
                            if (iJ2 == 1684305011) {
                                drmInitData2 = drmInitData3;
                                c3 = c4;
                                i10 = i12;
                                cVar.b = Format.p(Integer.toString(i4), str2, null, -1, -1, iIntValue2, iIntValue, null, drmInitData2, 0, str);
                                i8 = iJ;
                                i9 = i7;
                                c2 = 24931;
                            } else {
                                int i13 = i7;
                                drmInitData2 = drmInitData3;
                                c3 = c4;
                                i10 = i12;
                                if (iJ2 == 1682927731) {
                                    i8 = iJ;
                                    int i14 = i8 - 8;
                                    byte[] bArr2 = a;
                                    byte[] bArr3 = new byte[bArr2.length + i14];
                                    System.arraycopy(bArr2, i10, bArr3, i10, bArr2.length);
                                    i9 = i13;
                                    rVar.L(i9 + 8);
                                    rVar.h(bArr3, bArr2.length, i14);
                                    bArr = bArr3;
                                } else {
                                    i8 = iJ;
                                    i9 = i13;
                                    if (iJ2 == 1684425825) {
                                        int i15 = i8 - 12;
                                        byte[] bArr4 = new byte[i15 + 4];
                                        bArr4[i10] = 102;
                                        bArr4[c3] = 76;
                                        bArr4[2] = 97;
                                        bArr4[3] = 67;
                                        rVar.L(i9 + 12);
                                        rVar.h(bArr4, 4, i15);
                                        bArr = bArr4;
                                    } else {
                                        c2 = 24931;
                                        if (iJ2 == 1634492771) {
                                            int i16 = i8 - 12;
                                            byte[] bArr5 = new byte[i16];
                                            rVar.L(i9 + 12);
                                            rVar.h(bArr5, i10, i16);
                                            Pair pairK = e5.c.k(bArr5);
                                            iIntValue = ((Integer) pairK.first).intValue();
                                            iIntValue2 = ((Integer) pairK.second).intValue();
                                            bArr = bArr5;
                                        }
                                    }
                                }
                                b = -1;
                                c2 = 24931;
                            }
                            b = -1;
                        }
                        i8 = iJ;
                        i9 = i7;
                        c2 = c5;
                        drmInitData2 = drmInitData3;
                        c3 = c4;
                        i10 = i12;
                        b = -1;
                    }
                    i7 = i9 + i8;
                    i12 = i10;
                    c5 = c2;
                    drmInitData3 = drmInitData2;
                    c4 = c3;
                    i11 = i2;
                }
                DrmInitData drmInitData4 = drmInitData3;
                if (cVar.b == null || str2 == null) {
                }
                cVar.b = Format.o(Integer.toString(i4), str2, null, -1, -1, iIntValue2, iIntValue, i6, bArr == null ? null : Collections.singletonList(bArr), drmInitData4, 0, str);
                return;
            }
            str4 = "audio/amr-wb";
        }
        i6 = -1;
        iIntValue = iZ;
        iIntValue2 = iC;
        i7 = iC2;
        str2 = str4;
        bArr = null;
        while (i7 - i11 < i3) {
            rVar.L(i7);
            iJ = rVar.j();
            if (iJ > 0) {
                z3 = c4;
            } else {
                z3 = i12;
            }
            e5.a.b(z3, "childAtomSize should be positive");
            iJ2 = rVar.j();
            if (iJ2 != 1702061171) {
                i8 = iJ;
                i9 = i7;
                c2 = c5;
                drmInitData2 = drmInitData3;
                c3 = c4;
                i10 = i12;
                if (iJ2 == 1702061171) {
                    iB = i9;
                } else {
                    iB = b(rVar, i9, i8);
                }
                b = -1;
                if (iB != -1) {
                    Pair<String, byte[]> pairG2 = g(rVar, iB);
                    str3 = (String) pairG2.first;
                    bArr = (byte[]) pairG2.second;
                    if ("audio/mp4a-latm".equals(str3)) {
                        Pair pairJ2 = e5.c.j(bArr);
                        iIntValue = ((Integer) pairJ2.first).intValue();
                        iIntValue2 = ((Integer) pairJ2.second).intValue();
                    }
                    str2 = str3;
                }
            } else {
                i8 = iJ;
                i9 = i7;
                c2 = c5;
                drmInitData2 = drmInitData3;
                c3 = c4;
                i10 = i12;
                if (iJ2 == 1702061171) {
                    iB = i9;
                } else {
                    iB = b(rVar, i9, i8);
                }
                b = -1;
                if (iB != -1) {
                    Pair<String, byte[]> pairG3 = g(rVar, iB);
                    str3 = (String) pairG3.first;
                    bArr = (byte[]) pairG3.second;
                    if ("audio/mp4a-latm".equals(str3)) {
                        Pair pairJ3 = e5.c.j(bArr);
                        iIntValue = ((Integer) pairJ3.first).intValue();
                        iIntValue2 = ((Integer) pairJ3.second).intValue();
                    }
                    str2 = str3;
                }
            }
            i7 = i9 + i8;
            i12 = i10;
            c5 = c2;
            drmInitData3 = drmInitData2;
            c4 = c3;
            i11 = i2;
        }
        DrmInitData drmInitData5 = drmInitData3;
        if (cVar.b == null) {
        }
    }

    public static Pair<Integer, m> e(r rVar, int i, int i2) {
        int i3 = i + 8;
        int i4 = -1;
        String strV = null;
        Integer numValueOf = null;
        int i5 = 0;
        while (i3 - i < i2) {
            rVar.L(i3);
            int iJ = rVar.j();
            int iJ2 = rVar.j();
            if (iJ2 == 1718775137) {
                numValueOf = Integer.valueOf(rVar.j());
            } else if (iJ2 == 1935894637) {
                rVar.M(4);
                strV = rVar.v(4);
            } else if (iJ2 == 1935894633) {
                i4 = i3;
                i5 = iJ;
            }
            i3 += iJ;
        }
        if (!"cenc".equals(strV) && !"cbc1".equals(strV) && !"cens".equals(strV) && !"cbcs".equals(strV)) {
            return null;
        }
        e5.a.b(numValueOf != null, "frma atom is mandatory");
        e5.a.b(i4 != -1, "schi atom is mandatory");
        m mVarQ = q(rVar, i4, i5, strV);
        e5.a.b(mVarQ != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, mVarQ);
    }

    public static Pair<long[], long[]> f(u3.a.C0038a c0038a) {
        u3.a.b bVarG;
        if (c0038a == null || (bVarG = c0038a.g(1701606260)) == null) {
            return Pair.create(null, null);
        }
        r rVar = bVarG.b;
        rVar.L(8);
        int iC = u3.a.c(rVar.j());
        int iC2 = rVar.C();
        long[] jArr = new long[iC2];
        long[] jArr2 = new long[iC2];
        for (int i = 0; i < iC2; i++) {
            jArr[i] = iC == 1 ? rVar.D() : rVar.A();
            jArr2[i] = iC == 1 ? rVar.r() : rVar.j();
            if (rVar.u() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            rVar.M(2);
        }
        return Pair.create(jArr, jArr2);
    }

    public static Pair<String, byte[]> g(r rVar, int i) {
        rVar.L(i + 8 + 4);
        rVar.M(1);
        h(rVar);
        rVar.M(2);
        int iY = rVar.y();
        if ((iY & 128) != 0) {
            rVar.M(2);
        }
        if ((iY & 64) != 0) {
            rVar.M(rVar.E());
        }
        if ((iY & 32) != 0) {
            rVar.M(2);
        }
        rVar.M(1);
        h(rVar);
        String strF = e5.n.f(rVar.y());
        if ("audio/mpeg".equals(strF) || "audio/vnd.dts".equals(strF) || "audio/vnd.dts.hd".equals(strF)) {
            return Pair.create(strF, null);
        }
        rVar.M(12);
        rVar.M(1);
        int iH = h(rVar);
        byte[] bArr = new byte[iH];
        rVar.h(bArr, 0, iH);
        return Pair.create(strF, bArr);
    }

    public static int i(r rVar) {
        rVar.L(16);
        return rVar.j();
    }

    @Nullable
    public static Metadata j(r rVar, int i) {
        rVar.M(8);
        ArrayList arrayList = new ArrayList();
        while (rVar.c() < i) {
            Metadata.Entry entryD = g.d(rVar);
            if (entryD != null) {
                arrayList.add(entryD);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static Pair<Long, String> k(r rVar) {
        rVar.L(8);
        int iC = u3.a.c(rVar.j());
        rVar.M(iC == 0 ? 8 : 16);
        long jA = rVar.A();
        rVar.M(iC == 0 ? 4 : 8);
        int iE = rVar.E();
        return Pair.create(Long.valueOf(jA), "" + ((char) (((iE >> 10) & 31) + 96)) + ((char) (((iE >> 5) & 31) + 96)) + ((char) ((iE & 31) + 96)));
    }

    public static long m(r rVar) {
        rVar.L(8);
        rVar.M(u3.a.c(rVar.j()) != 0 ? 16 : 8);
        return rVar.A();
    }

    public static float n(r rVar, int i) {
        rVar.L(i + 8);
        return rVar.C() / rVar.C();
    }

    public static byte[] o(r rVar, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            rVar.L(i3);
            int iJ = rVar.j();
            if (rVar.j() == 1886547818) {
                return Arrays.copyOfRange(rVar.a, i3, iJ + i3);
            }
            i3 += iJ;
        }
        return null;
    }

    public static m q(r rVar, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            rVar.L(i5);
            int iJ = rVar.j();
            if (rVar.j() == 1952804451) {
                int iC = u3.a.c(rVar.j());
                rVar.M(1);
                if (iC == 0) {
                    rVar.M(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int iY = rVar.y();
                    i3 = iY & 15;
                    i4 = (iY & 240) >> 4;
                }
                boolean z = rVar.y() == 1;
                int iY2 = rVar.y();
                byte[] bArr2 = new byte[16];
                rVar.h(bArr2, 0, 16);
                if (z && iY2 == 0) {
                    int iY3 = rVar.y();
                    bArr = new byte[iY3];
                    rVar.h(bArr, 0, iY3);
                }
                return new m(z, str, iY2, bArr2, i4, i3, bArr);
            }
            i5 += iJ;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022e */
    /* JADX WARN: Code duplicated, block: B:103:0x0243 */
    /* JADX WARN: Code duplicated, block: B:106:0x0252 */
    /* JADX WARN: Code duplicated, block: B:110:0x0294 */
    /* JADX WARN: Code duplicated, block: B:112:0x02a3 */
    /* JADX WARN: Code duplicated, block: B:130:0x0335 */
    /* JADX WARN: Code duplicated, block: B:143:0x037c */
    /* JADX WARN: Code duplicated, block: B:144:0x037e */
    /* JADX WARN: Code duplicated, block: B:148:0x038e */
    /* JADX WARN: Code duplicated, block: B:150:0x039c */
    /* JADX WARN: Code duplicated, block: B:158:0x03d4 */
    /* JADX WARN: Code duplicated, block: B:159:0x03d7 */
    /* JADX WARN: Code duplicated, block: B:161:0x03dd */
    /* JADX WARN: Code duplicated, block: B:166:0x03fb */
    /* JADX WARN: Code duplicated, block: B:169:0x0400 */
    /* JADX WARN: Code duplicated, block: B:170:0x0403 */
    /* JADX WARN: Code duplicated, block: B:172:0x0406 */
    /* JADX WARN: Code duplicated, block: B:173:0x0409 */
    /* JADX WARN: Code duplicated, block: B:175:0x040d */
    /* JADX WARN: Code duplicated, block: B:177:0x0411 */
    /* JADX WARN: Code duplicated, block: B:178:0x0414 */
    /* JADX WARN: Code duplicated, block: B:182:0x041f */
    /* JADX WARN: Code duplicated, block: B:184:0x042d */
    /* JADX WARN: Code duplicated, block: B:185:0x043d */
    /* JADX WARN: Code duplicated, block: B:188:0x0445 */
    /* JADX WARN: Code duplicated, block: B:199:0x01bc */
    /* JADX WARN: Code duplicated, block: B:200:0x012b */
    /* JADX WARN: Code duplicated, block: B:204:0x0123 */
    /* JADX WARN: Code duplicated, block: B:207:0x01d7 */
    /* JADX WARN: Code duplicated, block: B:208:0x01cf */
    /* JADX WARN: Code duplicated, block: B:210:0x03ef */
    /* JADX WARN: Code duplicated, block: B:43:0x00db */
    /* JADX WARN: Code duplicated, block: B:45:0x00e0 */
    /* JADX WARN: Code duplicated, block: B:48:0x0100 */
    /* JADX WARN: Code duplicated, block: B:50:0x0108 */
    /* JADX WARN: Code duplicated, block: B:52:0x010e */
    /* JADX WARN: Code duplicated, block: B:56:0x0147 */
    /* JADX WARN: Code duplicated, block: B:57:0x0149 */
    /* JADX WARN: Code duplicated, block: B:63:0x0166 */
    /* JADX WARN: Code duplicated, block: B:66:0x016e */
    /* JADX WARN: Code duplicated, block: B:67:0x0170 */
    /* JADX WARN: Code duplicated, block: B:70:0x0175 */
    /* JADX WARN: Code duplicated, block: B:72:0x017c */
    /* JADX WARN: Code duplicated, block: B:77:0x019a */
    /* JADX WARN: Code duplicated, block: B:82:0x01c9 */
    /* JADX WARN: Code duplicated, block: B:85:0x01d1 */
    /* JADX WARN: Code duplicated, block: B:96:0x01ea */
    /* JADX WARN: Code duplicated, block: B:99:0x022b */
    public static o r(l lVar, u3.a.C0038a c0038a, o3.o oVar) throws ParserException {
        InterfaceC0039b eVar;
        boolean z;
        int iC;
        int iC2;
        boolean z3;
        l lVar2;
        long[] jArr;
        int[] iArr;
        long j;
        int i;
        int[] iArr2;
        long[] jArr2;
        int i2;
        int[] iArr3;
        long[] jArr3;
        long jR0;
        long[] jArr4;
        int i3;
        long[] jArr5;
        boolean z4;
        int[] iArr4;
        int[] iArr5;
        boolean z5;
        int i4;
        int i5;
        int i6;
        long[] jArr6;
        int[] iArr6;
        int i7;
        int i8;
        boolean z7;
        long[] jArr7;
        int[] iArr7;
        int[] iArr8;
        long[] jArr8;
        int i9;
        long j2;
        long j3;
        int i10;
        int i11;
        int[] iArr9;
        long j4;
        boolean z8;
        int i12;
        int i13;
        boolean z10;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int iC3;
        int i14;
        int i15;
        int iJ;
        int i16;
        int iC4;
        long j5;
        long j6;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z11;
        int i22;
        String str;
        long j7;
        int i23;
        boolean zA;
        int i24;
        int i25;
        int nextSampleSize;
        int i26;
        int iC5;
        int iJ2;
        int i27;
        u3.a.b bVarG = c0038a.g(1937011578);
        if (bVarG != null) {
            eVar = new d(bVarG);
        } else {
            u3.a.b bVarG2 = c0038a.g(1937013298);
            if (bVarG2 == null) {
                throw new ParserException("Track has no sample table size information");
            }
            eVar = new e(bVarG2);
        }
        int sampleCount = eVar.getSampleCount();
        if (sampleCount == 0) {
            return new o(lVar, new long[0], new int[0], 0, new long[0], new int[0], -9223372036854775807L);
        }
        u3.a.b bVarG3 = c0038a.g(1937007471);
        if (bVarG3 == null) {
            bVarG3 = c0038a.g(1668232756);
            z = true;
        } else {
            z = false;
        }
        r rVar = bVarG3.b;
        r rVar2 = c0038a.g(1937011555).b;
        r rVar3 = c0038a.g(1937011827).b;
        u3.a.b bVarG4 = c0038a.g(1937011571);
        r rVar4 = null;
        r rVar5 = bVarG4 != null ? bVarG4.b : null;
        u3.a.b bVarG5 = c0038a.g(1668576371);
        r rVar6 = bVarG5 != null ? bVarG5.b : null;
        a aVar = new a(rVar2, rVar, z);
        rVar3.L(12);
        int iC6 = rVar3.C() - 1;
        int iC7 = rVar3.C();
        int iC8 = rVar3.C();
        if (rVar6 != null) {
            rVar6.L(12);
            iC = rVar6.C();
        } else {
            iC = 0;
        }
        int iC9 = -1;
        if (rVar5 != null) {
            rVar5.L(12);
            iC2 = rVar5.C();
            iC9 = iC2 > 0 ? rVar5.C() - 1 : -1;
            if (!eVar.isFixedSampleSize() && "audio/raw".equals(lVar.f.i) && iC6 == 0 && iC == 0 && iC2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                lVar2 = lVar;
                int i28 = aVar.a;
                jArr = new long[i28];
                iArr = new int[i28];
                while (aVar.a()) {
                    int i29 = aVar.b;
                    jArr[i29] = aVar.d;
                    iArr[i29] = aVar.c;
                }
                Format format = lVar2.f;
                u3.d.b bVarA = u3.d.a(h0.N(format.x, format.v), jArr, iArr, iC8);
                long[] jArr9 = bVarA.a;
                int[] iArr10 = bVarA.b;
                int i30 = bVarA.c;
                long[] jArr10 = bVarA.d;
                int[] iArr11 = bVarA.e;
                j = bVarA.f;
                i = sampleCount;
                iArr2 = iArr11;
                jArr2 = jArr10;
                i2 = i30;
                iArr3 = iArr10;
                jArr3 = jArr9;
            } else {
                jArrCopyOf = new long[sampleCount];
                iArrCopyOf = new int[sampleCount];
                jArrCopyOf2 = new long[sampleCount];
                iArrCopyOf2 = new int[sampleCount];
                iC3 = iC9;
                i14 = 0;
                i15 = 0;
                iJ = 0;
                i16 = 0;
                iC4 = 0;
                j5 = 0;
                j6 = 0;
                i17 = iC;
                i18 = iC8;
                i19 = iC7;
                while (true) {
                    if (i14 < sampleCount) {
                        i20 = i19;
                        i21 = i16;
                        break;
                    }
                    j7 = j6;
                    i23 = i16;
                    zA = true;
                    while (i23 == 0) {
                        zA = aVar.a();
                        if (zA) {
                            break;
                        }
                        int i31 = i19;
                        long j8 = aVar.d;
                        i23 = aVar.c;
                        j7 = j8;
                        i19 = i31;
                        i18 = i18;
                        sampleCount = sampleCount;
                    }
                    i24 = sampleCount;
                    i20 = i19;
                    i25 = i18;
                    if (!zA) {
                        e5.k.h("AtomParsers", "Unexpected end of chunk data");
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i14);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i14);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i14);
                        iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i14);
                        sampleCount = i14;
                        i21 = i23;
                        break;
                    }
                    if (rVar6 != null) {
                        while (iC4 == 0 && i17 > 0) {
                            iC4 = rVar6.C();
                            iJ = rVar6.j();
                            i17--;
                        }
                        iC4--;
                    }
                    int i32 = iJ;
                    jArrCopyOf[i14] = j7;
                    nextSampleSize = eVar.readNextSampleSize();
                    iArrCopyOf[i14] = nextSampleSize;
                    if (nextSampleSize > i15) {
                        i15 = nextSampleSize;
                    }
                    jArrCopyOf2[i14] = j5 + ((long) i32);
                    if (rVar4 == null) {
                        i26 = 1;
                    } else {
                        i26 = 0;
                    }
                    iArrCopyOf2[i14] = i26;
                    if (i14 == iC3) {
                        iArrCopyOf2[i14] = 1;
                        iC2--;
                        if (iC2 > 0) {
                            iC3 = rVar4.C() - 1;
                        }
                    }
                    int i33 = iC3;
                    j5 += (long) i25;
                    iC5 = i20 - 1;
                    if (iC5 == 0 || iC6 <= 0) {
                        iJ2 = i25;
                        i27 = iC6;
                    } else {
                        iC5 = rVar3.C();
                        iJ2 = rVar3.j();
                        i27 = iC6 - 1;
                    }
                    int i34 = iC5;
                    long j9 = j7 + ((long) iArrCopyOf[i14]);
                    i16 = i23 - 1;
                    i14++;
                    j6 = j9;
                    iC3 = i33;
                    i18 = iJ2;
                    sampleCount = i24;
                    iJ = i32;
                    int i35 = i27;
                    i19 = i34;
                    iC6 = i35;
                }
                long j10 = j5 + ((long) iJ);
                while (true) {
                    if (i17 > 0) {
                        z11 = true;
                        break;
                    }
                    if (rVar6.C() != 0) {
                        z11 = false;
                        break;
                    }
                    rVar6.j();
                    i17--;
                }
                if (iC2 != 0 && i20 == 0 && i21 == 0 && iC6 == 0) {
                    i22 = iC4;
                    if (i22 == 0 && z11) {
                        lVar2 = lVar;
                    }
                    i = sampleCount;
                    jArr3 = jArrCopyOf;
                    jArr2 = jArrCopyOf2;
                    iArr2 = iArrCopyOf2;
                    i2 = i15;
                    iArr3 = iArrCopyOf;
                    j = j10;
                } else {
                    i22 = iC4;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Inconsistent stbl box for track ");
                lVar2 = lVar;
                sb.append(lVar2.a);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(iC2);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i20);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i21);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(iC6);
                sb.append(", remainingSamplesAtTimestampOffset ");
                sb.append(i22);
                if (z11) {
                    str = "";
                } else {
                    str = ", ctts invalid";
                }
                sb.append(str);
                e5.k.h("AtomParsers", sb.toString());
                i = sampleCount;
                jArr3 = jArrCopyOf;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
                i2 = i15;
                iArr3 = iArrCopyOf;
                j = j10;
            }
            jR0 = h0.r0(j, 1000000L, lVar2.c);
            jArr4 = lVar2.h;
            if (jArr4 == null) {
                h0.t0(jArr2, 1000000L, lVar2.c);
                return new o(lVar, jArr3, iArr3, i2, jArr2, iArr2, jR0);
            }
            if (jArr4.length == 1 || lVar2.b != 1 || jArr2.length < 2) {
                i3 = i;
            } else {
                long j11 = lVar2.i[0];
                long jR1 = h0.r0(jArr4[0], lVar2.c, lVar2.d) + j11;
                if (a(jArr2, j, j11, jR1)) {
                    long j12 = j - jR1;
                    long jR2 = h0.r0(j11 - jArr2[0], lVar2.f.w, lVar2.c);
                    i3 = i;
                    long jR3 = h0.r0(j12, lVar2.f.w, lVar2.c);
                    if ((jR2 != 0 || jR3 != 0) && jR2 <= 2147483647L && jR3 <= 2147483647L) {
                        oVar.a = (int) jR2;
                        oVar.b = (int) jR3;
                        h0.t0(jArr2, 1000000L, lVar2.c);
                        return new o(lVar, jArr3, iArr3, i2, jArr2, iArr2, h0.r0(lVar2.h[0], 1000000L, lVar2.d));
                    }
                } else {
                    i3 = i;
                }
            }
            jArr5 = lVar2.h;
            if (jArr5.length != 1 && jArr5[0] == 0) {
                long j13 = lVar2.i[0];
                for (int i36 = 0; i36 < jArr2.length; i36++) {
                    jArr2[i36] = h0.r0(jArr2[i36] - j13, 1000000L, lVar2.c);
                }
                return new o(lVar, jArr3, iArr3, i2, jArr2, iArr2, h0.r0(j - j13, 1000000L, lVar2.c));
            }
            if (lVar2.b == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            iArr4 = new int[jArr5.length];
            iArr5 = new int[jArr5.length];
            z5 = false;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            while (true) {
                jArr6 = lVar2.h;
                if (i5 < jArr6.length) {
                    break;
                }
                int[] iArr12 = iArr3;
                int i37 = i2;
                j4 = lVar2.i[i5];
                if (j4 != -1) {
                    boolean z12 = z5;
                    int i38 = i4;
                    long jR4 = h0.r0(jArr6[i5], lVar2.c, lVar2.d);
                    iArr4[i5] = h0.h(jArr2, j4, true, true);
                    iArr5[i5] = h0.e(jArr2, j4 + jR4, z4, false);
                    while (true) {
                        i12 = iArr4[i5];
                        i13 = iArr5[i5];
                        if (i12 >= i13 || (iArr2[i12] & 1) != 0) {
                            break;
                        }
                        iArr4[i5] = i12 + 1;
                    }
                    i4 = i38 + (i13 - i12);
                    if (i6 != i12) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    z8 = z12 | z10;
                    i6 = i13;
                } else {
                    z8 = z5;
                }
                i5++;
                z5 = z8;
                i3 = i3;
                i2 = i37;
                iArr3 = iArr12;
            }
            iArr6 = iArr3;
            i7 = i2;
            boolean z13 = z5;
            i8 = 0;
            z7 = z13 | (i4 != i3);
            if (z7) {
                jArr7 = new long[i4];
            } else {
                jArr7 = jArr3;
            }
            if (z7) {
                iArr7 = new int[i4];
            } else {
                iArr7 = iArr6;
            }
            if (z7) {
                i7 = 0;
            }
            if (z7) {
                iArr8 = new int[i4];
            } else {
                iArr8 = iArr2;
            }
            jArr8 = new long[i4];
            i9 = 0;
            j2 = 0;
            while (i8 < lVar2.h.length) {
                j3 = lVar2.i[i8];
                i10 = iArr4[i8];
                int[] iArr13 = iArr4;
                i11 = iArr5[i8];
                int[] iArr14 = iArr5;
                if (z7) {
                    int i39 = i11 - i10;
                    System.arraycopy(jArr3, i10, jArr7, i9, i39);
                    iArr9 = iArr6;
                    System.arraycopy(iArr9, i10, iArr7, i9, i39);
                    System.arraycopy(iArr2, i10, iArr8, i9, i39);
                } else {
                    iArr9 = iArr6;
                }
                int i40 = i7;
                while (i10 < i11) {
                    int[] iArr15 = iArr2;
                    int i41 = i11;
                    long j14 = j2;
                    int[] iArr16 = iArr9;
                    long[] jArr11 = jArr7;
                    jArr8[i9] = h0.r0(j2, 1000000L, lVar2.d) + h0.r0(Math.max(0L, jArr2[i10] - j3), 1000000L, lVar2.c);
                    if (!z7 && iArr7[i9] > i40) {
                        i40 = iArr16[i10];
                    }
                    i9++;
                    i10++;
                    iArr2 = iArr15;
                    i11 = i41;
                    iArr9 = iArr16;
                    j2 = j14;
                    jArr7 = jArr11;
                }
                j2 += lVar2.h[i8];
                i8++;
                iArr2 = iArr2;
                i7 = i40;
                iArr6 = iArr9;
                iArr4 = iArr13;
                iArr5 = iArr14;
                jArr3 = jArr3;
                jArr7 = jArr7;
            }
            return new o(lVar, jArr7, iArr7, i7, jArr8, iArr8, h0.r0(j2, 1000000L, lVar2.d));
        }
        iC2 = 0;
        rVar4 = rVar5;
        if (!eVar.isFixedSampleSize()) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (z3) {
            jArrCopyOf = new long[sampleCount];
            iArrCopyOf = new int[sampleCount];
            jArrCopyOf2 = new long[sampleCount];
            iArrCopyOf2 = new int[sampleCount];
            iC3 = iC9;
            i14 = 0;
            i15 = 0;
            iJ = 0;
            i16 = 0;
            iC4 = 0;
            j5 = 0;
            j6 = 0;
            i17 = iC;
            i18 = iC8;
            i19 = iC7;
            while (true) {
                if (i14 < sampleCount) {
                    i20 = i19;
                    i21 = i16;
                    break;
                }
                j7 = j6;
                i23 = i16;
                zA = true;
                while (i23 == 0) {
                    zA = aVar.a();
                    if (zA) {
                        break;
                        break;
                    }
                    int i310 = i19;
                    long j15 = aVar.d;
                    i23 = aVar.c;
                    j7 = j15;
                    i19 = i310;
                    i18 = i18;
                    sampleCount = sampleCount;
                }
                i24 = sampleCount;
                i20 = i19;
                i25 = i18;
                if (!zA) {
                    e5.k.h("AtomParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i14);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i14);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i14);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i14);
                    sampleCount = i14;
                    i21 = i23;
                    break;
                }
                if (rVar6 != null) {
                    while (iC4 == 0) {
                        iC4 = rVar6.C();
                        iJ = rVar6.j();
                        i17--;
                    }
                    iC4--;
                }
                int i311 = iJ;
                jArrCopyOf[i14] = j7;
                nextSampleSize = eVar.readNextSampleSize();
                iArrCopyOf[i14] = nextSampleSize;
                if (nextSampleSize > i15) {
                    i15 = nextSampleSize;
                }
                jArrCopyOf2[i14] = j5 + ((long) i311);
                if (rVar4 == null) {
                    i26 = 1;
                } else {
                    i26 = 0;
                }
                iArrCopyOf2[i14] = i26;
                if (i14 == iC3) {
                    iArrCopyOf2[i14] = 1;
                    iC2--;
                    if (iC2 > 0) {
                        iC3 = rVar4.C() - 1;
                    }
                }
                int i312 = iC3;
                j5 += (long) i25;
                iC5 = i20 - 1;
                if (iC5 == 0) {
                    iJ2 = i25;
                    i27 = iC6;
                } else {
                    iJ2 = i25;
                    i27 = iC6;
                }
                int i313 = iC5;
                long j16 = j7 + ((long) iArrCopyOf[i14]);
                i16 = i23 - 1;
                i14++;
                j6 = j16;
                iC3 = i312;
                i18 = iJ2;
                sampleCount = i24;
                iJ = i311;
                int i314 = i27;
                i19 = i313;
                iC6 = i314;
            }
            long j17 = j5 + ((long) iJ);
            while (true) {
                if (i17 > 0) {
                    z11 = true;
                    break;
                }
                if (rVar6.C() != 0) {
                    z11 = false;
                    break;
                }
                rVar6.j();
                i17--;
            }
            if (iC2 != 0) {
                i22 = iC4;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Inconsistent stbl box for track ");
                lVar2 = lVar;
                sb2.append(lVar2.a);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(iC2);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i20);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i21);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(iC6);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(i22);
                if (z11) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                sb2.append(str);
                e5.k.h("AtomParsers", sb2.toString());
            } else {
                i22 = iC4;
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Inconsistent stbl box for track ");
                lVar2 = lVar;
                sb3.append(lVar2.a);
                sb3.append(": remainingSynchronizationSamples ");
                sb3.append(iC2);
                sb3.append(", remainingSamplesAtTimestampDelta ");
                sb3.append(i20);
                sb3.append(", remainingSamplesInChunk ");
                sb3.append(i21);
                sb3.append(", remainingTimestampDeltaChanges ");
                sb3.append(iC6);
                sb3.append(", remainingSamplesAtTimestampOffset ");
                sb3.append(i22);
                if (z11) {
                    str = ", ctts invalid";
                } else {
                    str = "";
                }
                sb3.append(str);
                e5.k.h("AtomParsers", sb3.toString());
            }
            i = sampleCount;
            jArr3 = jArrCopyOf;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
            i2 = i15;
            iArr3 = iArrCopyOf;
            j = j17;
        } else {
            lVar2 = lVar;
            int i210 = aVar.a;
            jArr = new long[i210];
            iArr = new int[i210];
            while (aVar.a()) {
                int i211 = aVar.b;
                jArr[i211] = aVar.d;
                iArr[i211] = aVar.c;
            }
            Format format2 = lVar2.f;
            u3.d.b bVarA2 = u3.d.a(h0.N(format2.x, format2.v), jArr, iArr, iC8);
            long[] jArr12 = bVarA2.a;
            int[] iArr17 = bVarA2.b;
            int i315 = bVarA2.c;
            long[] jArr13 = bVarA2.d;
            int[] iArr18 = bVarA2.e;
            j = bVarA2.f;
            i = sampleCount;
            iArr2 = iArr18;
            jArr2 = jArr13;
            i2 = i315;
            iArr3 = iArr17;
            jArr3 = jArr12;
        }
        jR0 = h0.r0(j, 1000000L, lVar2.c);
        jArr4 = lVar2.h;
        if (jArr4 == null) {
            h0.t0(jArr2, 1000000L, lVar2.c);
            return new o(lVar, jArr3, iArr3, i2, jArr2, iArr2, jR0);
        }
        if (jArr4.length == 1) {
            i3 = i;
        } else {
            i3 = i;
        }
        jArr5 = lVar2.h;
        if (jArr5.length != 1) {
        }
        if (lVar2.b == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        iArr4 = new int[jArr5.length];
        iArr5 = new int[jArr5.length];
        z5 = false;
        i4 = 0;
        i5 = 0;
        i6 = 0;
        while (true) {
            jArr6 = lVar2.h;
            if (i5 < jArr6.length) {
                break;
                break;
            }
            int[] iArr19 = iArr3;
            int i316 = i2;
            j4 = lVar2.i[i5];
            if (j4 != -1) {
                boolean z14 = z5;
                int i317 = i4;
                long jR5 = h0.r0(jArr6[i5], lVar2.c, lVar2.d);
                iArr4[i5] = h0.h(jArr2, j4, true, true);
                iArr5[i5] = h0.e(jArr2, j4 + jR5, z4, false);
                while (true) {
                    i12 = iArr4[i5];
                    i13 = iArr5[i5];
                    if (i12 >= i13) {
                        break;
                    }
                    break;
                    break;
                    iArr4[i5] = i12 + 1;
                }
                i4 = i317 + (i13 - i12);
                if (i6 != i12) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z8 = z14 | z10;
                i6 = i13;
            } else {
                z8 = z5;
            }
            i5++;
            z5 = z8;
            i3 = i3;
            i2 = i316;
            iArr3 = iArr19;
        }
        iArr6 = iArr3;
        i7 = i2;
        boolean z15 = z5;
        i8 = 0;
        z7 = z15 | (i4 != i3);
        if (z7) {
            jArr7 = new long[i4];
        } else {
            jArr7 = jArr3;
        }
        if (z7) {
            iArr7 = new int[i4];
        } else {
            iArr7 = iArr6;
        }
        if (z7) {
            i7 = 0;
        }
        if (z7) {
            iArr8 = new int[i4];
        } else {
            iArr8 = iArr2;
        }
        jArr8 = new long[i4];
        i9 = 0;
        j2 = 0;
        while (i8 < lVar2.h.length) {
            j3 = lVar2.i[i8];
            i10 = iArr4[i8];
            int[] iArr110 = iArr4;
            i11 = iArr5[i8];
            int[] iArr111 = iArr5;
            if (z7) {
                int i318 = i11 - i10;
                System.arraycopy(jArr3, i10, jArr7, i9, i318);
                iArr9 = iArr6;
                System.arraycopy(iArr9, i10, iArr7, i9, i318);
                System.arraycopy(iArr2, i10, iArr8, i9, i318);
            } else {
                iArr9 = iArr6;
            }
            int i42 = i7;
            while (i10 < i11) {
                int[] iArr112 = iArr2;
                int i43 = i11;
                long j18 = j2;
                int[] iArr113 = iArr9;
                long[] jArr14 = jArr7;
                jArr8[i9] = h0.r0(j2, 1000000L, lVar2.d) + h0.r0(Math.max(0L, jArr2[i10] - j3), 1000000L, lVar2.c);
                if (!z7) {
                }
                i9++;
                i10++;
                iArr2 = iArr112;
                i11 = i43;
                iArr9 = iArr113;
                j2 = j18;
                jArr7 = jArr14;
            }
            j2 += lVar2.h[i8];
            i8++;
            iArr2 = iArr2;
            i7 = i42;
            iArr6 = iArr9;
            iArr4 = iArr110;
            iArr5 = iArr111;
            jArr3 = jArr3;
            jArr7 = jArr7;
        }
        return new o(lVar, jArr7, iArr7, i7, jArr8, iArr8, h0.r0(j2, 1000000L, lVar2.d));
    }

    public static c s(r rVar, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        rVar.L(12);
        int iJ = rVar.j();
        c cVar = new c(iJ);
        for (int i3 = 0; i3 < iJ; i3++) {
            int iC = rVar.c();
            int iJ2 = rVar.j();
            e5.a.b(iJ2 > 0, "childAtomSize should be positive");
            int iJ3 = rVar.j();
            if (iJ3 == 1635148593 || iJ3 == 1635148595 || iJ3 == 1701733238 || iJ3 == 1836070006 || iJ3 == 1752589105 || iJ3 == 1751479857 || iJ3 == 1932670515 || iJ3 == 1987063864 || iJ3 == 1987063865 || iJ3 == 1635135537 || iJ3 == 1685479798 || iJ3 == 1685479729 || iJ3 == 1685481573 || iJ3 == 1685481521) {
                y(rVar, iJ3, iC, iJ2, i, i2, drmInitData, cVar, i3);
            } else if (iJ3 == 1836069985 || iJ3 == 1701733217 || iJ3 == 1633889587 || iJ3 == 1700998451 || iJ3 == 1633889588 || iJ3 == 1685353315 || iJ3 == 1685353317 || iJ3 == 1685353320 || iJ3 == 1685353324 || iJ3 == 1935764850 || iJ3 == 1935767394 || iJ3 == 1819304813 || iJ3 == 1936684916 || iJ3 == 1953984371 || iJ3 == 778924083 || iJ3 == 1634492771 || iJ3 == 1634492791 || iJ3 == 1970037111 || iJ3 == 1332770163 || iJ3 == 1716281667) {
                d(rVar, iJ3, iC, iJ2, i, str, z, drmInitData, cVar, i3);
            } else if (iJ3 == 1414810956 || iJ3 == 1954034535 || iJ3 == 2004251764 || iJ3 == 1937010800 || iJ3 == 1664495672) {
                t(rVar, iJ3, iC, iJ2, i, str, cVar);
            } else if (iJ3 == 1667329389) {
                cVar.b = Format.t(Integer.toString(i), "application/x-camera-motion", null, -1, null);
            }
            rVar.L(iC + iJ2);
        }
        return cVar;
    }

    public static void t(r rVar, int i, int i2, int i3, int i4, String str, c cVar) throws ParserException {
        rVar.L(i2 + 8 + 8);
        String str2 = "application/ttml+xml";
        List listSingletonList = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = (i3 - 8) - 8;
                byte[] bArr = new byte[i5];
                rVar.h(bArr, 0, i5);
                listSingletonList = Collections.singletonList(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i == 1937010800) {
                j = 0;
            } else {
                if (i != 1664495672) {
                    throw new IllegalStateException();
                }
                cVar.d = 1;
                str2 = "application/x-mp4-cea-608";
            }
        }
        cVar.b = Format.y(Integer.toString(i4), str2, null, -1, 0, str, -1, null, j, listSingletonList);
    }

    public static f u(r rVar) {
        boolean z;
        rVar.L(8);
        int iC = u3.a.c(rVar.j());
        rVar.M(iC == 0 ? 8 : 16);
        int iJ = rVar.j();
        rVar.M(4);
        int iC2 = rVar.c();
        int i = iC == 0 ? 4 : 8;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                z = true;
                break;
            }
            if (rVar.a[iC2 + i3] != -1) {
                z = false;
                break;
            }
            i3++;
        }
        long j = -9223372036854775807L;
        if (z) {
            rVar.M(i);
        } else {
            long jA = iC == 0 ? rVar.A() : rVar.D();
            if (jA != 0) {
                j = jA;
            }
        }
        rVar.M(16);
        int iJ2 = rVar.j();
        int iJ3 = rVar.j();
        rVar.M(4);
        int iJ4 = rVar.j();
        int iJ5 = rVar.j();
        if (iJ2 == 0 && iJ3 == 65536 && iJ4 == -65536 && iJ5 == 0) {
            i2 = 90;
        } else if (iJ2 == 0 && iJ3 == -65536 && iJ4 == 65536 && iJ5 == 0) {
            i2 = 270;
        } else if (iJ2 == -65536 && iJ3 == 0 && iJ4 == 0 && iJ5 == -65536) {
            i2 = 180;
        }
        return new f(iJ, j, i2);
    }

    public static l v(u3.a.C0038a c0038a, u3.a.b bVar, long j, DrmInitData drmInitData, boolean z, boolean z3) throws ParserException {
        long[] jArr;
        long[] jArr2;
        u3.a.C0038a c0038aF = c0038a.f(1835297121);
        int iC = c(i(c0038aF.g(1751411826).b));
        if (iC == -1) {
            return null;
        }
        f fVarU = u(c0038a.g(1953196132).b);
        long j2 = j == -9223372036854775807L ? fVarU.b : j;
        long jM = m(bVar.b);
        long jR0 = j2 != -9223372036854775807L ? h0.r0(j2, 1000000L, jM) : -9223372036854775807L;
        u3.a.C0038a c0038aF2 = c0038aF.f(1835626086).f(1937007212);
        Pair<Long, String> pairK = k(c0038aF.g(1835296868).b);
        c cVarS = s(c0038aF2.g(1937011556).b, fVarU.a, fVarU.c, (String) pairK.second, drmInitData, z3);
        if (z) {
            jArr = null;
            jArr2 = null;
        } else {
            Pair<long[], long[]> pairF = f(c0038a.f(1701082227));
            long[] jArr3 = (long[]) pairF.first;
            jArr2 = (long[]) pairF.second;
            jArr = jArr3;
        }
        if (cVarS.b == null) {
            return null;
        }
        return new l(fVarU.a, iC, ((Long) pairK.first).longValue(), jM, jR0, cVarS.b, cVarS.d, cVarS.a, cVarS.c, jArr, jArr2);
    }

    @Nullable
    public static Metadata x(r rVar, int i) {
        rVar.M(12);
        while (rVar.c() < i) {
            int iC = rVar.c();
            int iJ = rVar.j();
            if (rVar.j() == 1768715124) {
                rVar.L(iC);
                return j(rVar, iC + iJ);
            }
            rVar.L(iC + iJ);
        }
        return null;
    }

    public static void y(r rVar, int i, int i2, int i3, int i4, int i5, DrmInitData drmInitData, c cVar, int i6) throws ParserException {
        int i7 = i2;
        DrmInitData drmInitDataC = drmInitData;
        rVar.L(i7 + 8 + 8);
        rVar.M(16);
        int iE = rVar.E();
        int iE2 = rVar.E();
        rVar.M(50);
        int iC = rVar.c();
        int iIntValue = i;
        if (iIntValue == 1701733238) {
            Pair<Integer, m> pairP = p(rVar, i7, i3);
            if (pairP != null) {
                iIntValue = ((Integer) pairP.first).intValue();
                drmInitDataC = drmInitDataC == null ? null : drmInitDataC.c(((m) pairP.second).b);
                cVar.a[i6] = (m) pairP.second;
            }
            rVar.L(iC);
        }
        DrmInitData drmInitData2 = drmInitDataC;
        int i8 = -1;
        String str = null;
        List listSingletonList = null;
        byte[] bArrO = null;
        float fN = 1.0f;
        String str2 = null;
        boolean z = false;
        while (iC - i7 < i3) {
            rVar.L(iC);
            int iC2 = rVar.c();
            int iJ = rVar.j();
            if (iJ == 0 && rVar.c() - i7 == i3) {
                break;
            }
            e5.a.b(iJ > 0, "childAtomSize should be positive");
            int iJ2 = rVar.j();
            if (iJ2 == 1635148611) {
                e5.a.f(str == null);
                rVar.L(iC2 + 8);
                f5.a aVarB = f5.a.b(rVar);
                listSingletonList = aVarB.a;
                cVar.c = aVarB.b;
                if (!z) {
                    fN = aVarB.e;
                }
                str = "video/avc";
            } else if (iJ2 == 1752589123) {
                e5.a.f(str == null);
                rVar.L(iC2 + 8);
                f5.c cVarA = f5.c.a(rVar);
                listSingletonList = cVarA.a;
                cVar.c = cVarA.b;
                str = "video/hevc";
            } else if (iJ2 == 1685480259 || iJ2 == 1685485123) {
                f5.b bVarA = f5.b.a(rVar);
                if (bVarA != null) {
                    str2 = bVarA.c;
                    str = "video/dolby-vision";
                }
            } else if (iJ2 == 1987076931) {
                e5.a.f(str == null);
                str = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
            } else if (iJ2 == 1635135811) {
                e5.a.f(str == null);
                str = "video/av01";
            } else if (iJ2 == 1681012275) {
                e5.a.f(str == null);
                str = "video/3gpp";
            } else if (iJ2 == 1702061171) {
                e5.a.f(str == null);
                Pair<String, byte[]> pairG = g(rVar, iC2);
                str = (String) pairG.first;
                listSingletonList = Collections.singletonList((byte[]) pairG.second);
            } else if (iJ2 == 1885434736) {
                fN = n(rVar, iC2);
                z = true;
            } else if (iJ2 == 1937126244) {
                bArrO = o(rVar, iC2, iJ);
            } else if (iJ2 == 1936995172) {
                int iY = rVar.y();
                rVar.M(3);
                if (iY == 0) {
                    int iY2 = rVar.y();
                    if (iY2 == 0) {
                        i8 = 0;
                    } else if (iY2 == 1) {
                        i8 = 1;
                    } else if (iY2 == 2) {
                        i8 = 2;
                    } else if (iY2 == 3) {
                        i8 = 3;
                    }
                }
            }
            iC += iJ;
            i7 = i2;
        }
        if (str == null) {
            return;
        }
        cVar.b = Format.C(Integer.toString(i4), str, str2, -1, -1, iE, iE2, -1.0f, listSingletonList, i5, fN, bArrO, i8, null, drmInitData2);
    }

    public static int b(r rVar, int i, int i2) {
        boolean z;
        int iC = rVar.c();
        while (iC - i < i2) {
            rVar.L(iC);
            int iJ = rVar.j();
            if (iJ > 0) {
                z = true;
            } else {
                z = false;
            }
            e5.a.b(z, "childAtomSize should be positive");
            if (rVar.j() == 1702061171) {
                return iC;
            }
            iC += iJ;
        }
        return -1;
    }

    public static int h(r rVar) {
        int iY = rVar.y();
        int i = iY & 127;
        while ((iY & 128) == 128) {
            iY = rVar.y();
            i = (i << 7) | (iY & 127);
        }
        return i;
    }

    @Nullable
    public static Metadata l(u3.a.C0038a c0038a) {
        u3.a.b bVarG = c0038a.g(1751411826);
        u3.a.b bVarG2 = c0038a.g(1801812339);
        u3.a.b bVarG3 = c0038a.g(1768715124);
        if (bVarG == null || bVarG2 == null || bVarG3 == null || i(bVarG.b) != 1835299937) {
            return null;
        }
        r rVar = bVarG2.b;
        rVar.L(12);
        int iJ = rVar.j();
        String[] strArr = new String[iJ];
        for (int i = 0; i < iJ; i++) {
            int iJ2 = rVar.j();
            rVar.M(4);
            strArr[i] = rVar.v(iJ2 - 8);
        }
        r rVar2 = bVarG3.b;
        rVar2.L(8);
        ArrayList arrayList = new ArrayList();
        while (rVar2.a() > 8) {
            int iC = rVar2.c();
            int iJ3 = rVar2.j();
            int iJ4 = rVar2.j() - 1;
            if (iJ4 >= 0 && iJ4 < iJ) {
                MdtaMetadataEntry mdtaMetadataEntryG = g.g(rVar2, iC + iJ3, strArr[iJ4]);
                if (mdtaMetadataEntryG != null) {
                    arrayList.add(mdtaMetadataEntryG);
                }
            } else {
                e5.k.h("AtomParsers", "Skipped metadata with unknown key index: " + iJ4);
            }
            rVar2.L(iC + iJ3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static Pair<Integer, m> p(r rVar, int i, int i2) {
        boolean z;
        Pair<Integer, m> pairE;
        int iC = rVar.c();
        while (iC - i < i2) {
            rVar.L(iC);
            int iJ = rVar.j();
            if (iJ > 0) {
                z = true;
            } else {
                z = false;
            }
            e5.a.b(z, "childAtomSize should be positive");
            if (rVar.j() == 1936289382 && (pairE = e(rVar, iC, iJ)) != null) {
                return pairE;
            }
            iC += iJ;
        }
        return null;
    }
}
