package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0048Jw extends ae implements Wf {
    public static byte[] A0B;
    public static String[] A0C = {"OqBcBxPX2ZziMc2IT6MCTLtQAfN", "zbHyi1ztTRv4YAmmT0P0cBLwkAbgbibY", "SGCBgG4YDDdHsd7wreTLkUhlfmq", "6SoBxKZAX5xZewPuDXqUB5F5Zi6ZkxRk", "Ec2XCBDA1LqSXAKcLbhR3N0Z6X2H9u1y", "7uWZE4LuLIesc8VJARyN", "MrB", "uRKWJ0Ox"};
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;
    public static final int A0M;
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public static final int A0Q;
    public C0050Jy A00;
    public D9 A01;
    public Co A02;
    public CU A03;
    public final Handler A04;
    public final hy A05;
    public final C0118Mp A06;
    public final Xn A07;
    public final Zv A08;
    public final C0363Wh A09;
    public final AtomicBoolean A0A;

    public static String A0L(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0M() {
        A0B = new byte[]{-117, -96, -104, -104, -104, -104, -104, -104, -104, 60, 72, 70, 7, 63, 58, 60, 62, 59, 72, 72, 68, 7, 58, 61, 76, 7, 66, 71, 77, 62, 75, 76, 77, 66, 77, 66, 58, 69, 7, 60, 69, 66, 60, 68, 62, 61, 64, 76, 74, 11, 67, 62, 64, 66, 63, 76, 76, 72, 11, 62, 65, 80, 11, 70, 75, 81, 66, 79, 80, 81, 70, 81, 70, 62, 73, 11, 67, 70, 75, 70, 80, 69, 60, 62, 64, 81, 70, 83, 70, 81, 86, 23, 10, 28, 6, 23, 9, 10, 9, 4, 27, 14, 9, 10, 20};
    }

    public abstract Zv A1P(ai aiVar, C0118Mp c0118Mp, String str);

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=14; index=14
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final void A1T() {
        LinearLayout linearLayout = new LinearLayout(((ae) this).A06.A06());
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(((ae) this).A06.A06());
        textView.setText(((ae) this).A06.A05().A18());
        textView.setTextColor(-1);
        XP.A0W(textView, true, 24);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(ae.A0F, 0, ae.A0F, ae.A0A);
        textView.setGravity(1);
        textView.setLayoutParams(layoutParams2);
        aK aKVar = new aK(((ae) this).A06.A06());
        aKVar.setRadius(15);
        XP.A0K(aKVar, 0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(A0G, A0G);
        layoutParams3.gravity = 17;
        aKVar.setLayoutParams(layoutParams3);
        new KZ(aKVar, ((ae) this).A06.A06()).A05(A0G, A0G).A07(((ae) this).A06.A05().A23().A01());
        TextView textView2 = new TextView(((ae) this).A06.A06());
        textView2.setText(String.format(Locale.US, ((ae) this).A06.A05().A19(), ((ae) this).A06.A05().A20().A0I().A0F()));
        textView2.setTextColor(-1);
        XP.A0W(textView2, false, 17);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(ae.A0D, ae.A0A, ae.A0D, 0);
        textView2.setGravity(1);
        textView2.setLayoutParams(layoutParams4);
        linearLayout.addView(textView);
        linearLayout.addView(aKVar);
        linearLayout.addView(textView2);
        addView(linearLayout);
        addView(A0I());
        if (this.A05.A2H() && this.A05.A2I()) {
            addView(A00(((ae) this).A06.A06(), ((ae) this).A06.A05(), ((ae) this).A06.A08(), Z5.A05, ((ae) this).A06.A0D(), this.A04));
        }
    }

    static {
        A0M();
        A0J = (int) (AbstractC0367Wl.A02 * 48.0f);
        A0I = (int) (AbstractC0367Wl.A02 * 80.0f);
        A0G = (int) (AbstractC0367Wl.A02 * 120.0f);
        A0H = (int) (AbstractC0367Wl.A02 * 128.0f);
        A0O = (int) (AbstractC0367Wl.A02 * 16.0f);
        A0D = (int) (AbstractC0367Wl.A02 * 4.0f);
        A0N = (int) (AbstractC0367Wl.A02 * 44.0f);
        A0L = (int) (AbstractC0367Wl.A02 * 8.0f);
        A0M = (int) (AbstractC0367Wl.A02 * 12.0f);
        A0Q = (int) (AbstractC0367Wl.A02 * 12.0f);
        A0P = (int) (AbstractC0367Wl.A02 * 26.0f);
        A0K = (int) (AbstractC0367Wl.A02 * 10.0f);
        A0E = OP.A02(-1, 77);
        A0F = OP.A02(A0E, 90);
    }

    public AbstractC0048Jw(ai aiVar, boolean z) {
        super(aiVar, z);
        this.A04 = new Handler(Looper.getMainLooper());
        this.A0A = new AtomicBoolean(false);
        this.A05 = aiVar.A05();
        this.A09 = C0363Wh.A00(aiVar.A06(), this.A05, this);
        this.A06 = this.A05.A20();
        this.A08 = A0J(aiVar);
        if (this.A05.A1m()) {
            this.A08.setVisibility(8);
        }
        if (this.A05.A1m() && !getAdDataBundle().A20().A0K().A03()) {
            this.A00 = A0K(aiVar);
        }
        Xm xmA0C = aiVar.A0C();
        this.A07 = aiVar.A0D();
        if (xmA0C != null) {
            xmA0C.setLayoutParams(new RelativeLayout.LayoutParams(-1, xmA0C.getToolbarHeight()));
            xmA0C.setPageDetailsVisible(false);
        }
    }

    private ImageView A0I() {
        ImageView imageView = new ImageView(((ae) this).A06.A06());
        imageView.setImageBitmap(Bitmap.createScaledBitmap(XY.A01(XX.A0g), ae.A0C, ae.A0C, true));
        imageView.setColorFilter(-1);
        GradientDrawable circleBackground = new GradientDrawable();
        circleBackground.setShape(1);
        circleBackground.setColor(Color.parseColor(A0L(0, 9, 6)));
        imageView.setBackground(circleBackground);
        imageView.setPadding(A0K, A0K, A0K, A0K);
        imageView.setOnClickListener(new aZ(this));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, ae.A0G, ae.A0A, 0);
        layoutParams.addRule(11);
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    private Zv A0J(ai aiVar) {
        String clickEvent;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (this.A05.A1m()) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        }
        layoutParams.addRule(12);
        if (aiVar.A05().A0v().equals(A0L(91, 14, 67))) {
            clickEvent = dh.A04.A03();
        } else {
            clickEvent = A0L(9, 37, 119);
        }
        Zv zvA1P = A1P(aiVar, this.A06, clickEvent);
        zvA1P.getCTAButton().getCtaActionHelper().A08(this.A05);
        zvA1P.getCTAButton().setCreativeAsCtaLoggingHelper(this.A09);
        this.A03 = new CU(zvA1P, 400, 100, 0);
        XP.A0I(zvA1P);
        zvA1P.A0h(aiVar.A00());
        if (U7.A17(aiVar.A06())) {
            zvA1P.A0g();
            if (aiVar.A0C() != null) {
                aiVar.A0C().setCTAClickListener(getCtaButton());
            }
        }
        addView(zvA1P, layoutParams);
        zvA1P.getCTAButton().A0F(this.A05, aiVar.A0C());
        return zvA1P;
    }

    private C0050Jy A0K(ai aiVar) {
        String strA0L;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        if (aiVar.A05().A0v().equals(A0L(91, 14, 67))) {
            dh dhVar = dh.A04;
            String[] strArr = A0C;
            if (strArr[0].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            A0C[6] = "";
            strA0L = dhVar.A03();
        } else {
            strA0L = A0L(9, 37, 119);
        }
        C0050Jy c0050JyA1Q = A1Q(aiVar, this.A06, strA0L);
        if (c0050JyA1Q == null) {
            return null;
        }
        c0050JyA1Q.getCTAButton().getCtaActionHelper().A08(this.A05);
        c0050JyA1Q.getCTAButton().setCreativeAsCtaLoggingHelper(this.A09);
        XP.A0I(c0050JyA1Q);
        c0050JyA1Q.A0h(aiVar.A00());
        if (U7.A17(aiVar.A06())) {
            c0050JyA1Q.A0g();
            if (aiVar.A0C() != null) {
                aiVar.A0C().setCTAClickListener(getCtaButton());
            }
            if (aiVar.A0B() != null) {
                aiVar.A0B().setCTAClickListener(getCtaButton());
            }
        }
        c0050JyA1Q.setLayoutParams(layoutParams);
        c0050JyA1Q.getCTAButton().A0F(this.A05, aiVar.A0C());
        return c0050JyA1Q;
    }

    public void A1B() {
        super.A1B();
        this.A04.removeCallbacksAndMessages(null);
        if (this.A05 != null && this.A05.A20().A0L() != null) {
            WX.A06(((ae) this).A06.A06().A02(), this.A05.A20().A0L());
        }
        this.A09.A03();
    }

    public void A1G(C0118Mp c0118Mp, String str, double d, Bundle bundle) {
        super.A1G(c0118Mp, str, d, bundle);
        this.A08.setInfo(c0118Mp.A0I(), c0118Mp.A0J(), str, this.A05.A23().A01(), ((ae) this).A06.A09(), null);
        if (this.A00 != null) {
            this.A00.setInfo(c0118Mp.A0I(), c0118Mp.A0J(), str, this.A05.A23().A01(), ((ae) this).A06.A09(), null);
        }
    }

    public final int A1O(Xm xm) {
        return xm == null ? Xm.A00 : xm.getToolbarHeight();
    }

    public C0050Jy A1Q(ai aiVar, C0118Mp c0118Mp, String str) {
        return null;
    }

    public void A1R() {
        View expandableLayout = getAdDetailsView().getExpandableLayout();
        if (expandableLayout != null) {
            this.A01 = new D9(true, false);
            if (this.A02 != null) {
                this.A01.A0L(this.A02);
            }
            C0127My c0127MyA01 = this.A05.A1z().A01();
            this.A01.A0L(new CY(getAdDetailsView().getCTAButton(), 300, -1, c0127MyA01.A0A(true)));
            Drawable startDrawable = XP.A08(A0E, A0F, A0D);
            this.A01.A0L(new Cp(getAdDetailsView().getCTAButton(), 300, startDrawable, XP.A05(c0127MyA01.A09(true), A0D)));
            this.A01.A0L(new CZ(expandableLayout, 150, false));
            this.A01.A0K(2300);
        }
    }

    public final void A1S() {
        LinearLayout linearLayout = new LinearLayout(((ae) this).A06.A06());
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        linearLayout.setLayoutParams(layoutParams);
        TextView textView = new TextView(((ae) this).A06.A06());
        textView.setText(((ae) this).A06.A05().A0z());
        textView.setTextColor(-1);
        XP.A0W(textView, false, 15);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(A0O, A0O, A0O, A0O);
        textView.setGravity(1);
        textView.setLayoutParams(layoutParams2);
        aE aEVar = new aE(((ae) this).A06.A06(), 0, -13524404, XX.A0q);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(A0J, A0J);
        layoutParams3.gravity = 17;
        aEVar.setLayoutParams(layoutParams3);
        linearLayout.addView(aEVar);
        linearLayout.addView(textView);
        addView(linearLayout);
    }

    public final void A1U(int i, ViewGroup viewGroup, RelativeLayout relativeLayout) {
        if (getAdDetailsView() instanceof KL) {
            if ((getAdDetailsView() instanceof 5r) || (getAdDetailsView() instanceof 5q)) {
                XP.A0H(getAdDetailsView());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                if (getResources().getConfiguration().orientation == 2) {
                    layoutParams.addRule(1, relativeLayout.getId());
                    getAdDetailsView().setLayoutParams(layoutParams);
                    viewGroup.addView(getAdDetailsView());
                } else {
                    addView(getAdDetailsView(), layoutParams);
                }
            }
            getAdDetailsView().A0h(i);
            ((KL) getAdDetailsView()).A0s(viewGroup, relativeLayout, i);
        }
    }

    public final /* synthetic */ void A1V(View view) {
        this.A07.A4b(A0L(46, 45, 123));
    }

    public hy getAdDataBundle() {
        return this.A05;
    }

    public CU getAdDetailsAnimation() {
        return this.A03;
    }

    public Zv getAdDetailsView() {
        return this.A08;
    }

    public C0118Mp getAdInfo() {
        return this.A06;
    }

    public D9 getAnimationPlugin() {
        return this.A01;
    }

    public Zv getOldEndCardAdDetailsView() {
        if (this.A00 != null && this.A05.A1m() && !this.A05.A20().A0K().A03()) {
            this.A00.A0i();
        }
        return this.A00;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A0A.get() && (this.A05.A20().A0K().A02().isEmpty() || this.A05.A20().A0K().A03() || this.A05.A1b())) {
            return;
        }
        getAdDetailsView().A0h(configuration.orientation);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View expandableLayout;
        super.onLayout(z, i, i2, i3, i4);
        if (!this.A05.A20().A0K().A03() && !this.A05.A1b() && !this.A05.A1m() && (expandableLayout = getAdDetailsView().getExpandableLayout()) != null && z && this.A02 == null) {
            this.A02 = new Co(expandableLayout, 300, expandableLayout.getHeight(), 0);
            this.A01.A0L(this.A02);
            this.A01.A0J();
        }
    }
}
