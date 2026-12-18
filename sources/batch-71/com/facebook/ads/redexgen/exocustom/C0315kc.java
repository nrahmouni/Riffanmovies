package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.ads.androidx.media3.common.DrmInitData;
import com.facebook.ads.androidx.media3.extractor.metadata.emsg.EventMessage;
import com.facebook.ads.redexgen.X.2D;
import com.facebook.ads.redexgen.X.2i;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.44;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.4R;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.GX;
import com.facebook.ads.redexgen.X.GY;
import com.facebook.ads.redexgen.X.Ga;
import com.facebook.ads.redexgen.X.Gb;
import com.facebook.ads.redexgen.X.Gi;
import com.facebook.ads.redexgen.X.Gq;
import com.facebook.ads.redexgen.X.Gt;
import com.facebook.ads.redexgen.X.Gw;
import com.facebook.ads.redexgen.X.H1;
import com.facebook.ads.redexgen.X.HO;
import com.facebook.ads.redexgen.X.II;
import com.facebook.ads.redexgen.X.IO;
import com.facebook.ads.redexgen.X.IP;
import com.facebook.ads.redexgen.X.IX;
import com.facebook.ads.redexgen.X.IY;
import com.facebook.ads.redexgen.X.If;
import com.facebook.ads.redexgen.X.Ik;
import com.facebook.ads.redexgen.X.Im;
import com.facebook.ads.redexgen.X.In;
import com.facebook.ads.redexgen.X.Io;
import com.facebook.ads.redexgen.X.Ip;
import com.facebook.ads.redexgen.X.or;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
@MetaExoPlayerCustomization("Rename the class for A/B Testing")
public final class C0315kc implements GX {
    public static byte[] A0Z;
    public static String[] A0a = {"vtb", "vbKonC", "9ohrxt3rIVPnhyMUHrYVmyK7bOK5FZ2r", "2NigTWH0ge82u7sbUdSeL8Wtj6iQtHIS", "zZrcpvCeqeJUqHmK3YGTET67EQVL4Dlr", "FEfAuyU", "TXQt6Bb5wsq1E0rpiydPRGzBJonmO6nW", "L3NiJ083BoYvWzKRwautviQbODBNEwGW"};
    public static final Gb A0b;
    public static final or A0c;
    public static final byte[] A0d;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;

    @MetaExoPlayerCustomization("New field")
    public long A0A;
    public long A0B;
    public long A0C;
    public 4J A0D;
    public GY A0E;
    public IY A0F;
    public boolean A0G;
    public boolean A0H;
    public H1[] A0I;
    public H1[] A0J;
    public final int A0K;
    public final SparseArray<IY> A0L;
    public final 4J A0M;
    public final 4J A0N;
    public final 4J A0O;
    public final 4J A0P;
    public final 4J A0Q;
    public final 4R A0R;
    public final H1 A0S;
    public final HO A0T;
    public final Im A0U;
    public final ArrayDeque<C0322kj> A0V;
    public final ArrayDeque<IX> A0W;
    public final List<or> A0X;
    public final byte[] A0Y;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=35; index=35
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static int A01(IY iy, int i, int i2, 4J r33, int i3) throws 2i {
        int iA0C;
        int iA0C2;
        int i4 = i3;
        r33.A0f(8);
        int iA00 = II.A00(r33.A0C());
        Im im = iy.A05.A03;
        Io io = iy.A09;
        IP ip = (IP) 4a.A0f(io.A06);
        io.A0C[i] = r33.A0L();
        io.A0E[i] = io.A04;
        if ((iA00 & 1) != 0) {
            long[] jArr = io.A0E;
            jArr[i] = jArr[i] + ((long) r33.A0C());
        }
        boolean z = (iA00 & 4) != 0;
        int iA0C3 = ip.A01;
        if (z) {
            iA0C3 = r33.A0C();
        }
        boolean z2 = (iA00 & 256) != 0;
        boolean z3 = (iA00 & 512) != 0;
        boolean z4 = (iA00 & 1024) != 0;
        boolean z5 = (iA00 & 2048) != 0;
        long j = A0a(im) ? ((long[]) 4a.A0f(im.A09))[0] : 0L;
        int[] iArr = io.A0B;
        long[] jArr2 = io.A0D;
        boolean[] zArr = io.A0G;
        boolean z6 = im.A03 == 2 && (i2 & 1) != 0;
        int i5 = i4 + io.A0C[i];
        long j2 = im.A06;
        long j3 = io.A05;
        while (i4 < i5) {
            if (z2) {
                iA0C = r33.A0C();
                if (A0a[5].length() == 30) {
                    throw new RuntimeException();
                }
                A0a[0] = "Vvd";
            } else {
                iA0C = ip.A00;
            }
            int iA01 = A00(iA0C);
            int iA02 = A00(z3 ? r33.A0C() : ip.A03);
            if (z4) {
                iA0C2 = r33.A0C();
            } else {
                iA0C2 = (i4 == 0 && z) ? iA0C3 : ip.A01;
            }
            jArr2[i4] = 4a.A0U((((long) (z5 ? r33.A0C() : 0)) + j3) - j, 1000000L, j2);
            if (!io.A09) {
                jArr2[i4] = jArr2[i4] + iy.A05.A02;
            }
            iArr[i4] = iA02;
            zArr[i4] = ((iA0C2 >> 16) & 1) == 0 && (!z6 || i4 == 0);
            j3 += (long) iA01;
            i4++;
        }
        io.A05 = j3;
        return i5;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=23; index=24
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static Pair<Long, lT> A05(4J r20, long j) throws 2i {
        long jA0R;
        long jA0R2;
        r20.A0f(8);
        int iA01 = II.A01(r20.A0C());
        r20.A0g(4);
        long jA0Q = r20.A0Q();
        if (iA01 == 0) {
            jA0R = r20.A0Q();
            jA0R2 = j + r20.A0Q();
        } else {
            jA0R = r20.A0R();
            jA0R2 = j + r20.A0R();
        }
        long jA0U = 4a.A0U(jA0R, 1000000L, jA0Q);
        r20.A0g(2);
        int iA0M = r20.A0M();
        int[] iArr = new int[iA0M];
        long[] jArr = new long[iA0M];
        long[] jArr2 = new long[iA0M];
        long[] jArr3 = new long[iA0M];
        long jA0U2 = jA0U;
        for (int i = 0; i < iA0M; i++) {
            int iA0C = r20.A0C();
            if ((Integer.MIN_VALUE & iA0C) != 0) {
                throw 2i.A01(A0A(756, 28, 79), null);
            }
            long jA0Q2 = r20.A0Q();
            iArr[i] = Integer.MAX_VALUE & iA0C;
            jArr[i] = jA0R2;
            jArr3[i] = jA0U2;
            jA0R += jA0Q2;
            jA0U2 = 4a.A0U(jA0R, 1000000L, jA0Q);
            jArr2[i] = jA0U2 - jArr3[i];
            r20.A0g(4);
            jA0R2 += (long) iArr[i];
        }
        return Pair.create(Long.valueOf(jA0U), new lT(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=11; index=12
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static IY A09(4J r8, SparseArray<IY> sparseArray, boolean z) {
        r8.A0f(8);
        int iA00 = II.A00(r8.A0C());
        IY iyValueAt = z ? sparseArray.valueAt(0) : sparseArray.get(r8.A0C());
        if (iyValueAt == null) {
            String[] strArr = A0a;
            if (strArr[4].charAt(20) == strArr[6].charAt(20)) {
                throw new RuntimeException();
            }
            A0a[1] = "jDobgNhtM";
            return null;
        }
        if ((iA00 & 1) != 0) {
            long jA0R = r8.A0R();
            iyValueAt.A09.A04 = jA0R;
            iyValueAt.A09.A03 = jA0R;
        }
        IP ip = iyValueAt.A04;
        iyValueAt.A09.A06 = new IP((iA00 & 2) != 0 ? r8.A0C() - 1 : ip.A02, (iA00 & 8) != 0 ? r8.A0C() : ip.A00, (iA00 & 16) != 0 ? r8.A0C() : ip.A03, (iA00 & 32) != 0 ? r8.A0C() : ip.A01);
        return iyValueAt;
    }

    public static String A0A(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0Z, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0a;
            if (strArr[4].charAt(20) == strArr[6].charAt(20)) {
                throw new RuntimeException();
            }
            A0a[5] = "p0M5dFs6dnHIC4r2oiX9lIp2";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 74);
            i4++;
        }
    }

    public static void A0D() {
        A0Z = new byte[]{8, 65, 91, 8, 76, 65, 78, 78, 77, 90, 77, 70, 92, 8, 78, 90, 71, 69, 8, 78, 90, 73, 79, 69, 77, 70, 92, 8, 91, 73, 69, 88, 68, 77, 8, 75, 71, 93, 70, 92, 109, 36, 62, 109, 42, 63, 40, 44, 57, 40, 63, 109, 57, 37, 44, 35, 109, 43, 63, 44, 42, 32, 40, 35, 57, 109, 62, 44, 32, 61, 33, 40, 109, 46, 34, 56, 35, 57, 47, 26, 1, 3, 78, 29, 7, 20, 11, 78, 2, 11, 29, 29, 78, 26, 6, 15, 0, 78, 6, 11, 15, 10, 11, 28, 78, 2, 11, 0, 9, 26, 6, 78, 70, 27, 0, 29, 27, 30, 30, 1, 28, 26, 11, 10, 71, 64, 70, 109, 119, 113, 122, 35, 96, 108, 118, 109, 119, 35, 106, 109, 35, 112, 97, 100, 115, 35, 34, 62, 35, 50, 35, 43, 118, 109, 112, 118, 115, 115, 108, 113, 119, 102, 103, 42, 45, 29, 54, 44, 42, 33, 120, 59, 55, 45, 54, 44, 120, 49, 54, 120, 43, 63, 40, 60, 120, 121, 101, 120, 105, 120, 112, 45, 54, 43, 45, 40, 40, 55, 42, 44, 61, 60, 113, 118, 71, 115, 96, 102, 108, 100, 111, 117, 100, 101, 76, 113, 53, 68, 121, 117, 115, 96, 98, 117, 110, 115, 14, 32, 41, 40, 53, 46, 41, 32, 103, 41, 34, 32, 38, 51, 46, 49, 34, 103, 40, 33, 33, 52, 34, 51, 103, 51, 40, 103, 52, 38, 42, 55, 43, 34, 103, 35, 38, 51, 38, 105, 118, 81, 73, 94, 83, 86, 91, 31, 113, 126, 115, 31, 83, 90, 81, 88, 75, 87, 0, 41, 45, 42, 108, 45, 56, 35, 33, 108, 40, 41, 42, 37, 34, 41, 63, 108, 41, 52, 56, 41, 34, 40, 41, 40, 108, 45, 56, 35, 33, 108, 63, 37, 54, 41, 108, 100, 57, 34, 63, 57, 60, 60, 35, 62, 56, 41, 40, 101, 98, 75, 98, 102, 97, 39, 102, 115, 104, 106, 39, 112, 110, 115, 111, 39, 107, 98, 105, 96, 115, 111, 39, 57, 39, 53, 54, 51, 48, 51, 63, 52, 49, 51, 48, 39, 47, 114, 105, 116, 114, 119, 119, 104, 117, 115, 98, 99, 46, 41, 62, 23, 23, 2, 20, 5, 81, 5, 30, 81, 20, 31, 18, 3, 8, 1, 5, 24, 30, 31, 81, 21, 16, 5, 16, 81, 6, 16, 2, 81, 31, 20, 22, 16, 5, 24, 7, 20, 95, 120, 81, 81, 68, 82, 67, 23, 67, 88, 23, 82, 89, 83, 23, 88, 81, 23, 90, 83, 86, 67, 23, 64, 86, 68, 23, 89, 82, 80, 86, 67, 94, 65, 82, 25, 27, 34, 49, 38, 38, 61, 48, 61, 58, 51, 116, 0, 38, 53, 55, 63, 17, 58, 55, 38, 45, 36, 32, 61, 59, 58, 22, 59, 44, 116, 36, 53, 38, 53, 57, 49, 32, 49, 38, 39, 116, 61, 39, 116, 33, 58, 39, 33, 36, 36, 59, 38, 32, 49, 48, 122, 35, 17, 25, 10, 80, 3, 17, 29, 0, 28, 21, 80, 19, 31, 5, 30, 4, 80, 70, 112, 123, 118, 53, 102, 116, 120, 101, 121, 112, 53, 118, 122, 96, 123, 97, 53, 5, 61, 63, 38, 38, 51, 50, 118, 38, 37, 37, 62, 118, 55, 34, 57, 59, 118, 126, 48, 55, 63, 58, 51, 50, 118, 34, 57, 118, 51, 46, 34, 36, 55, 53, 34, 118, 35, 35, 63, 50, 127, 78, 118, 116, 109, 109, 116, 115, 122, 61, 124, 105, 114, 112, 61, 106, 116, 105, 117, 61, 113, 120, 115, 122, 105, 117, 61, 35, 61, 47, 44, 41, 42, 41, 37, 46, 43, 41, 42, 61, 53, 104, 115, 110, 104, 109, 109, 114, 111, 105, 120, 121, 52, 51, 1, 57, 59, 34, 34, 59, 60, 53, 114, 39, 60, 33, 39, 34, 34, 61, 32, 38, 55, 54, 114, 55, 63, 33, 53, 114, 36, 55, 32, 33, 59, 61, 60, 104, 114, 23, 44, 39, 58, 50, 39, 33, 54, 39, 38, 98, 47, 45, 45, 52, 98, 32, 45, 58, 108, 92, 103, 108, 113, 121, 108, 106, 125, 108, 109, 41, 103, 108, 110, 104, 125, 96, 127, 108, 41, 127, 104, 101, 124, 108, 51, 41, 35, 24, 19, 14, 6, 19, 21, 2, 19, 18, 86, 5, 23, 31, 25, 86, 19, 24, 2, 4, 15, 86, 21, 25, 3, 24, 2, 76, 86, 80, 107, 109, 100, 107, 97, 105, 96, 97, 37, 108, 107, 97, 108, 119, 96, 102, 113, 37, 119, 96, 99, 96, 119, 96, 107, 102, 96, 114, 69, 86, 77, 69, 70, 72, 65, 4, 72, 65, 74, 67, 80, 76, 4, 64, 65, 87, 71, 86, 77, 84, 80, 77, 75, 74, 4, 77, 74, 4, 87, 67, 84, 64, 4, 66, 75, 81, 74, 64, 4, 12, 81, 74, 87, 81, 84, 84, 75, 86, 80, 65, 64, 13, 102, 119, 119, 107, 110, 100, 102, 115, 110, 104, 105, 40, 127, 42, 98, 106, 116, 96, 88, 73, 73, 85, 80, 90, 88, 77, 80, 86, 87, 22, 65, 20, 84, 73, 13, 20, 79, 77, 77, 52, 32, 49, 60, 58, 122, 52, 54, 97, 72, 87, 90, 91, 81, 17, 86, 91, 72, 93, 126, 97, 108, 109, 103, 39, 101, 120, 60};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=22; index=22
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    @MetaExoPlayerCustomization("Adding Uri for eMsg")
    private void A0H(4J r20, Uri uri) {
        String str;
        String str2;
        long jA05;
        long jA0U;
        long jA0Q;
        if (this.A0J.length == 0) {
            return;
        }
        r20.A0f(8);
        if (A0a[3].charAt(19) != 'e') {
            throw new RuntimeException();
        }
        A0a[1] = "i2btDlVidn";
        int iA01 = II.A01(r20.A0C());
        long jA0U2 = -9223372036854775807L;
        switch (iA01) {
            case 0:
                str = (String) 3M.A01(r20.A0U());
                str2 = (String) 3M.A01(r20.A0U());
                long jA0Q2 = r20.A0Q();
                jA0U2 = 4a.A0U(r20.A0Q(), 1000000L, jA0Q2);
                jA05 = this.A0C != -9223372036854775807L ? this.A0C + jA0U2 : -9223372036854775807L;
                jA0U = 4a.A0U(r20.A0Q(), 1000L, jA0Q2);
                jA0Q = r20.A0Q();
                break;
            case 1:
                long jA0Q3 = r20.A0Q();
                jA05 = 4a.A0U(r20.A0R(), 1000000L, jA0Q3);
                jA0U = 4a.A0U(r20.A0Q(), 1000L, jA0Q3);
                jA0Q = r20.A0Q();
                str = (String) 3M.A01(r20.A0U());
                str2 = (String) 3M.A01(r20.A0U());
                break;
            default:
                44.A07(A0A(204, 22, 75), A0A(645, 35, 24) + iA01);
                return;
        }
        byte[] bArr = new byte[r20.A07()];
        r20.A0k(bArr, 0, r20.A07());
        int i = 0;
        4J r11 = new 4J(this.A0T.A01(new EventMessage(str, str2, jA0U, jA0Q, bArr)));
        int iA07 = r11.A07();
        H1[] h1Arr = this.A0J;
        int length = h1Arr.length;
        int i2 = 0;
        while (i2 < length) {
            H1 h1 = h1Arr[i2];
            r11.A0f(i);
            h1.AJu(uri);
            h1.AI7(r11, iA07);
            i2++;
            i = 0;
        }
        if (jA05 == -9223372036854775807L) {
            this.A0W.addLast(new IX(jA0U2, true, iA07));
            this.A03 += iA07;
            return;
        }
        if (!this.A0W.isEmpty()) {
            this.A0W.addLast(new IX(jA05, false, iA07));
            this.A03 += iA07;
            return;
        }
        if (this.A0R != null) {
            4R r6 = this.A0R;
            if (A0a[1].length() != 3) {
                String[] strArr = A0a;
                strArr[4] = "dSij3ZZr7drragDO7KaW8OWZIZwByPGb";
                strArr[6] = "O4MuDOrrUt3KGtyHElmFzP2mmpN9Ut0I";
                jA05 = r6.A05(jA05);
            } else {
                jA05 = r6.A05(jA05);
            }
        }
        if (this.A0A != -9223372036854775807L && !MetaExoPlayerUpgradeConfig.A03(i2.A12)) {
            jA05 = this.A0A;
        }
        H1[] h1Arr2 = this.A0J;
        if (A0a[0].length() != 3) {
            throw new RuntimeException();
        }
        A0a[2] = "lJ55r5gDB38Ao7rNsYIhv4IUy3LH5Ini";
        for (H1 h2 : h1Arr2) {
            h2.AIA(jA05, 1, iA07, 0, null);
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=13; index=19
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static void A0R(C0322kj c0322kj, SparseArray<IY> sparseArray, boolean z, int i, byte[] bArr) throws 2i {
        IY iyA09 = A09(((C0321ki) 3M.A01(c0322kj.A07(1952868452))).A00, sparseArray, z);
        if (iyA09 == null) {
            return;
        }
        Io io = iyA09.A09;
        long j = io.A05;
        boolean z2 = io.A09;
        iyA09.A08();
        IY.A01(iyA09, true);
        C0321ki c0321kiA07 = c0322kj.A07(1952867444);
        if (c0321kiA07 == null || (i & 2) != 0) {
            io.A05 = j;
            String[] strArr = A0a;
            if (strArr[4].charAt(20) == strArr[6].charAt(20)) {
                throw new RuntimeException();
            }
            A0a[7] = "mrSj0GzHTHwkPK2z0oCyoB4jTU17nK7M";
            io.A09 = z2;
        } else {
            io.A05 = A03(c0321kiA07.A00);
            io.A09 = true;
        }
        A0S(c0322kj, iyA09, i);
        Im im = iyA09.A05.A03;
        Object objA01 = 3M.A01(io.A06);
        String[] strArr2 = A0a;
        if (strArr2[4].charAt(20) == strArr2[6].charAt(20)) {
            throw new RuntimeException();
        }
        A0a[1] = "vW8YzoDO1k8YQphW8Ysx";
        In inA00 = im.A00(((IP) objA01).A02);
        C0321ki c0321kiA08 = c0322kj.A07(1935763834);
        if (c0321kiA08 != null) {
            A0V((In) 3M.A01(inA00), c0321kiA08.A00, io);
        }
        C0321ki c0321kiA09 = c0322kj.A07(1935763823);
        if (c0321kiA09 != null) {
            A0I(c0321kiA09.A00, io);
        }
        C0321ki c0321kiA010 = c0322kj.A07(1936027235);
        if (c0321kiA010 != null) {
            A0J(c0321kiA010.A00, io);
        }
        A0T(c0322kj, inA00 != null ? inA00.A02 : null, io);
        int size = c0322kj.A02.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0321ki c0321ki = c0322kj.A02.get(i2);
            if (((II) c0321ki).A00 == 1970628964) {
                A0K(c0321ki.A00, io, bArr);
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=13; index=18
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static void A0T(C0322kj c0322kj, String str, Io io) throws 2i {
        4J r5 = null;
        4J r2 = null;
        for (int i = 0; i < c0322kj.A02.size(); i++) {
            C0321ki c0321ki = c0322kj.A02.get(i);
            4J r6 = c0321ki.A00;
            if (((II) c0321ki).A00 == 1935828848) {
                r6.A0f(12);
                if (r6.A0C() == 1936025959) {
                    r5 = r6;
                }
            } else if (((II) c0321ki).A00 == 1936158820) {
                r6.A0f(12);
                if (r6.A0C() == 1936025959) {
                    r2 = r6;
                }
            }
        }
        if (r5 == null || r2 == null) {
            return;
        }
        r5.A0f(8);
        int iA01 = II.A01(r5.A0C());
        r5.A0g(4);
        if (iA01 == 1) {
            r5.A0g(4);
        }
        if (r5.A0C() != 1) {
            throw 2i.A00(A0A(126, 39, 73));
        }
        r2.A0f(8);
        int iA02 = II.A01(r2.A0C());
        r2.A0g(4);
        if (iA02 == 1) {
            if (r2.A0Q() == 0) {
                throw 2i.A00(A0A(784, 55, 110));
            }
        } else if (iA02 >= 2) {
            r2.A0g(4);
        }
        if (r2.A0Q() != 1) {
            throw 2i.A00(A0A(165, 39, 18));
        }
        r2.A0g(1);
        int iA0I = r2.A0I();
        int i2 = (iA0I & 240) >> 4;
        int i3 = iA0I & 15;
        boolean z = r2.A0I() == 1;
        if (z) {
            int iA0I2 = r2.A0I();
            byte[] bArr = new byte[16];
            r2.A0k(bArr, 0, bArr.length);
            byte[] bArr2 = null;
            if (iA0I2 == 0) {
                int iA0I3 = r2.A0I();
                bArr2 = new byte[iA0I3];
                r2.A0k(bArr2, 0, iA0I3);
            }
            io.A08 = true;
            io.A07 = new In(z, str, iA0I2, bArr, i2, i3, bArr2);
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=10; index=10
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public static void A0V(In in, 4J r8, Io io) throws 2i {
        int i = in.A00;
        r8.A0f(8);
        if ((II.A00(r8.A0C()) & 1) == 1) {
            r8.A0g(8);
        }
        int iA0I = r8.A0I();
        int iA0L = r8.A0L();
        if (iA0L > io.A00) {
            throw 2i.A01(A0A(514, 18, 58) + iA0L + A0A(40, 38, 7) + io.A00, null);
        }
        int i2 = 0;
        if (iA0I == 0) {
            boolean[] zArr = io.A0F;
            if (A0a[1].length() == 3) {
                throw new RuntimeException();
            }
            A0a[0] = "ACu";
            for (int i3 = 0; i3 < iA0L; i3++) {
                int iA0I2 = r8.A0I();
                i2 += iA0I2;
                zArr[i3] = iA0I2 > i;
            }
        } else {
            i2 = 0 + (iA0I * iA0L);
            Arrays.fill(io.A0F, 0, iA0L, iA0I > i);
        }
        Arrays.fill(io.A0F, iA0L, io.A00, false);
        if (i2 > 0) {
            io.A02(i2);
        }
    }

    static {
        A0D();
        A0b = new Gb() { // from class: com.facebook.ads.redexgen.X.kd
            public final GX[] A5F() {
                return C0315kc.A0b();
            }

            public final /* synthetic */ GX[] A5G(Uri uri, Map map) {
                return Ga.A01(this, uri, map);
            }
        };
        A0d = new byte[]{-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
        A0c = new 2D().A11(A0A(839, 18, 77)).A14();
    }

    public C0315kc() {
        this(0);
    }

    public C0315kc(int i) {
        this(i, null);
    }

    public C0315kc(int i, 4R r4) {
        this(i, r4, null, Collections.emptyList());
    }

    public C0315kc(int i, 4R r8, Im im, List<or> list) {
        this(i, r8, im, list, null);
    }

    @MetaExoPlayerCustomization("Additional fields for custom behaviors")
    public C0315kc(int i, 4R r7, Im im, List<or> list, H1 h1) {
        this.A0A = -9223372036854775807L;
        this.A0K = i;
        this.A0R = r7;
        this.A0U = im;
        this.A0X = Collections.unmodifiableList(list);
        this.A0S = h1;
        this.A0T = new HO();
        this.A0M = new 4J(16);
        this.A0P = new 4J(Gq.A03);
        this.A0O = new 4J(5);
        this.A0N = new 4J();
        this.A0Y = new byte[16];
        this.A0Q = new 4J(this.A0Y);
        this.A0V = new ArrayDeque<>();
        this.A0W = new ArrayDeque<>();
        this.A0L = new SparseArray<>();
        this.A08 = -9223372036854775807L;
        this.A0B = -9223372036854775807L;
        this.A0C = -9223372036854775807L;
        this.A0E = GY.A00;
        this.A0J = new H1[0];
        this.A0I = new H1[0];
    }

    public static int A00(int i) throws 2i {
        if (i >= 0) {
            return i;
        }
        throw 2i.A01(A0A(700, 27, 67) + i, null);
    }

    public static long A02(4J r1) {
        r1.A0f(8);
        int fullAtom = r1.A0C();
        return II.A01(fullAtom) == 0 ? r1.A0Q() : r1.A0R();
    }

    public static long A03(4J r2) {
        r2.A0f(8);
        int fullAtom = r2.A0C();
        int version = II.A01(fullAtom);
        return version == 1 ? r2.A0R() : r2.A0Q();
    }

    public static Pair<Integer, IP> A04(4J r6) {
        r6.A0f(12);
        int defaultSampleDescriptionIndex = r6.A0C();
        int trackId = r6.A0C();
        int defaultSampleFlags = r6.A0C();
        int defaultSampleSize = r6.A0C();
        int defaultSampleDuration = r6.A0C();
        return Pair.create(Integer.valueOf(defaultSampleDescriptionIndex), new IP(trackId - 1, defaultSampleFlags, defaultSampleSize, defaultSampleDuration));
    }

    public static DrmInitData A06(List<C0321ki> list) {
        ArrayList arrayList = null;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C0321ki c0321ki = list.get(i);
            int leafChildrenSize = ((II) c0321ki).A00;
            if (leafChildrenSize == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrA0l = c0321ki.A00.A0l();
                UUID uuidA02 = If.A02(bArrA0l);
                if (uuidA02 == null) {
                    44.A07(A0A(204, 22, 75), A0A(550, 42, 28));
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidA02, A0A(897, 9, 66), bArrA0l));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private IP A07(SparseArray<IP> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (IP) 3M.A01(sparseArray.get(i));
    }

    public static IY A08(SparseArray<IY> sparseArray) {
        IY iy = null;
        long j = Long.MAX_VALUE;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            IY iyValueAt = sparseArray.valueAt(i);
            if (IY.A00(iyValueAt) || iyValueAt.A01 != iyValueAt.A05.A01) {
                boolean zA00 = IY.A00(iyValueAt);
                if (A0a[7].charAt(28) == 'N') {
                    throw new RuntimeException();
                }
                A0a[2] = "bWFL5LbHycaN2QeAwKakifUxbxentXmn";
                if (!zA00 || iyValueAt.A02 != iyValueAt.A09.A01) {
                    long nextSampleOffset = iyValueAt.A05();
                    if (nextSampleOffset < j) {
                        iy = iyValueAt;
                        j = nextSampleOffset;
                    }
                }
            }
        }
        return iy;
    }

    private void A0B() {
        this.A02 = 0;
        this.A00 = 0;
    }

    private void A0C() {
        int nextExtraTrackId = 100;
        this.A0J = new H1[2];
        int i = 0;
        if (this.A0S != null) {
            int emsgTrackOutputCount = 0 + 1;
            this.A0J[0] = this.A0S;
            i = emsgTrackOutputCount;
        }
        int nextExtraTrackId2 = this.A0K;
        if ((nextExtraTrackId2 & 4) != 0) {
            int emsgTrackOutputCount2 = i + 1;
            this.A0J[i] = this.A0E.AJh(100, 5);
            i = emsgTrackOutputCount2;
            nextExtraTrackId = 100 + 1;
        }
        this.A0J = (H1[]) 4a.A1I(this.A0J, i);
        for (H1 h1 : this.A0J) {
            h1.A6W(A0c);
        }
        int nextExtraTrackId3 = this.A0X.size();
        this.A0I = new H1[nextExtraTrackId3];
        int i2 = 0;
        while (i2 < nextExtraTrackId) {
            int i3 = nextExtraTrackId + 1;
            H1 h1AJh = this.A0E.AJh(nextExtraTrackId, 3);
            h1AJh.A6W(this.A0X.get(i2));
            this.A0I[i2] = h1AJh;
            i2++;
            nextExtraTrackId = i3;
        }
    }

    private void A0E(long j) {
        while (!this.A0W.isEmpty()) {
            IX ixRemoveFirst = this.A0W.removeFirst();
            this.A03 -= ixRemoveFirst.A00;
            if (A0a[7].charAt(28) == 'N') {
                throw new RuntimeException();
            }
            String[] strArr = A0a;
            strArr[4] = "VR2FeNKrGWLUx6XQMfWHox9ZNtks2zuu";
            strArr[6] = "s2y9CEVkGFcMGmJDsuNOnRFQ2pMNKAx2";
            long jA05 = ixRemoveFirst.A01;
            if (ixRemoveFirst.A02) {
                jA05 += j;
            }
            if (this.A0R != null) {
                jA05 = this.A0R.A05(jA05);
            }
            for (H1 h1 : this.A0J) {
                h1.AIA(jA05, 1, ixRemoveFirst.A00, this.A03, null);
            }
        }
    }

    private void A0F(long j) throws 2i {
        while (!this.A0V.isEmpty() && this.A0V.peek().A00 == j) {
            A0N(this.A0V.pop());
        }
        A0B();
    }

    public static void A0G(4J r3, int i, Io io) throws 2i {
        r3.A0f(i + 8);
        int fullAtom = r3.A0C();
        int flags = II.A00(fullAtom);
        int fullAtom2 = flags & 1;
        if (fullAtom2 == 0) {
            int fullAtom3 = flags & 2;
            boolean z = fullAtom3 != 0;
            int sampleCount = r3.A0L();
            if (sampleCount == 0) {
                boolean[] zArr = io.A0F;
                int fullAtom4 = io.A00;
                Arrays.fill(zArr, 0, fullAtom4, false);
                return;
            }
            int fullAtom5 = io.A00;
            if (sampleCount == fullAtom5) {
                Arrays.fill(io.A0F, 0, sampleCount, z);
                int fullAtom6 = r3.A07();
                io.A02(fullAtom6);
                io.A04(r3);
                return;
            }
            StringBuilder sbAppend = new StringBuilder().append(A0A(532, 18, 95)).append(sampleCount).append(A0A(0, 40, 98));
            int fullAtom7 = io.A00;
            throw 2i.A01(sbAppend.append(fullAtom7).toString(), null);
        }
        throw 2i.A00(A0A(458, 56, 30));
    }

    public static void A0I(4J r5, Io io) throws 2i {
        r5.A0f(8);
        int flags = r5.A0C();
        int fullAtom = II.A00(flags) & 1;
        if (fullAtom == 1) {
            r5.A0g(8);
        }
        int iA0L = r5.A0L();
        if (iA0L == 1) {
            int entryCount = II.A01(flags);
            io.A03 += entryCount == 0 ? r5.A0Q() : r5.A0R();
            return;
        }
        throw 2i.A01(A0A(727, 29, 60) + iA0L, null);
    }

    public static void A0J(4J r1, Io io) throws 2i {
        A0G(r1, 0, io);
    }

    public static void A0K(4J r2, Io io, byte[] bArr) throws 2i {
        r2.A0f(8);
        r2.A0k(bArr, 0, 16);
        if (!Arrays.equals(bArr, A0d)) {
            return;
        }
        A0G(r2, 16, io);
    }

    @MetaExoPlayerCustomization("New parameter for getUri()")
    private void A0L(lN lNVar) throws IOException {
        int i = ((int) this.A07) - this.A00;
        4J r2 = this.A0D;
        if (r2 != null) {
            lNVar.readFully(r2.A0l(), 8, i);
            A0U(new C0321ki(this.A01, r2), lNVar.A8f(), lNVar.A9H());
        } else {
            lNVar.AJJ(i);
        }
        A0F(lNVar.A8f());
    }

    private void A0M(lN lNVar) throws IOException {
        IY iyValueAt = null;
        long j = Long.MAX_VALUE;
        int size = this.A0L.size();
        for (int i = 0; i < size; i++) {
            IY nextTrackBundle = this.A0L.valueAt(i);
            Io io = nextTrackBundle.A09;
            if (io.A0A && io.A03 < j) {
                j = io.A03;
                iyValueAt = this.A0L.valueAt(i);
            }
        }
        if (iyValueAt == null) {
            this.A02 = 3;
            return;
        }
        int iA8f = (int) (j - lNVar.A8f());
        if (iA8f >= 0) {
            lNVar.AJJ(iA8f);
            iyValueAt.A09.A05(lNVar);
            return;
        }
        throw 2i.A01(A0A(384, 39, 59), null);
    }

    private void A0N(C0322kj c0322kj) throws 2i {
        if (((II) c0322kj).A00 == 1836019574) {
            A0P(c0322kj);
            return;
        }
        if (((II) c0322kj).A00 == 1836019558) {
            A0O(c0322kj);
            return;
        }
        if (this.A0V.isEmpty()) {
            return;
        }
        C0322kj c0322kjPeek = this.A0V.peek();
        if (A0a[1].length() == 3) {
            throw new RuntimeException();
        }
        A0a[5] = "pjYwVuiFyV8fJrHeJXv5AlOqs";
        c0322kjPeek.A08(c0322kj);
    }

    private void A0O(C0322kj c0322kj) throws 2i {
        A0Q(c0322kj, this.A0L, this.A0U != null, this.A0K, this.A0Y);
        DrmInitData drmInitDataA06 = A06(c0322kj.A02);
        if (drmInitDataA06 != null) {
            int i = this.A0L.size();
            for (int trackCount = 0; trackCount < i; trackCount++) {
                this.A0L.valueAt(trackCount).A0B(drmInitDataA06);
            }
        }
        long j = this.A0B;
        if (A0a[5].length() != 30) {
            String[] strArr = A0a;
            strArr[4] = "qdUBZHhFhQeTbxiPtlDH0srS7WoJbCtx";
            strArr[6] = "eg1L367OGrFS41anHFQFHM93YBMqVnGW";
            if (j != -9223372036854775807L) {
                int size = this.A0L.size();
                for (int i2 = 0; i2 < size; i2++) {
                    IY iyValueAt = this.A0L.valueAt(i2);
                    long j2 = this.A0B;
                    int trackCount2 = A0a[5].length();
                    if (trackCount2 != 30) {
                        A0a[3] = "ExaTttTG7QLu5ZnLvMbeVx0ab4jt6cU8";
                        iyValueAt.A0A(j2);
                    }
                }
                this.A0B = -9223372036854775807L;
                return;
            }
            return;
        }
        throw new RuntimeException();
    }

    private void A0P(C0322kj c0322kj) throws 2i {
        3M.A0A(this.A0U == null, A0A(680, 20, 8));
        DrmInitData drmInitDataA06 = A06(c0322kj.A02);
        C0322kj c0322kj2 = (C0322kj) 3M.A01(c0322kj.A06(1836475768));
        SparseArray<IP> sparseArray = new SparseArray<>();
        long jA02 = -9223372036854775807L;
        int size = c0322kj2.A02.size();
        for (int i = 0; i < size; i++) {
            C0321ki c0321ki = c0322kj2.A02.get(i);
            if (((II) c0321ki).A00 == 1953654136) {
                Pair<Integer, IP> pairA04 = A04(c0321ki.A00);
                Object obj = pairA04.first;
                if (A0a[7].charAt(28) == 'N') {
                    throw new RuntimeException();
                }
                A0a[2] = "1hJqa9Igz9YM2Xn7uSuVVZMPlDpSi7YR";
                sparseArray.put(((Integer) obj).intValue(), (IP) pairA04.second);
            } else if (((II) c0321ki).A00 == 1835362404) {
                jA02 = A02(c0321ki.A00);
            }
        }
        List listA0O = IO.A0O(c0322kj, new Gi(), jA02, drmInitDataA06, (this.A0K & 16) != 0, false, new InterfaceC0277ip() { // from class: com.facebook.ads.redexgen.X.ke
            @Override // com.facebook.ads.redexgen.exocustom.InterfaceC0277ip
            public final Object A43(Object obj2) {
                return this.A00.A0c((Im) obj2);
            }
        });
        int size2 = listA0O.size();
        if (this.A0L.size() == 0) {
            for (int i2 = 0; i2 < size2; i2++) {
                Ip ip = (Ip) listA0O.get(i2);
                Im im = ip.A03;
                this.A0L.put(im.A00, new IY(this.A0E.AJh(i2, im.A03), ip, A07(sparseArray, im.A00)));
                this.A08 = Math.max(this.A08, im.A04);
            }
            this.A0E.A6G();
            return;
        }
        3M.A08(this.A0L.size() == size2);
        for (int i3 = 0; i3 < size2; i3++) {
            Ip ip2 = (Ip) listA0O.get(i3);
            Im im2 = ip2.A03;
            this.A0L.get(im2.A00).A0C(ip2, A07(sparseArray, im2.A00));
        }
    }

    public static void A0Q(C0322kj c0322kj, SparseArray<IY> sparseArray, boolean z, int i, byte[] bArr) throws 2i {
        int size = c0322kj.A01.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0322kj child = c0322kj.A01.get(i2);
            int i3 = ((II) child).A00;
            if (i3 == 1953653094) {
                A0R(child, sparseArray, z, i, bArr);
            }
        }
    }

    public static void A0S(C0322kj c0322kj, IY iy, int i) throws 2i {
        int i2 = 0;
        int leafChildrenSize = 0;
        List<C0321ki> list = c0322kj.A02;
        int i3 = list.size();
        int i4 = 0;
        while (totalSampleCount != 30) {
            A0a[1] = "g5KWW";
            if (i4 < i3) {
                C0321ki c0321ki = list.get(i4);
                int trunCount = ((II) c0321ki).A00;
                if (trunCount == 1953658222) {
                    4J r1 = c0321ki.A00;
                    r1.A0f(12);
                    int trunCount2 = r1.A0L();
                    if (trunCount2 > 0) {
                        leafChildrenSize += trunCount2;
                        i2++;
                    }
                }
                i4++;
            } else {
                iy.A02 = 0;
                iy.A00 = 0;
                iy.A01 = 0;
                iy.A09.A03(i2, leafChildrenSize);
                int i5 = 0;
                int trunCount3 = 0;
                for (int trunIndex = 0; trunIndex < i3; trunIndex++) {
                    C0321ki c0321ki2 = list.get(trunIndex);
                    int totalSampleCount = ((II) c0321ki2).A00;
                    if (totalSampleCount == 1953658222) {
                        trunCount3 = A01(iy, i5, i, c0321ki2.A00, trunCount3);
                        i5++;
                    }
                }
                return;
            }
        }
        throw new RuntimeException();
    }

    @MetaExoPlayerCustomization("Adding Uri for eMsg")
    private void A0U(C0321ki c0321ki, long j, Uri uri) throws 2i {
        if (!this.A0V.isEmpty()) {
            this.A0V.peek().A09(c0321ki);
            return;
        }
        if (((II) c0321ki).A00 == 1936286840) {
            Pair<Long, lT> pairA05 = A05(c0321ki.A00, j);
            Long l = (Long) pairA05.first;
            if (A0a[2].charAt(14) == 'D') {
                throw new RuntimeException();
            }
            A0a[2] = "KqHjYmkkmLRftUSzBx7x8q1P7pbSwwaZ";
            this.A0C = l.longValue();
            this.A0E.AIN((Gw) pairA05.second);
            this.A0G = true;
            return;
        }
        if (((II) c0321ki).A00 != 1701671783 || uri == null) {
            return;
        }
        A0H(c0321ki.A00, uri);
    }

    public static boolean A0W(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0060 */
    public static boolean A0X(int i) {
        if (i != 1751411826 && i != 1835296868 && i != 1836476516 && i != 1936286840 && i != 1937011556 && i != 1937011827 && i != 1668576371 && i != 1937011555) {
            if (A0a[1].length() == 3) {
                throw new RuntimeException();
            }
            String[] strArr = A0a;
            strArr[4] = "BwdOpTtZC6qkHbBW6vzemIV3sewTUKel";
            strArr[6] = "oE5SsWuxWmjvJDoIWd7OBauEjDNEKBY0";
            if (i != 1937011578) {
                if (A0a[3].charAt(19) != 'e') {
                    A0a[7] = "alBOnYvVhDOHTU7zpsfhYzjhJlh1j5qj";
                    if (i != 1937013298) {
                        if (i == 1937007471 && i != 1668232756 && i != 1937011571 && i != 1952867444 && i != 1952868452 && i != 1953196132 && i != 1953654136 && i != 1953658222 && i != 1886614376 && i != 1935763834 && i != 1935763823 && i != 1936027235 && i != 1970628964 && i != 1935828848 && i != 1936158820 && i != 1701606260 && i != 1835362404 && i != 1701671783) {
                            return false;
                        }
                    }
                } else {
                    A0a[0] = "AuC";
                    if (i != 1937013298) {
                        if (i == 1937007471) {
                        }
                    }
                }
            }
        }
        return true;
    }

    private boolean A0Y(lN lNVar) throws IOException {
        int trackCount;
        int i;
        if (this.A00 == 0) {
            4J r3 = this.A0M;
            if (A0a[2].charAt(14) != 'D') {
                A0a[5] = "Du9yMjOrUhZNFJE5GgCY";
                if (!lNVar.AGh(r3.A0l(), 0, 8, true)) {
                    return false;
                }
                this.A00 = 8;
                this.A0M.A0f(0);
                this.A07 = this.A0M.A0Q();
                int iA0C = this.A0M.A0C();
                if (A0a[5].length() != 30) {
                    A0a[0] = "Nk2";
                    this.A01 = iA0C;
                }
            }
            throw new RuntimeException();
        }
        if (this.A07 == 1) {
            lNVar.readFully(this.A0M.A0l(), 8, 8);
            int headerBytesRemaining = this.A00;
            this.A00 = headerBytesRemaining + 8;
            this.A07 = this.A0M.A0R();
        } else if (this.A07 == 0) {
            long jA8G = lNVar.A8G();
            if (jA8G == -1 && !this.A0V.isEmpty()) {
                jA8G = this.A0V.peek().A00;
            }
            if (jA8G != -1) {
                long jA8f = jA8G - lNVar.A8f();
                int trackCount2 = this.A00;
                this.A07 = jA8f + ((long) trackCount2);
            }
        }
        if (this.A07 >= this.A00) {
            long jA8f2 = lNVar.A8f() - ((long) this.A00);
            if ((this.A01 == 1836019558 || this.A01 == 1835295092) && !this.A0G) {
                this.A0E.AIN(new lI(this.A08, jA8f2));
                this.A0G = true;
            }
            if (this.A01 == 1836019558) {
                SparseArray<IY> sparseArray = this.A0L;
                if (A0a[0].length() != 3) {
                    A0a[7] = "3NdiubR5fLBwA18U1YAUjfhOdAcmjZCx";
                    trackCount = sparseArray.size();
                    i = 0;
                } else {
                    A0a[0] = "3Yh";
                    trackCount = sparseArray.size();
                    i = 0;
                }
                while (i < trackCount) {
                    Io io = this.A0L.valueAt(i).A09;
                    io.A02 = jA8f2;
                    io.A03 = jA8f2;
                    io.A04 = jA8f2;
                    i++;
                }
            }
            int trackCount3 = this.A01;
            if (trackCount3 == 1835295092) {
                this.A0F = null;
                this.A09 = this.A07 + jA8f2;
                this.A02 = 2;
                return true;
            }
            if (A0W(this.A01)) {
                long jA8f3 = (lNVar.A8f() + this.A07) - 8;
                this.A0V.push(new C0322kj(this.A01, jA8f3));
                if (this.A07 == this.A00) {
                    A0F(jA8f3);
                } else {
                    A0B();
                }
            } else if (A0X(this.A01)) {
                if (this.A00 != 8) {
                    throw 2i.A00(A0A(284, 51, 6));
                }
                if (this.A07 <= 2147483647L) {
                    4J r2 = new 4J((int) this.A07);
                    4J atomData = this.A0M;
                    System.arraycopy(atomData.A0l(), 0, r2.A0l(), 0, 8);
                    this.A0D = r2;
                    this.A02 = 1;
                } else {
                    throw 2i.A00(A0A(335, 49, 77));
                }
            } else if (this.A07 <= 2147483647L) {
                this.A0D = null;
                this.A02 = 1;
            } else {
                throw 2i.A00(A0A(592, 53, 87));
            }
            return true;
        }
        throw 2i.A00(A0A(78, 48, 36));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ff */
    /* JADX WARN: Code duplicated, block: B:104:0x01ba */
    /* JADX WARN: Code duplicated, block: B:105:0x024d */
    /* JADX WARN: Code duplicated, block: B:106:0x0247 */
    /* JADX WARN: Code duplicated, block: B:107:0x0160 */
    /* JADX WARN: Code duplicated, block: B:25:0x0091 */
    /* JADX WARN: Code duplicated, block: B:27:0x009d */
    /* JADX WARN: Code duplicated, block: B:29:0x00ab */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:37:0x00da */
    /* JADX WARN: Code duplicated, block: B:41:0x0111 */
    /* JADX WARN: Code duplicated, block: B:43:0x0122 */
    /* JADX WARN: Code duplicated, block: B:45:0x0133 */
    /* JADX WARN: Code duplicated, block: B:48:0x0142 */
    /* JADX WARN: Code duplicated, block: B:51:0x015c */
    /* JADX WARN: Code duplicated, block: B:55:0x0170 */
    /* JADX WARN: Code duplicated, block: B:57:0x0190 */
    /* JADX WARN: Code duplicated, block: B:63:0x01b8 */
    /* JADX WARN: Code duplicated, block: B:66:0x01be */
    /* JADX WARN: Code duplicated, block: B:68:0x0221 */
    /* JADX WARN: Code duplicated, block: B:69:0x0228 */
    /* JADX WARN: Code duplicated, block: B:70:0x022e */
    /* JADX WARN: Code duplicated, block: B:77:0x025c */
    /* JADX WARN: Code duplicated, block: B:79:0x0262 */
    /* JADX WARN: Code duplicated, block: B:82:0x027c */
    /* JADX WARN: Code duplicated, block: B:89:0x02ad */
    /* JADX WARN: Code duplicated, block: B:91:0x02ba */
    /* JADX WARN: Code duplicated, block: B:94:0x02d2 */
    /* JADX WARN: Code duplicated, block: B:96:0x02e2 */
    /* JADX WARN: Code duplicated, block: B:99:0x02f0 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r3 >= 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
    
        r19.AJJ(r3);
        A0B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0051, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        if (r3 >= 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0246, code lost:
    
        throw com.facebook.ads.redexgen.X.2i.A01(A0A(423, 35, 125), null);
     */
    @com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization("Mark text samples as sync frames")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean A0Z(com.facebook.ads.redexgen.exocustom.lN r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 774
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.exocustom.C0315kc.A0Z(com.facebook.ads.redexgen.X.lN):boolean");
    }

    public static boolean A0a(Im im) {
        if (im.A08 == null || im.A08.length != 1 || im.A09 == null) {
            return false;
        }
        if (im.A08[0] == 0) {
            return true;
        }
        long editListEndMediaTimeUs = 4a.A0U(im.A08[0] + im.A09[0], 1000000L, im.A05);
        if (A0a[2].charAt(14) == 'D') {
            throw new RuntimeException();
        }
        A0a[1] = "wHdUW";
        return editListEndMediaTimeUs >= im.A04;
    }

    public static /* synthetic */ GX[] A0b() {
        return new GX[]{new C0314kb()};
    }

    public final Im A0c(Im im) {
        return im;
    }

    public final void AA4(GY gy) {
        this.A0E = gy;
        A0B();
        A0C();
        if (this.A0U != null) {
            this.A0L.put(0, new IY(gy.AJh(0, this.A0U.A03), new Ip(this.A0U, new long[0], new int[0], 0, new long[0], new int[0], 0L), new IP(0, 0, 0, 0)));
            this.A0E.A6G();
        }
    }

    public final int AGb(lN lNVar, Gt gt) throws IOException {
        while (true) {
            switch (this.A02) {
                case 0:
                    if (!A0Y(lNVar)) {
                        return -1;
                    }
                    break;
                    break;
                case 1:
                    A0L(lNVar);
                    break;
                case 2:
                    A0M(lNVar);
                    break;
                default:
                    if (A0Z(lNVar)) {
                        return 0;
                    }
                    break;
            }
        }
    }

    public final void AGr() {
    }

    public final void AIM(long j, long j2) {
        int size = this.A0L.size();
        for (int i = 0; i < size; i++) {
            this.A0L.valueAt(i).A08();
        }
        this.A0W.clear();
        this.A03 = 0;
        this.A0B = j2;
        this.A0V.clear();
        A0B();
    }

    public final boolean AJL(lN lNVar) throws IOException {
        return Ik.A01(lNVar);
    }
}
