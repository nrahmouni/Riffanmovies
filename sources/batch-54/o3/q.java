package o3;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: MpegAudioHeader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class q {
    public static final String[] h = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    public static final int[] i = {44100, 48000, 32000};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f33j = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};
    public static final int[] k = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f34l = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};
    public static final int[] m = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] n = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    public int a;

    @Nullable
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public static int c(int i2, int i3) {
        if (i3 == 1) {
            return i2 == 3 ? 1152 : 576;
        }
        if (i3 == 2) {
            return 1152;
        }
        if (i3 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    public static boolean d(int i2) {
        return (i2 & (-2097152)) == -2097152;
    }

    public final void f(int i2, String str, int i3, int i4, int i5, int i6, int i7) {
        this.a = i2;
        this.b = str;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    public static int a(int i2) {
        int i3;
        int i4;
        if (!d(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0) {
            return -1;
        }
        int i5 = (i2 >>> 12) & 15;
        int i6 = (i2 >>> 10) & 3;
        if (i5 == 0 || i5 == 15 || i6 == 3) {
            return -1;
        }
        return c(i3, i4);
    }

    public static int b(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (!d(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i9 = i[i6];
        if (i3 == 2) {
            i9 /= 2;
        } else if (i3 == 0) {
            i9 /= 4;
        }
        int i10 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            if (i3 == 3) {
                i8 = f33j[i5 - 1];
            } else {
                i8 = k[i5 - 1];
            }
            return (((i8 * 12) / i9) + i10) * 4;
        }
        if (i3 == 3) {
            if (i4 == 2) {
                i7 = f34l[i5 - 1];
            } else {
                i7 = m[i5 - 1];
            }
        } else {
            i7 = n[i5 - 1];
        }
        int i11 = 144;
        if (i3 == 3) {
            return ((i7 * 144) / i9) + i10;
        }
        if (i4 == 1) {
            i11 = 72;
        }
        return ((i11 * i7) / i9) + i10;
    }

    public static boolean e(int i2, q qVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        if (!d(i2) || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return false;
        }
        int i12 = i[i6];
        if (i3 == 2) {
            i12 /= 2;
        } else if (i3 == 0) {
            i12 /= 4;
        }
        int i13 = i12;
        int i14 = (i2 >>> 9) & 1;
        int iC = c(i3, i4);
        if (i4 == 3) {
            if (i3 == 3) {
                i7 = f33j[i5 - 1];
            } else {
                i7 = k[i5 - 1];
            }
            i10 = (((i7 * 12) / i13) + i14) * 4;
        } else {
            if (i3 == 3) {
                if (i4 == 2) {
                    i7 = f34l[i5 - 1];
                } else {
                    i7 = m[i5 - 1];
                }
                i9 = (i7 * 144) / i13;
            } else {
                i7 = n[i5 - 1];
                if (i4 == 1) {
                    i8 = 72;
                } else {
                    i8 = 144;
                }
                i9 = (i8 * i7) / i13;
            }
            i10 = i9 + i14;
        }
        int i15 = i7;
        String str = h[3 - i4];
        if (((i2 >> 6) & 3) == 3) {
            i11 = 1;
        } else {
            i11 = 2;
        }
        qVar.f(i3, str, i10, i13, i11, i15, iC);
        return true;
    }
}
