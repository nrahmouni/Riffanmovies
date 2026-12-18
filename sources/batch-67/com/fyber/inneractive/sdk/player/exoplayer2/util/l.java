package com.fyber.inneractive.sdk.player.exoplayer2.util;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f178a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object c = new Object();
    public static int[] d = new int[10];

    public static int a(int i, byte[] bArr) {
        int i2;
        synchronized (c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                try {
                    while (true) {
                        if (i3 >= i - 2) {
                            i3 = i;
                            break;
                        }
                        if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3++;
                    }
                    if (i3 < i) {
                        int[] iArr = d;
                        if (iArr.length <= i4) {
                            d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        d[i4] = i3;
                        i3 += 3;
                        i4++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = d[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i9 + 2;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x016f */
    public static k a(byte[] bArr, int i, int i2) {
        int iD;
        boolean z;
        int iD2;
        boolean z2;
        float f;
        o oVar = new o(bArr, i, i2);
        oVar.d(8);
        int iB = oVar.b(8);
        oVar.d(16);
        int iD3 = oVar.d();
        int i3 = 1;
        if (iB == 100 || iB == 110 || iB == 122 || iB == 244 || iB == 44 || iB == 83 || iB == 86 || iB == 118 || iB == 128 || iB == 138) {
            iD = oVar.d();
            boolean zC = iD == 3 ? oVar.c() : false;
            oVar.d();
            oVar.d();
            oVar.f();
            if (oVar.c()) {
                int i4 = iD != 3 ? 8 : 12;
                int i5 = 0;
                while (i5 < i4) {
                    if (oVar.c()) {
                        int i6 = i5 < 6 ? 16 : 64;
                        int iE = 8;
                        int i7 = 8;
                        for (int i8 = 0; i8 < i6; i8++) {
                            if (iE != 0) {
                                iE = ((oVar.e() + i7) + 256) % 256;
                            }
                            if (iE != 0) {
                                i7 = iE;
                            }
                        }
                    }
                    i5++;
                }
            }
            z = zC;
        } else {
            z = false;
            iD = 1;
        }
        int iD4 = oVar.d() + 4;
        int iD5 = oVar.d();
        if (iD5 == 0) {
            z2 = false;
            iD2 = oVar.d() + 4;
        } else if (iD5 == 1) {
            boolean zC2 = oVar.c();
            oVar.e();
            oVar.e();
            long jD = oVar.d();
            for (int i9 = 0; i9 < jD; i9++) {
                oVar.d();
            }
            iD2 = 0;
            z2 = zC2;
        } else {
            iD2 = 0;
            z2 = false;
        }
        oVar.d();
        oVar.f();
        int iD6 = oVar.d() + 1;
        int iD7 = oVar.d() + 1;
        boolean zC3 = oVar.c();
        int i10 = 2 - (zC3 ? 1 : 0);
        int i11 = iD7 * i10;
        if (!zC3) {
            oVar.f();
        }
        oVar.f();
        int i12 = iD6 * 16;
        int i13 = i11 * 16;
        if (oVar.c()) {
            int iD8 = oVar.d();
            int iD9 = oVar.d();
            int iD10 = oVar.d();
            int iD11 = oVar.d();
            if (iD != 0) {
                int i14 = iD == 3 ? 1 : 2;
                i10 *= iD == 1 ? 2 : 1;
                i3 = i14;
            }
            i12 -= (iD8 + iD9) * i3;
            i13 -= (iD10 + iD11) * i10;
        }
        int i15 = i12;
        int i16 = i13;
        if (oVar.c() && oVar.c()) {
            int iB2 = oVar.b(8);
            if (iB2 == 255) {
                int iB3 = oVar.b(16);
                int iB4 = oVar.b(16);
                if (iB3 == 0 || iB4 == 0) {
                    f = 1.0f;
                } else {
                    f = iB3 / iB4;
                }
            } else {
                float[] fArr = b;
                if (iB2 < 17) {
                    f = fArr[iB2];
                } else {
                    Log.w("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iB2);
                    f = 1.0f;
                }
            }
        } else {
            f = 1.0f;
        }
        return new k(iD3, i15, i16, f, z, zC3, iD4, iD5, iD2, z2);
    }

    public static int a(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        if (i3 < 0) {
            throw new IllegalStateException();
        }
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            a(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            a(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            a(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b2 = bArr[i5];
            if ((b2 & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b2 == 1) {
                    a(zArr);
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }
}
