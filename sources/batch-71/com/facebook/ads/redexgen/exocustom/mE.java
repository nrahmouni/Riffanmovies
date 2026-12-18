package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import android.os.Looper;
import com.facebook.ads.androidx.media3.common.DrmInitData;
import com.facebook.ads.redexgen.X.20;
import com.facebook.ads.redexgen.X.2h;
import com.facebook.ads.redexgen.X.3M;
import com.facebook.ads.redexgen.X.3X;
import com.facebook.ads.redexgen.X.44;
import com.facebook.ads.redexgen.X.4J;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.6N;
import com.facebook.ads.redexgen.X.9E;
import com.facebook.ads.redexgen.X.9G;
import com.facebook.ads.redexgen.X.9P;
import com.facebook.ads.redexgen.X.9T;
import com.facebook.ads.redexgen.X.9U;
import com.facebook.ads.redexgen.X.Cj;
import com.facebook.ads.redexgen.X.Cl;
import com.facebook.ads.redexgen.X.Cm;
import com.facebook.ads.redexgen.X.Cn;
import com.facebook.ads.redexgen.X.D2;
import com.facebook.ads.redexgen.X.EO;
import com.facebook.ads.redexgen.X.Gy;
import com.facebook.ads.redexgen.X.Gz;
import com.facebook.ads.redexgen.X.H1;
import com.facebook.ads.redexgen.X.or;
import com.facebook.video.heroplayer.p000exocustom.MetaExoPlayerCustomization;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class mE implements H1 {
    public static byte[] A0Y;
    public static String[] A0Z = {"85R60pw", "bhfqNyhgsMMcgxDZV18ZYvPWnAETveJ8", "tBTQ49uE8lCvjdowyQOxeOaVlddkkQsD", "cRYvTCVhA9B6pxggP4HMUODB0FrVm2He", "qWsUB7mYWdY8z", "PljQg4leV4XdGi9pMhsrxdm25IT3iHNc", "UH2NGYtrpmiPe", "fmnhpkR"};
    public int A00;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A08;

    @MetaExoPlayerCustomization("Added in D14652852 for LiveTrace")
    public Uri A0A;
    public or A0B;
    public or A0C;
    public or A0D;
    public 9G A0E;
    public Cn A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public final 9P A0T;
    public final 9U A0U;
    public final Cj A0V;
    public final Cl A0W = new Cl();
    public int A01 = 1000;
    public int[] A0P = new int[this.A01];
    public long[] A0Q = new long[this.A01];
    public long[] A0R = new long[this.A01];
    public int[] A0N = new int[this.A01];
    public int[] A0O = new int[this.A01];
    public Gz[] A0S = new Gz[this.A01];
    public final D2<Cm> A0X = new D2<>(new 3X() { // from class: com.facebook.ads.redexgen.X.mF
        public final void A31(Object obj) {
            ((Cm) obj).A01.AGr();
        }
    });
    public long A09 = Long.MIN_VALUE;
    public long A06 = Long.MIN_VALUE;
    public long A07 = Long.MIN_VALUE;
    public boolean A0L = true;
    public boolean A0M = true;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=13; index=13
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private synchronized int A03(6N r8, nY nYVar, boolean z, boolean z2, Cl cl) {
        nYVar.A04 = false;
        if (!A0K()) {
            if (!z2 && !this.A0G) {
                if (this.A0D == null || (!z && this.A0D == this.A0B)) {
                    return -3;
                }
                A0H((or) 3M.A01(this.A0D), r8);
                return -5;
            }
            nYVar.A02(4);
            return -4;
        }
        or orVar = ((Cm) this.A0X.A01(A0O())).A00;
        if (z || orVar != this.A0B) {
            A0H(orVar, r8);
            return -5;
        }
        int iA00 = A00(this.A03);
        if (!A0L(iA00)) {
            nYVar.A04 = true;
            return -3;
        }
        nYVar.A02(this.A0N[iA00]);
        nYVar.A01 = this.A0R[iA00];
        if (nYVar.A01 < this.A09) {
            nYVar.A00(Integer.MIN_VALUE);
        }
        cl.A00 = this.A0O[iA00];
        cl.A01 = this.A0Q[iA00];
        cl.A02 = this.A0S[iA00];
        return -4;
    }

    public static String A0C(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0Y, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A0Y = new byte[]{35, 74, 57, 70, 70, 61, 56, 61, 66, 59, -12, 73, 66, 57, 76, 68, 57, 55, 72, 57, 56, -12, 66, 67, 66, 1, 71, 77, 66, 55, -12, 71, 53, 65, 68, 64, 57, -12, 58, 67, 70, -12, 58, 67, 70, 65, 53, 72, 14, -12, -62, -48, -36, -33, -37, -44, -64, -28, -44, -28, -44};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=20; index=21
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private synchronized void A0G(long j, int i, long j2, int i2, Gz gz) {
        if (this.A02 > 0) {
            int iA00 = A00(this.A02 - 1);
            3M.A07(this.A0Q[iA00] + ((long) this.A0O[iA00]) <= j2);
        }
        this.A0G = (536870912 & i) != 0;
        this.A07 = Math.max(this.A07, j);
        int iA01 = A00(this.A02);
        this.A0R[iA01] = j;
        this.A0Q[iA01] = j2;
        this.A0O[iA01] = i2;
        this.A0N[iA01] = i;
        this.A0S[iA01] = gz;
        this.A0P[iA01] = this.A05;
        if (this.A0X.A06() || !((Cm) this.A0X.A00()).A00.equals(this.A0D)) {
            this.A0X.A05(A0P(), new Cm((or) 3M.A01(this.A0D), this.A0U != null ? this.A0U.AGJ(this.A0T, this.A0D) : 9T.A00, null));
        }
        this.A02++;
        if (this.A02 == this.A01) {
            int i3 = this.A01 + 1000;
            int[] iArr = new int[i3];
            long[] jArr = new long[i3];
            long[] jArr2 = new long[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            Gz[] gzArr = new Gz[i3];
            int i4 = this.A01 - this.A04;
            System.arraycopy(this.A0Q, this.A04, jArr, 0, i4);
            System.arraycopy(this.A0R, this.A04, jArr2, 0, i4);
            System.arraycopy(this.A0N, this.A04, iArr2, 0, i4);
            System.arraycopy(this.A0O, this.A04, iArr3, 0, i4);
            System.arraycopy(this.A0S, this.A04, gzArr, 0, i4);
            System.arraycopy(this.A0P, this.A04, iArr, 0, i4);
            int i5 = this.A04;
            System.arraycopy(this.A0Q, 0, jArr, i4, i5);
            System.arraycopy(this.A0R, 0, jArr2, i4, i5);
            System.arraycopy(this.A0N, 0, iArr2, i4, i5);
            System.arraycopy(this.A0O, 0, iArr3, i4, i5);
            System.arraycopy(this.A0S, 0, gzArr, i4, i5);
            System.arraycopy(this.A0P, 0, iArr, i4, i5);
            this.A0Q = jArr;
            this.A0R = jArr2;
            this.A0N = iArr2;
            this.A0O = iArr3;
            this.A0S = gzArr;
            this.A0P = iArr;
            this.A04 = 0;
            this.A01 = i3;
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=3; index=3
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final synchronized long A0S() {
        return this.A02 == 0 ? Long.MIN_VALUE : this.A0R[this.A04];
    }

    public final /* synthetic */ int AI5(20 r2, int i, boolean z) {
        return Gy.A00(this, r2, i, z);
    }

    public final /* synthetic */ void AI7(4J r1, int i) {
        Gy.A01(this, r1, i);
    }

    static {
        A0E();
    }

    public mE(EO eo, 9U r4, 9P r5) {
        this.A0U = r4;
        this.A0T = r5;
        this.A0V = new Cj(eo);
    }

    private int A00(int i) {
        int i2 = this.A04 + i;
        int relativeIndex = this.A01;
        if (i2 < relativeIndex) {
            return i2;
        }
        int relativeIndex2 = this.A01;
        return i2 - relativeIndex2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x001f */
    /* JADX WARN: Code duplicated, block: B:9:0x0016 */
    private int A01(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2 && this.A0R[i] <= j; i4++) {
            if (z) {
                int sampleCountToTarget = this.A0N[i];
                if ((sampleCountToTarget & 1) != 0) {
                    i3 = i4;
                    if (this.A0R[i] == j) {
                        break;
                    }
                }
            } else {
                i3 = i4;
                if (this.A0R[i] == j) {
                    break;
                    break;
                }
            }
            i++;
            int sampleCountToTarget2 = this.A01;
            if (i == sampleCountToTarget2) {
                i = 0;
            }
        }
        return i3;
    }

    private int A02(long j) {
        int i = this.A02;
        int count = this.A02;
        int iA00 = A00(count - 1);
        while (i > count && this.A0R[iA00] >= j) {
            i--;
            iA00--;
            if (iA00 == -1) {
                int i2 = this.A01;
                String[] strArr = A0Z;
                String str = strArr[5];
                String str2 = strArr[2];
                int relativeSampleIndex = str.charAt(3);
                int count2 = str2.charAt(3);
                if (relativeSampleIndex != count2) {
                    throw new RuntimeException();
                }
                A0Z[1] = "AmG8zl9kQR5zaFQB0ENdPerRnzM6g9Ua";
                iA00 = i2 - 1;
            }
        }
        return i;
    }

    private synchronized long A04() {
        if (this.A02 == 0) {
            return -1L;
        }
        return A06(this.A02);
    }

    private final synchronized long A05() {
        return Math.max(this.A06, A08(this.A03));
    }

    private long A06(int i) {
        this.A06 = Math.max(this.A06, A08(i));
        this.A02 -= i;
        this.A00 += i;
        this.A04 += i;
        if (this.A04 >= this.A01) {
            this.A04 -= this.A01;
        }
        this.A03 -= i;
        if (this.A03 < 0) {
            this.A03 = 0;
        }
        this.A0X.A04(this.A00);
        if (this.A02 == 0) {
            int relativeLastDiscardIndex = this.A04 == 0 ? this.A01 : this.A04;
            int i2 = relativeLastDiscardIndex - 1;
            long j = this.A0Q[i2];
            int relativeLastDiscardIndex2 = this.A0O[i2];
            return j + ((long) relativeLastDiscardIndex2);
        }
        return this.A0Q[this.A04];
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0043 */
    private long A07(int i) {
        boolean z;
        int iA0P = A0P() - i;
        boolean z2 = false;
        if (iA0P >= 0) {
            int i2 = this.A02;
            int discardCount = this.A03;
            if (iA0P <= i2 - discardCount) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        3M.A07(z);
        int discardCount2 = this.A02;
        this.A02 = discardCount2 - iA0P;
        long j = this.A06;
        int discardCount3 = this.A02;
        this.A07 = Math.max(j, A08(discardCount3));
        if (iA0P == 0) {
            boolean z3 = this.A0G;
            String[] strArr = A0Z;
            String str = strArr[0];
            String str2 = strArr[7];
            int length = str.length();
            int discardCount4 = str2.length();
            if (length != discardCount4) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0Z;
            strArr2[4] = "9q2py6RZjKVKU";
            strArr2[6] = "N5i42TN5jvK54";
            if (z3) {
                z2 = true;
            }
        }
        this.A0G = z2;
        this.A0X.A03(i);
        int discardCount5 = this.A02;
        if (discardCount5 != 0) {
            int discardCount6 = this.A02;
            int relativeLastWriteIndex = A00(discardCount6 - 1);
            long j2 = this.A0Q[relativeLastWriteIndex];
            int discardCount7 = this.A0O[relativeLastWriteIndex];
            return j2 + ((long) discardCount7);
        }
        return 0L;
    }

    private long A08(int i) {
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        long jMax = Long.MIN_VALUE;
        int iA00 = A00(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.A0R[iA00]);
            int i3 = this.A0N[iA00];
            if ((i3 & 1) != 0) {
                break;
            }
            iA00--;
            if (iA00 == -1) {
                iA00 = this.A01 - 1;
            }
        }
        return jMax;
    }

    private synchronized long A09(long j, boolean z, boolean z2) {
        if (this.A02 != 0 && j >= this.A0R[this.A04]) {
            int iA01 = A01(this.A04, (!z2 || this.A03 == this.A02) ? this.A02 : this.A03 + 1, j, z);
            if (iA01 == -1) {
                return -1L;
            }
            return A06(iA01);
        }
        return -1L;
    }

    private final or A0A(or orVar) {
        if (this.A08 != 0 && orVar.A0M != Long.MAX_VALUE) {
            return orVar.A07().A0s(orVar.A0M + this.A08).A14();
        }
        return orVar;
    }

    public static mE A0B(EO eo, 9U r4, 9P r5) {
        return new mE(eo, (9U) 3M.A01(r4), (9P) 3M.A01(r5));
    }

    private void A0D() {
        if (this.A0E != null) {
            this.A0E.AGs(this.A0T);
            this.A0E = null;
            this.A0B = null;
        }
    }

    private synchronized void A0F() {
        this.A03 = 0;
        this.A0V.A0B();
    }

    private void A0H(or orVar, 6N r6) {
        or orVarA08;
        boolean z = this.A0B == null;
        DrmInitData newDrmInitData = z ? null : this.A0B.A0O;
        this.A0B = orVar;
        DrmInitData oldDrmInitData = orVar.A0O;
        if (this.A0U != null) {
            orVarA08 = orVar.A08(this.A0U.A7O(orVar));
        } else {
            orVarA08 = orVar;
        }
        r6.A00 = orVarA08;
        r6.A01 = this.A0E;
        if (this.A0U == null) {
            return;
        }
        if (!z) {
            boolean zA1E = 4a.A1E(newDrmInitData, oldDrmInitData);
            String[] strArr = A0Z;
            if (strArr[5].charAt(3) != strArr[2].charAt(3)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0Z;
            strArr2[5] = "kvzQNhfSOapIkFZHH0bucpMR2mlOE4Ro";
            strArr2[2] = "pNWQqJuQrvmashmvXYzFnQ0x9nljUjVN";
            if (zA1E) {
                return;
            }
        }
        if (Looper.myLooper() == null) {
            return;
        }
        9G r2 = this.A0E;
        this.A0E = this.A0U.A34(this.A0T, orVar);
        r6.A01 = this.A0E;
        if (r2 != null) {
            r2.AGs(this.A0T);
        }
    }

    private final void A0J(boolean z) {
        this.A0V.A0A();
        this.A02 = 0;
        this.A00 = 0;
        this.A04 = 0;
        this.A03 = 0;
        this.A0M = true;
        this.A09 = Long.MIN_VALUE;
        this.A06 = Long.MIN_VALUE;
        this.A07 = Long.MIN_VALUE;
        this.A0G = false;
        this.A0X.A02();
        if (z) {
            this.A0C = null;
            this.A0D = null;
            this.A0L = true;
        }
    }

    private boolean A0K() {
        return this.A03 != this.A02;
    }

    private boolean A0L(int i) {
        return this.A0E == null || this.A0E.A92() == 4 || ((this.A0N[i] & 1073741824) == 0 && this.A0E.AGH());
    }

    private synchronized boolean A0M(long j) {
        boolean z = true;
        if (this.A02 == 0) {
            if (j <= this.A06) {
                z = false;
            }
            return z;
        }
        if (A05() >= j) {
            return false;
        }
        int iA02 = A02(j);
        int retainCount = this.A00;
        A07(retainCount + iA02);
        return true;
    }

    private synchronized boolean A0N(or orVar) {
        this.A0L = false;
        if (4a.A1E(orVar, this.A0D)) {
            return false;
        }
        if (!this.A0X.A06() && ((Cm) this.A0X.A00()).A00.equals(orVar)) {
            this.A0D = ((Cm) this.A0X.A00()).A00;
        } else {
            this.A0D = orVar;
        }
        this.A0J = 2h.A0G(this.A0D.A0W, this.A0D.A0R);
        this.A0H = false;
        return true;
    }

    public final int A0O() {
        return this.A00 + this.A03;
    }

    public final int A0P() {
        return this.A00 + this.A02;
    }

    public final synchronized int A0Q(long j, boolean z) {
        int iA00 = A00(this.A03);
        if (A0K() && j >= this.A0R[iA00]) {
            if (j > this.A07 && z) {
                int i = this.A02;
                int relativeReadIndex = this.A03;
                return i - relativeReadIndex;
            }
            int i2 = this.A02;
            int relativeReadIndex2 = this.A03;
            int offset = A01(iA00, i2 - relativeReadIndex2, j, true);
            if (offset == -1) {
                return 0;
            }
            return offset;
        }
        return 0;
    }

    public final int A0R(6N r12, nY nYVar, int i, boolean z) {
        int iA03 = A03(r12, nYVar, (i & 2) != 0, z, this.A0W);
        if (iA03 == -4 && !nYVar.A05()) {
            int result = i & 1;
            boolean z2 = result != 0;
            int result2 = i & 4;
            if (result2 == 0) {
                if (z2) {
                    this.A0V.A0E(nYVar, this.A0W);
                } else {
                    this.A0V.A0F(nYVar, this.A0W);
                }
            }
            if (!z2) {
                int result3 = this.A03;
                this.A03 = result3 + 1;
            }
        }
        return iA03;
    }

    public final synchronized long A0T() {
        return this.A07;
    }

    public final synchronized or A0U() {
        return this.A0L ? null : this.A0D;
    }

    public final void A0V() {
        this.A0V.A0C(A04());
    }

    public final void A0W() throws IOException {
        if (this.A0E == null || this.A0E.A92() != 1) {
        } else {
            throw ((9E) 3M.A01(this.A0E.A7s()));
        }
    }

    public final void A0X() {
        A0V();
        A0D();
    }

    public final void A0Y() {
        A0J(true);
        A0D();
    }

    public final void A0Z() {
        A0J(false);
    }

    public final synchronized void A0a(int i) {
        3M.A07(i >= 0 && this.A03 + i <= this.A02);
        this.A03 += i;
    }

    public final void A0b(long j) {
        this.A09 = j;
    }

    public final void A0c(long j, boolean z, boolean z2) {
        this.A0V.A0C(A09(j, z, z2));
    }

    public final void A0d(Cn cn) {
        this.A0F = cn;
    }

    public final synchronized boolean A0e() {
        return this.A0G;
    }

    public final synchronized boolean A0f(long j, boolean z) {
        A0F();
        int iA00 = A00(this.A03);
        if (!A0K() || j < this.A0R[iA00] || (j > this.A07 && !z)) {
            return false;
        }
        int i = this.A02;
        int relativeReadIndex = this.A03;
        int offset = A01(iA00, i - relativeReadIndex, j, true);
        if (offset == -1) {
            return false;
        }
        this.A09 = j;
        int relativeReadIndex2 = this.A03;
        this.A03 = relativeReadIndex2 + offset;
        return true;
    }

    public final synchronized boolean A0g(boolean z) {
        boolean z2 = true;
        if (!A0K()) {
            if (!z && !this.A0G && (this.A0D == null || this.A0D == this.A0B)) {
                z2 = false;
            }
            return z2;
        }
        if (((Cm) this.A0X.A01(A0O())).A00 != this.A0B) {
            return true;
        }
        return A0L(A00(this.A03));
    }

    public final void A6W(or orVar) {
        or orVarA0A = A0A(orVar);
        this.A0K = false;
        this.A0C = orVar;
        boolean upstreamFormatChanged = A0N(orVarA0A);
        if (this.A0F != null && upstreamFormatChanged) {
            this.A0F.AFb(orVarA0A);
        }
    }

    public final int AI6(20 r2, int i, boolean z, int i2) throws IOException {
        return this.A0V.A08(r2, i, z);
    }

    public final void AI8(4J r2, int i, int i2) {
        this.A0V.A0D(r2, i);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ad */
    public final void AIA(long j, int i, int i2, int flags, Gz gz) {
        long jA09;
        int i3 = i;
        if (this.A0K) {
            A6W((or) 3M.A02(this.A0C));
        }
        boolean z = (i3 & 1) != 0;
        if (this.A0M) {
            if (!z) {
                return;
            } else {
                this.A0M = false;
            }
        }
        long j2 = j + this.A08;
        if (this.A0J) {
            if (j2 < this.A09) {
                return;
            }
            if ((i3 & 1) == 0) {
                if (!this.A0H) {
                    44.A07(A0C(50, 11, 13), A0C(0, 50, 114) + this.A0D);
                    this.A0H = true;
                }
                i3 |= 1;
            }
        }
        if (this.A0I) {
            if (!z) {
                return;
            }
            boolean zA0M = A0M(j2);
            String[] strArr = A0Z;
            String str = strArr[0];
            String str2 = strArr[7];
            int length = str.length();
            int flags2 = str2.length();
            if (length == flags2) {
                A0Z[3] = "Q9ljdKDjpshc47nqlMYBFO0YDotnOqX8";
                if (!zA0M) {
                    return;
                }
                this.A0I = false;
                jA09 = this.A0V.A09();
                if (A0Z[1].charAt(24) == 'n') {
                    A0Z[3] = "281h4YOhy96mUgaRFHojQOWi7hgLUzVm";
                    A0G(j2, i3, (jA09 - ((long) i2)) - ((long) flags), i2, gz);
                    return;
                }
            }
        } else {
            jA09 = this.A0V.A09();
            if (A0Z[1].charAt(24) == 'n') {
                A0Z[3] = "281h4YOhy96mUgaRFHojQOWi7hgLUzVm";
                A0G(j2, i3, (jA09 - ((long) i2)) - ((long) flags), i2, gz);
                return;
            }
        }
        throw new RuntimeException();
    }

    @MetaExoPlayerCustomization("Added in D14652852 for LiveTrace")
    public final void AJu(Uri uri) {
        this.A0A = uri;
    }
}
