package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0049Jx extends ae implements Wf {
    public static String[] A0E = {"CRyUSCOowkTfoe8xXMA5e17hdMg", "WkFBEVgF0nyPchlhdBM9PAwmOGJ", "zSHiyACtWS1MQDlmmeiywmMfEBCYqg8r", "a6voQfhnzW62WB0803n3akdQXSWLA", "ESev22IS7ntvGAjOW6Y11JRWDyKuDF5b", "qYjSUGFL2zXSYltHWao95ysggj7pRI", "zEaDWfefMQybHYLhUDvoHIQpUffGUNEN", "lLaoJShXnQXOT6Cok4oNwdKWfBYo0"};
    public static final int A0F = (int) (AbstractC0367Wl.A02 * 80.0f);
    public float A00;
    public dA A01;
    public boolean A02;
    public boolean A03;
    public final Handler A04;
    public final View A05;
    public final RelativeLayout A06;
    public final RelativeLayout A07;
    public final hy A08;
    public final Xm A09;
    public final Xn A0A;
    public final KL A0B;
    public final AtomicBoolean A0C;
    public final C0363Wh A0D;

    public C0049Jx(ai aiVar) {
        super(aiVar, true);
        this.A04 = new Handler(Looper.getMainLooper());
        this.A03 = false;
        this.A0C = new AtomicBoolean(false);
        this.A02 = true;
        this.A0A = aiVar.A0D();
        this.A09 = aiVar.A0C();
        this.A08 = aiVar.A05();
        this.A0D = C0363Wh.A00(aiVar.A06(), this.A08, this);
        this.A07 = new RelativeLayout(aiVar.A06());
        this.A0B = A00(aiVar, this.A08.A20(), this.A08.A0r());
        this.A06 = new RelativeLayout(aiVar.A06());
        XP.A0I(this.A06);
        XP.A0I(this.A07);
        this.A05 = aiVar.A02();
        A04();
        this.A07.addView(this.A06, new RelativeLayout.LayoutParams(-2, -2));
        addView(this.A07, new RelativeLayout.LayoutParams(-1, -1));
        aR.A00(aiVar.A06(), this.A07, this.A08.A20().A0H().A08());
        this.A0B.setInfo(this.A08.A20().A0I(), this.A08.A20().A0J(), this.A08.A25(), this.A08.A23().A01(), null, null);
        A03();
        ((ae) this).A06.A06().A0F().AJw(AbstractC0358Wa.A00(this.A00), getResources().getConfiguration().orientation, false, true, MH.A0C(((ae) this).A06.A04()));
    }

    private KL A00(ai aiVar, C0118Mp c0118Mp, String str) {
        KL adDetailsView;
        this.A00 = new SF(aiVar.A06()).A0M(c0118Mp.A0H().A08());
        if (A08(this.A00)) {
            adDetailsView = new 5q(aiVar.A06(), getCtaButton(), A0F, false, getColors(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05(), aiVar.A0F(), aiVar.A08(), false);
        } else if (A09(this.A00)) {
            adDetailsView = new 5p(aiVar.A06(), getCtaButton(), A0F, false, getColors(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05(), aiVar.A0F(), aiVar.A08(), false);
        } else {
            adDetailsView = new 5r(aiVar.A06(), getCtaButton(), A0F, false, getColors(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05(), aiVar.A0F(), aiVar.A08(), false);
        }
        if (aiVar.A0H() != null) {
            adDetailsView.setChainedAdInfo(aiVar.A0H());
        }
        return adDetailsView;
    }

    private void A01() {
        au auVar = new au(((ae) this).A06.A06(), this.A08, ((ae) this).A06.A08(), this.A04, ((ae) this).A06.A0D());
        auVar.A0D(false);
        addView(auVar.A09(getCtaButton()));
    }

    private void A02() {
        XP.A0Z(new View[]{this.A0B});
        if (!this.A08.A20().A0K().A02().isEmpty()) {
            this.A01 = new dA(((ae) this).A06.A06(), this.A08, this.A0A, getCtaButton(), this.A04, ((ae) this).A06.A08());
            this.A01.A0a(false);
            addView(this.A01.A0T(), new RelativeLayout.LayoutParams(-1, -1));
            return;
        }
        A01();
    }

    private void A03() {
        XP.A0H(this.A0B);
        addView(this.A0B, new RelativeLayout.LayoutParams(-1, -1));
        this.A0B.setVisibility(0);
        A05(getResources().getConfiguration().orientation);
        this.A0B.A0q(getResources().getConfiguration().orientation);
        this.A0B.bringToFront();
    }

    private void A04() {
        if (this.A05 == null) {
            return;
        }
        this.A06.addView(this.A05, new RelativeLayout.LayoutParams(-2, -2));
        XP.A0I(this.A05);
        C0362Wg c0362WgA02 = this.A0D.A02(this.A08);
        ((ae) this).A06.A06().A0H().A00(c0362WgA02.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(this.A0D);
        if (c0362WgA02.A00) {
            this.A05.setOnClickListener(new aW(this));
        } else {
            if (!U7.A1I(getAdContextWrapper())) {
                return;
            }
            Zs.A00(this.A05, U7.A1J(getAdContextWrapper()), new aX(this));
        }
    }

    private void A05(int i) {
        A06(i);
        A07(i, this.A07, this.A06);
    }

    private void A06(int i) {
        if (this.A05 == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A05.getLayoutParams();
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
            if (A09(this.A00)) {
                layoutParams.addRule(13);
            } else {
                layoutParams.addRule(9);
            }
        }
        this.A05.setLayoutParams(layoutParams);
    }

    private final void A07(int i, ViewGroup viewGroup, RelativeLayout relativeLayout) {
        if ((this.A0B instanceof 5r) || (this.A0B instanceof 5q)) {
            XP.A0H(this.A0B);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            if (getResources().getConfiguration().orientation == 2) {
                layoutParams.addRule(1, relativeLayout.getId());
                this.A0B.setLayoutParams(layoutParams);
                String[] strArr = A0E;
                if (strArr[0].length() != strArr[1].length()) {
                    throw new RuntimeException();
                }
                A0E[6] = "EmhBF28Af3az5oL74X7a9tytdWpdYPgl";
                viewGroup.addView(this.A0B);
            } else {
                addView(this.A0B, layoutParams);
            }
        }
        this.A0B.A0h(i);
        this.A0B.A0s(viewGroup, relativeLayout, i);
    }

    public static boolean A08(float f) {
        return f <= 0.7f;
    }

    public static boolean A09(float f) {
        return f >= 1.2f;
    }

    public final boolean A0C() {
        return false;
    }

    public final boolean A0D() {
        return false;
    }

    public final ME A1A(String str) {
        return this.A0B.getCTAButton().A0E(str);
    }

    public final void A1B() {
        super.A1B();
        this.A04.removeCallbacksAndMessages(null);
    }

    public final void A1G(C0118Mp c0118Mp, String str, double d, Bundle bundle) {
        super.A1G(c0118Mp, str, d, bundle);
    }

    public final boolean A1K() {
        return this.A08.A20().A0V();
    }

    public final boolean A1M() {
        return true;
    }

    public final boolean A1N(boolean z) {
        if (this.A08.A20().A0V() && !this.A0C.get()) {
            A1O();
            return true;
        }
        return false;
    }

    public final void A1O() {
        this.A0C.set(true);
        XP.A0Z(new View[]{this.A06, this.A0B, this.A07});
        XP.A0J(this.A09);
        XP.A0R(this);
        A02();
        this.A02 = true;
        if (((ae) this).A06.A0E() != null) {
            ((ae) this).A06.A0E().AFE(true);
            if (this.A09 != null && this.A08.A20().A0K().A00() > 0) {
                this.A02 = false;
                if (this.A08.A2G()) {
                    this.A09.setToolbarActionMode(8);
                } else {
                    this.A09.setToolbarActionMode(2);
                }
                new Handler(Looper.getMainLooper()).postDelayed(new aY(this), this.A08.A20().A0K().A00());
            }
        }
    }

    public final boolean A1P() {
        return this.A0C.get();
    }

    public final boolean A1Q() {
        return this.A02;
    }

    public int getCloseButtonStyle() {
        if (this.A03) {
            if (this.A08.A2G()) {
                return 8;
            }
            return 2;
        }
        if (A1K() && !this.A0C.get()) {
            return 1;
        }
        return super.getCloseButtonStyle();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A01 != null && this.A0C.get()) {
            this.A01.A0W(configuration.orientation);
            String[] strArr = A0E;
            if (strArr[0].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0E[6] = "qGsvoGIijzM6smaTEa50KnvmYJop2SBn";
            return;
        }
        A05(configuration.orientation);
    }
}
