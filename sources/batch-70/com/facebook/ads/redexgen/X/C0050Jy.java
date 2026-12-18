package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.text.NumberFormat;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0050Jy extends Zv {
    public static byte[] A0J;
    public static String[] A0K = {"U1MfpI1C6bH5E6SUUi1isARh9jp", "U", "Ubu5RVHkDHh3GnMyAX4EkYenDqWvQs6J", "Crj7vvGLMnYJtX1VpNFn8xcnVkyg9fPV", "3oNG9AhO9bk5LTGV0GcEQxoD", "h", "kfjfnNCZtD", "orAcnrCTNYiJWv2aZLW"};
    public static final int A0L;
    public static final int A0M;
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public static final int A0T;
    public static final int A0U;
    public static final int A0V;
    public int A00;
    public int A01;
    public LinearLayout A02;
    public TextView A03;
    public TextView A04;
    public TextView A05;
    public C0125Mw A06;
    public C0127My A07;
    public C0128Mz A08;
    public aM A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final LinearLayout A0D;
    public final RelativeLayout A0E;
    public final RelativeLayout A0F;
    public final TextView A0G;
    public final dL A0H;
    public final boolean A0I;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0J, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 95);
        }
        return new String(bArrCopyOfRange);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=9; index=9
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:289)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    private void A04() {
        this.A0E.removeAllViews();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.bottomMargin = A0O;
        this.A0E.setLayoutParams(layoutParams);
        XP.A0I(this.A0E);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(((Zv) this).A04, ((Zv) this).A04);
        layoutParams2.addRule(15);
        layoutParams2.addRule(9);
        this.A0E.addView(((Zv) this).A09, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.leftMargin = A0P;
        layoutParams3.addRule(1, ((Zv) this).A09.getId());
        layoutParams3.addRule(15);
        this.A0E.addView(this.A0F, layoutParams3);
        this.A0F.removeAllViews();
        XP.A0I(this.A05);
        this.A05.setLayoutParams(Zv.A0B);
        this.A05.setTextColor(this.A0B ? this.A07.A07(true) : -1);
        XP.A0W(this.A05, true, 18);
        this.A0F.addView(this.A05);
        this.A02.setOrientation(0);
        this.A02.setGravity(16);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, A0Q);
        layoutParams4.topMargin = A0P / 2;
        layoutParams4.addRule(3, this.A05.getId());
        this.A0F.addView(this.A02, layoutParams4);
        this.A02.removeAllViews();
        this.A09.setGravity(16);
        this.A02.addView(this.A09, new LinearLayout.LayoutParams(-2, -1));
        this.A04.setTextColor(this.A0B ? this.A07.A07(true) : -1);
        this.A04.setGravity(16);
        this.A04.setIncludeFontPadding(false);
        XP.A0W(this.A04, false, 14);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams5.leftMargin = A0P;
        this.A02.addView(this.A04, layoutParams5);
    }

    public static void A09() {
        A0J = new byte[]{-80, -64};
    }

    static {
        A09();
        A0U = OP.A02(-1, 77);
        A0O = (int) (AbstractC0367Wl.A02 * 12.0f);
        A0P = (int) (AbstractC0367Wl.A02 * 8.0f);
        A0L = (int) (AbstractC0367Wl.A02 * 26.0f);
        A0N = (int) (AbstractC0367Wl.A02 * 144.0f);
        A0M = (int) (AbstractC0367Wl.A02 * 48.0f);
        A0Q = (int) (AbstractC0367Wl.A02 * 16.0f);
        A0V = (int) (AbstractC0367Wl.A02 * 14.0f);
        A0R = (int) (OE.A08 * 21.0f);
        A0S = (int) (OE.A08 * 12.0f);
        A0T = (int) (OE.A08 * 10.0f);
    }

    public C0050Jy(dL dLVar, KE ke, int i, boolean z, C0127My c0127My, boolean z2, String str, US us, Xn xn, eX eXVar, XH xh, N3 n3, boolean z3, String str2, boolean z4) {
        super(dLVar, ke, i, c0127My, z2, str, us, xn, eXVar, xh, n3, z3, str2);
        this.A0C = false;
        this.A00 = 0;
        this.A01 = 0;
        this.A0A = true;
        this.A0H = dLVar;
        ((Zv) this).A09.setFullCircleCorners(z);
        setPadding(A0O, A0O, A0O, A0L);
        this.A0E = new RelativeLayout(getContext());
        this.A05 = new TextView(getContext());
        this.A02 = new LinearLayout(getContext());
        this.A09 = new aM(this.A0H, A0V, 5, A0U, -1);
        this.A0F = new RelativeLayout(getContext());
        this.A0D = new LinearLayout(getContext());
        this.A04 = new TextView(getContext());
        this.A03 = new TextView(getContext());
        ((Zv) this).A06.addView(this.A0E);
        ((Zv) this).A06.addView(this.A0D);
        this.A0G = new TextView(getContext());
        this.A07 = c0127My;
        this.A0I = U7.A17(dLVar);
        XP.A0P(this, dLVar);
        this.A0B = U7.A2U(this.A0H);
        A0i();
        if (z4) {
            this.A03.setVisibility(8);
            this.A0D.setVisibility(8);
        }
    }

    public C0050Jy(dL dLVar, KE ke, int i, boolean z, C0127My c0127My, boolean z2, String str, US us, Xn xn, eX eXVar, XH xh, hy hyVar) {
        this(dLVar, ke, i, z, c0127My, false, str, us, xn, eXVar, xh, hyVar.A21(), hyVar.A1c(), hyVar.A0x(), hyVar.A1k());
    }

    private GradientDrawable A00(int i, float f) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setCornerRadius(f);
        drawable.setColor(i);
        return drawable;
    }

    private void A02() {
        ((Zv) this).A08.setPadding(0, 0, 0, 0);
        ((Zv) this).A08.setLayoutParams(new LinearLayout.LayoutParams(-1, A0M));
    }

    private void A03() {
        LinearLayout.LayoutParams layoutParams;
        this.A0D.setOrientation(1);
        this.A0D.setPadding(0, 0, 0, A0O);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(3, this.A0E.getId());
        this.A0D.setLayoutParams(layoutParams2);
        this.A0D.removeAllViews();
        this.A03.setMaxLines(2);
        this.A03.setEllipsize(TextUtils.TruncateAt.END);
        this.A03.setGravity(16);
        this.A03.setTextColor(this.A0B ? this.A07.A06(true) : -1);
        XP.A0W(this.A03, false, 16);
        if (this.A0I) {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
        } else {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        }
        this.A0D.addView(this.A03, layoutParams);
    }

    private void A05() {
        if (((Zv) this).A01 != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            ((Zv) this).A01.setPadding(0, 0, 0, A0S);
            ((Zv) this).A01.setText(((Zv) this).A02);
            ((Zv) this).A01.setTextColor(-1);
            XP.A0W(((Zv) this).A01, false, 15);
            ((Zv) this).A01.setLayoutParams(layoutParams);
        }
    }

    private void A06() {
        if (((Zv) this).A00 != null) {
            ((Zv) this).A00.removeAllViews();
            ((Zv) this).A00.setOrientation(1);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            layoutParams.setMargins(0, A0R, 0, A0R);
            ((Zv) this).A00.setGravity(17);
            ((Zv) this).A00.setPadding(A0S, A0S, A0S, A0S);
            ((Zv) this).A00.setLayoutParams(layoutParams);
            XP.A0Q(((Zv) this).A00, A00(-1121112787, A0T));
            A05();
            A02();
            if (((Zv) this).A01 != null) {
                ((Zv) this).A00.addView(((Zv) this).A01);
            }
            ((Zv) this).A00.addView(((Zv) this).A08);
        }
    }

    private void A07() {
        LinearLayout.LayoutParams layoutParams;
        this.A0G.setMaxLines(1);
        this.A0G.setEllipsize(TextUtils.TruncateAt.END);
        this.A0G.setGravity(17);
        this.A0G.setTextColor(this.A0B ? this.A07.A07(true) : -1);
        this.A0G.setAllCaps(true);
        XP.A0W(this.A0G, false, 12);
        new LinearLayout.LayoutParams(-1, -2);
        if (this.A0I) {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
        } else {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
        }
        layoutParams.topMargin = A0O;
        this.A0G.setLayoutParams(layoutParams);
    }

    private void A08() {
        if (this.A06 == null) {
            return;
        }
        TextView textView = this.A05;
        C0125Mw c0125Mw = this.A06;
        if (A0K[2].charAt(28) == 'n') {
            throw new RuntimeException();
        }
        A0K[2] = "SIvKbfulzllrpdkfdrym2tho7PogZ3oV";
        textView.setText(c0125Mw.A0F());
        this.A03.setText(this.A06.A04());
        this.A0G.setText(this.A06.A0D());
        if (TextUtils.isEmpty(this.A08.A04())) {
            XP.A0F(((Zv) this).A08);
        }
        if (TextUtils.isEmpty(this.A06.A0D())) {
            XP.A0F(this.A0G);
        }
        if (TextUtils.isEmpty(this.A06.A0B())) {
            this.A02.setVisibility(8);
            return;
        }
        this.A02.setVisibility(0);
        this.A09.setRating(Float.parseFloat(this.A06.A0B()));
        if (this.A06.A08() == null) {
            return;
        }
        this.A04.setText(A01(0, 1, 41) + NumberFormat.getNumberInstance().format(Integer.parseInt(this.A06.A08())) + A01(1, 1, 56));
    }

    private final void A0A() {
        setWeightSum(5.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = !((Zv) this).A03 ? 4.0f : 3.0f;
        layoutParams.bottomMargin = A0L - A0O;
        ((Zv) this).A06.setLayoutParams(layoutParams);
        XP.A0H(((Zv) this).A06);
        addView(((Zv) this).A06);
        if (!((Zv) this).A03) {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, A0M);
            layoutParams2.bottomMargin = A0L / 2;
            layoutParams2.weight = 1.0f;
            layoutParams2.gravity = 80;
            ((Zv) this).A08.setLayoutParams(layoutParams2);
            ((Zv) this).A08.setMinWidth(A0N);
            XP.A0H(((Zv) this).A08);
            addView(((Zv) this).A08);
        } else if (((Zv) this).A00 != null) {
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
            layoutParams3.weight = 2.0f;
            ((Zv) this).A00.setLayoutParams(layoutParams3);
            ((Zv) this).A00.requestLayout();
        }
        XP.A0H(this.A0G);
        LinearLayout.LayoutParams socialContextParams = new LinearLayout.LayoutParams(-1, -1);
        socialContextParams.topMargin = 0;
        socialContextParams.bottomMargin = A0P;
        this.A0D.addView(this.A0G, socialContextParams);
        this.A0D.setPadding(0, 0, 0, 0);
        this.A0G.setGravity(3);
    }

    private final void A0B() {
        ((Zv) this).A06.setLayoutParams(Zv.A0B);
        A04();
        A03();
        if (!((Zv) this).A03) {
            A02();
        } else {
            A06();
        }
        A07();
        A08();
        XP.A0H(((Zv) this).A06);
        if (!((Zv) this).A03) {
            KE ke = ((Zv) this).A08;
            if (A0K[5].length() == 26) {
                throw new RuntimeException();
            }
            A0K[5] = "AjTT";
            XP.A0H(ke);
        }
        addView(((Zv) this).A06);
        if (!((Zv) this).A03) {
            KE ke2 = ((Zv) this).A08;
            if (A0K[4].length() != 24) {
                addView(ke2);
            } else {
                A0K[4] = "rq1KML2CIBWnAolyigIp8Fd7";
                addView(ke2);
            }
        } else if (((Zv) this).A00 != null) {
            addView(((Zv) this).A00);
        }
        XP.A0H(this.A0G);
        addView(this.A0G);
    }

    public final void A0g() {
        super.A0g();
        this.A09.setOnClickListener(((Zv) this).A05);
        this.A0G.setOnClickListener(((Zv) this).A05);
        this.A04.setOnClickListener(((Zv) this).A05);
        this.A03.setOnClickListener(((Zv) this).A05);
        this.A05.setOnClickListener(((Zv) this).A05);
    }

    public final void A0h(int i) {
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.A0A = z;
        setOrientation(this.A0A ? 1 : 0);
        A0i();
        bringToFront();
    }

    public final void A0i() {
        removeAllViews();
        if (this.A0A) {
            A0B();
        } else {
            A0A();
        }
    }

    public final View getExpandableLayout() {
        return this.A0D;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.A00 == 0) {
            this.A00 = this.A03.getHeight();
            this.A01 = this.A0G.getHeight();
        }
    }

    public void setInfo(C0125Mw c0125Mw, C0128Mz c0128Mz, String str, String str2, InterfaceC0377Wv interfaceC0377Wv, a4 a4Var) {
        super.setInfo(c0125Mw, c0128Mz, str, str2, interfaceC0377Wv, a4Var);
        this.A06 = c0125Mw;
        this.A08 = c0128Mz;
        A08();
    }

    public void setTitleMaxLines(int i) {
        this.A05.setMaxLines(i);
        this.A05.setEllipsize(TextUtils.TruncateAt.END);
    }
}
