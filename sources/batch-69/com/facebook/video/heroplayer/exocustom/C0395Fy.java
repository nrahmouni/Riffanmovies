package com.facebook.video.heroplayer.exocustom;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import com.facebook.ads.redexgen.X.LT;
import com.facebook.ads.redexgen.X.Nr;
import com.facebook.ads.redexgen.X.R0;
import com.facebook.ads.redexgen.X.R6;
import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.SJ;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.XB;
import com.facebook.ads.redexgen.X.XC;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.Xm;
import com.facebook.ads.redexgen.X.Xn;
import com.facebook.ads.redexgen.X.Xo;
import com.facebook.ads.redexgen.X.YY;
import com.facebook.ads.redexgen.X.Zp;
import com.facebook.ads.redexgen.X.a8;
import com.facebook.ads.redexgen.X.aR;
import com.facebook.ads.redexgen.X.cR;
import com.facebook.ads.redexgen.X.cS;
import com.facebook.ads.redexgen.X.dI;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.hw;
import com.facebook.ads.redexgen.X.hy;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0395Fy extends FrameLayout implements Xo {
    public static byte[] A0L;
    public static String[] A0M = {"2u2dP7fJh3RTJE0f5j", "V84xfC9vRBWBw28ag3Wa", "AJ9OWsf0IOCB9JkMwpi03POlIdxFWB0O", "t4KHUJW6pNylT", "agpCzVGtSfjd9ImL9ArnGOWeGltiI7KT", "yQxi0n265GvpKMbNVeZVKXQg4YYx4N", "9gQlnw56", "rIoCFSW2UJYE3I7OlTOsSCWVSaoSra"};
    public static final RelativeLayout.LayoutParams A0N;
    public static final int A0O;
    public static final int A0P;
    public int A00;
    public int A01;
    public int A02;
    public a8 A03;
    public AbstractC0439Hr A04;
    public dI A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final hw A0A;
    public final R6 A0B;
    public final SF A0C;
    public final dL A0D;
    public final US A0E;
    public final Ua A0F;
    public final XC A0G;
    public final Xm A0H;
    public final Xn A0I;
    public final YY A0J;
    public final ArrayList<cR> A0K;

    public static String A0B(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 100);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0G() {
        A0L = new byte[]{-103, -24, -33, -103, -1, 34, -34};
    }

    static {
        A0G();
        A0N = new RelativeLayout.LayoutParams(-1, -1);
        A0O = (int) (Wl.A02 * 48.0f);
        A0P = (int) (Wl.A02 * 64.0f);
    }

    public C0395Fy(dL dLVar, YY yy, US us, hw hwVar, SF sf, Xn xn) {
        FrameLayout.LayoutParams layoutParams;
        super(dLVar);
        this.A0K = new ArrayList<>();
        this.A09 = false;
        this.A07 = false;
        this.A08 = false;
        this.A06 = true;
        this.A02 = 1;
        this.A00 = 0;
        this.A01 = 0;
        this.A0B = new G1(this);
        this.A0D = dLVar;
        this.A0J = yy;
        this.A0E = us;
        this.A0A = hwVar;
        this.A0C = sf;
        this.A0I = xn;
        this.A0F = new Ua(this.A0A.A1x(0).A25(), this.A0E);
        this.A0G = new XC(this);
        this.A0G.A05(XB.A02);
        this.A05 = new dI(this.A0D, this.A0J, this.A0A.A1A(), xn);
        this.A0H = A05();
        if (this.A0A.A1U()) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(A0P, A0O, 0, 0);
        } else {
            layoutParams = new FrameLayout.LayoutParams(-1, this.A0H.getToolbarHeight());
        }
        addView(this.A0H, layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009b */
    /* JADX WARN: Code duplicated, block: B:45:0x00af */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6 */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bf, code lost:
    
        if (r4.A1I() != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c1, code lost:
    
        r6.A0H.setToolbarActionMode(0);
        r6.A0D.A0F().A4p();
        r6.A04.A1D();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d5, code lost:
    
        return 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e6, code lost:
    
        if (r4.A1I() != false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int A00() {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.video.heroplayer.exocustom.C0395Fy.A00():int");
    }

    private int A01(int i) {
        if (this.A0A.A26()) {
            hw hwVar = this.A0A;
            String[] strArr = A0M;
            if (strArr[0].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[5] = "SFVCTE3Hv2F6eV4jkYzgVN3BuZvLlt";
            strArr2[7] = "be2ILDbetBMqGPrAeiZBpkZxeTc1wp";
            if (i < hwVar.A21().size() && i >= 0) {
                return ((Integer) this.A0A.A21().get(i)).intValue();
            }
        }
        return this.A0A.A0m();
    }

    public static /* synthetic */ int A02(C0395Fy c0395Fy, int i) {
        int i2 = c0395Fy.A01 + i;
        c0395Fy.A01 = i2;
        return i2;
    }

    private Xm A05() {
        Xm nr;
        if (!this.A0A.A1U()) {
            nr = new FullScreenAdToolbar(this.A0D, this.A0I, this.A0F, 2, -1, false);
        } else {
            nr = new Nr(this.A0D, this.A0I, this.A0F, 2);
        }
        nr.setFullscreen(true);
        nr.setToolbarListener(new C0396Fz(this));
        return nr;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00c1 */
    private AbstractC0439Hr A0A(boolean z, int i) {
        boolean z2;
        G0 g0 = new G0(this, i);
        hy hyVarA1x = this.A0A.A1x(this.A00);
        if (hyVarA1x.A2K()) {
            this.A0H.setOnClickListener(new cS(this));
        }
        if (this.A0A.A25()) {
            int i2 = this.A00;
            String[] strArr = A0M;
            if (strArr[2].charAt(19) == strArr[4].charAt(19)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[0] = "c3gdOFv01Kz0ZnyucW";
            strArr2[1] = "uUEmXxf6IoafQfC48jcO";
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        boolean z3 = this.A0A.A24() && this.A00 > 0;
        String strA1z = this.A0A.A1z();
        if (A0Z(hyVarA1x)) {
            int iA01 = A01(this.A00);
            if (iA01 == 0) {
                setUnskippableSecondsComplete(true);
            }
            this.A0D.A0F().AJ9(LT.A06);
            this.A0D.A0F().AIb(this.A00);
            this.A0D.A0F().A4n(strA1z);
            return new AnonymousClass50(this.A0D, this.A0J, this.A00, this.A0E, hyVarA1x, this.A0I, this.A0H, this.A0F, z2, z3, g0, iA01, this.A0A.A1u());
        }
        if (hyVarA1x.A20().A0T()) {
            this.A0D.A0F().AJ9(LT.A07);
            this.A0D.A0F().AIb(this.A00);
            this.A0D.A0F().A4n(strA1z);
            if (this.A0A.A1U()) {
                return new C4K(this.A0D, this.A0E, this.A0H, hyVarA1x, this.A0C, this.A0J, this.A00, this.A0I, this.A0F, i, z2, z3, g0, A01(this.A00), this.A0A.A1u());
            }
            return new C4Z(this.A0D, this.A0E, this.A0H, hyVarA1x, this.A0C, this.A0J, this.A00, this.A0I, this.A0F, i, z2, z3, g0, A01(this.A00), this.A0A.A1u());
        }
        this.A0D.A0F().AJ9(LT.A07);
        this.A0D.A0F().AIb(this.A00);
        this.A0D.A0F().A4n(strA1z);
        return new C01144n(this.A0D, this.A0E, hyVarA1x, this.A0C, this.A0J, this.A00, this.A0I, this.A0F, this.A0H, this.A0A.A0m(), i, this.A0A.A1t(), z, this.A0A.A1v(), this.A0A.A26(), z2, z3, g0, A01(this.A00), this.A0A.A1u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C() {
        int iA00 = A00();
        if (iA00 != 0) {
            this.A0D.A0F().A4q(iA00);
        }
    }

    private void A0D() {
        if (this.A00 > 0 && !TextUtils.isEmpty(this.A0A.A1x(this.A00 - 1).A25())) {
            US us = this.A0E;
            String strA25 = this.A0A.A1x(this.A00 - 1).A25();
            Zp zpA03 = new Zp().A03(this.A04 != null ? this.A04.getAdViewabilityChecker() : null);
            AbstractC0439Hr abstractC0439Hr = this.A04;
            String[] strArr = A0M;
            if (strArr[6].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[2] = "pDlFeLBfyToKKboIUgGc0hC9I32LVeJD";
            strArr2[4] = "3B6yIVnUpbF0PBycHqRFA1bh2UEjPzxQ";
            us.AAt(strA25, zpA03.A02(abstractC0439Hr != null ? this.A04.getTouchDataRecorder() : null).A05());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E() {
        if (this.A0H.getToolbarActionMode() == 8) {
            Xm xm = this.A0H;
            String[] strArr = A0M;
            if (strArr[2].charAt(19) == strArr[4].charAt(19)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[2] = "ALooRHp0AOPErSNB2N5ax0GYeQeSWGkg";
            strArr2[4] = "Jojrpwo5bfgl2L1NDhbRQaPRUafbLI0W";
            xm.setToolbarActionMode(2);
        }
        int i = this.A00 - 1;
        if (this.A0A.A27(i)) {
            hy hyVarA1x = this.A0A.A1x(i);
            Xm xm2 = this.A0H;
            String[] strArr3 = A0M;
            String str = strArr3[2];
            String str2 = strArr3[4];
            int iCharAt = str.charAt(19);
            int index = str2.charAt(19);
            if (iCharAt == index) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0M;
            strArr4[0] = "SYmrADrPyc9xENaNAh";
            strArr4[1] = "82lRVJ32R9K27GgHKLOx";
            xm2.setProgressSpinnerInvisible(!hyVarA1x.A2J());
            hyVarA1x.A2B(false);
            hyVarA1x.A20().A0M(-1);
        }
    }

    private void A0F() {
        this.A0D.A0F().A4o();
        this.A07 = true;
        this.A03 = new a8(this.A0D, this.A0A, this.A0E, this.A0I, this.A0H.getToolbarHeight(), this.A02);
        cR cRVar = null;
        for (cR cRVar2 : this.A0K) {
            if (cRVar2.A00 == cR.A06) {
                cRVar = cRVar2;
                break;
            }
        }
        if (cRVar != null) {
            A0L(this.A03, cRVar);
        } else {
            boolean zIsEmpty = this.A0K.isEmpty();
            String[] strArr = A0M;
            if (strArr[5].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[5] = "8vyvfMLKM55zirtuKFzVGEL0IOO7sZ";
            strArr2[7] = "ODibu6eYSRbNQzGgUnvrLUj83p1fS4";
            if (!zIsEmpty) {
                A0L(this.A03, this.A0K.get(0));
            }
        }
        A0U(true);
        if (this.A0H instanceof FullScreenAdToolbar) {
            ((FullScreenAdToolbar) this.A0H).setOnlyPageDetails(null);
        }
        if (this.A04 != null) {
            XP.A0H(this.A04);
            this.A04.A1B();
            this.A04 = null;
        }
        XP.A0H(this.A03);
        XP.A0E(1102, this.A03);
        addView(this.A03, 0, new FrameLayout.LayoutParams(-1, -1));
    }

    private final void A0H() {
        this.A0G.A05(XB.A03);
    }

    private synchronized void A0I() {
        this.A0I.A4b(this.A0J.A6d());
        this.A05.A05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0J(float f) {
        float seenCurrentPosMS;
        float fA01 = A01(this.A00 - 1);
        float seenCurrentPosMS2 = (this.A0A.A26() ? 0 : this.A01) + f;
        if (fA01 > 0.0f) {
            seenCurrentPosMS = seenCurrentPosMS2 / fA01;
        } else {
            seenCurrentPosMS = 1.0f;
        }
        if (this.A06 && this.A0A.A26()) {
            this.A06 = false;
            this.A0H.setProgressImmediate(0.0f);
        }
        float unskippableSeconds = 100.0f * seenCurrentPosMS;
        this.A0H.setProgress(unskippableSeconds);
        if (seenCurrentPosMS >= 1.0f && !this.A09) {
            setUnskippableSecondsComplete(true);
            this.A0H.setToolbarActionMode(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0K(int i) {
        this.A0D.A0F().A4l(i);
        setUnskippableSecondsComplete(true);
        A0I();
        A0D();
        this.A0I.A4b(this.A0J.A7o());
    }

    private void A0L(ViewGroup viewGroup, cR cRVar) {
        if (cRVar.A00 == cR.A06 && cRVar.A03 != null) {
            aR.A00(this.A0D, viewGroup, cRVar.A03);
        } else {
            int i = cRVar.A01;
            String[] strArr = A0M;
            if (strArr[0].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[5] = "6Qw2GncBlIK9qwoUetngT0jkAnHCQL";
            strArr2[7] = "iVxLMdIUnWJTFKOlNtOcmcGRsmSn6x";
            XP.A0K(viewGroup, i);
        }
        this.A0H.setFullscreen(cRVar.A05);
        this.A0H.A0A(cRVar.A02, cRVar.A04);
    }

    private void A0M(hy hyVar) {
        if (this.A0H instanceof FullScreenAdToolbar) {
            if (A0Z(hyVar) && this.A02 == 2) {
                ((FullScreenAdToolbar) this.A0H).setOnlyPageDetails(hyVar.A23());
            } else {
                ((FullScreenAdToolbar) this.A0H).setOnlyPageDetails(null);
            }
        }
    }

    private final void A0N(R0 r0) {
        r0.A0A(this.A0B);
        int i = r0.A05().getResources().getConfiguration().orientation;
        this.A02 = i;
        A0V(this.A0A.A23(), i);
        A0H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5 */
    public void A0U(boolean z) {
        boolean z2;
        if (!A0X() || A0W()) {
            z2 = false;
        } else {
            boolean zA0Y = A0Y();
            String[] strArr = A0M;
            if (strArr[0].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[2] = "abX2oERzf98UggHhJlwc5xOu8ehA434Q";
            strArr2[4] = "mcfqurarHSiAo6r6yfyhrMyo3UPU5OrE";
            if (zA0Y) {
                z2 = false;
            } else {
                z2 = true;
            }
        }
        boolean willShowCombinedEndCards = A0W();
        if (!willShowCombinedEndCards && !z2) {
            setUnskippableSecondsComplete(true);
            if (z) {
                this.A0H.setToolbarActionMessage(A0B(0, 0, 85));
            }
            Xm xm = this.A0H;
            String[] strArr3 = A0M;
            if (strArr3[6].length() == strArr3[3].length()) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0M;
            strArr4[0] = "6hDdRvQvhZI2wvmWyf";
            strArr4[1] = "dfELTL2TgrvtcbRt37j2";
            xm.setToolbarActionMode(0);
            return;
        }
        Xm xm2 = this.A0H;
        String[] strArr5 = A0M;
        if (strArr5[0].length() != strArr5[1].length()) {
            String[] strArr6 = A0M;
            strArr6[2] = "JMDiVFyp4yY8WixxdBAiYWzIdfNljSYZ";
            strArr6[4] = "DEcXsd0kn675y00aYcKTg0COR2JcG3d3";
            xm2.setToolbarActionMode(1);
            return;
        }
        String[] strArr7 = A0M;
        strArr7[6] = "uCb48oA3";
        strArr7[3] = "eCwSqnipc7icS";
        xm2.setToolbarActionMode(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0V(boolean z, int i) {
        if (this.A04 != null) {
            this.A04.A1B();
            this.A04.removeAllViews();
            XP.A0H(this.A04);
        }
        if (this.A0A.A1U()) {
            XP.A0H(this.A0H);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(A0P, A0O, 0, 0);
            addView(this.A0H, layoutParams);
        }
        if (!A0W()) {
            setUnskippableSecondsComplete(true);
            if (A0X()) {
                A0F();
                return;
            }
            A0K(1);
            String[] strArr = A0M;
            if (strArr[6].length() != strArr[3].length()) {
                String[] strArr2 = A0M;
                strArr2[5] = "b6hirdpqFqEpTGRF7TvzfLNB23PEQW";
                strArr2[7] = "Y5Eb3FssofDa3ImZpKtnPvm2BrdUNN";
                return;
            }
        } else {
            if (this.A0A.A26()) {
                setUnskippableSecondsComplete(false);
                this.A0H.setProgressImmediate(0.0f);
            }
            SJ sjA01 = this.A0D.A01();
            hy hyVarA1x = this.A0A.A1x(this.A00);
            String[] strArr3 = A0M;
            if (strArr3[6].length() != strArr3[3].length()) {
                String[] strArr4 = A0M;
                strArr4[0] = "SeXhCWKDArfU2xbUHE";
                strArr4[1] = "icHjaKCGoPIgSTYVXjnx";
                boolean isLoaded = sjA01.AAD(hyVarA1x.A25(), this.A0A.A1y());
                if (!isLoaded) {
                    this.A0D.A0F().A4m();
                    A0K(2);
                    return;
                }
                AbstractC0439Hr abstractC0439HrA0A = A0A(z, i);
                this.A04 = abstractC0439HrA0A;
                AbstractC0439Hr abstractC0439Hr = this.A04;
                boolean isLoaded2 = this.A09;
                abstractC0439Hr.A1F(isLoaded2);
                setupToolbarForAd(abstractC0439HrA0A);
                addView(this.A04, 0, A0N);
                this.A00++;
                this.A04.A1E();
                return;
            }
        }
        throw new RuntimeException();
    }

    private boolean A0W() {
        return this.A00 < this.A0A.A1u();
    }

    private boolean A0X() {
        return this.A0A.A1t() == 2;
    }

    private final boolean A0Y() {
        return this.A07;
    }

    public static boolean A0Z(hy hyVar) {
        return TextUtils.isEmpty(hyVar.A20().A0H().A09());
    }

    public final void AAl(Intent intent, Bundle bundle, R0 r0) {
        this.A0I.A3x(this, A0N);
        A0N(r0);
    }

    public final void AEV(boolean z) {
        if (this.A04 != null) {
            this.A04.A1G(z);
        }
    }

    public final void AF0(boolean z) {
        if (this.A04 != null) {
            this.A04.A1H(z);
        }
    }

    public final void AIB(Bundle bundle) {
    }

    public AbstractC0439Hr getContentView() {
        return this.A04;
    }

    public String getCurrentClientToken() {
        return null;
    }

    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.A02 = configuration.orientation;
        if (this.A04 != null) {
            this.A04.onConfigurationChanged(configuration);
        }
        if (this.A04 instanceof AnonymousClass50) {
            A0L(this.A04, this.A04.getFullScreenAdStyle());
            A0M(this.A04.getAdDataBundle());
        }
    }

    public final void onDestroy() {
        if (this.A04 != null) {
            this.A04.A1B();
            this.A04 = null;
        }
        this.A0D.A01().A4r(this.A0A.A1y());
        this.A0G.A03();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setListener(Xn xn) {
    }

    public void setServerSideRewardHandler(dI dIVar) {
        this.A05 = dIVar;
    }

    public void setUnskippableSecondsComplete(boolean z) {
        this.A09 = z;
        if (this.A04 != null) {
            this.A04.A1F(this.A09);
        }
    }

    private void setupToolbarForAd(AbstractC0439Hr abstractC0439Hr) {
        if (this.A0H == null) {
            return;
        }
        this.A06 = true;
        hy hyVarA1x = this.A0A.A1x(this.A00);
        int iA01 = A01(this.A00);
        if (this.A0H instanceof FullScreenAdToolbar) {
            ((FullScreenAdToolbar) this.A0H).A0D(this.A0D, hyVarA1x.A1t());
            ((FullScreenAdToolbar) this.A0H).A0C(hyVarA1x.A23(), hyVarA1x.A25(), iA01);
        } else if (this.A0H instanceof Nr) {
            ((Nr) this.A0H).setInitialUnskippableSeconds(iA01);
        }
        cR fullScreenAdStyle = abstractC0439Hr.getFullScreenAdStyle();
        A0L(abstractC0439Hr, fullScreenAdStyle);
        this.A0K.add(fullScreenAdStyle);
        this.A0H.setToolbarActionMessage(A0B(4, 3, 90) + (this.A00 + 1) + A0B(0, 4, 21) + this.A0A.A1u());
        if (this.A08) {
            this.A0H.setToolbarActionMode(1);
        }
        A0M(hyVarA1x);
    }
}
