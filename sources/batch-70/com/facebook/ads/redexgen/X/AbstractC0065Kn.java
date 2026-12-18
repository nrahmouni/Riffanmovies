package com.facebook.ads.redexgen.X;

import android.util.Pair;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0065Kn {
    public static byte[] A00;
    public static String[] A01 = {"sX38XYxjSWs23SpIJtTv7zqsiULa6NDN", "GVdzvLjErUQlCiFlI6sj0UXKxa4oVMD1", "mIptDDVqgJzdzMBxnTdyNQyM9U5NEVN", "EbHk890dVqPqb4rol71PU8NjsI2mWG9N", "NaaYWHcYaAW6JEQtPhbZM5A", "ny7KRitGLB3lrMhzsw8kbWX2NySq0vmW", "JAavj5eiIDuEB7ikgcXMWWkFbaDdUxIE", "svQ0hoJoeE45w1Y6xC2"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=16; index=17
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static C0063Kl A02(lN lNVar) throws IOException {
        byte[] bArr;
        4J r7 = new 4J(16);
        C0064Km c0064KmA03 = A03(1718449184, lNVar, r7);
        3M.A08(c0064KmA03.A01 >= 16);
        lNVar.AG9(r7.A0l(), 0, 16);
        r7.A0f(0);
        int iA0G = r7.A0G();
        int iA0G2 = r7.A0G();
        int iA0F = r7.A0F();
        int iA0F2 = r7.A0F();
        int iA0G3 = r7.A0G();
        int iA0G4 = r7.A0G();
        int i = ((int) c0064KmA03.A01) - 16;
        if (i > 0) {
            bArr = new byte[i];
            lNVar.AG9(bArr, 0, i);
        } else {
            bArr = 4a.A07;
        }
        lNVar.AJJ((int) (lNVar.A8a() - lNVar.A8f()));
        return new C0063Kl(iA0G, iA0G2, iA0F, iA0F2, iA0G3, iA0G4, bArr);
    }

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 67);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A00 = new byte[]{59, 16, 13, 22, 19, 88, 17, 11, 88, 12, 23, 23, 88, 20, 25, 10, 31, 29, 88, 80, 6, 74, 63, 58, 83, 81, 88, 12, 23, 88, 11, 19, 17, 8, 67, 88, 17, 28, 66, 88, 45, 3, 10, 11, 22, 13, 10, 3, 68, 17, 10, 15, 10, 11, 19, 10, 68, 51, 37, 50, 68, 7, 12, 17, 10, 15, 94, 68, 105, 82, 79, 73, 76, 76, 83, 78, 72, 89, 88, 28, 90, 83, 78, 81, 28, 72, 69, 76, 89, 6, 28, 105, 95, 72, 118, 91, 95, 90, 91, 76, 108, 91, 95, 90, 91, 76};
    }

    static {
        A05();
    }

    public static long A00(lN lNVar) throws IOException {
        4J r3 = new 4J(8);
        C0064Km chunkHeader = C0064Km.A00(lNVar, r3);
        if (chunkHeader.A00 != 1685272116) {
            lNVar.AI1();
            return -1L;
        }
        lNVar.A3z(8);
        r3.A0f(0);
        lNVar.AG9(r3.A0l(), 0, 8);
        long sampleDataSize = r3.A0N();
        lNVar.AJJ(((int) chunkHeader.A01) + 8);
        return sampleDataSize;
    }

    public static Pair<Long, Long> A01(lN lNVar) throws IOException {
        lNVar.AI1();
        C0064Km c0064KmA03 = A03(1684108385, lNVar, new 4J(8));
        lNVar.AJJ(8);
        return Pair.create(Long.valueOf(lNVar.A8f()), Long.valueOf(c0064KmA03.A01));
    }

    public static C0064Km A03(int i, lN lNVar, 4J r8) throws IOException {
        C0064Km c0064KmA00 = C0064Km.A00(lNVar, r8);
        while (c0064KmA00.A00 != i) {
            44.A07(A04(91, 15, 125), A04(40, 28, 39) + c0064KmA00.A00);
            long j = c0064KmA00.A01 + 8;
            if (j <= 2147483647L) {
                lNVar.AJJ((int) j);
                c0064KmA00 = C0064Km.A00(lNVar, r8);
            } else {
                throw 2i.A00(A04(0, 40, 59) + c0064KmA00.A00);
            }
        }
        return c0064KmA00;
    }

    public static boolean A06(lN lNVar) throws IOException {
        4J r6 = new 4J(8);
        C0064Km c0064KmA00 = C0064Km.A00(lNVar, r6);
        if (c0064KmA00.A00 != 1380533830) {
            int i = c0064KmA00.A00;
            if (A01[1].charAt(26) == 'h') {
                throw new RuntimeException();
            }
            A01[4] = "7d3HBnqB6pKujyEoyh9Hov6";
            if (i != 1380333108) {
                return false;
            }
        }
        lNVar.AG9(r6.A0l(), 0, 4);
        r6.A0f(0);
        int iA0C = r6.A0C();
        if (iA0C != 1463899717) {
            44.A05(A04(91, 15, 125), A04(68, 23, 127) + iA0C);
            return false;
        }
        return true;
    }
}
