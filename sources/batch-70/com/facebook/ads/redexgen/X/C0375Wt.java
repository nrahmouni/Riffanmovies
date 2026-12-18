package com.facebook.ads.redexgen.X;

import android.content.Context;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0375Wt implements SS {
    public static C0375Wt A07;
    public static byte[] A08;
    public LL A00;
    public SJ A01;
    public SR A02;
    public InterfaceC0263Sh A03;
    public TP A04;
    public InterfaceC0311Ue A05;
    public Bn A06;

    static {
        A07();
    }

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A08 = new byte[]{15, 13, 13, 18, 13, 17, 14, 58, 13, 31, 45, 45, 35, 41, 40, -38, 30, 27, 46, 27, -38, 35, 40, 35, 46, 35, 27, 38, 35, 52, 31, 30, 28, 15, 26, 25, 28, 30, -3, 15, 29, 29, 19, 25, 24, -18, 11, 30, 11, -13, 24, 19, 30, 19, 11, 22, 19, 36, 15, 14};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=4; index=4
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:204)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final synchronized void A0C(cu cuVar) {
        if (this.A06 != null) {
            return;
        }
        this.A03 = A01(cuVar);
        this.A06 = A05(cuVar, this.A03, A03(cuVar));
        A09(cuVar, A00(cuVar, this.A06));
        A0A(cuVar, this.A06);
        A0B(cuVar, this.A06);
        if (this.A06 != null) {
            this.A06.A6V();
        }
    }

    public static InterfaceC0240Rj A00(cu cuVar, Bn bn) {
        if (!U7.A1m(cuVar) || bn == null) {
            return null;
        }
        return AbstractC0241Rk.A00().A00(bn);
    }

    public static InterfaceC0263Sh A01(cu cuVar) {
        return AbstractC0264Si.A00().A00(cuVar, new YJ());
    }

    public static synchronized C0375Wt A02() {
        if (A07 == null) {
            A07 = new C0375Wt();
        }
        return A07;
    }

    public static ed A03(cu cuVar) {
        if (!U7.A1i(cuVar)) {
            return null;
        }
        return ev.A01(cuVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.SS
    /* JADX INFO: renamed from: A04, reason: from bridge method before code generation */
    public final synchronized Bn A97() {
        return this.A06;
    }

    public static Bn A05(cu cuVar, InterfaceC0263Sh interfaceC0263Sh, ed edVar) {
        if (!U7.A2e(cuVar) || edVar == null || ProcessUtils.isRemoteRenderingProcess()) {
            return null;
        }
        return fI.A00().A00(cuVar, interfaceC0263Sh, edVar, VZ.A04(cuVar), new X8(new VR(cuVar, A06(0, 0, 9), null, V6.A08, 0, new VB(), X7.A01(U7.A0N(cuVar)), null, null, new hB()), cuVar), fG.A00().A00());
    }

    public static void A08() {
        VF.A05(A06(32, 28, 52), A06(8, 24, 68), A06(0, 8, 99));
    }

    public static void A09(cu cuVar, InterfaceC0240Rj interfaceC0240Rj) {
        if (!U7.A1m(cuVar) || interfaceC0240Rj == null) {
            return;
        }
        AbstractC0238Rh.A00().A00(interfaceC0240Rj, cuVar);
    }

    public static void A0A(cu cuVar, Bn bn) {
        if (!U7.A0m(cuVar) || bn == null) {
            return;
        }
        new S4(cuVar, bn, new S5(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
    }

    public static void A0B(cu cuVar, Bn bn) {
        if (bn == null) {
            return;
        }
        UB.A00(cuVar, bn);
    }

    @Override // com.facebook.ads.redexgen.X.SS
    public final US A6f(cu cuVar) {
        return VG.A01(cuVar);
    }

    @Override // com.facebook.ads.redexgen.X.SS
    public final synchronized SR A6w(SQ sq) {
        if (this.A02 == null) {
            this.A02 = new XI(this);
        }
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.SS
    public final synchronized SJ A78() {
        if (this.A01 == null) {
            this.A01 = new di();
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.SS
    public final synchronized InterfaceC0263Sh A7d(SQ sq) {
        if (this.A03 == null) {
            this.A03 = A01(sq.A02());
        }
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.SS
    public final synchronized InterfaceC0276Su A7f(SQ sq) {
        return new Zd(sq);
    }

    @Override // com.facebook.ads.redexgen.X.SS
    public final synchronized ST A7p(SQ sq) {
        return new 6K(this, sq);
    }

    @Override // com.facebook.ads.redexgen.X.SS
    public final synchronized LL A84(SQ sq) {
        if (!U7.A13(sq)) {
            return null;
        }
        if (this.A00 == null) {
            this.A00 = LM.A00().A00(new YH(sq));
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.SS
    public final synchronized SV A8q(SQ sq) {
        return new XN(sq);
    }

    @Override // com.facebook.ads.redexgen.X.SS
    public final cu A8r(Context context) {
        cu sdkContext = SP.A00();
        if (sdkContext == null) {
            cu sdkContext2 = new cu(context, this);
            SP.A01(sdkContext2);
            return sdkContext2;
        }
        return sdkContext;
    }

    @Override // com.facebook.ads.redexgen.X.SS
    public final synchronized InterfaceC0311Ue A8s(cu cuVar) {
        if (this.A05 == null) {
            this.A05 = new VO(cuVar);
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.X.SS
    public final synchronized TP A8y() {
        if (this.A04 == null) {
            this.A04 = new TP();
            A08();
        }
        return this.A04;
    }
}
