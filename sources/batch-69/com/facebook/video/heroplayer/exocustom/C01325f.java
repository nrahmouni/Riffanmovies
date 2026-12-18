package com.facebook.video.heroplayer.exocustom;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.Jt;
import com.facebook.ads.redexgen.X.Jw;
import com.facebook.ads.redexgen.X.KL;
import com.facebook.ads.redexgen.X.MH;
import com.facebook.ads.redexgen.X.Mp;
import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.Wa;
import com.facebook.ads.redexgen.X.Wd;
import com.facebook.ads.redexgen.X.Wg;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.Xm;
import com.facebook.ads.redexgen.X.Xn;
import com.facebook.ads.redexgen.X.Zs;
import com.facebook.ads.redexgen.X.Zv;
import com.facebook.ads.redexgen.X.aR;
import com.facebook.ads.redexgen.X.ac;
import com.facebook.ads.redexgen.X.ad;
import com.facebook.ads.redexgen.X.ae;
import com.facebook.ads.redexgen.X.ai;
import com.facebook.ads.redexgen.X.dA;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5f, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01325f extends Jw {
    public static byte[] A09;
    public static String[] A0A = {"nMDGU2nxSEuwqviL2VMZS1cV20s8AaeR", "qyrjSMh", "FYVwSD308Vq2J6Pd1wLxSNaB8Ewk", "LGl0Dyzmn7PlBKL5rOaUh0PbBfsCX6f3", "ZVJSN", "nXNa5aghoVBzvvHD5xAqaEYm1u0bLWjI", "m4Dqbt0aWRjh5FvtlMaj2POC", "Ux3XUTAXbpH3d88rNaPFFKJHhvK1Uu5c"};
    public float A00;
    public dA A01;
    public boolean A02;
    public final Handler A03;
    public final View A04;
    public final RelativeLayout A05;
    public final RelativeLayout A06;
    public final Xm A07;
    public final Xn A08;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A09 = new byte[]{112, 116, 120, 126, 124};
    }

    static {
        A06();
    }

    public C01325f(ai aiVar) {
        super(aiVar, true);
        this.A03 = new Handler(Looper.getMainLooper());
        this.A02 = false;
        this.A08 = aiVar.A0D();
        this.A07 = aiVar.A0C();
        this.A06 = new RelativeLayout(aiVar.A06());
        this.A05 = new RelativeLayout(aiVar.A06());
        XP.A0I(this.A05);
        XP.A0I(this.A06);
        this.A04 = aiVar.A02();
        A04();
        this.A06.addView(this.A05, new RelativeLayout.LayoutParams(-2, -2));
        addView(this.A06, new RelativeLayout.LayoutParams(-1, -1));
        aR.A00(aiVar.A06(), this.A06, getAdInfo().A0H().A08());
        A03();
        ((ae) this).A06.A06().A0F().AJw(Wa.A00(this.A00), getResources().getConfiguration().orientation, false, false, MH.A0C(((ae) this).A06.A04()));
    }

    private void A02() {
        XP.A0Z(new View[]{this.A07, getAdDetailsView(), getCtaButton()});
        this.A01 = new dA(((ae) this).A06.A06(), getAdDataBundle(), this.A08, getCtaButton(), this.A03, ((ae) this).A06.A08());
        addView(this.A01.A0T(), new RelativeLayout.LayoutParams(-1, -1));
    }

    private void A03() {
        XP.A0H(getAdDetailsView());
        addView(getAdDetailsView(), new RelativeLayout.LayoutParams(-1, -1));
        getAdDetailsView().setVisibility(0);
        A07(getResources().getConfiguration().orientation);
        if (getAdDetailsView() instanceof KL) {
            ((KL) getAdDetailsView()).A0q(getResources().getConfiguration().orientation);
        }
    }

    private void A04() {
        if (this.A04 == null) {
            return;
        }
        this.A05.addView(this.A04, new RelativeLayout.LayoutParams(-2, -2));
        XP.A0I(this.A04);
        Wg wgA02 = ((Jw) this).A09.A02(getAdDataBundle());
        ((ae) this).A06.A06().A0H().A00(wgA02.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(((Jw) this).A09);
        if (wgA02.A00) {
            this.A04.setOnClickListener(new ac(this));
        } else {
            if (!U7.A1I(getAdContextWrapper())) {
                return;
            }
            Zs.A00(this.A04, U7.A1J(getAdContextWrapper()), new ad(this));
        }
    }

    private void A05() {
        ((Jw) this).A0A.set(true);
        XP.A0R(this);
        int i = 2;
        XP.A0Z(new View[]{this.A05, getAdDetailsView()});
        XP.A0J(this.A07);
        A02();
        if (getAdInfo().A0K().A00() >= 0) {
            this.A02 = true;
            if (this.A07 != null) {
                Xm xm = this.A07;
                if (getAdDataBundle().A2G()) {
                    i = 8;
                }
                xm.setToolbarActionMode(i);
                this.A07.setProgressImmediate(0.0f);
            }
            new Wd((int) getAdInfo().A0K().A00(), 20.0f, 20L, new Handler(Looper.getMainLooper()), new Jt(this)).A07();
        }
    }

    private void A07(int i) {
        A08(i);
        A1U(i, this.A06, this.A05);
    }

    private void A08(int i) {
        if (this.A04 == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A04.getLayoutParams();
        layoutParams.removeRule(13);
        layoutParams.removeRule(10);
        layoutParams.removeRule(9);
        if (i == 1) {
            layoutParams.width = -1;
            layoutParams.height = -2;
            layoutParams.addRule(10);
        } else {
            layoutParams.width = -2;
            layoutParams.height = -1;
            if (A0A(this.A00)) {
                layoutParams.addRule(13);
                RelativeLayout.LayoutParams containerLayoutParam = (RelativeLayout.LayoutParams) this.A05.getLayoutParams();
                containerLayoutParam.addRule(14);
                this.A05.setLayoutParams(containerLayoutParam);
            } else {
                layoutParams.addRule(9);
            }
        }
        this.A04.setLayoutParams(layoutParams);
    }

    public static boolean A09(float f) {
        return f <= 0.7f;
    }

    public static boolean A0A(float f) {
        return f >= 1.2f;
    }

    public final boolean A0C() {
        return false;
    }

    public final boolean A0D() {
        return false;
    }

    public final void A1B() {
        super.A1B();
        this.A03.removeCallbacksAndMessages(null);
    }

    public final void A1G(Mp mp, String str, double d, Bundle bundle) {
        super.A1G(mp, str, d, bundle);
    }

    public final boolean A1K() {
        return getAdInfo().A0V();
    }

    public final boolean A1M() {
        return true;
    }

    public final boolean A1N(boolean z) {
        if (getAdInfo().A0V() && !((Jw) this).A0A.get()) {
            A05();
            return true;
        }
        return false;
    }

    public final Zv A1P(ai aiVar, Mp mp, String str) {
        this.A00 = new SF(aiVar.A06()).A0M(mp.A0H().A08());
        if (A09(this.A00)) {
            return new C01435q(aiVar.A06(), getCtaButton(), Jw.A0I, false, getColors(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05(), aiVar.A0F(), aiVar.A08(), false);
        }
        float f = this.A00;
        if (A0A[7].charAt(11) == 'b') {
            throw new RuntimeException();
        }
        String[] strArr = A0A;
        strArr[4] = "qnLfq";
        strArr[1] = "ISSv4uo";
        if (A0A(f)) {
            return new C01425p(aiVar.A06(), getCtaButton(), Jw.A0I, false, getColors(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05(), aiVar.A0F(), aiVar.A08(), false);
        }
        return new C01445r(aiVar.A06(), getCtaButton(), Jw.A0I, false, getColors(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05(), aiVar.A0F(), aiVar.A08(), false);
    }

    public final /* synthetic */ void A1W(View view) {
        getCtaButton().A0E(A01(0, 5, 115));
    }

    public int getCloseButtonStyle() {
        if (this.A02) {
            if (getAdDataBundle().A2G()) {
                return 8;
            }
            return 2;
        }
        if (A1K() && !((Jw) this).A0A.get()) {
            return 1;
        }
        return super.getCloseButtonStyle();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A01 != null && ((Jw) this).A0A.get()) {
            this.A01.A0W(configuration.orientation);
        } else {
            A07(configuration.orientation);
        }
    }
}
