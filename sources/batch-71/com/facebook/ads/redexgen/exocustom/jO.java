package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.facebook.ads.redexgen.X.7f;
import com.facebook.ads.redexgen.X.Kp;
import com.facebook.ads.redexgen.X.Kr;
import com.facebook.ads.redexgen.X.Kv;
import com.facebook.ads.redexgen.X.Kx;
import com.facebook.ads.redexgen.X.Ky;
import com.facebook.ads.redexgen.X.Kz;
import com.facebook.ads.redexgen.X.L6;
import com.facebook.ads.redexgen.X.L9;
import com.facebook.ads.redexgen.X.LA;
import com.facebook.ads.redexgen.X.SQ;
import com.facebook.ads.redexgen.X.Su;
import com.facebook.ads.redexgen.X.U7;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class jO implements Kp {
    public static byte[] A09;
    public static String[] A0A = {"jhQijRHeS2b3DC", "TrxlLGPRt74PJqIyPQ202SRMEezA", "IB0ZY9fOXgD7jLe6Y4PRk3dCNjPCK6", "H6fabJXG57DAkPtsQTSNUghzavXSaH69", "ufMT47zQTczJDi2Vdc2LdI1YLyWR3nOe", "Lk9ILhYpp3cxsVDBevZ7UGW4HuH86l", "wl", "vesbJwqYWy5viKlOFyHJIQca6g"};
    public static final String A0B;
    public final int A00;
    public final int A01;
    public final Kx A02;
    public final LA A04;
    public final SQ A05;
    public final boolean A08;
    public final Map<String, File> A06 = Collections.synchronizedMap(new HashMap());
    public final Map<String, Semaphore> A07 = new HashMap();
    public final Kz A03 = new Kz();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=23; index=23
    	at zp5sd9.w888ba.kjvsq2(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:3)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:188)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0126: INVOKE 
      (r10v1 ?? I:com.facebook.ads.redexgen.X.LA)
      (r11 I:java.lang.String)
      (r12 I:int)
      (r13 I:java.lang.String)
      (r14 I:java.lang.Long)
      (r15 I:java.lang.Long)
      (r16 I:com.facebook.ads.redexgen.X.Kv)
     INTERFACE call: com.facebook.ads.redexgen.X.LA.AGk(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.Kv):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.Kv):void (s)], block:B:43:0x011a */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0141: INVOKE 
      (r10v0 ?? I:com.facebook.ads.redexgen.X.LA)
      (r11 I:java.lang.String)
      (r12 I:int)
      (r13 I:java.lang.String)
      (r14 I:java.lang.Long)
      (r15 I:java.lang.Long)
      (r16 I:com.facebook.ads.redexgen.X.Kv)
     INTERFACE call: com.facebook.ads.redexgen.X.LA.AGk(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.Kv):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.Kv):void (s)], block:B:49:0x0135 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0124: MOVE (r16 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:43:0x011a */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x013f: MOVE (r16 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:49:0x0135 */
    private File A02(Kv kv, String str, String str2, int i, Ky ky) throws Exception {
        Kv kv2;
        String strAGk;
        Kv kv3;
        String strAGk2;
        L6 e;
        String strA03 = A03(222, 22, 17);
        try {
            String str3 = str;
            long jCurrentTimeMillis = System.currentTimeMillis();
            File file = new File(A01(this.A05), str2);
            jI jIVar = new jI(file, new 7f(U7.A0R(this.A05)));
            if (jIVar.A09()) {
                if (this.A08) {
                    String str4 = A03(49, 22, 36) + jIVar.A00.getName();
                }
                this.A06.put(str3, file);
                jIVar.A06();
                this.A04.AGl(str3, true, kv);
                return file;
            }
            if (this.A08) {
                String str5 = A03(71, 26, 76) + jIVar.A00.getName();
            }
            if (!ky.A04()) {
                return null;
            }
            this.A04.AGl(str3, false, kv);
            for (int i2 = 0; i2 < this.A00; i2++) {
                try {
                    SQ sq = this.A05;
                    if (A0A[3].charAt(31) != '9') {
                        throw new RuntimeException();
                    }
                    String[] strArr = A0A;
                    strArr[2] = "QJ6lhIf3SMnJsUHWjUzyv1yZJIRdgp";
                    strArr[5] = "f1TQksdEGnGezGtACwRIsNgGsb1lS2";
                    str3 = str3;
                    try {
                        A05(sq, jIVar, str3, i, i2, jCurrentTimeMillis);
                        break;
                    } catch (L6 e2) {
                        e = e2;
                        if (i2 == this.A00 - 1) {
                            A06(jIVar);
                            if (e instanceof jJ) {
                                throw ((jJ) e);
                            }
                            if (e instanceof jE) {
                                throw ((jE) e);
                            }
                        }
                    }
                } catch (L6 e3) {
                    e = e3;
                }
            }
            int iA03 = jIVar.A03();
            jIVar.A06();
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            ky.A00().A55(file, this.A04);
            this.A06.put(str3, file);
            this.A04.AGk(str3, 2112, null, Long.valueOf(iA03), Long.valueOf(jCurrentTimeMillis2), kv);
            return file;
        } catch (jE e4) {
            this.A04.AGk(strAGk2, 2113, e4.toString(), null, null, kv3);
            if (!this.A08) {
                return null;
            }
            Log.e(A0B, strA03, e4);
            return null;
        } catch (jJ e5) {
            this.A04.AGk(strAGk, 2119, e5.toString(), null, null, kv2);
            if (!this.A08) {
                return null;
            }
            Log.e(A0B, strA03, e5);
            return null;
        }
    }

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A09 = new byte[]{-95, -23, -30, -12, -95, -29, -26, -26, -17, -95, -22, -17, -11, -26, -13, -13, -10, -15, -11, -26, -27, -81, -128, 116, -70, -67, -64, -71, 116, -73, -64, -71, -75, -62, -71, -72, -114, 116, -52, -66, -33, 18, 18, 3, 11, 14, 18, -40, -66, -103, -73, -71, -66, -65, -60, -67, 118, -68, -65, -62, -69, 118, -71, -59, -61, -58, -62, -69, -54, -69, 118, -63, -33, -31, -26, -25, -20, -27, -98, -28, -25, -22, -29, -98, -20, -19, -14, -98, -31, -19, -21, -18, -22, -29, -14, -29, -98, -87, -57, -55, -50, -49, -44, -51, -122, -43, -52, -122, -121, -91, -78, 107, -72, 100, -89, -80, -77, -73, -87, 100, -89, -91, -89, -84, -87, 100, -86, -83, -80, -87, 114, -61, -31, -18, -89, -12, -96, -14, -27, -31, -28, -96, -31, -13, -13, -27, -12, -13, -82, -63, -33, -20, -91, -14, -98, -16, -29, -33, -30, -98, -22, -29, -20, -27, -14, -26, -98, -19, -28, -98, -124, -91, -84, -91, -76, -87, -82, -89, 96, -93, -95, -93, -88, -91, 96, -90, -87, -84, -91, 96, -95, -90, -76, -91, -78, 96, -91, -72, -93, -91, -91, -92, -87, -82, -89, 96, -78, -91, -76, -78, -71, 96, -95, -76, -76, -91, -83, -80, -76, -77, 122, 96, -120, -75, -75, -78, -75, 99, -90, -92, -90, -85, -84, -79, -86, 99, -73, -85, -88, 99, -87, -84, -81, -88, -89, -44, -44, -47, -44, -126, -59, -50, -57, -61, -48, -53, -48, -55, -126, -56, -53, -50, -57, -23, 22, 22, 19, 22, -60, 7, 16, 19, 23, 13, 18, 11, -60, 23, 19, 25, 22, 7, 9, -39, -2, -13, -1, -3, 0, -4, -11, 4, -11, -80, 2, -11, 3, 0, -1, -2, 3, -11, -66, 2, 32, 39, 23, 28, 21, -50, 34, 29, -50, 32, 19, 15, 18, -50, -31, -28, -18, -9, -83, -26, -23, -20, -27, -83, -29, -31, -29, -24, -27, -50, -32, -32, -46, -31, -89, -100, -100, -100, -77, -74, -71, -78, -121, 124, 124, 124, -82, -69, -79, -65, -68, -74, -79, -84, -82, -64, -64, -78, -63, 124};
    }

    static {
        A04();
        A0B = jO.class.getSimpleName();
    }

    public jO(SQ sq, Kx kx, LA la) {
        this.A05 = sq;
        this.A08 = kx.A02();
        this.A00 = kx.A00();
        this.A04 = la;
        this.A01 = kx.A01();
        this.A02 = kx;
    }

    public static jK A00(Context context, String str) throws L6 {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamOpen.read(bArr, 0, bArr.length);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    return new jK(byteArrayOutputStream.toByteArray());
                }
            }
        } catch (IOException e) {
            throw new L6(A03(131, 18, 78), e);
        }
    }

    public static File A01(Context context) {
        return new File(context.getCacheDir(), A03(318, 15, 78));
    }

    /* JADX WARN: Code duplicated, block: B:107:0x00ae */
    /* JADX WARN: Code duplicated, block: B:56:0x0157 */
    /* JADX WARN: Code duplicated, block: B:62:0x0188 */
    /* JADX WARN: Code duplicated, block: B:63:0x0190 */
    private void A05(Context context, jI jIVar, String str, int i, int i2, long j) throws Exception {
        L9 jFVar;
        Throwable th;
        L6 e;
        int iA06;
        int iA07;
        String[] strArr;
        String strA03 = A03(263, 20, 114);
        String strA04 = A03(342, 22, 27);
        if (str.startsWith(strA04)) {
            String localUrl = str.substring(strA04.length());
            jFVar = A00(context, localUrl);
        } else {
            String strA05 = A03(333, 9, 59);
            if (str.startsWith(strA05)) {
                String localUrl2 = str.substring(strA05.length());
                jFVar = A00(context, localUrl2);
            } else {
                jFVar = new jF(str, i);
            }
        }
        try {
            try {
                if (this.A08) {
                    try {
                        String str2 = A03(303, 15, 124) + str + A03(38, 11, 108) + i2;
                    } catch (L6 e2) {
                        e = e2;
                        iA06 = 0;
                        try {
                            if (jFVar instanceof jF) {
                                try {
                                    iA06 = ((jF) jFVar).A06();
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        jFVar.close();
                                    } catch (L6 | IllegalArgumentException e3) {
                                        if (this.A08) {
                                            Log.e(A0B, strA03, e3);
                                        }
                                    }
                                    throw th;
                                }
                            }
                            try {
                                this.A05.A08().ABI(j, System.currentTimeMillis() - j, 0L, 0L, iA06, null);
                                throw e;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    jFVar.close();
                                } catch (L6 | IllegalArgumentException e4) {
                                    if (this.A08) {
                                        Log.e(A0B, strA03, e4);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            if (A0A[4].charAt(27) == 'R') {
                                A0A[3] = "p8aYiN6IujE52Q2p9R2WzRwMj4wd2wO9";
                            }
                            throw new RuntimeException();
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            jFVar.close();
                        } catch (L6 | IllegalArgumentException e5) {
                            if (this.A08) {
                                Log.e(A0B, strA03, e5);
                            }
                        }
                        throw th;
                    }
                }
                int iA03 = jIVar.A03();
                int length = jFVar.length();
                boolean z = length < 0;
                if (A0A[3].charAt(31) == '9') {
                    A0A[3] = "O2qol2VIPsSIkPIIN6kN5hssl2djupr9";
                    if (z) {
                        boolean zA07 = A07(jIVar);
                        if (this.A08) {
                            String str3 = A03(149, 21, 76) + str + A03(22, 16, 34) + zA07;
                        }
                    }
                    try {
                        try {
                            if (z || iA03 < length) {
                                jFVar.AFz(iA03);
                                byte[] buffer = new byte[8192];
                                while (true) {
                                    int i3 = jFVar.read(buffer);
                                    if (i3 == -1) {
                                        break;
                                    } else {
                                        jIVar.A08(buffer, i3);
                                    }
                                }
                                if (!z || jIVar.A03() == length) {
                                    jIVar.A07();
                                    iA07 = 0;
                                    if (jFVar instanceof jF) {
                                        iA07 = ((jF) jFVar).A06();
                                    }
                                    Su suA08 = this.A05.A08();
                                    long jCurrentTimeMillis = System.currentTimeMillis() - j;
                                    long jA03 = jIVar.A03();
                                    strArr = A0A;
                                    if (strArr[2].length() != strArr[5].length()) {
                                        A0A[0] = "LJMphR6GQubhlr";
                                    } else {
                                        A0A[0] = "i3csCW72L1z7Bc";
                                    }
                                    suA08.ABI(j, jCurrentTimeMillis, jA03, 0L, iA07, null);
                                    try {
                                        jFVar.close();
                                        return;
                                    } catch (L6 | IllegalArgumentException e6) {
                                        if (this.A08) {
                                            String str4 = A0B;
                                            String[] strArr2 = A0A;
                                            if (strArr2[2].length() != strArr2[5].length()) {
                                                throw new RuntimeException();
                                            }
                                            A0A[1] = "AOKjIt2kEVzrEy7KBqss66";
                                            Log.e(str4, strA03, e6);
                                            return;
                                        }
                                        return;
                                    }
                                }
                                throw new jJ(A03(283, 20, 94));
                            }
                            jFVar.close();
                            return;
                        } catch (L6 | IllegalArgumentException e7) {
                            if (this.A08) {
                                String str5 = A0B;
                                String[] strArr3 = A0A;
                                if (strArr3[2].length() != strArr3[5].length()) {
                                    throw new RuntimeException();
                                }
                                A0A[1] = "AOKjIt2kEVzrEy7KBqss66";
                                Log.e(str5, strA03, e7);
                                return;
                            }
                            return;
                        }
                        if (!z) {
                            jIVar.A07();
                        } else {
                            throw new jJ(A03(283, 20, 94));
                        }
                        iA07 = 0;
                        if (jFVar instanceof jF) {
                            iA07 = ((jF) jFVar).A06();
                        }
                        Su suA09 = this.A05.A08();
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                        long jA04 = jIVar.A03();
                        strArr = A0A;
                        if (strArr[2].length() != strArr[5].length()) {
                            A0A[0] = "LJMphR6GQubhlr";
                        } else {
                            A0A[0] = "i3csCW72L1z7Bc";
                        }
                        suA09.ABI(j, jCurrentTimeMillis2, jA04, 0L, iA07, null);
                    } catch (L6 e8) {
                        e = e8;
                        iA06 = 0;
                        try {
                            if (jFVar instanceof jF) {
                                try {
                                    iA06 = ((jF) jFVar).A06();
                                } catch (Throwable th6) {
                                    th = th6;
                                    try {
                                        jFVar.close();
                                    } catch (L6 | IllegalArgumentException e9) {
                                        if (this.A08) {
                                            Log.e(A0B, strA03, e9);
                                        }
                                    }
                                    throw th;
                                }
                            }
                            try {
                                this.A05.A08().ABI(j, System.currentTimeMillis() - j, 0L, 0L, iA06, null);
                                throw e;
                            } catch (Throwable th7) {
                                th = th7;
                                try {
                                    jFVar.close();
                                } catch (L6 | IllegalArgumentException e10) {
                                    if (this.A08) {
                                        Log.e(A0B, strA03, e10);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            if (A0A[4].charAt(27) == 'R') {
                                A0A[3] = "p8aYiN6IujE52Q2p9R2WzRwMj4wd2wO9";
                            }
                            throw new RuntimeException();
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        try {
                            jFVar.close();
                        } catch (L6 | IllegalArgumentException e11) {
                            if (this.A08) {
                                Log.e(A0B, strA03, e11);
                            }
                        }
                        throw th;
                    }
                }
                throw new RuntimeException();
            } catch (L6 e12) {
                e = e12;
            }
        } catch (L6 e13) {
            e = e13;
            if (A0A[0].length() == 14) {
                String[] strArr4 = A0A;
                strArr4[2] = "7VHRmmesbfeDqucWLtEKLKcMBQJVNm";
                strArr4[5] = "oM47EpnTTF1S9ikTK6B0AzPGZuSKH0";
            }
        }
    }

    private void A06(jI jIVar) {
        try {
            File fileA04 = jIVar.A04();
            if (fileA04.exists()) {
                jIVar.A06();
                boolean zDelete = fileA04.delete();
                if (this.A08) {
                    Log.i(A0B, A03(170, 52, 14) + zDelete);
                }
            }
        } catch (Exception e) {
            if (A0A[0].length() != 14) {
                throw new RuntimeException();
            }
            A0A[3] = "fJTJjiotuyJvZrF72L8221tI8VUznJb9";
            if (this.A08) {
                Log.e(A0B, A03(108, 23, 18), e);
            }
        }
    }

    private boolean A07(jI jIVar) {
        try {
            jIVar.A05();
            if (A0A[4].charAt(27) != 'R') {
                throw new RuntimeException();
            }
            String[] strArr = A0A;
            strArr[7] = "zmS4hUlvHkaHxqc9Vg18exvolw";
            strArr[6] = "qC";
            return true;
        } catch (jE e) {
            if (this.A08) {
                Log.e(A0B, A03(244, 19, 48), e);
                return false;
            }
            return false;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ky != com.facebook.ads.cache.config.CacheRequestConfig<T> */
    public final <T> Kr<T> A08(Kv kv, Ky<T> ky) {
        Semaphore semaphore;
        if (ky.A03()) {
            File file = this.A06.get(kv.A09);
            if (file != null) {
                this.A04.AGl(kv.A09, true, kv);
                return ky.A00().A3p(file, this.A04);
            }
            this.A04.AGl(kv.A09, false, kv);
            return new Kr<>(false, null);
        }
        String str = kv.A09;
        String str2 = kv.A04;
        StringBuilder sb = new StringBuilder();
        String baseUrl = this.A03.A03(str);
        String extension = sb.append(baseUrl).append(str2).toString();
        synchronized (this.A07) {
            semaphore = this.A07.get(extension);
            if (semaphore == null) {
                semaphore = new Semaphore(1);
                this.A07.put(extension, semaphore);
            }
            try {
            } catch (Throwable th) {
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(extension);
                    throw th;
                }
            }
        }
        try {
            semaphore.acquire();
            File fileA02 = A02(kv, str, extension, this.A01, ky);
            if (fileA02 != null) {
                Kr<T> krA3p = ky.A00().A3p(fileA02, this.A04);
                semaphore.release();
                synchronized (this.A07) {
                    this.A07.remove(extension);
                }
                return krA3p;
            }
            Kr<T> kr = new Kr<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(extension);
            }
            return kr;
        } catch (InterruptedException unused) {
            if (this.A08) {
                StringBuilder sb2 = new StringBuilder();
                String baseUrl2 = A03(97, 11, 52);
                StringBuilder sbAppend = sb2.append(baseUrl2).append(str);
                String baseUrl3 = A03(0, 22, 79);
                sbAppend.append(baseUrl3).toString();
            }
            Kr<T> kr2 = new Kr<>(false, null);
            semaphore.release();
            synchronized (this.A07) {
                this.A07.remove(extension);
                return kr2;
            }
        }
    }

    public final Kr<Bitmap> AHu(Kv kv, boolean z) {
        return A08(kv, new Ky(new jR(kv.A01, kv.A00, this.A02.A04(), this.A02.A03(), z)));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ky != com.facebook.ads.cache.config.CacheRequestConfig<java.io.File> */
    public final File AHv(Kv kv) {
        Ky ky = new Ky(new jQ());
        ky.A01(true);
        ky.A02(false);
        return (File) A08(kv, ky).A00();
    }

    public final String AHw(Kv kv) {
        return (String) A08(kv, new Ky(new jP())).A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ky != com.facebook.ads.cache.config.CacheRequestConfig<java.lang.String> */
    public final String AHx(Kv kv) {
        Ky ky = new Ky(new jP());
        ky.A01(true);
        ky.A02(false);
        return (String) A08(kv, ky).A00();
    }
}
