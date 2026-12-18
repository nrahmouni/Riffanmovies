package ik;

import tk.o;

/* JADX INFO: compiled from: BufferUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class g {
    public static final byte[] a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};
    public static final int[] b = {1000000000, 100000000, 10000000, 1000000, 100000, 10000, 1000, 100, 10, 1};
    public static final int[] c = {268435456, 16777216, 1048576, 65536, 4096, 256, 16, 1};
    public static final long[] d = {1000000000000000000L, 100000000000000000L, 10000000000000000L, 1000000000000000L, 100000000000000L, 10000000000000L, 1000000000000L, 100000000000L, 10000000000L, 1000000000, 100000000, 10000000, 1000000, 100000, 10000, 1000, 100, 10, 1};

    public static void b(d dVar, int i) {
        if (i == 0) {
            int index = dVar.getIndex() - 1;
            dVar.E(index, (byte) 48);
            dVar.e0(index);
            return;
        }
        boolean z = false;
        if (i < 0) {
            z = true;
            i = -i;
        }
        int index2 = dVar.getIndex();
        while (i > 0) {
            int i3 = i & 15;
            i >>= 4;
            index2--;
            dVar.E(index2, a[i3]);
        }
        if (z) {
            index2--;
            dVar.E(index2, (byte) 45);
        }
        dVar.e0(index2);
    }

    public static void c(d dVar) {
        dVar.put((byte) 13);
        dVar.put((byte) 10);
    }

    public static void d(d dVar, long j2) {
        if (j2 < 0) {
            dVar.put((byte) 45);
            if (j2 == Long.MIN_VALUE) {
                dVar.put((byte) 57);
                j2 = 223372036854775808L;
            } else {
                j2 = -j2;
            }
        }
        if (j2 < 10) {
            dVar.put(a[(int) j2]);
            return;
        }
        int i = 0;
        boolean z = false;
        while (true) {
            long[] jArr = d;
            if (i >= jArr.length) {
                return;
            }
            long j3 = jArr[i];
            if (j2 >= j3) {
                long j4 = j2 / j3;
                dVar.put(a[(int) j4]);
                j2 -= j4 * jArr[i];
                z = true;
            } else if (z) {
                dVar.put((byte) 48);
            }
            i++;
        }
    }

    public static void e(d dVar, int i) {
        if (i < 0) {
            dVar.put((byte) 45);
            if (i == Integer.MIN_VALUE) {
                dVar.put((byte) 56);
                dVar.put((byte) 48);
                dVar.put((byte) 48);
                dVar.put((byte) 48);
                dVar.put((byte) 48);
                dVar.put((byte) 48);
                dVar.put((byte) 48);
                dVar.put((byte) 48);
                return;
            }
            i = -i;
        }
        if (i < 16) {
            dVar.put(a[i]);
            return;
        }
        int i3 = 0;
        boolean z = false;
        while (true) {
            int[] iArr = c;
            if (i3 >= iArr.length) {
                return;
            }
            int i4 = iArr[i3];
            if (i >= i4) {
                int i5 = i / i4;
                dVar.put(a[i5]);
                i -= i5 * iArr[i3];
                z = true;
            } else if (z) {
                dVar.put((byte) 48);
            }
            i3++;
        }
    }

    public static String f(d dVar) {
        return dVar instanceof e.a ? dVar.toString() : dVar.M(o.d);
    }

    public static d g(long j2) {
        h hVar = new h(32);
        d(hVar, j2);
        return hVar;
    }

    public static boolean a(d dVar, d dVar2) {
        if (dVar.length() > dVar2.length()) {
            return false;
        }
        int index = dVar2.getIndex();
        int index2 = dVar.getIndex();
        while (index2 < dVar.P()) {
            int i = index + 1;
            if (dVar.N(index2) != dVar2.N(index)) {
                return false;
            }
            index2++;
            index = i;
        }
        return true;
    }

    public static int h(d dVar) {
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        for (int index = dVar.getIndex(); index < dVar.P(); index++) {
            byte bN = dVar.N(index);
            if (bN <= 32) {
                if (z) {
                    break;
                }
            } else {
                if (bN >= 48 && bN <= 57) {
                    i = (i * 10) + (bN - 48);
                    z = true;
                } else {
                    if (bN != 45 || z) {
                        break;
                    }
                    z2 = true;
                }
            }
        }
        if (z) {
            if (z2) {
                return -i;
            }
            return i;
        }
        throw new NumberFormatException(dVar.toString());
    }

    public static long i(d dVar) {
        boolean z = false;
        long j2 = 0;
        boolean z2 = false;
        for (int index = dVar.getIndex(); index < dVar.P(); index++) {
            byte bN = dVar.N(index);
            if (bN <= 32) {
                if (z) {
                    break;
                }
            } else {
                if (bN >= 48 && bN <= 57) {
                    j2 = (j2 * 10) + ((long) (bN - 48));
                    z = true;
                } else {
                    if (bN != 45 || z) {
                        break;
                    }
                    z2 = true;
                }
            }
        }
        if (z) {
            if (z2) {
                return -j2;
            }
            return j2;
        }
        throw new NumberFormatException(dVar.toString());
    }
}
