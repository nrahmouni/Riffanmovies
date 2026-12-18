package com.facebook.video.heroplayer.exocustom;

import android.net.Uri;
import android.os.Handler;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.facebook.ads.redexgen.X.i2;
import com.facebook.ads.redexgen.X.i5;
import com.facebook.ads.redexgen.X.lc;
import com.facebook.ads.redexgen.X.lj;
import com.facebook.ads.redexgen.X.mA;
import com.facebook.ads.redexgen.X.mE;
import com.facebook.ads.redexgen.X.mJ;
import com.facebook.ads.redexgen.X.mK;
import com.facebook.ads.redexgen.X.mM;
import com.facebook.ads.redexgen.X.mN;
import com.facebook.ads.redexgen.X.nY;
import com.facebook.ads.redexgen.X.nl;
import com.facebook.ads.redexgen.X.oH;
import com.facebook.ads.redexgen.X.or;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9A, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C9A implements mM, GY, InterfaceC0351Eg<mK>, InterfaceC0355Ek, InterfaceC0306Cn {
    public static byte[] A0e;
    public static String[] A0f = {"o2fAJH6DTExx5HfWJCXs", "", "TsjJo55j6Kq128TfeQrvBtnORCvXohBg", "QpymssT", "p1Azi7mByqrjPk9ZTQVOCdIp8WANOiZ", "P8K3es9juVbjT7QsA9zjw4fZ7CWDxkC3", "f2TCNbDOQ", "8xae32DDfRwM"};
    public static final or A0g;
    public static final Map<String, String> A0h;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public mN A06;
    public C0301Ci A07;
    public InterfaceC0419Gw A08;
    public IcyHeaders A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public C0300Ch[] A0K;
    public mE[] A0L;
    public final long A0M;
    public final Uri A0N;
    public final Handler A0O;
    public final C3W A0P;
    public final nl A0Q;
    public final C9P A0R;
    public final C9U A0S;
    public final CW A0T;
    public final InterfaceC0294Cb A0U;
    public final InterfaceC0299Cg A0V;
    public final EO A0W;
    public final InterfaceC0348Ed A0X;
    public final lc A0Y;
    public final Runnable A0Z;
    public final Runnable A0a;
    public final String A0b;
    public final boolean A0c;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"})
    public final boolean A0d;

    public static String A0B(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0e, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0I() {
        A0e = new byte[]{-76, -81, -55, -33, -109, -77, -53, -38, -57, -86, -57, -38, -57, -29, 6, -8, -5, -4, 9, -47, -25, 9, 6, -2, 9, -4, 10, 10, 0, 13, -4, -28, -4, -5, 0, -8, -25, -4, 9, 0, 6, -5, -62, -27, -41, -38, -33, -28, -35, -106, -36, -33, -28, -33, -23, -34, -37, -38, -106, -40, -37, -36, -27, -24, -37, -106, -26, -24, -37, -26, -41, -24, -41, -22, -33, -27, -28, -106, -33, -23, -106, -39, -27, -29, -26, -30, -37, -22, -37, -92, -49, -14, -28, -25, -20, -15, -22, -93, -23, -20, -15, -20, -10, -21, -24, -25, -93, -27, -24, -23, -14, -11, -24, -93, -13, -11, -24, -13, -28, -11, -28, -9, -20, -14, -15, -93, -20, -10, -93, -26, -14, -16, -13, -17, -24, -9, -24, -79, -93, -40, -43, -52, -67, -93, -12, 3, 3, -1, -4, -10, -12, 7, -4, 2, 1, -62, 11, -64, -4, -10, 12, -6, -12, 10, 47, 54, 45, 45};
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044 */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=21; index=21
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final long AIP(lj[] ljVarArr, boolean[] zArr, InterfaceC0310Cr[] interfaceC0310CrArr, boolean[] zArr2, long j) {
        long jAIO = j;
        A0E();
        mA mAVar = this.A07.A00;
        boolean[] zArr3 = this.A07.A01;
        int i = this.A01;
        int i2 = 0;
        while (true) {
            int i3 = 0;
            if (i2 >= ljVarArr.length) {
                boolean z = !this.A0J ? jAIO == 0 : i != 0;
                for (int i4 = 0; i4 < ljVarArr.length; i4++) {
                    InterfaceC0310Cr interfaceC0310Cr = interfaceC0310CrArr[i4];
                    if (A0f[0].length() != 20) {
                        break;
                    }
                    String[] strArr = A0f;
                    strArr[6] = "NEStfGRt7";
                    strArr[7] = "7J9sRP18njyY";
                    if (interfaceC0310Cr == null && ljVarArr[i4] != null) {
                        lj ljVar = ljVarArr[i4];
                        C3M.A08(ljVar.length() == 1);
                        C3M.A08(ljVar.A89(0) == 0);
                        int iA04 = mAVar.A04(ljVar.A9D());
                        C3M.A08(!zArr3[iA04]);
                        this.A01++;
                        zArr3[iA04] = true;
                        interfaceC0310CrArr[i4] = new mJ(this, iA04);
                        zArr2[i4] = true;
                        if (!z) {
                            mE mEVar = this.A0L[iA04];
                            z = (mEVar.A0f(jAIO, true) || mEVar.A0O() == 0) ? false : true;
                        }
                    }
                }
                if (this.A01 == 0) {
                    this.A0F = false;
                    this.A0E = false;
                    if (this.A0Y.A0E()) {
                        mE[] mEVarArr = this.A0L;
                        int length = mEVarArr.length;
                        while (i3 < length) {
                            mEVarArr[i3].A0V();
                            i3++;
                        }
                        this.A0Y.A09();
                    } else {
                        mE[] mEVarArr2 = this.A0L;
                        int length2 = mEVarArr2.length;
                        while (i3 < length2) {
                            mEVarArr2[i3].A0Z();
                            i3++;
                        }
                    }
                } else if (z) {
                    jAIO = AIO(jAIO, false);
                    for (int i5 = 0; i5 < interfaceC0310CrArr.length; i5++) {
                        if (interfaceC0310CrArr[i5] != null) {
                            zArr2[i5] = true;
                        }
                    }
                }
                this.A0J = true;
                return jAIO;
            }
            if (interfaceC0310CrArr[i2] != null) {
                if (ljVarArr[i2] != null) {
                    boolean z2 = zArr[i2];
                    String[] strArr2 = A0f;
                    if (strArr2[2].charAt(7) != strArr2[5].charAt(7)) {
                        break;
                    }
                    A0f[0] = "eW7kSByjGiBvUls6sdXN";
                    if (!z2) {
                        int iA00 = mJ.A00((mJ) interfaceC0310CrArr[i2]);
                        C3M.A08(zArr3[iA00]);
                        this.A01--;
                        zArr3[iA00] = false;
                        interfaceC0310CrArr[i2] = null;
                    }
                } else {
                    int iA01 = mJ.A00((mJ) interfaceC0310CrArr[i2]);
                    C3M.A08(zArr3[iA01]);
                    this.A01--;
                    zArr3[iA01] = false;
                    interfaceC0310CrArr[i2] = null;
                }
            }
            i2++;
        }
        throw new RuntimeException();
    }

    static {
        A0I();
        A0h = A0D();
        A0g = new C2D().A0y(A0B(161, 3, 77)).A11(A0B(144, 17, 79)).A14();
    }

    public C9A(Uri uri, nl nlVar, InterfaceC0294Cb interfaceC0294Cb, C9U c9u, C9P c9p, InterfaceC0348Ed interfaceC0348Ed, CW cw, InterfaceC0299Cg interfaceC0299Cg, EO eo, String str, int i, InterfaceExecutorC0370Ez interfaceExecutorC0370Ez) {
        lc lcVar;
        this.A0N = uri;
        this.A0Q = nlVar;
        this.A0S = c9u;
        this.A0R = c9p;
        this.A0X = interfaceC0348Ed;
        this.A0T = cw;
        this.A0V = interfaceC0299Cg;
        this.A0W = eo;
        this.A0b = str;
        this.A0M = i;
        if (interfaceExecutorC0370Ez != null) {
            lcVar = new lc(interfaceExecutorC0370Ez);
        } else {
            lcVar = new lc(A0B(13, 29, 83));
        }
        this.A0Y = lcVar;
        this.A0U = interfaceC0294Cb;
        this.A0P = new C3W();
        this.A0Z = new Runnable() { // from class: com.facebook.ads.redexgen.X.Ce
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0F();
            }
        };
        this.A0a = new Runnable() { // from class: com.facebook.ads.redexgen.X.Cf
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0b();
            }
        };
        this.A0O = AbstractC01014a.A0Y();
        this.A0K = new C0300Ch[0];
        this.A0L = new mE[0];
        this.A05 = -9223372036854775807L;
        this.A03 = -9223372036854775807L;
        this.A00 = 1;
        this.A0d = i5.A03(i2.A0d) || i5.A03(i2.A0e) || i5.A03(i2.A1f);
        this.A0c = i5.A03(i2.A0g);
    }

    private int A00() {
        int i = 0;
        for (mE mEVar : this.A0L) {
            int extractedSamplesCount = mEVar.A0P();
            i += extractedSamplesCount;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0036 */
    public long A03(boolean z) {
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.A0L.length; i++) {
            if (z) {
                jMax = Math.max(jMax, this.A0L[i].A0T());
            } else {
                Object objA01 = C3M.A01(this.A07);
                String[] strArr = A0f;
                if (strArr[6].length() == strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0f;
                strArr2[6] = "FDopTuaFs";
                strArr2[7] = "ze95XzERDUjm";
                if (((C0301Ci) objA01).A01[i]) {
                    jMax = Math.max(jMax, this.A0L[i].A0T());
                }
            }
        }
        return jMax;
    }

    private mE A06(C0300Ch c0300Ch) {
        int length = this.A0L.length;
        for (int i = 0; i < length; i++) {
            if (c0300Ch.equals(this.A0K[i])) {
                return this.A0L[i];
            }
        }
        mE mEVarA0B = mE.A0B(this.A0W, this.A0S, this.A0R);
        mEVarA0B.A0d(this);
        int trackCount = length + 1;
        C0300Ch[] c0300ChArr = (C0300Ch[]) Arrays.copyOf(this.A0K, trackCount);
        c0300ChArr[length] = c0300Ch;
        this.A0K = (C0300Ch[]) AbstractC01014a.A1H(c0300ChArr);
        int trackCount2 = length + 1;
        mE[] mEVarArr = (mE[]) Arrays.copyOf(this.A0L, trackCount2);
        mEVarArr[length] = mEVarA0B;
        this.A0L = (mE[]) AbstractC01014a.A1H(mEVarArr);
        return mEVarA0B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0351Eg
    /* JADX INFO: renamed from: A07, reason: from bridge method before code generation */
    public final C0352Eh AE0(mK mKVar, long j, long j2, IOException iOException, int i) {
        C0352Eh c0352EhA01;
        C02199b c02199bA03 = mK.A03(mKVar);
        CE ce = new CE(mK.A00(mKVar), mK.A02(mKVar), c02199bA03.A01(), c02199bA03.A02(), j, j2, c02199bA03.A00());
        long jA8m = this.A0X.A8m(new C0347Ec(ce, new CG(1, -1, null, 0, null, AbstractC01014a.A0P(mK.A01(mKVar)), AbstractC01014a.A0P(this.A03)), iOException, i));
        if (jA8m == -9223372036854775807L) {
            c0352EhA01 = lc.A06;
        } else {
            int iA00 = A00();
            boolean z = iA00 > this.A02;
            if (A0U(mKVar, iA00)) {
                c0352EhA01 = lc.A01(z, jA8m);
            } else {
                c0352EhA01 = lc.A05;
            }
        }
        this.A0T.A07(ce, 1, -1, null, 0, null, mK.A01(mKVar), this.A03, iOException, !c0352EhA01.A02());
        return c0352EhA01;
    }

    public static Map<String, String> A0D() {
        HashMap map = new HashMap();
        map.put(A0B(1, 12, 34), A0B(0, 1, 63));
        Map<String, String> headers = Collections.unmodifiableMap(map);
        return headers;
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    private void A0E() {
        C3M.A08(this.A0G);
        C3M.A01(this.A07);
        C3M.A01(this.A08);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F() {
        Metadata metadataA05;
        if (this.A0H || this.A0G) {
            return;
        }
        boolean z = this.A0I;
        String[] strArr = A0f;
        if (strArr[1].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0f;
        strArr2[2] = "grMxxjGjFdBhxw9MDZtvFg4OZy35nlzN";
        strArr2[5] = "E38rNlujzeckGRbn7d7aukKxtTtuF9Uw";
        if (!z || this.A08 == null) {
            return;
        }
        for (mE mEVar : this.A0L) {
            if (mEVar.A0U() == null) {
                return;
            }
        }
        this.A0P.A02();
        int length = this.A0L.length;
        oH[] oHVarArr = new oH[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            or orVarA14 = (or) C3M.A01(this.A0L[i].A0U());
            String str = orVarA14.A0W;
            boolean zA0C = AbstractC00562h.A0C(str);
            boolean z2 = zA0C || AbstractC00562h.A0F(str);
            zArr[i] = z2;
            this.A0A |= z2;
            IcyHeaders icyHeaders = this.A09;
            if (icyHeaders != null) {
                if (zA0C || this.A0K[i].A01) {
                    Metadata metadata = orVarA14.A0P;
                    if (metadata == null) {
                        metadataA05 = new Metadata(icyHeaders);
                    } else {
                        metadataA05 = metadata.A05(icyHeaders);
                    }
                    C2D c2dA0v = orVarA14.A07().A0v(metadataA05);
                    if (A0f[0].length() != 20) {
                        throw new RuntimeException();
                    }
                    String[] strArr3 = A0f;
                    strArr3[2] = "WsODqr3j7Qd6qKAaI5Z8JETVOkriGcMH";
                    strArr3[5] = "rCf1buyjz0YjJBdswvkAeWhqIr4TjJn3";
                    orVarA14 = c2dA0v.A14();
                }
                if (zA0C) {
                    int trackCount = orVarA14.A04;
                    if (trackCount == -1) {
                        int trackCount2 = orVarA14.A0D;
                        if (trackCount2 == -1) {
                            int trackCount3 = icyHeaders.A00;
                            if (trackCount3 != -1) {
                                C2D c2dA07 = orVarA14.A07();
                                int trackCount4 = icyHeaders.A00;
                                orVarA14 = c2dA07.A0a(trackCount4).A14();
                            }
                        }
                    }
                }
            }
            oHVarArr[i] = new oH(new or[]{orVarA14});
        }
        this.A07 = new C0301Ci(new mA(oHVarArr), zArr);
        this.A0G = true;
        ((mN) C3M.A01(this.A06)).AEk(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G() {
        this.A0O.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Cd
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0c();
            }
        });
    }

    private void A0H() {
        mK mKVar = new mK(this, this.A0N, this.A0Q, this.A0U, this, this.A0P);
        if (this.A0G) {
            C3M.A08(A0S());
            if (this.A03 != -9223372036854775807L && this.A05 >= this.A03) {
                this.A0D = true;
                this.A05 = -9223372036854775807L;
                return;
            }
            mK.A05(mKVar, ((InterfaceC0419Gw) C3M.A01(this.A08)).A8t(this.A05).A00.A00, this.A05);
            for (mE mEVar : this.A0L) {
                mEVar.A0b(this.A05);
            }
            this.A05 = -9223372036854775807L;
        }
        this.A02 = A00();
        this.A0T.A06(new CE(mK.A00(mKVar), mK.A02(mKVar), this.A0Y.A08(mKVar, this, this.A0X.A8R(this.A00))), 1, -1, null, 0, null, mK.A01(mKVar), this.A03, 0);
    }

    private final void A0J() throws IOException {
        this.A0Y.A0B(this.A0X.A8R(this.A00));
    }

    private void A0K(int i) {
        A0E();
        boolean[] zArr = this.A07.A03;
        if (!zArr[i]) {
            or orVarA08 = this.A07.A00.A05(i).A08(0);
            this.A0T.A03(AbstractC00562h.A01(orVarA08.A0W), orVarA08, 0, null, this.A04);
            zArr[i] = true;
        }
    }

    private void A0L(int i) {
        A0E();
        boolean[] zArr = this.A07.A02;
        if (this.A0F && zArr[i]) {
            if (this.A0L[i].A0g(false)) {
                return;
            }
            this.A05 = 0L;
            this.A0F = false;
            this.A0E = true;
            this.A04 = 0L;
            this.A02 = 0;
            for (mE mEVar : this.A0L) {
                mEVar.A0Z();
            }
            ((mN) C3M.A01(this.A06)).ACs(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0351Eg
    /* JADX INFO: renamed from: A0M, reason: from bridge method before code generation */
    public final void ADz(mK mKVar, long j, long j2) {
        long largestQueuedTimestampUs;
        if (this.A03 == -9223372036854775807L && this.A08 != null) {
            boolean zAAa = this.A08.AAa();
            long jA03 = A03(true);
            String[] strArr = A0f;
            if (strArr[1].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0f;
            strArr2[6] = "VBgm4XD5c";
            strArr2[7] = "eM9hzsMViOdm";
            if (jA03 == Long.MIN_VALUE) {
                largestQueuedTimestampUs = 0;
            } else {
                largestQueuedTimestampUs = 10000 + jA03;
            }
            this.A03 = largestQueuedTimestampUs;
            this.A0V.AFH(this.A03, zAAa, this.A0C);
        }
        C02199b c02199bA03 = mK.A03(mKVar);
        this.A0T.A08(new CE(mK.A00(mKVar), mK.A02(mKVar), c02199bA03.A01(), c02199bA03.A02(), j, j2, c02199bA03.A00()), 1, -1, null, 0, null, mK.A01(mKVar), this.A03, mKVar, null);
        this.A0D = true;
        ((mN) C3M.A01(this.A06)).ACs(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0351Eg
    /* JADX INFO: renamed from: A0N, reason: from bridge method before code generation */
    public final void AE3(mK mKVar, long j, long j2, int i) {
        CE ce;
        C02199b dataSource = mK.A03(mKVar);
        if (i == 0) {
            ce = new CE(mK.A00(mKVar), mK.A02(mKVar), j);
        } else {
            ce = new CE(mK.A00(mKVar), mK.A02(mKVar), dataSource.A01(), dataSource.A02(), j, j2, dataSource.A00());
        }
        this.A0T.A06(ce, 1, -1, null, 0, null, mK.A01(mKVar), this.A03, i);
        String[] strArr = A0f;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0f;
        strArr2[6] = "RSQzFltms";
        strArr2[7] = "MablvJN0SXK9";
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0351Eg
    /* JADX INFO: renamed from: A0O, reason: from bridge method before code generation */
    public final void ADx(mK mKVar, long j, long j2, boolean z) {
        C02199b dataSource = mK.A03(mKVar);
        this.A0T.A05(new CE(mK.A00(mKVar), mK.A02(mKVar), dataSource.A01(), dataSource.A02(), j, j2, dataSource.A00()), 1, -1, null, 0, null, mK.A01(mKVar), this.A03);
        if (!z) {
            for (mE mEVar : this.A0L) {
                mEVar.A0Z();
            }
            if (this.A01 > 0) {
                ((mN) C3M.A01(this.A06)).ACs(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0R, reason: merged with bridge method [inline-methods] */
    public void A0e(InterfaceC0419Gw interfaceC0419Gw) {
        this.A08 = interfaceC0419Gw;
        this.A03 = interfaceC0419Gw.A7l();
        this.A0C = !this.A0B && interfaceC0419Gw.A7l() == -9223372036854775807L;
        this.A00 = this.A0C ? 7 : 1;
        this.A0V.AFH(this.A03, interfaceC0419Gw.AAa(), this.A0C);
        if (!this.A0G) {
            A0F();
        }
    }

    private boolean A0S() {
        return this.A05 != -9223372036854775807L;
    }

    private boolean A0T() {
        return this.A0E || A0S();
    }

    private boolean A0U(mK mKVar, int i) {
        if (this.A0B || (this.A08 != null && this.A08.A7l() != -9223372036854775807L)) {
            this.A02 = i;
            return true;
        }
        if (this.A0G && !A0T()) {
            this.A0F = true;
            return false;
        }
        this.A0E = this.A0G;
        this.A04 = 0L;
        this.A02 = 0;
        for (mE mEVar : this.A0L) {
            mEVar.A0Z();
        }
        mK.A05(mKVar, 0L, 0L);
        return true;
    }

    private boolean A0V(boolean[] zArr, long j) {
        int length = this.A0L.length;
        for (int i = 0; i < length; i++) {
            if (!this.A0L[i].A0f(j, false) && (zArr[i] || !this.A0A)) {
                return false;
            }
        }
        return true;
    }

    public final int A0X(int i, long j) {
        if (A0T()) {
            return 0;
        }
        A0K(i);
        mE mEVar = this.A0L[i];
        int iA0Q = mEVar.A0Q(j, this.A0D);
        mEVar.A0a(iA0Q);
        if (iA0Q == 0) {
            A0L(i);
        }
        return iA0Q;
    }

    public final int A0Y(int i, C6N c6n, nY nYVar, int i2) {
        if (A0T()) {
            return -3;
        }
        A0K(i);
        int result = this.A0L[i].A0R(c6n, nYVar, i2, this.A0D);
        if (result == -3) {
            A0L(i);
        }
        return result;
    }

    public final H1 A0Z() {
        return A06(new C0300Ch(0, true));
    }

    public final void A0a() {
        if (this.A0G) {
            for (mE mEVar : this.A0L) {
                mEVar.A0X();
            }
        }
        this.A0Y.A0C(this);
        this.A0O.removeCallbacksAndMessages(null);
        this.A06 = null;
        this.A0H = true;
    }

    public final /* synthetic */ void A0b() {
        if (!this.A0H) {
            ((mN) C3M.A01(this.A06)).ACs(this);
        }
    }

    public final /* synthetic */ void A0c() {
        this.A0B = true;
    }

    public final void A0d(int i) throws IOException {
        this.A0L[i].A0W();
        A0J();
    }

    public final boolean A0f(int i) {
        return !A0T() && this.A0L[i].A0g(this.A0D);
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0314Cv
    @MetaExoPlayerCustomization("Added in D19760981 for cancel request")
    public final void A4k(long j) {
    }

    public final boolean A54(long j) {
        if (this.A0D || this.A0Y.A0D() || this.A0F) {
            return false;
        }
        if (this.A0G && this.A01 == 0) {
            return false;
        }
        boolean zA04 = this.A0P.A04();
        boolean continuedLoading = this.A0Y.A0E();
        if (!continuedLoading) {
            A0H();
            return true;
        }
        return zA04;
    }

    public final void A5s(long j, boolean z) {
        A0E();
        if (A0S()) {
            return;
        }
        boolean[] zArr = this.A07.A01;
        int length = this.A0L.length;
        for (int i = 0; i < length; i++) {
            mE[] mEVarArr = this.A0L;
            String[] strArr = A0f;
            String str = strArr[6];
            String str2 = strArr[7];
            int trackCount = str.length();
            if (trackCount == str2.length()) {
                throw new RuntimeException();
            }
            A0f[0] = "xFMIvf7swbs88yH1ASsn";
            mEVarArr[i].A0c(j, z, zArr[i]);
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.GY
    public final void A6G() {
        this.A0I = true;
        this.A0O.post(this.A0Z);
    }

    public final long A6j(long j, C7I c7i) {
        A0E();
        if (!this.A08.AAa()) {
            return 0L;
        }
        C0418Gv c0418GvA8t = this.A08.A8t(j);
        long j2 = c0418GvA8t.A00.A01;
        String[] strArr = A0f;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0f;
        strArr2[2] = "A6SKS5Ejxr3dBguC5asmpR7Eo1U8ekaX";
        strArr2[5] = "H67kjT3j1V6FB1MougrbLEHHMAKkStlF";
        return c7i.A00(j, j2, c0418GvA8t.A01.A01);
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0314Cv
    @MetaExoPlayerCustomization(type = {"NEW_METHOD"}, value = "Added in D9949576 for unstall buffer")
    public final long A6y(long j) {
        if (this.A0d && !this.A0G) {
            return 0L;
        }
        if (this.A0D) {
            return this.A03 - j;
        }
        return A70() - j;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0080 */
    /* JADX WARN: Code duplicated, block: B:29:0x0094 */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad */
    public final long A70() {
        mE[] mEVarArr;
        int length;
        int trackCount;
        A0E();
        if (this.A0D || this.A01 == 0) {
            return Long.MIN_VALUE;
        }
        boolean zA0S = A0S();
        String[] strArr = A0f;
        if (strArr[1].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        A0f[0] = "YocKG9EsUqAPXBELOuFE";
        if (zA0S) {
            return this.A05;
        }
        long jA03 = Long.MAX_VALUE;
        if (this.A0A) {
            int length2 = this.A0L.length;
            for (int i = 0; i < length2; i++) {
                if (this.A07.A02[i]) {
                    C0301Ci c0301Ci = this.A07;
                    if (A0f[3].length() == 29) {
                        throw new RuntimeException();
                    }
                    A0f[0] = "CWn0xvSWDOv6yRiyH00v";
                    if (c0301Ci.A01[i]) {
                        mE[] mEVarArr2 = this.A0L;
                        String[] strArr2 = A0f;
                        String str = strArr2[2];
                        String str2 = strArr2[5];
                        int iCharAt = str.charAt(7);
                        int trackCount2 = str2.charAt(7);
                        if (iCharAt != trackCount2) {
                            if (!mEVarArr2[i].A0e()) {
                                mEVarArr = this.A0L;
                                String[] strArr3 = A0f;
                                String str3 = strArr3[6];
                                String str4 = strArr3[7];
                                length = str3.length();
                                trackCount = str4.length();
                                if (length != trackCount) {
                                    String[] strArr4 = A0f;
                                    strArr4[2] = "XlyJfiuja8URoHVDmmAk9tswNdXWeReZ";
                                    strArr4[5] = "M3k0l25jfFhaASrq1DtlqcrTUVRM508s";
                                    jA03 = Math.min(jA03, mEVarArr[i].A0T());
                                } else {
                                    jA03 = Math.min(jA03, mEVarArr[i].A0T());
                                }
                            }
                        } else {
                            String[] strArr5 = A0f;
                            strArr5[6] = "r97slta5r";
                            strArr5[7] = "NJT5wUbHJHvk";
                            if (!mEVarArr2[i].A0e()) {
                                mEVarArr = this.A0L;
                                String[] strArr6 = A0f;
                                String str5 = strArr6[6];
                                String str6 = strArr6[7];
                                length = str5.length();
                                trackCount = str6.length();
                                if (length != trackCount) {
                                    String[] strArr7 = A0f;
                                    strArr7[2] = "XlyJfiuja8URoHVDmmAk9tswNdXWeReZ";
                                    strArr7[5] = "M3k0l25jfFhaASrq1DtlqcrTUVRM508s";
                                    jA03 = Math.min(jA03, mEVarArr[i].A0T());
                                } else {
                                    jA03 = Math.min(jA03, mEVarArr[i].A0T());
                                }
                            }
                        }
                    }
                }
            }
        }
        if (jA03 == Long.MAX_VALUE) {
            jA03 = A03(false);
        }
        if (jA03 == Long.MIN_VALUE) {
            return this.A04;
        }
        return jA03;
    }

    public final long A8T() {
        return A70();
    }

    public final mA A9E() {
        A0E();
        return this.A07.A00;
    }

    public final void ABt() throws IOException {
        A0J();
        if (this.A0D && !this.A0G) {
            if (this.A0c) {
                throw C00572i.A01(A0B(90, 54, 63) + (this.A0N != null ? this.A0N.toString() : A0B(164, 4, 125)), null);
            }
            throw C00572i.A01(A0B(42, 48, 50), null);
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0355Ek
    public final void AE4() {
        for (mE mEVar : this.A0L) {
            mEVar.A0Y();
        }
        this.A0U.AGr();
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0306Cn
    public final void AFb(or orVar) {
        this.A0O.post(this.A0Z);
    }

    public final void AGL(mN mNVar, long j) {
        this.A06 = mNVar;
        this.A0P.A04();
        A0H();
    }

    public final long AGg() {
        if (!this.A0E) {
            return -9223372036854775807L;
        }
        boolean z = this.A0D;
        if (A0f[0].length() == 20) {
            String[] strArr = A0f;
            strArr[1] = "";
            strArr[4] = "OLDtf0M6xpFiQAaUF2mFzXoKXa03XjZ";
            if (z || A00() > this.A02) {
                this.A0E = false;
                long j = this.A04;
                if (A0f[0].length() == 20) {
                    String[] strArr2 = A0f;
                    strArr2[6] = "30bUCuPdV";
                    strArr2[7] = "qvk1tPvPLdJz";
                    return j;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        throw new RuntimeException();
    }

    public final void AGm(long j) {
    }

    @Override // com.facebook.video.heroplayer.exocustom.GY
    public final void AIN(final InterfaceC0419Gw interfaceC0419Gw) {
        this.A0O.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Cc
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0e(interfaceC0419Gw);
            }
        });
    }

    public final long AIO(@MetaExoPlayerCustomization long j, boolean z) {
        A0E();
        boolean[] zArr = this.A07.A02;
        if (!this.A08.AAa()) {
            j = 0;
        }
        int i = 0;
        this.A0E = false;
        this.A04 = j;
        if (A0S()) {
            this.A05 = j;
            return j;
        }
        if (this.A00 != 7 && A0V(zArr, j)) {
            return j;
        }
        this.A0F = false;
        this.A05 = j;
        this.A0D = false;
        if (this.A0Y.A0E()) {
            mE[] mEVarArr = this.A0L;
            int length = mEVarArr.length;
            while (i < length) {
                mEVarArr[i].A0V();
                String[] strArr = A0f;
                if (strArr[6].length() == strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0f;
                strArr2[2] = "OrOS7Vhjp4VBbz175mMxq2SuFvjpl5bQ";
                strArr2[5] = "EAKZg7yj0ctHJiN4FHg90oFZJxg2ecfG";
                i++;
            }
            this.A0Y.A09();
            return j;
        }
        this.A0Y.A0A();
        mE[] mEVarArr2 = this.A0L;
        int length2 = mEVarArr2.length;
        while (i < length2) {
            mEVarArr2[i].A0Z();
            String[] strArr3 = A0f;
            if (strArr3[2].charAt(7) != strArr3[5].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0f;
            strArr4[6] = "p5drqiHAR";
            strArr4[7] = "h8TdfbRbJweW";
            i++;
        }
        return j;
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0314Cv
    @MetaExoPlayerCustomization("Added in D19875605 for error load during pause")
    public final void AIs(boolean z) {
    }

    @Override // com.facebook.video.heroplayer.exocustom.GY
    public final H1 AJh(int i, int i2) {
        return A06(new C0300Ch(i, false));
    }

    @Override // com.facebook.video.heroplayer.exocustom.InterfaceC0314Cv
    @MetaExoPlayerCustomization("Added in D13267633 for lower priority during pause")
    public final void AJq(byte b) {
    }
}
