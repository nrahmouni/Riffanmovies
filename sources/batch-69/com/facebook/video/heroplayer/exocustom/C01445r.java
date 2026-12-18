package com.facebook.video.heroplayer.exocustom;

import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.KL;
import com.facebook.ads.redexgen.X.My;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.XH;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.Xn;
import com.facebook.ads.redexgen.X.Zv;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.eX;
import com.facebook.ads.redexgen.X.hy;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5r, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01445r extends KL {
    public static String[] A00 = {"G", "KzTy2hy9hhtw1RMGA4AWQtLCSBRvIgNx", "TFXx3faCMHKsw8ZQwSQJp4p3qrvSFGQZ", "FDPqMwfpfrBnIs9VqOwKhGqv0efVrSDC", "w99CmZO3gVFe1JaqJ0AV2MifxVBEUT0K", "IReileYPgfNfW", "Qab6Yr7DAj1gKX83C9lxa", "vvhOodmvLfB1cs4WARwmrAXLlmUlw4y7"};
    public static final int A01 = (int) (Wl.A02 * 152.0f);

    public C01445r(dL dLVar, KE ke, int i, boolean z, My my, String str, US us, Xn xn, eX eXVar, XH xh, hy hyVar, C0315Cw c0315Cw, Ua ua, boolean z2) {
        super(dLVar, ke, i, z, my, false, str, us, xn, eXVar, xh, hyVar, c0315Cw, ua, z2);
        int i2 = getResources().getConfiguration().orientation;
        A00();
        A07(i2);
        A09(i2);
        XP.A0I(((KL) this).A0P);
        A06(i2);
        A02(i2);
        A05(i2);
        A04(i2);
        A03(i2);
        A08(i2);
        A0A(((KL) this).A04, i2);
        addView(((KL) this).A0O);
    }

    private void A00() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        int i = (int) (getResources().getDisplayMetrics().widthPixels * 0.1f);
        layoutParams.setMargins(i, 0, i, 0);
        ((KL) this).A0N.setLayoutParams(layoutParams);
    }

    private void A01(int i) {
        if (((Zv) this).A08.getParent() != null) {
            KE ke = ((Zv) this).A08;
            if (A00[6].length() != 21) {
                throw new RuntimeException();
            }
            A00[6] = "77Sm8WMgdJozvQKOpKshJ";
            XP.A0H(ke);
        }
        if (i == 1) {
            A0u(((KL) this).A0O);
            ((KL) this).A0O.addView(((KL) this).A0I);
            ((KL) this).A0O.addView(((KL) this).A0U);
            ((KL) this).A0O.addView(((Zv) this).A08);
            ((KL) this).A0O.addView(((KL) this).A0K);
            ((KL) this).A0O.addView(((KL) this).A0J);
        } else {
            ((KL) this).A0N.addView(((Zv) this).A09);
            ((KL) this).A0N.addView(((KL) this).A0Q);
            ((KL) this).A0N.addView(((KL) this).A0P);
            ((KL) this).A0N.addView(((Zv) this).A08);
            ((KL) this).A0N.addView(((KL) this).A0U);
            A0u(((KL) this).A0N);
            ((KL) this).A0N.addView(((KL) this).A0I);
            ((KL) this).A0O.addView(((KL) this).A0J);
            ((KL) this).A0O.addView(((KL) this).A0N);
            ((KL) this).A0O.addView(((KL) this).A0K);
        }
        if (((KL) this).A0Y) {
            A0n();
        }
    }

    private void A02(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((KL) this).A0K.getLayoutParams();
        layoutParams.setMargins(0, 0, KL.A0r, 0);
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        ((KL) this).A0K.setLayoutParams(layoutParams);
        ((KL) this).A0K.setPadding(KL.A0u, KL.A0u, 0, 0);
    }

    private void A03(int i) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, KL.A0b);
        if (i == 1) {
            layoutParams.setMargins(KL.A0r, 0, KL.A0r, KL.A0l);
            layoutParams.addRule(2, ((KL) this).A0U.getId());
        } else {
            layoutParams.setMargins(0, 0, 0, 0);
            layoutParams.addRule(3, ((KL) this).A0I.getId());
        }
        layoutParams.addRule(14);
        ((Zv) this).A08.setLayoutParams(layoutParams);
        A0k();
    }

    private void A04(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((KL) this).A0I.getLayoutParams();
        if (i == 1) {
            layoutParams.removeRule(3);
            KE ke = ((Zv) this).A08;
            if (A00[0].length() != 1) {
                throw new RuntimeException();
            }
            A00[0] = "l";
            layoutParams.addRule(2, ke.getId());
        } else {
            layoutParams.removeRule(2);
            layoutParams.setMargins(0, 0, 0, KL.A0u);
            layoutParams.addRule(3, ((KL) this).A0P.getId());
        }
        ((KL) this).A0I.setLayoutParams(layoutParams);
    }

    private void A05(int i) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (i == 1) {
            layoutParams.removeRule(11);
            layoutParams.addRule(7, ((Zv) this).A08.getId());
            layoutParams.setMargins(0, 0, 0, 0);
        } else {
            layoutParams.removeRule(7);
            layoutParams.addRule(11);
            layoutParams.setMargins(0, 0, KL.A0l, 0);
        }
        layoutParams.addRule(12);
        ((KL) this).A0J.setPadding(0, 0, 0, KL.A0l);
        ((KL) this).A0J.setLayoutParams(layoutParams);
    }

    private void A06(int i) {
        int i2;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((KL) this).A0P.getLayoutParams();
        if (i == 1) {
            i2 = KL.A0t;
            ((KL) this).A0P.setMaxLines(4);
        } else {
            i2 = KL.A0u;
            ((KL) this).A0P.setMaxLines(2);
        }
        int horizontalMargin = KL.A0u;
        layoutParams.setMargins(i2, horizontalMargin, i2, KL.A0l);
        layoutParams.addRule(14);
        int horizontalMargin2 = ((KL) this).A0Q.getId();
        layoutParams.addRule(3, horizontalMargin2);
        layoutParams.addRule(14);
        ((KL) this).A0P.setTypeface(Typeface.DEFAULT);
        ((KL) this).A0P.setTextSize(18.0f);
        ((KL) this).A0P.setLayoutParams(layoutParams);
    }

    private void A07(int i) {
        int topMargin;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((Zv) this).A09.getLayoutParams();
        if (i == 1) {
            layoutParams.width = A01;
            layoutParams.height = A01;
            layoutParams.setMargins(0, (-A01) / 4, 0, 0);
            topMargin = 30;
        } else {
            layoutParams.removeRule(3);
            layoutParams.removeRule(14);
            int i2 = KL.A0h;
            if (A00[0].length() != 1) {
                throw new RuntimeException();
            }
            A00[1] = "bedGjlLGZ2badAr5t95UZlauyGcNPG4D";
            layoutParams.width = i2;
            layoutParams.height = KL.A0h;
            layoutParams.setMargins(0, KL.A0l, 0, 0);
            topMargin = 15;
        }
        if (!((KL) this).A0X) {
            ((Zv) this).A09.setRadius(topMargin);
        }
        layoutParams.addRule(14);
        ((Zv) this).A09.setLayoutParams(layoutParams);
    }

    private void A08(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((KL) this).A0U.getLayoutParams();
        if (i == 1) {
            layoutParams.removeRule(3);
            if (((KL) this).A0J.getVisibility() == 0) {
                layoutParams.addRule(2, ((KL) this).A0J.getId());
            } else {
                layoutParams.addRule(2, ((KL) this).A0K.getId());
            }
            layoutParams.setMargins(KL.A0r, 0, KL.A0r, KL.A0p);
        } else {
            layoutParams.removeRule(2);
            layoutParams.addRule(3, ((Zv) this).A08.getId());
            layoutParams.setMargins(0, KL.A0l, 0, 0);
        }
        ((KL) this).A0U.setLayoutParams(layoutParams);
    }

    private void A09(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((KL) this).A0Q.getLayoutParams();
        ((KL) this).A0Q.setTypeface(Typeface.DEFAULT_BOLD);
        ((KL) this).A0Q.setTextSize(30.0f);
        int i2 = 0;
        if (i == 1) {
            i2 = KL.A0r;
        }
        int horizontalMargin = KL.A0l;
        layoutParams.setMargins(i2, horizontalMargin, i2, 0);
        layoutParams.addRule(14);
        int horizontalMargin2 = ((Zv) this).A09.getId();
        layoutParams.addRule(3, horizontalMargin2);
        ((KL) this).A0Q.setLayoutParams(layoutParams);
        ((KL) this).A0P.setMaxLines(2);
    }

    private void A0A(TextView textView, int i) {
        if (textView == null || textView.getVisibility() != 0) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
        if (A00[5].length() == 30) {
            throw new RuntimeException();
        }
        A00[2] = "MzAm3HoD6orDxlJQlGTEx6IPe7UcdOUI";
        if (i == 1) {
            layoutParams.removeRule(3);
            if (((KL) this).A0J.getVisibility() == 0) {
                layoutParams.addRule(2, ((KL) this).A0J.getId());
            } else {
                layoutParams.addRule(2, ((KL) this).A0K.getId());
            }
            layoutParams.addRule(5, ((KL) this).A0U.getId());
        } else {
            layoutParams.removeRule(2);
            if (A00[6].length() != 21) {
                A00[6] = "7zj9JJJnjsPUDa1S35qln";
                layoutParams.removeRule(5);
                layoutParams.addRule(3, ((KL) this).A0U.getId());
            } else {
                A00[6] = "ItVyc3UmcGyu1CZchDJaM";
                layoutParams.removeRule(5);
                layoutParams.addRule(3, ((KL) this).A0U.getId());
            }
        }
        layoutParams.setMargins(0, KL.A0u, 0, 0);
        textView.setLayoutParams(layoutParams);
    }

    public final void A0h(int i) {
        super.A0h(i);
        XP.A0Z(new View[]{((KL) this).A0N, ((Zv) this).A09, ((KL) this).A0Q, ((KL) this).A0U, ((KL) this).A04, ((KL) this).A0P, ((KL) this).A0K, ((KL) this).A0J, ((KL) this).A0I});
        A00();
        A07(i);
        A0A(((KL) this).A04, i);
        A08(i);
        A04(i);
        A03(i);
        A09(i);
        A06(i);
        A02(i);
        A05(i);
    }

    public final void A0q(int i) {
    }

    public final void A0s(ViewGroup viewGroup, RelativeLayout relativeLayout, int i) {
        if (i == 1) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((Zv) this).A09.getLayoutParams();
            layoutParams.addRule(3, relativeLayout.getId());
            ((Zv) this).A09.setLayoutParams(layoutParams);
            viewGroup.addView(((Zv) this).A09);
            viewGroup.addView(((KL) this).A0Q);
            viewGroup.addView(((KL) this).A0P);
        }
        A01(i);
    }
}
