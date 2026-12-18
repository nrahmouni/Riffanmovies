package e5;

import io.bidmachine.media3.common.MimeTypes;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: NalUnitUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class o {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int[] f83d = new int[10];

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class a {
        public final int a;
        public final int b;
        public final boolean c;

        public a(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }

    /* JADX INFO: compiled from: NalUnitUtil.java */
    public static final class b {
        public final int a;
        public final int b;
        public final int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f84d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f85e;
        public final int f;
        public final float g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f86h;
        public final boolean i;
        public final int j;
        public final int k;
        public final int l;
        public final boolean m;

        public b(int i, int i2, int i3, int i4, int i5, int i6, float f, boolean z, boolean z2, int i8, int i10, int i11, boolean z3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.f84d = i4;
            this.f85e = i5;
            this.f = i6;
            this.g = f;
            this.f86h = z;
            this.i = z2;
            this.j = i8;
            this.k = i10;
            this.l = i11;
            this.m = z3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0095, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int c(byte[] r8, int r9, int r10, boolean[] r11) {
        /*
            int r0 = r10 - r9
            r1 = 0
            r2 = 1
            if (r0 < 0) goto L8
            r3 = r2
            goto L9
        L8:
            r3 = r1
        L9:
            e5.a.f(r3)
            if (r0 != 0) goto Lf
            return r10
        Lf:
            r3 = 2
            if (r11 == 0) goto L40
            boolean r4 = r11[r1]
            if (r4 == 0) goto L1c
            a(r11)
            int r9 = r9 + (-3)
            return r9
        L1c:
            if (r0 <= r2) goto L2b
            boolean r4 = r11[r2]
            if (r4 == 0) goto L2b
            r4 = r8[r9]
            if (r4 != r2) goto L2b
            a(r11)
            int r9 = r9 - r3
            return r9
        L2b:
            if (r0 <= r3) goto L40
            boolean r4 = r11[r3]
            if (r4 == 0) goto L40
            r4 = r8[r9]
            if (r4 != 0) goto L40
            int r4 = r9 + 1
            r4 = r8[r4]
            if (r4 != r2) goto L40
            a(r11)
            int r9 = r9 - r2
            return r9
        L40:
            int r4 = r10 + (-1)
            int r9 = r9 + r3
        L43:
            if (r9 >= r4) goto L65
            r5 = r8[r9]
            r6 = r5 & 254(0xfe, float:3.56E-43)
            if (r6 == 0) goto L4c
            goto L62
        L4c:
            int r6 = r9 + (-2)
            r7 = r8[r6]
            if (r7 != 0) goto L60
            int r7 = r9 + (-1)
            r7 = r8[r7]
            if (r7 != 0) goto L60
            if (r5 != r2) goto L60
            if (r11 == 0) goto L5f
            a(r11)
        L5f:
            return r6
        L60:
            int r9 = r9 + (-2)
        L62:
            int r9 = r9 + 3
            goto L43
        L65:
            if (r11 == 0) goto Lb9
            if (r0 <= r3) goto L7c
            int r9 = r10 + (-3)
            r9 = r8[r9]
            if (r9 != 0) goto L7a
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto L7a
            r9 = r8[r4]
            if (r9 != r2) goto L7a
            goto L95
        L7a:
            r9 = r1
            goto L96
        L7c:
            if (r0 != r3) goto L8d
            boolean r9 = r11[r3]
            if (r9 == 0) goto L7a
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto L7a
            r9 = r8[r4]
            if (r9 != r2) goto L7a
            goto L95
        L8d:
            boolean r9 = r11[r2]
            if (r9 == 0) goto L7a
            r9 = r8[r4]
            if (r9 != r2) goto L7a
        L95:
            r9 = r2
        L96:
            r11[r1] = r9
            if (r0 <= r2) goto La5
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto Laf
            r9 = r8[r4]
            if (r9 != 0) goto Laf
            goto Lad
        La5:
            boolean r9 = r11[r3]
            if (r9 == 0) goto Laf
            r9 = r8[r4]
            if (r9 != 0) goto Laf
        Lad:
            r9 = r2
            goto Lb0
        Laf:
            r9 = r1
        Lb0:
            r11[r2] = r9
            r8 = r8[r4]
            if (r8 != 0) goto Lb7
            r1 = r2
        Lb7:
            r11[r3] = r1
        Lb9:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: e5.o.c(byte[], int, int, boolean[]):int");
    }

    public static int d(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int e(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    public static int f(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    public static boolean g(String str, byte b2) {
        if (MimeTypes.VIDEO_H264.equals(str) && (b2 & 31) == 6) {
            return true;
        }
        return MimeTypes.VIDEO_H265.equals(str) && ((b2 & 126) >> 1) == 39;
    }

    public static a h(byte[] bArr, int i, int i2) {
        s sVar = new s(bArr, i, i2);
        sVar.l(8);
        int iH = sVar.h();
        int iH2 = sVar.h();
        sVar.k();
        return new a(iH, iH2, sVar.d());
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:59:0x00e4 */
    /* JADX WARN: Code duplicated, block: B:61:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9 */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe */
    /* JADX WARN: Code duplicated, block: B:65:0x0102 */
    /* JADX WARN: Code duplicated, block: B:67:0x0107 */
    /* JADX WARN: Code duplicated, block: B:84:0x0162 */
    public static b i(byte[] bArr, int i, int i2) {
        int iH;
        boolean zD;
        int iH2;
        boolean z;
        boolean zD2;
        int i3;
        int i4;
        float f;
        float f2;
        int i5;
        int i6;
        int i8;
        s sVar = new s(bArr, i, i2);
        sVar.l(8);
        int iE = sVar.e(8);
        int iE2 = sVar.e(8);
        int iE3 = sVar.e(8);
        int iH3 = sVar.h();
        int i10 = 1;
        if (iE == 100 || iE == 110 || iE == 122 || iE == 244 || iE == 44 || iE == 83 || iE == 86 || iE == 118 || iE == 128 || iE == 138) {
            iH = sVar.h();
            zD = iH == 3 ? sVar.d() : false;
            sVar.h();
            sVar.h();
            sVar.k();
            if (sVar.d()) {
                int i11 = iH != 3 ? 8 : 12;
                int i12 = 0;
                while (i12 < i11) {
                    if (sVar.d()) {
                        j(sVar, i12 < 6 ? 16 : 64);
                    }
                    i12++;
                }
            }
        } else {
            iH = 1;
            zD = false;
        }
        int iH4 = sVar.h() + 4;
        int iH5 = sVar.h();
        if (iH5 != 0) {
            if (iH5 == 1) {
                boolean zD3 = sVar.d();
                sVar.g();
                sVar.g();
                long jH = sVar.h();
                for (int i13 = 0; i13 < jH; i13++) {
                    sVar.h();
                }
                z = zD3;
                iH2 = 0;
            } else {
                iH2 = 0;
            }
            sVar.h();
            sVar.k();
            int iH6 = sVar.h() + 1;
            int iH7 = sVar.h() + 1;
            zD2 = sVar.d();
            int i14 = (2 - (zD2 ? 1 : 0)) * iH7;
            if (!zD2) {
                sVar.k();
            }
            sVar.k();
            i3 = iH6 * 16;
            i4 = i14 * 16;
            if (sVar.d()) {
                int iH8 = sVar.h();
                int iH9 = sVar.h();
                int iH10 = sVar.h();
                int iH11 = sVar.h();
                if (iH == 0) {
                    i8 = 2 - (zD2 ? 1 : 0);
                } else {
                    if (iH == 3) {
                        i6 = 1;
                        i5 = 1;
                    } else {
                        i5 = 2;
                        i6 = 1;
                    }
                    if (iH == i6) {
                        i6 = 2;
                    }
                    i8 = (2 - (zD2 ? 1 : 0)) * i6;
                    i10 = i5;
                }
                i3 -= (iH8 + iH9) * i10;
                i4 -= (iH10 + iH11) * i8;
            }
            int i15 = i4;
            int i16 = i3;
            f = 1.0f;
            if (sVar.d() || !sVar.d()) {
                f2 = f;
            } else {
                int iE4 = sVar.e(8);
                if (iE4 == 255) {
                    int iE5 = sVar.e(16);
                    int iE6 = sVar.e(16);
                    if (iE5 != 0 && iE6 != 0) {
                        f = iE5 / iE6;
                    }
                } else {
                    float[] fArr = b;
                    if (iE4 < fArr.length) {
                        f2 = fArr[iE4];
                    } else {
                        k.h("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iE4);
                    }
                }
                f2 = f;
            }
            return new b(iE, iE2, iE3, iH3, i16, i15, f2, zD, zD2, iH4, iH5, iH2, z);
        }
        iH2 = sVar.h() + 4;
        z = false;
        sVar.h();
        sVar.k();
        int iH12 = sVar.h() + 1;
        int iH13 = sVar.h() + 1;
        zD2 = sVar.d();
        int i17 = (2 - (zD2 ? 1 : 0)) * iH13;
        if (!zD2) {
            sVar.k();
        }
        sVar.k();
        i3 = iH12 * 16;
        i4 = i17 * 16;
        if (sVar.d()) {
            int iH14 = sVar.h();
            int iH15 = sVar.h();
            int iH16 = sVar.h();
            int iH17 = sVar.h();
            if (iH == 0) {
                i8 = 2 - (zD2 ? 1 : 0);
            } else {
                if (iH == 3) {
                    i6 = 1;
                    i5 = 1;
                } else {
                    i5 = 2;
                    i6 = 1;
                }
                if (iH == i6) {
                    i6 = 2;
                }
                i8 = (2 - (zD2 ? 1 : 0)) * i6;
                i10 = i5;
            }
            i3 -= (iH14 + iH15) * i10;
            i4 -= (iH16 + iH17) * i8;
        }
        int i18 = i4;
        int i19 = i3;
        f = 1.0f;
        if (sVar.d()) {
            f2 = f;
        } else {
            f2 = f;
        }
        return new b(iE, iE2, iE3, iH3, i19, i18, f2, zD, zD2, iH4, iH5, iH2, z);
    }

    public static void j(s sVar, int i) {
        int iG = 8;
        int i2 = 8;
        for (int i3 = 0; i3 < i; i3++) {
            if (iG != 0) {
                iG = ((sVar.g() + i2) + 256) % 256;
            }
            if (iG != 0) {
                i2 = iG;
            }
        }
    }

    public static int k(byte[] bArr, int i) {
        int i2;
        synchronized (c) {
            int iD = 0;
            int i3 = 0;
            while (iD < i) {
                try {
                    iD = d(bArr, iD, i);
                    if (iD < i) {
                        int[] iArr = f83d;
                        if (iArr.length <= i3) {
                            f83d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f83d[i3] = iD;
                        iD += 3;
                        i3++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 = i - i3;
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int i8 = f83d[i6] - i5;
                System.arraycopy(bArr, i5, bArr, i4, i8);
                int i10 = i4 + i8;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i4 = i11 + 1;
                bArr[i11] = 0;
                i5 += i8 + 3;
            }
            System.arraycopy(bArr, i5, bArr, i4, i2 - i4);
        }
        return i2;
    }

    public static void b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 < iPosition) {
                int i4 = byteBuffer.get(i) & 255;
                if (i2 == 3) {
                    if (i4 == 1 && (byteBuffer.get(i3) & 31) == 7) {
                        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                        byteBufferDuplicate.position(i - 3);
                        byteBufferDuplicate.limit(iPosition);
                        byteBuffer.position(0);
                        byteBuffer.put(byteBufferDuplicate);
                        return;
                    }
                } else if (i4 == 0) {
                    i2++;
                }
                if (i4 != 0) {
                    i2 = 0;
                }
                i = i3;
            } else {
                byteBuffer.clear();
                return;
            }
        }
    }
}
