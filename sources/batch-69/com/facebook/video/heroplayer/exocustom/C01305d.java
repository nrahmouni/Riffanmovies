package com.facebook.video.heroplayer.exocustom;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.view.rewardedvideo.EndCardController;
import com.facebook.ads.redexgen.X.JR;
import com.facebook.ads.redexgen.X.JS;
import com.facebook.ads.redexgen.X.Jq;
import com.facebook.ads.redexgen.X.Js;
import com.facebook.ads.redexgen.X.Jw;
import com.facebook.ads.redexgen.X.Jy;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.KL;
import com.facebook.ads.redexgen.X.KZ;
import com.facebook.ads.redexgen.X.MH;
import com.facebook.ads.redexgen.X.Mp;
import com.facebook.ads.redexgen.X.Mu;
import com.facebook.ads.redexgen.X.Nr;
import com.facebook.ads.redexgen.X.OP;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Wa;
import com.facebook.ads.redexgen.X.Wd;
import com.facebook.ads.redexgen.X.Wg;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.Wu;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.Xm;
import com.facebook.ads.redexgen.X.Xn;
import com.facebook.ads.redexgen.X.Zs;
import com.facebook.ads.redexgen.X.Zv;
import com.facebook.ads.redexgen.X.aH;
import com.facebook.ads.redexgen.X.aI;
import com.facebook.ads.redexgen.X.aK;
import com.facebook.ads.redexgen.X.aM;
import com.facebook.ads.redexgen.X.aR;
import com.facebook.ads.redexgen.X.ae;
import com.facebook.ads.redexgen.X.ai;
import com.facebook.ads.redexgen.X.al;
import com.facebook.ads.redexgen.X.am;
import com.facebook.ads.redexgen.X.an;
import com.facebook.ads.redexgen.X.au;
import com.facebook.ads.redexgen.X.ce;
import com.facebook.ads.redexgen.X.d3;
import com.facebook.ads.redexgen.X.d4;
import com.facebook.ads.redexgen.X.dA;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.dT;
import com.facebook.ads.redexgen.X.dc;
import java.text.NumberFormat;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01305d extends Jw {
    public static byte[] A0L;
    public static String[] A0M = {"zra6hnpaifP7bxfZB5bQOHnqie2tQjg", "wy9og3M9LeWlDzkU0RS7zgtaq3xQKlMR", "jyAiwm88v9hsYzrfl9gFIABQTfRULZfl", "Wwy1p0nUO1H5ggrsb6VvEsAvpBZyxSvp", "wjN7zQjrZyyYli8cgu97rk5B2y3BycTh", "DSxnyYt0igg0K0GbJ5jSMl2rvJzineXI", "irrLwQMNjn2DglpbBC8hfvG7oGwbzPRC", "9jAewdJckPVrzkqluL1z0QkIRDh51Ovv"};
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public static final int A0T;
    public static final int A0U;
    public static final int A0V;
    public static final int A0W;
    public static final int A0X;
    public static final int A0Y;
    public static final int A0Z;
    public static final int A0a;
    public static final int A0b;
    public static final int A0c;
    public View A00;
    public View A01;
    public ImageView A02;
    public dL A03;
    public Wd A04;
    public Xm A05;
    public Xm A06;
    public ae A07;
    public d4 A08;
    public dA A09;
    public CU A0A;
    public boolean A0B;
    public boolean A0C;
    public final Handler A0D;
    public final Handler A0E;
    public final Xn A0F;
    public final aH A0G;
    public final aI A0H;
    public final ai A0I;
    public final E1 A0J;
    public final C0315Cw A0K;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 85);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A0L = new byte[]{-23, -117, 1, -6, 15, -2, 24, 12, 13, -6, 11, 13, 2, 7, 0, 24, -6, 7, 2, 6, -6, 13, 2, 8, 7, 12, 24, 9, 5, -6, 18, -2, -3, 26, 29, 33, 19, 45, 32, 19, 37, 15, 32, 18, 45, 33, 17, 32, 19, 19, 28, 45, 33, 22, 29, 37, 28, -7, -29, -11, 1, -25, -16, -26, 1, -27, -29, -12, -26, 1, -11, -22, -15, -7, -16, -17, -19, -33, -20, -35, -26, -29, -35, -27};
    }

    static {
        A0C();
        A0Q = (int) (Wl.A02 * 16.0f);
        A0b = (int) (Wl.A02 * 12.0f);
        A0N = (int) (Wl.A02 * 8.0f);
        A0O = (int) (Wl.A02 * 10.0f);
        A0W = (int) (Wl.A02 * 20.0f);
        A0X = (int) (Wl.A02 * 13.0f);
        A0R = (int) (Wl.A02 * 48.0f);
        A0a = (int) (Wl.A02 * 14.0f);
        A0Y = (int) (Wl.A02 * 12.0f);
        A0P = (int) (Wl.A02 * 8.0f);
        A0Z = OP.A02(-1, 77);
        A0V = (int) (Wl.A02 * 16.0f);
        A0c = (int) (Wl.A02 * 12.0f);
        A0S = (int) (Wl.A02 * 12.0f);
        A0T = (int) (Wl.A02 * 16.0f);
        A0U = (int) (Wl.A02 * 48.0f);
    }

    public C01305d(ai aiVar) {
        super(aiVar, false);
        this.A0D = new Handler(Looper.getMainLooper());
        this.A0E = new Handler(Looper.getMainLooper());
        this.A0C = false;
        this.A0B = false;
        this.A03 = aiVar.A06();
        this.A06 = aiVar.A0C();
        this.A05 = aiVar.A0B();
        this.A0I = aiVar;
        this.A01 = new View(this.A03);
        XP.A0I(this.A01);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        layoutParams.addRule(13);
        addView(this.A01, layoutParams);
        A09();
        this.A0F = aiVar.A0D();
        aR.A00(aiVar.A06(), this, getAdInfo().A0H().A08());
        this.A0J = A01(aiVar);
        XP.A0I(this.A0J);
        getAdDetailsView().bringToFront();
        if (!A03()) {
            this.A0K = A02(aiVar);
        } else {
            this.A0K = null;
        }
        if (getAdDataBundle().A1l()) {
            if (this.A0K != null) {
                this.A0K.setVisibility(8);
            }
            getAdDetailsView().setVisibility(8);
            A08();
        }
        A1R();
        this.A08 = new d4(this.A03, aiVar.A07(), getAdDataBundle());
        this.A0G = new Js(this);
        this.A0H = new aI(aiVar, getAdDataBundle(), this.A0J, this.A0K, getAdDetailsView(), this.A0F, this.A0G);
        Wg wgA02 = ((Jw) this).A09.A02(getAdDataBundle());
        this.A03.A0H().A00(wgA02.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(((Jw) this).A09);
        if (wgA02.A00) {
            this.A0J.getVideoImplView().setOnClickListener(new al(this));
        } else if (U7.A1K(getAdContextWrapper())) {
            Zs.A00(this.A0J.getVideoImplView(), U7.A1L(getAdContextWrapper()), new am(this));
        }
        if (aiVar.A05().A1f()) {
            if (this.A0I.A05().A1i()) {
                this.A07 = new JR(aiVar);
            } else {
                this.A07 = new JS(aiVar);
            }
            View view = this.A07;
            ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            addView(view, layoutParams2);
            getAdDetailsView().setVisibility(8);
        }
    }

    private E1 A01(ai aiVar) {
        RelativeLayout.LayoutParams layoutParams;
        E1 e1 = (E1) aiVar.A02();
        int iA1O = A1O(aiVar.A0C());
        this.A02 = (ImageView) aiVar.A03();
        if (!A03()) {
            ImageView imageView = this.A02;
            int i = Jw.A0M;
            int i2 = Jw.A0M;
            int toolbarHeight = Jw.A0M;
            imageView.setPadding(i, i2, toolbarHeight, Jw.A0M);
            int toolbarHeight2 = Jw.A0N;
            layoutParams = new RelativeLayout.LayoutParams(toolbarHeight2, Jw.A0N);
            int toolbarHeight3 = Jw.A0L;
            layoutParams.setMargins(0, iA1O, toolbarHeight3, 0);
            layoutParams.addRule(11);
        } else {
            int toolbarHeight4 = ae.A0J;
            layoutParams = new RelativeLayout.LayoutParams(toolbarHeight4, ae.A0J);
            int i3 = A0T;
            int i4 = A0U;
            int toolbarHeight5 = A0T;
            layoutParams.setMargins(i3, i4, toolbarHeight5, A0S);
            layoutParams.addRule(9);
        }
        layoutParams.addRule(10);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        if (getAdDataBundle().A1l() && e1 != null) {
            View videoView = e1.getVideoView();
            int paddingLeft = e1.getVideoView().getPaddingLeft();
            int paddingTop = e1.getVideoView().getPaddingTop();
            int paddingRight = e1.getVideoView().getPaddingRight();
            int toolbarHeight6 = e1.getVideoView().getPaddingBottom();
            videoView.setPadding(paddingLeft, paddingTop, paddingRight, toolbarHeight6 + A0c);
        }
        layoutParams2.addRule(13);
        addView(e1, layoutParams2);
        e1.addView(this.A02, layoutParams);
        return e1;
    }

    private C0315Cw A02(ai aiVar) {
        C0315Cw c0315CwA0F = aiVar.A0F();
        c0315CwA0F.A08(-1, Jw.A0E, false);
        c0315CwA0F.setPadding(Jw.A0Q, Jw.A0Q, Jw.A0Q, Jw.A0Q);
        RelativeLayout.LayoutParams progressBarLayoutParams = new RelativeLayout.LayoutParams(-1, Jw.A0P);
        progressBarLayoutParams.addRule(12);
        addView(c0315CwA0F, progressBarLayoutParams);
        return c0315CwA0F;
    }

    private void A04() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (this.A09 != null) {
            addView(this.A09.A0T(), layoutParams);
        }
    }

    private void A05() {
        addView(new au(this.A0I.A06(), getAdDataBundle(), this.A0I.A08(), this.A0E, this.A0I.A0D()).A09(getCtaButton()));
    }

    private void A06() {
        XP.A0Z(new View[]{this.A02, getCtaButton(), getAdDetailsView(), this.A01, this.A0H, this.A0I.A0C()});
        for (dc dcVar : this.A0J.getPlugins()) {
            if (dcVar instanceof C2R) {
                this.A0J.A0j(dcVar);
                return;
            }
        }
    }

    private void A07() {
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().A0H();
            this.A0J.A0j(getAnimationPlugin());
        }
    }

    private void A08() {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        A0D(relativeLayout);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, A0Q, 0);
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams appMetadataLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        appMetadataLayoutParams.setMargins(A0Q, A0b, A0Q, A0b);
        appMetadataLayoutParams.addRule(12);
        relativeLayout2.addView(relativeLayout, layoutParams2);
        KE ctaButton = getCtaButton();
        ctaButton.setTextSize(14.0f);
        ctaButton.setIncludeFontPadding(false);
        ctaButton.setTextColor(-1);
        layoutParams2.addRule(0, ctaButton.getId());
        if (!getAdDataBundle().A1j()) {
            ctaButton.setPadding(A0O, A0O, A0O, A0O);
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(6, relativeLayout.getId());
            layoutParams.addRule(8, relativeLayout.getId());
            ctaButton.setBackgroundColor(-12549889);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            XP.A0Q(ctaButton, XP.A06(-16738826, A0N));
            ctaButton.setPadding(A0W, A0X, A0W, A0X);
            ctaButton.setStateListAnimator(null);
            XP.A0V(ctaButton);
        }
        layoutParams.addRule(11);
        if (ctaButton.getParent() != null) {
            XP.A0Z(new View[]{ctaButton});
        }
        relativeLayout2.addView(ctaButton, layoutParams);
        addView(relativeLayout2, appMetadataLayoutParams);
        relativeLayout2.bringToFront();
    }

    private void A09() {
        if (this.A06 == null) {
            return;
        }
        this.A0A = new CU(this.A06, 400, -this.A06.getToolbarHeight(), 0);
    }

    private void A0A() {
        new Ua(getAdDataBundle().A25(), getAdEventManager()).A04(UZ.A0z, null);
        if (!getAdInfo().A0V()) {
            return;
        }
        ((Jw) this).A0A.set(true);
        XP.A0R(this);
        XP.A0Z(new View[]{this.A0K, this.A0H, this.A00});
        XP.A0J(this.A06);
        Pair<EndCardController.EndCardViewType, View> endCard = this.A08.A03(getCtaButton());
        this.A00 = (View) endCard.second;
        A0E((d3) endCard.first);
        if (getAdInfo().A0K().A00() >= 0) {
            this.A0B = true;
            if (this.A06 != null) {
                this.A06.setToolbarActionMode(getAdDataBundle().A2G() ? 8 : 2);
                this.A06.setProgressImmediate(0.0f);
            }
            this.A04 = new Wd((int) getAdInfo().A0K().A00(), 20.0f, 20L, new Handler(Looper.getMainLooper()), new Jq(this));
            this.A04.A07();
        }
    }

    private void A0B() {
        if (this.A0A != null) {
            this.A0A.A42(true, false);
        }
        if (!A03() && !getAdDataBundle().A1l() && getAdDetailsAnimation() != null) {
            CU adDetailsAnimation = getAdDetailsAnimation();
            String[] strArr = A0M;
            if (strArr[3].charAt(21) == strArr[6].charAt(21)) {
                throw new RuntimeException();
            }
            A0M[1] = "NNplzEPPEJhw482VYN3vhqCWu3reteuX";
            adDetailsAnimation.A42(true, false);
        }
    }

    private void A0D(RelativeLayout relativeLayout) {
        int i;
        String formattingRatingCount;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A0R, A0R);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        aK aKVar = new aK(this.A03);
        XP.A0K(aKVar, 0);
        XP.A0I(aKVar);
        new KZ(aKVar, this.A03).A05(A0R, A0R).A07(getAdDataBundle().A23().A01());
        TextView textView = new TextView(this.A03);
        XP.A0I(textView);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setTextColor(getAdDataBundle().A1z().A01().A07(true));
        textView.setText(getAdDataBundle().A20().A0I().A0F());
        textView.setTextSize(!getAdDataBundle().A1j() ? 16.0f : 17.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        dL dLVar = this.A03;
        if (!getAdDataBundle().A1j()) {
            i = A0a;
        } else {
            i = A0Y;
        }
        aM aMVar = new aM(dLVar, i, 5, A0Z, -1);
        aMVar.setGravity(16);
        LinearLayout.LayoutParams ratingCountParams = new LinearLayout.LayoutParams(-2, -1);
        TextView textView2 = new TextView(this.A03);
        textView2.setTextColor(getAdDataBundle().A1z().A01().A07(true));
        textView2.setGravity(16);
        textView2.setIncludeFontPadding(false);
        if (!getAdDataBundle().A1j()) {
            textView2.setTextSize(13.0f);
        }
        LinearLayout.LayoutParams starRatingContainerParams = new LinearLayout.LayoutParams(-2, -1);
        starRatingContainerParams.leftMargin = A0P;
        LinearLayout linearLayout = new LinearLayout(this.A03);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        RelativeLayout.LayoutParams ratingInfoContainerParams = new RelativeLayout.LayoutParams(-2, A0V);
        ratingInfoContainerParams.topMargin = A0P / 2;
        ratingInfoContainerParams.addRule(3, textView.getId());
        linearLayout.addView(aMVar, ratingCountParams);
        linearLayout.addView(textView2, starRatingContainerParams);
        RelativeLayout.LayoutParams iconParams = new RelativeLayout.LayoutParams(-2, -2);
        iconParams.leftMargin = A0P;
        iconParams.addRule(1, aKVar.getId());
        iconParams.addRule(15);
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        relativeLayout2.addView(linearLayout, ratingInfoContainerParams);
        relativeLayout2.addView(textView);
        relativeLayout.addView(relativeLayout2, iconParams);
        relativeLayout.addView(aKVar, layoutParams);
        if (TextUtils.isEmpty(getAdDataBundle().A20().A0I().A0B())) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        aMVar.setRating(Float.parseFloat(getAdDataBundle().A20().A0I().A0B()));
        if (getAdDataBundle().A20().A0I().A08() == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(A03(0, 1, 108));
        if (!getAdDataBundle().A1j()) {
            formattingRatingCount = NumberFormat.getNumberInstance().format(Integer.parseInt(getAdDataBundle().A20().A0I().A08()));
        } else {
            formattingRatingCount = Wu.A01(Integer.parseInt(getAdDataBundle().A20().A0I().A08()));
        }
        sb.append(formattingRatingCount);
        String formattingRatingCount2 = A03(1, 1, 13);
        sb.append(formattingRatingCount2);
        String formattingRatingCount3 = sb.toString();
        textView2.setText(formattingRatingCount3);
    }

    private void A0E(d3 d3Var) {
        if (!getAdDataBundle().A20().A0K().A02().isEmpty()) {
            if (getAdDataBundle().A20().A0K().A03()) {
                this.A09 = new dA(this.A03, getAdDataBundle(), this.A0F, getCtaButton(), this.A0E, this.A0I.A08());
                XP.A0Z(new View[]{this.A06, getAdDetailsView(), this.A02});
                A04();
                return;
            }
        } else if (getAdDataBundle().A20().A0K().A03() || getAdDataBundle().A20().A0K().A04()) {
            A06();
            A05();
            return;
        }
        A0F(d3Var);
    }

    private void A0F(d3 d3Var) {
        this.A0J.A0k(false);
        this.A0J.setVisibility(8);
        if (this.A06 instanceof Nr) {
            Xm xm = this.A05;
            if (A0M[2].charAt(18) == 'X') {
                throw new RuntimeException();
            }
            String[] strArr = A0M;
            strArr[3] = "VBTxPCVQSRRVVKfJEBHdIagRaEa9moGI";
            strArr[6] = "iS4EeCSjafPAdymtQeFXdNKcyC2MGxGr";
            if (xm != null) {
                XP.A0F(this.A06);
                this.A06 = this.A05;
                XP.A0J(this.A06);
            }
        }
        switch (an.A00[d3Var.ordinal()]) {
            case 1:
                Zv oldEndCardAdDetailsView = getOldEndCardAdDetailsView();
                if (A0M[4].charAt(31) != 'A') {
                    A0M[2] = "XFfDcp5VJF8GQaNSTNs87nOmJmOzmbPV";
                    if (oldEndCardAdDetailsView == null) {
                        Zv oldEndCard = getAdDetailsView();
                        oldEndCard.setVisibility(0);
                    } else {
                        addView(oldEndCardAdDetailsView);
                    }
                    RelativeLayout.LayoutParams screenshotParams = new RelativeLayout.LayoutParams(-1, -1);
                    screenshotParams.setMargins(0, A1O(this.A06), 0, 0);
                    if (oldEndCardAdDetailsView != null) {
                        screenshotParams.addRule(2, oldEndCardAdDetailsView.getId());
                    } else {
                        Zv oldEndCard2 = getAdDetailsView();
                        screenshotParams.addRule(2, oldEndCard2.getId());
                    }
                    addView(this.A00, screenshotParams);
                    return;
                }
                throw new RuntimeException();
            case 2:
                XP.A0Z(new View[]{getAdDetailsView()});
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(Jw.A0O, Jw.A0O, Jw.A0O, Jw.A0O);
                addView(this.A00, layoutParams);
                return;
            default:
                return;
        }
    }

    public final void A1B() {
        super.A1B();
        A07();
        getAdDetailsView().A0f();
        this.A0E.removeCallbacksAndMessages(null);
    }

    public final void A1G(Mp mp, String str, double d, Bundle bundle) {
        super.A1G(mp, str, d, bundle);
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!bundle.getBoolean(A03(2, 31, 100), false)) {
            A0B();
        }
        if (bundle.getBoolean(A03(57, 18, 77), false)) {
            A0A();
        }
        if (bundle.getBoolean(A03(33, 24, 121), false)) {
            this.A0H.A07(this);
        }
        if (A03()) {
            boolean z = getAdDetailsView() instanceof KL;
            if (A0M[2].charAt(18) == 'X') {
                throw new RuntimeException();
            }
            String[] strArr = A0M;
            strArr[3] = "TYF9Gze5okVE8nAMFw0kZuTKWJAG4GPN";
            strArr[6] = "e5C8lQxoH1vEX5uTYGqpe7vBIorNDTyW";
            if (z) {
                ((KL) getAdDetailsView()).A0l();
            }
        }
    }

    public final void A1H(C00783d c00783d) {
        super.A1H(c00783d);
        if (A03()) {
            Zv adDetailsView = getAdDetailsView();
            if (A0M[0].length() == 5) {
                throw new RuntimeException();
            }
            A0M[4] = "m5gTgOd0mlzOyrsuIVxaBMecvKjJBXrq";
            removeView(adDetailsView);
        }
        A0A();
    }

    public final void A1I(DO r10) {
        super.A1I(r10);
        if (this.A07 != null && this.A07.getVisibility() == 0) {
            return;
        }
        if (A03()) {
            this.A03.A0F().AJw(Wa.A00((float) this.A0I.A05().A0h()), getResources().getConfiguration().orientation, true, false, MH.A0C(this.A0I.A04()));
        }
        A1Z(getResources().getConfiguration().orientation);
        if (getAdDataBundle().A1W()) {
            this.A0J.setOnClickListener(getCtaButton());
        }
        if (A03()) {
            getAdDetailsView().setVisibility(0);
            if (getAdDetailsView() instanceof KL) {
                ((KL) getAdDetailsView()).A0q(getResources().getConfiguration().orientation);
            }
        }
    }

    public final void A1J(C3Q c3q, int i) {
        super.A1J(c3q, i);
        int videoLengthMs = c3q.A00();
        int remainingVideoTimeInMillis = this.A0J.getDuration();
        int videoLengthMs2 = remainingVideoTimeInMillis - videoLengthMs;
        if (getAnimationPlugin() != null && videoLengthMs2 < 3000 && getAnimationPlugin().A0M()) {
            getAnimationPlugin().A0I();
        }
        if ((getAdDetailsView() instanceof KL) && !this.A0I.A05().A1i()) {
            int currentPosMs = c3q.A00();
            ((KL) getAdDetailsView()).A0o(((remainingVideoTimeInMillis * i) + currentPosMs) / 1000);
        }
    }

    public final boolean A1K() {
        return getAdInfo().A0V();
    }

    public final boolean A1M() {
        return true;
    }

    public final boolean A1N(boolean z) {
        if (z && !this.A0C && !((Jw) this).A0A.get()) {
            this.A0H.A07(this);
            return true;
        }
        if (!getAdInfo().A0V()) {
            return false;
        }
        boolean z2 = ((Jw) this).A0A.get();
        if (A0M[4].charAt(31) == 'A') {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[3] = "EPxoCM5ZHywZjaL2iUUSFMk3WFd5m6XL";
        strArr[6] = "lTBjgNJWw5Z4CB7iubQhWZLtOmC1X7yD";
        if (!z2) {
            this.A0J.A0g(dT.A08);
            return true;
        }
        return false;
    }

    public final Zv A1P(ai aiVar, Mp mp, String str) {
        double dA0h = aiVar.A05().A0h();
        if (A03()) {
            if (E1.A0T((float) dA0h)) {
                return new C01435q(aiVar.A06(), getCtaButton(), Jw.A0I, false, getColors(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05(), aiVar.A0F(), aiVar.A08(), false);
            }
            if (E1.A0V((float) dA0h)) {
                return new C01425p(aiVar.A06(), getCtaButton(), Jw.A0I, false, getColors(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05(), aiVar.A0F(), aiVar.A08(), false);
            }
            return new C01445r(aiVar.A06(), getCtaButton(), Jw.A0I, false, getColors(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05(), aiVar.A0F(), aiVar.A08(), false);
        }
        return new Jy(aiVar.A06(), getCtaButton(), Jw.A0J, mp.A0I().A00() == Mu.A05, getColors(), mp.A0J().A06(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05());
    }

    public final Jy A1Q(ai aiVar, Mp mp, String str) {
        return new Jy(aiVar.A06(), getCtaButton(), Jw.A0J, mp.A0I().A00() == Mu.A05, getColors(), mp.A0J().A06(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05());
    }

    public final void A1R() {
        super.A1R();
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().AAm(this.A0J);
        }
    }

    public final void A1W() {
        getCtaButton().A0E(A03(75, 9, 37));
    }

    public final void A1X() {
        if (getAdDetailsView() instanceof KL) {
            ((KL) getAdDetailsView()).setPlaceHolderTextForRewardsConversion(getAdDataBundle().A14());
        }
    }

    public final void A1Y() {
        new Ua(this.A0I.A05().A25(), getAdEventManager()).A04(UZ.A0h, null);
        if (this.A0I.A0C() != null) {
            Xm xmA0C = this.A0I.A0C();
            if (A0M[4].charAt(31) == 'A') {
                throw new RuntimeException();
            }
            A0M[2] = "qVUXWES3bTCAG5k5pbCpCu4g17099rEp";
            xmA0C.setVisibility(8);
            removeView(this.A0I.A0C());
        }
        removeView(this.A07);
        removeView(this.A0J);
        A07();
        removeView(getAdDetailsView());
        removeView(this.A0K);
        removeView(this.A00);
        if (this.A09 != null) {
            removeView(this.A09.A0U());
        }
        if (this.A0I.A05().A1i()) {
            A1T();
        } else {
            A1S();
        }
    }

    public final void A1Z(int i) {
        if (!A03()) {
            return;
        }
        this.A03.A0F().AJy(i);
        this.A0J.A0c(i);
        A1U(i, this.A0J, (RelativeLayout) this.A0J.getVideoView());
    }

    public final void A1a(C00833i c00833i) {
        if (this.A07 != null) {
            if (this.A07 instanceof JR) {
                ((JR) this.A07).A1O(c00833i);
            }
            if (this.A07 instanceof JS) {
                ((JS) this.A07).A1O(c00833i);
            }
            this.A07.A1B();
            ae aeVar = this.A07;
            String[] strArr = A0M;
            if (strArr[3].charAt(21) == strArr[6].charAt(21)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[3] = "wl3lZ2t8QgZzPvgxh0a22wDB24cvqHL6";
            strArr2[6] = "goKzKnMqtJl7yehw7GAGrdNRW8UKCTH6";
            removeView(aeVar);
            this.A07 = null;
        }
        getAdDetailsView().setVisibility(0);
    }

    public int getCloseButtonStyle() {
        if (this.A0B) {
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
        if (this.A07 != null) {
            ae aeVar = this.A07;
            if (A0M[0].length() == 5) {
                throw new RuntimeException();
            }
            A0M[4] = "EpyE2nRNkziEqwhglEeRfTluajKoT9IB";
            if (aeVar.getVisibility() == 0) {
                getAdDetailsView().setVisibility(8);
                return;
            }
        }
        if (getAdDataBundle().A20().A0K().A03() && this.A09 != null && ((Jw) this).A0A.get()) {
            this.A09.A0W(configuration.orientation);
        }
        if (this.A09 != null || ((Jw) this).A0A.get()) {
            Zv oldEndCardAdDetailsView = getOldEndCardAdDetailsView();
            if (oldEndCardAdDetailsView != null) {
                oldEndCardAdDetailsView.A0h(configuration.orientation);
                return;
            }
            return;
        }
        A1Z(configuration.orientation);
    }

    public void setVideoAdViewListener(ce ceVar) {
        if (this.A07 instanceof JR) {
            ((JR) this.A07).setVideoAdViewListener(ceVar);
        }
        if (this.A07 instanceof JS) {
            ((JS) this.A07).setVideoAdViewListener(ceVar);
        }
    }
}
