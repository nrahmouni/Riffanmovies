package u3;

import e5.r;
import java.io.IOException;

/* JADX INFO: compiled from: Sniffer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class k {
    public static final int[] a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153};

    public static boolean b(o3.h hVar) throws InterruptedException, IOException {
        return c(hVar, true);
    }

    public static boolean d(o3.h hVar) throws InterruptedException, IOException {
        return c(hVar, false);
    }

    public static boolean a(int i) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        for (int i2 : a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(o3.h hVar, boolean z) throws InterruptedException, IOException {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z7;
        long length = hVar.getLength();
        long j = -1;
        long j2 = 4096;
        if (length != -1 && length <= 4096) {
            j2 = length;
        }
        int i = (int) j2;
        r rVar = new r(64);
        boolean z8 = false;
        int i2 = 0;
        boolean z10 = false;
        while (true) {
            if (i2 < i) {
                rVar.H(8);
                hVar.peekFully(rVar.a, z8 ? 1 : 0, 8);
                long jA = rVar.A();
                int iJ = rVar.j();
                int i3 = 16;
                if (jA == 1) {
                    hVar.peekFully(rVar.a, 8, 8);
                    rVar.K(16);
                    jA = rVar.r();
                } else {
                    if (jA == 0) {
                        long length2 = hVar.getLength();
                        if (length2 != j) {
                            jA = (length2 - hVar.getPeekPosition()) + ((long) 8);
                        }
                    }
                    i3 = 8;
                }
                long j3 = i3;
                if (jA < j3) {
                    return z8;
                }
                i2 += i3;
                if (iJ == 1836019574) {
                    i += (int) jA;
                    if (length != -1 && i > length) {
                        i = (int) length;
                    }
                } else {
                    if (iJ == 1836019558 || iJ == 1836475768) {
                        z3 = z8 ? 1 : 0;
                        z4 = true;
                        z5 = true;
                        return (z10 || z != z5) ? z3 : z4;
                    }
                    long j4 = length;
                    if ((((long) i2) + jA) - j3 >= i) {
                        z3 = false;
                    } else {
                        int i4 = (int) (jA - j3);
                        i2 += i4;
                        if (iJ != 1718909296) {
                            z7 = false;
                            z10 = z10;
                            if (i4 != 0) {
                                hVar.advancePeekPosition(i4);
                                z10 = z10;
                            }
                        } else {
                            if (i4 < 8) {
                                return false;
                            }
                            rVar.H(i4);
                            hVar.peekFully(rVar.a, 0, i4);
                            int i5 = i4 / 4;
                            for (int i6 = 0; i6 < i5; i6++) {
                                if (i6 != 1) {
                                    if (a(rVar.j())) {
                                        z10 = true;
                                        break;
                                    }
                                } else {
                                    rVar.M(4);
                                }
                            }
                            if (!z10) {
                                return false;
                            }
                            z7 = false;
                            z10 = z10;
                        }
                        z8 = z7;
                        length = j4;
                    }
                }
                j = -1;
                z10 = z10;
            } else {
                z3 = z8 ? 1 : 0;
            }
            z4 = true;
            z5 = z3 ? 1 : 0;
            if (z10) {
            }
        }
    }
}
