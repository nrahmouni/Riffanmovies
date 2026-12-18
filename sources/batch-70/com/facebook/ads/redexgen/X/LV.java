package com.facebook.ads.redexgen.X;

import android.transition.ChangeBounds;
import android.transition.Explode;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class LV extends Yd {
    public static String[] A03 = {"ps9u6Kn8p", "fRCCllxRFm9XYnsS5Nz0CDYYbd8rz98F", "veZY5LUK4HkumILqtvhVtf9OT9QK1Jmh", "8c6Edyt19YE2bwpDp37rWBgdyfN4I4si", "Dgwj6SSLqT", "biYcUlACC5CMDg3zbjwwDR7mq5XP76DA", "rp5V5gFYHfFnaijOqqdMDMWavMrEx7HP", "ycj43TNZcka4uMSCxDz6fuqQ2r9gi3g6"};
    public static final int A04 = (int) (AbstractC0367Wl.A02 * 8.0f);
    public final RelativeLayout A00;
    public final O2 A01;
    public final dL A02;

    public LV(dL dLVar, US us, String str, N9 n9, Xo xo, Xn xn) {
        super(dLVar, us, str, n9, xo, xn);
        this.A02 = dLVar;
        this.A01 = O3.A00(dLVar.A02());
        this.A00 = new RelativeLayout(getContext());
        addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
        XP.A0K(this.A00, -1728053248);
        this.A00.setOnClickListener(new Yi(this));
    }

    public static RelativeLayout.LayoutParams A00(boolean z) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, z ? -1 : -2);
        layoutParams.addRule(12);
        return layoutParams;
    }

    private void A01() {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new ChangeBounds()).addTransition(new Explode());
        XP.A0T(this, transitionSet);
    }

    public final void A0N() {
        O6 o6A0A = this.A01.A0A();
        Ys ys = new Ys(this.A02);
        ys.setInfo(XX.A0Y, this.A01.A0H(), this.A01.A0G());
        ys.setOnClickListener(new Yj(this));
        O6 o6A0B = this.A01.A0B();
        Ys ys2 = new Ys(this.A02);
        ys2.setInfo(XX.A0p, this.A01.A0L(), this.A01.A0K());
        ys2.setOnClickListener(new Yk(this));
        Ys ys3 = new Ys(this.A02);
        ys3.setInfo(XX.A06, this.A01.A0M(), "");
        ys3.setOnClickListener(new Yl(this));
        LinearLayout.LayoutParams itemParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setClickable(true);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A04 * 2, A04, A04 * 2, A04);
        XP.A0K(linearLayout, -1);
        if (!o6A0A.A05().isEmpty()) {
            linearLayout.addView(ys, itemParams);
        }
        if (!o6A0B.A05().isEmpty()) {
            linearLayout.addView(ys2, itemParams);
        }
        linearLayout.addView(ys3, itemParams);
        A01();
        this.A00.removeAllViews();
        this.A00.addView(linearLayout, A00(false));
    }

    public final void A0O() {
        XP.A0G(this);
        this.A00.removeAllViews();
        XP.A0H(this);
    }

    public final void A0P(O6 o6, O4 o4) {
        String strA0E;
        int i;
        String strA01;
        if (o4 == O4.A05) {
            return;
        }
        boolean z = o4 == O4.A06;
        Yb yb = new Yb(this.A02, ((Yd) this).A0B);
        if (z) {
            O2 o2 = this.A01;
            if (A03[4].length() != 10) {
                throw new RuntimeException();
            }
            A03[6] = "KfE81dulHFmzGO7NxqDM7oaE1pV2dKkX";
            strA0E = o2.A0F();
        } else {
            strA0E = this.A01.A0E();
        }
        Yb ybA0E = yb.A0I(strA0E).A0H(this.A01.A0D()).A0F(o6.A04()).A0E(z ? XX.A0p : XX.A0Y);
        if (z) {
            i = -552389;
        } else {
            i = -13272859;
        }
        Yb ybA0D = ybA0E.A0D(i);
        if (((Yd) this).A0A != null) {
            N9 n9 = ((Yd) this).A0A;
            if (A03[1].charAt(11) != 'X') {
                strA01 = n9.A01();
            } else {
                A03[0] = "vLdx3pZGf";
                strA01 = n9.A01();
            }
        } else {
            strA01 = "";
        }
        Yc adHiddenView = ybA0D.A0G(strA01).A0M();
        XP.A0K(adHiddenView, -1);
        XP.A0R(this);
        this.A00.removeAllViews();
        this.A00.addView(adHiddenView, A00(true));
    }

    public final void A0Q(O6 o6, O4 o4) {
        String strA0H;
        boolean z = o4 == O4.A06;
        dL dLVar = this.A02;
        Yf yf = ((Yd) this).A0B;
        if (z) {
            strA0H = this.A01.A0L();
        } else {
            strA0H = this.A01.A0H();
        }
        Yv yv = new Yv(dLVar, o6, yf, strA0H, z ? XX.A0p : XX.A0Y);
        yv.setClickable(true);
        XP.A0K(yv, -1);
        yv.setPadding(A04 * 2, A04, A04 * 2, A04);
        A01();
        this.A00.removeAllViews();
        RelativeLayout relativeLayout = this.A00;
        String[] strArr = A03;
        if (strArr[3].charAt(9) == strArr[5].charAt(9)) {
            throw new RuntimeException();
        }
        A03[1] = "OoQvJ70CiRWXlhIiWSDPNsGTFrOY4nX1";
        relativeLayout.addView(yv, A00(false));
    }

    public final boolean A0R() {
        return false;
    }
}
