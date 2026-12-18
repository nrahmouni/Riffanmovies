package com.google.common.collect;

import java.util.Arrays;

/* JADX INFO: compiled from: CompactHashing.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class l1 {
    public static Object a(int i) {
        if (i >= 2 && i <= 1073741824 && Integer.highestOneBit(i) == i) {
            if (i <= 256) {
                return new byte[i];
            }
            return i <= 65536 ? new short[i] : new int[i];
        }
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + i);
    }

    public static int b(int i, int i2) {
        return i & (~i2);
    }

    public static int c(int i, int i2) {
        return i & i2;
    }

    public static int d(int i, int i2, int i3) {
        return (i & (~i3)) | (i2 & i3);
    }

    public static int e(int i) {
        return (i < 32 ? 4 : 2) * (i + 1);
    }

    public static void g(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    public static int h(Object obj, int i) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i] & 255;
        }
        return obj instanceof short[] ? ((short[]) obj)[i] & 65535 : ((int[]) obj)[i];
    }

    public static void i(Object obj, int i, int i2) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i] = (byte) i2;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i] = (short) i2;
        } else {
            ((int[]) obj)[i] = i2;
        }
    }

    public static int j(int i) {
        return Math.max(4, v1.a(i + 1, 1.0d));
    }

    public static int f(Object obj, Object obj2, int i, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int iC = v1.c(obj);
        int i2 = iC & i;
        int iH = h(obj3, i2);
        if (iH == 0) {
            return -1;
        }
        int iB = b(iC, i);
        int i3 = -1;
        while (true) {
            int i4 = iH - 1;
            int i5 = iArr[i4];
            if (b(i5, i) == iB && k5.i.a(obj, objArr[i4]) && (objArr2 == null || k5.i.a(obj2, objArr2[i4]))) {
                int iC2 = c(i5, i);
                if (i3 == -1) {
                    i(obj3, i2, iC2);
                } else {
                    iArr[i3] = d(iArr[i3], iC2, i);
                }
                return i4;
            }
            int iC3 = c(i5, i);
            if (iC3 == 0) {
                return -1;
            }
            i3 = i4;
            iH = iC3;
        }
    }
}
