package com.facebook.ads.redexgen.exocustom;

import android.os.ConditionVariable;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.44;
import com.facebook.ads.redexgen.X.4m;
import com.facebook.ads.redexgen.X.Lk;
import com.facebook.ads.redexgen.X.Ll;
import com.facebook.ads.redexgen.X.Lm;
import com.facebook.ads.redexgen.X.Ln;
import com.facebook.ads.redexgen.X.Ls;
import com.facebook.ads.redexgen.X.Lt;
import com.facebook.ads.redexgen.X.Lx;
import com.facebook.ads.redexgen.X.M4;
import com.facebook.ads.redexgen.X.M6;
import com.facebook.ads.redexgen.X.M7;
import com.facebook.ads.redexgen.X.M8;
import com.facebook.ads.redexgen.X.M9;
import com.facebook.ads.redexgen.X.MD;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ir, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0279ir implements Ln {
    public static byte[] A0B;
    public static String[] A0C = {"", "bCiwVY89t3fNm3gVh5Cta1r1ex617UD6", "2pbQHFWCVx6Uhmp9EyO9uCwpcu4x9Dl0", "32tJ4jyYWOzcf72n5Wgg62", "i6oCPG91V", "KagoX429g1hrk2zqYLocuLLyf0lslURo", "DhZpyS71VRHuUy7Qk1AUkZm91VAyIgrZ", "oeCQOWeJcqbtbEq5qioytyhoePvaJg5Z"};
    public static final HashSet<File> A0D;
    public long A00;
    public long A01;
    public Lk A02;
    public boolean A03;
    public final InterfaceC0284iw A04;
    public final Lt A05;
    public final M6 A06;
    public final File A07;
    public final HashMap<String, ArrayList<Lm>> A08;
    public final Random A09;
    public final boolean A0A;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0C;
            if (strArr[3].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[6] = "f7QnNjNC08rjnWmNVHuGYagSWe5Lcp9o";
            strArr2[7] = "r0Bisby3rM4igG5oRpf6tXDb0tjiDQ2I";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 43);
            i4++;
        }
    }

    public static void A07() {
        A0B = new byte[]{110, 53, 41, 36, 99, 76, 77, 86, 74, 71, 80, 2, 113, 75, 79, 82, 78, 71, 97, 67, 65, 74, 71, 2, 75, 76, 81, 86, 67, 76, 65, 71, 2, 87, 81, 71, 81, 2, 86, 74, 71, 2, 68, 77, 78, 70, 71, 80, 24, 2, 114, 79, 88, 103, 91, 86, 78, 82, 69, 13, 100, 94, 90, 71, 91, 82, 116, 86, 84, 95, 82, 126, 89, 94, 67, 35, 4, 12, 9, 0, 1, 69, 17, 10, 69, 6, 23, 0, 4, 17, 0, 69, 48, 44, 33, 69, 3, 12, 9, 0, 95, 69, 31, 56, 48, 53, 60, 61, 121, 45, 54, 121, 58, 43, 60, 56, 45, 60, 121, 58, 56, 58, 49, 60, 121, 12, 16, 29, 99, 121, 108, 75, 67, 70, 79, 78, 10, 94, 69, 10, 73, 88, 79, 75, 94, 79, 10, 73, 75, 73, 66, 79, 10, 78, 67, 88, 79, 73, 94, 69, 88, 83, 16, 10, 112, 87, 95, 90, 83, 82, 22, 66, 89, 22, 95, 88, 95, 66, 95, 87, 90, 95, 76, 83, 22, 85, 87, 85, 94, 83, 22, 95, 88, 82, 95, 85, 83, 69, 12, 22, 43, 12, 4, 1, 8, 9, 77, 25, 2, 77, 1, 4, 30, 25, 77, 14, 12, 14, 5, 8, 77, 9, 4, 31, 8, 14, 25, 2, 31, 20, 77, 11, 4, 1, 8, 30, 87, 77, 48, 23, 31, 26, 19, 18, 86, 2, 25, 86, 4, 19, 27, 25, 0, 19, 86, 16, 31, 26, 19, 86, 31, 24, 18, 19, 14, 86, 19, 24, 2, 4, 15, 86, 16, 25, 4, 76, 86, 56, 20, 25, 19, 26, 7, 24, 16, 17, 85, 32, 60, 49, 85, 19, 28, 25, 16, 79, 85, 102, 92, 88, 69, 89, 80, 118, 84, 86, 93, 80, 97, 70, 93, 64, 91, 92, 85, 18, 91, 92, 86, 87, 74, 18, 84, 91, 94, 87, 18, 84, 83, 91, 94, 87, 86};
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007b */
    /* JADX WARN: Code duplicated, block: B:29:0x0084 */
    /* JADX WARN: Code duplicated, block: B:31:0x008c */
    /* JADX WARN: Code duplicated, block: B:34:0x009a */
    /* JADX WARN: Code duplicated, block: B:35:0x009e */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0 */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=22; index=23
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private void A0G(File file, boolean z, File[] fileArr, Map<String, Ls> map) {
        long j;
        long j2;
        Ls lsRemove;
        C0278iq c0278iqA01;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            if (A0C[2].charAt(26) != '8') {
                String[] strArr = A0C;
                strArr[6] = "8aOt5QXsfRNGpIpRxoAxSAZDoaRpec1S";
                strArr[7] = "wFGX3oecQoVuPclALoyOBFGO19d1hLj7";
                String name = file2.getName();
                if (z && name.indexOf(46) == -1) {
                    A0G(file2, false, file2.listFiles(), map);
                } else if (z) {
                    boolean zA0A = M6.A0A(name);
                    if (A0C[0].length() != 2) {
                        String[] strArr2 = A0C;
                        strArr2[3] = "SjNVVRrUmgTFjXqPeyNmbh";
                        strArr2[4] = "SAWP83LvD";
                        if (!zA0A && !name.endsWith(A04(0, 4, 107))) {
                            j = -1;
                            j2 = -9223372036854775807L;
                            if (map != null) {
                                lsRemove = map.remove(name);
                            } else {
                                lsRemove = null;
                            }
                            if (lsRemove != null) {
                                j = lsRemove.A01;
                                j2 = lsRemove.A00;
                            }
                            c0278iqA01 = C0278iq.A01(file2, j, j2, this.A06);
                            if (c0278iqA01 != null) {
                                A0C(c0278iqA01);
                            } else {
                                file2.delete();
                            }
                        }
                    }
                } else {
                    j = -1;
                    j2 = -9223372036854775807L;
                    if (map != null) {
                        lsRemove = map.remove(name);
                    } else {
                        lsRemove = null;
                    }
                    if (lsRemove != null) {
                        j = lsRemove.A01;
                        j2 = lsRemove.A00;
                    }
                    c0278iqA01 = C0278iq.A01(file2, j, j2, this.A06);
                    if (c0278iqA01 != null) {
                        A0C(c0278iqA01);
                    } else {
                        file2.delete();
                    }
                }
            }
            throw new RuntimeException();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=4; index=4
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final synchronized NavigableSet<Lx> A0I(String str) {
        M4 m4A0C;
        3M.A08(!this.A03);
        m4A0C = this.A06.A0C(str);
        return (m4A0C == null || m4A0C.A09()) ? new TreeSet() : new TreeSet((Collection) m4A0C.A06());
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=21; index=21
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final synchronized long A73(String str, long j, long j2) {
        long j3;
        long j4 = j;
        synchronized (this) {
            long j5 = j2 == -1 ? Long.MAX_VALUE : j4 + j2;
            if (j5 < 0) {
                j5 = Long.MAX_VALUE;
            }
            j3 = 0;
            while (j4 < j5) {
                long jA74 = A74(str, j4, j5 - j4);
                if (jA74 > 0) {
                    j3 += jA74;
                } else {
                    jA74 = -jA74;
                }
                j4 += jA74;
            }
        }
        return j3;
    }

    static {
        A07();
        A0D = new HashSet<>();
    }

    @Deprecated
    public C0279ir(File file, InterfaceC0284iw interfaceC0284iw) {
        this(file, interfaceC0284iw, (byte[]) null, false);
    }

    public C0279ir(File file, InterfaceC0284iw interfaceC0284iw, 4m r10, byte[] bArr, boolean z, boolean z2) {
        Lt lt;
        M6 m6 = new M6(r10, file, bArr, z, z2);
        if (r10 != null && !z2) {
            lt = new Lt(r10);
        } else {
            lt = null;
        }
        this(file, interfaceC0284iw, m6, lt);
    }

    public C0279ir(File file, InterfaceC0284iw interfaceC0284iw, M6 m6, Lt lt) {
        if (A0H(file)) {
            this.A07 = file;
            this.A04 = interfaceC0284iw;
            this.A06 = m6;
            this.A05 = lt;
            this.A08 = new HashMap<>();
            this.A09 = new Random();
            this.A0A = interfaceC0284iw.AHz();
            this.A01 = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new MD(this, A04(50, 25, 28), conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException(A04(4, 46, 9) + file);
    }

    @Deprecated
    public C0279ir(File file, InterfaceC0284iw interfaceC0284iw, byte[] bArr, boolean z) {
        this(file, interfaceC0284iw, null, bArr, z, true);
    }

    public static long A00(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + A04(0, 4, 107));
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException(A04(75, 27, 78) + file2);
    }

    public static long A01(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    public static long A02(File[] fileArr) {
        for (File file : fileArr) {
            String fileName = file.getName();
            if (fileName.endsWith(A04(0, 4, 107))) {
                try {
                    return A01(fileName);
                } catch (NumberFormatException unused) {
                    44.A05(A04(297, 11, 30), A04(277, 20, 94) + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private C0278iq A03(String str, long j, long j2) {
        C0278iq c0278iqA04;
        M4 m4A0C = this.A06.A0C(str);
        if (m4A0C == null) {
            return C0278iq.A04(str, j, j2);
        }
        while (true) {
            c0278iqA04 = m4A0C.A04(j, j2);
            if (!((Lx) c0278iqA04).A05 || ((Lx) c0278iqA04).A03.length() == ((Lx) c0278iqA04).A01) {
                break;
            }
            A06();
        }
        return c0278iqA04;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        if (!this.A07.exists()) {
            try {
                A0F(this.A07);
            } catch (Lk e) {
                this.A02 = e;
                return;
            }
        }
        File file = this.A07;
        String[] strArr = A0C;
        if (strArr[6].charAt(20) == strArr[7].charAt(20)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0C;
        strArr2[1] = "a7bsaZYeTJGewaTpvlEBtyxkDQTMEU8W";
        strArr2[5] = "kn4PmWwOChlyCy8qyQNRjkcz1fm49U24";
        File[] fileArrListFiles = file.listFiles();
        String strA04 = A04(297, 11, 30);
        if (fileArrListFiles == null) {
            String str = A04(200, 38, 70) + this.A07;
            44.A05(strA04, str);
            this.A02 = new Lk(str);
            return;
        }
        this.A01 = A02(fileArrListFiles);
        if (this.A01 == -1) {
            try {
                this.A01 = A00(this.A07);
            } catch (IOException e2) {
                String str2 = A04(102, 28, 114) + this.A07;
                44.A08(strA04, str2, e2);
                this.A02 = new Lk(str2, e2);
                return;
            }
        }
        try {
            this.A06.A0J(this.A01);
            if (this.A05 != null) {
                this.A05.A06(this.A01);
                Map mapA05 = this.A05.A05();
                A0G(this.A07, true, fileArrListFiles, mapA05);
                this.A05.A09(mapA05.keySet());
            } else {
                A0G(this.A07, true, fileArrListFiles, null);
            }
            this.A06.A0H();
            try {
                this.A06.A0I();
            } catch (IOException e3) {
                44.A08(strA04, A04(308, 25, 25), e3);
            }
        } catch (IOException e4) {
            String str3 = A04(164, 36, 29) + this.A07;
            44.A08(strA04, str3, e4);
            this.A02 = new Lk(str3, e4);
        }
    }

    private void A06() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.A06.A0G().iterator();
        while (it.hasNext()) {
            for (Lx lx : ((M4) it.next()).A06()) {
                if (lx.A03.length() != lx.A01) {
                    arrayList.add(lx);
                }
            }
        }
        int i = 0;
        while (true) {
            int size = arrayList.size();
            String[] strArr = A0C;
            String str = strArr[1];
            String str2 = strArr[5];
            int i2 = str.charAt(29);
            if (i2 != str2.charAt(29)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[1] = "aqjjwslhzF6rAKukFAflKhlVTVCMUUBi";
            strArr2[5] = "oi6ATHfePUfqMvf6S7GQLdSJgMPLAUWw";
            if (i < size) {
                A0A((Lx) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    private final synchronized void A08() throws Lk {
        if (this.A02 != null) {
            throw this.A02;
        }
    }

    private void A09(Lx lx) {
        ArrayList<Lm> arrayList = this.A08.get(lx.A04);
        if (arrayList != null) {
            for (int i = arrayList.size() - 1; i >= 0; i--) {
                arrayList.get(i).AFK(this, lx);
            }
        }
        this.A04.AFK(this, lx);
    }

    private void A0A(Lx lx) {
        M4 m4A0C = this.A06.A0C(lx.A04);
        if (m4A0C == null || !m4A0C.A0D(lx)) {
            return;
        }
        this.A00 -= lx.A01;
        if (this.A05 != null) {
            String name = lx.A03.getName();
            try {
                this.A05.A07(name);
            } catch (IOException unused) {
                44.A07(A04(297, 11, 30), A04(238, 39, 93) + name);
            }
        }
        this.A06.A0K(m4A0C.A02);
        A09(lx);
    }

    private void A0C(C0278iq c0278iq) {
        this.A06.A0D(((Lx) c0278iq).A04).A08(c0278iq);
        this.A00 += ((Lx) c0278iq).A01;
        A0D(c0278iq);
    }

    private void A0D(C0278iq c0278iq) {
        ArrayList<Lm> arrayList = this.A08.get(((Lx) c0278iq).A04);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Lm lm = arrayList.get(size);
                int i = A0C[0].length();
                if (i == 2) {
                    throw new RuntimeException();
                }
                A0C[0] = "Z81vyiSZneiyPRnyPjjjzGlAG4UB";
                lm.AFJ(this, c0278iq);
            }
        }
        this.A04.AFJ(this, c0278iq);
    }

    private void A0E(C0278iq c0278iq, Lx lx) {
        ArrayList<Lm> arrayList = this.A08.get(((Lx) c0278iq).A04);
        if (arrayList != null) {
            for (int i = arrayList.size() - 1; i >= 0; i--) {
                arrayList.get(i).AFL(this, c0278iq, lx);
            }
        }
        this.A04.AFL(this, c0278iq, lx);
    }

    public static void A0F(File file) throws Lk {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = A04(130, 34, 1) + file;
        String message = A04(297, 11, 30);
        44.A05(message, str);
        throw new Lk(str);
    }

    public static synchronized boolean A0H(File file) {
        return A0D.add(file.getAbsoluteFile());
    }

    public final synchronized void A46(String str, M9 m9) throws Lk {
        3M.A08(!this.A03);
        A08();
        this.A06.A0L(str, m9);
        try {
            this.A06.A0I();
        } catch (IOException e) {
            throw new Lk(e);
        }
    }

    public final synchronized void A4x(File file, long j) throws Lk {
        3M.A08(!this.A03);
        if (file.exists()) {
            if (j == 0) {
                file.delete();
                return;
            }
            C0278iq c0278iq = (C0278iq) 3M.A01(C0278iq.A02(file, j, this.A06));
            M4 m4 = (M4) 3M.A01(this.A06.A0C(((Lx) c0278iq).A04));
            3M.A08(m4.A0B(((Lx) c0278iq).A02, ((Lx) c0278iq).A01));
            long jA00 = M7.A00(m4.A03());
            if (jA00 != -1) {
                3M.A08(((Lx) c0278iq).A02 + ((Lx) c0278iq).A01 <= jA00);
            }
            if (this.A05 != null) {
                try {
                    this.A05.A08(file.getName(), ((Lx) c0278iq).A01, ((Lx) c0278iq).A00);
                } catch (IOException e) {
                    throw new Lk(e);
                }
            }
            A0C(c0278iq);
            try {
                this.A06.A0I();
                notifyAll();
            } catch (IOException e2) {
                throw new Lk(e2);
            }
        }
    }

    public final synchronized long A72() {
        3M.A08(!this.A03);
        return this.A00;
    }

    @MetaExoPlayerCustomization
    public final synchronized long A74(String str, long j, long j2) {
        M4 cachedContent;
        3M.A08(!this.A03);
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        cachedContent = this.A06.A0C(str);
        return cachedContent != null ? cachedContent.A02(j, j2) : -j2;
    }

    public final synchronized M8 A7K(String str) {
        3M.A08(!this.A03);
        return this.A06.A0E(str);
    }

    public final synchronized void AGw(Lx lx) {
        3M.A08(!this.A03);
        M4 m4 = (M4) 3M.A01(this.A06.A0C(lx.A04));
        m4.A07(lx.A02);
        this.A06.A0K(m4.A02);
        notifyAll();
    }

    public final synchronized void AHk(String str) {
        3M.A08(!this.A03);
        Iterator<Lx> it = A0I(str).iterator();
        while (it.hasNext()) {
            A0A(it.next());
        }
    }

    public final synchronized void AHl(Lx lx) {
        3M.A08(!this.A03);
        A0A(lx);
    }

    public final synchronized File AJN(String str, long lastTouchTimestamp, long j) throws Lk {
        M4 m4A0C;
        File file;
        3M.A08(!this.A03);
        A08();
        m4A0C = this.A06.A0C(str);
        3M.A01(m4A0C);
        3M.A08(m4A0C.A0B(lastTouchTimestamp, j));
        if (!this.A07.exists()) {
            A0F(this.A07);
            A06();
        }
        this.A04.AFM(this, str, lastTouchTimestamp, j);
        file = new File(this.A07, Integer.toString(this.A09.nextInt(10)));
        if (!file.exists()) {
            A0F(file);
        }
        return C0278iq.A05(file, m4A0C.A01, lastTouchTimestamp, System.currentTimeMillis());
    }

    public final synchronized Lx AJP(String str, long j, long j2, Ll ll) throws InterruptedException, Lk {
        Lx span;
        3M.A08(!this.A03);
        A08();
        while (true) {
            span = AJQ(str, j, j2, ll);
            if (span == null) {
                wait();
            }
        }
        return span;
    }

    public final synchronized C0278iq AJQ(String str, long j, long j2, Ll ll) throws Lk {
        3M.A08(!this.A03);
        A08();
        C0278iq c0278iqA03 = A03(str, j, j2);
        if (((Lx) c0278iqA03).A05) {
            C0278iq span = this.A06.A0C(str).A05(c0278iqA03, ((Lx) c0278iqA03).A00, false);
            A0E(c0278iqA03, span);
            return span;
        }
        if (this.A06.A0D(str).A0C(j, ((Lx) c0278iqA03).A01)) {
            return c0278iqA03;
        }
        return null;
    }
}
