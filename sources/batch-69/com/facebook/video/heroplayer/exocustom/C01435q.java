package com.facebook.video.heroplayer.exocustom;

import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.KL;
import com.facebook.ads.redexgen.X.Mw;
import com.facebook.ads.redexgen.X.My;
import com.facebook.ads.redexgen.X.Mz;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Wv;
import com.facebook.ads.redexgen.X.XH;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.Xn;
import com.facebook.ads.redexgen.X.Zv;
import com.facebook.ads.redexgen.X.a2;
import com.facebook.ads.redexgen.X.a4;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.eX;
import com.facebook.ads.redexgen.X.hy;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01435q extends KL {
    public static String[] A01 = {"jx4KYlgMCzDl9ClzKv", "6Ix4GmMTfvyGvtJf24kawibkIRWRaxha", "zW69YqA5HPweJk44OR41r89kehyD8PUK", "YWeaBtgKCGSZjZhmH64nz1hbm3NBx6WA", "r8zWPPccQcaX84RMJyONYLJrFGke7QKT", "leMtqeNEOkXnn1xJcE4uVuewwh76dLco", "HficAYafh9u7bjEKghLSIT4OmCXpUy86", "1EAnVhI1sEBIq9Q3DhiB3BUE0Cu5Wqiv"};
    public final Runnable A00;

    public C01435q(dL dLVar, KE ke, int i, boolean z, My my, String str, US us, Xn xn, eX eXVar, XH xh, hy hyVar, C0315Cw c0315Cw, Ua ua, boolean z2) {
        super(dLVar, ke, i, z, my, false, str, us, xn, eXVar, xh, hyVar, c0315Cw, ua, z2);
        this.A00 = new a2(this);
        int i2 = getResources().getConfiguration().orientation;
        A07(i2);
        A0D(i2);
        A03();
        A08(i2);
        A0C(i2);
        A0E(i2);
        A0B(i2);
        A02();
        A01();
        A04();
        A0F(((KL) this).A04);
        A09(i2);
        A0A(i2);
        A05(i2);
        ((KL) this).A0O.addView(((KL) this).A0M);
        addView(((KL) this).A0O);
    }

    private void A00() {
        A0r(((KL) this).A0M, -1291845632, new float[]{72.0f, 72.0f, 72.0f, 72.0f, 0.0f, 0.0f, 0.0f, 0.0f});
    }

    private void A01() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, KL.A0b);
        layoutParams.addRule(3, ((KL) this).A0I.getId());
        if (((KL) this).A0I.getVisibility() == 0) {
            layoutParams.setMargins(0, KL.A0u, 0, 0);
        } else {
            layoutParams.setMargins(0, KL.A0l, 0, 0);
        }
        layoutParams.addRule(14);
        ((Zv) this).A08.setLayoutParams(layoutParams);
        A0k();
    }

    private void A02() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((KL) this).A0I.getLayoutParams();
        layoutParams.addRule(3, ((KL) this).A0P.getId());
        if (((KL) this).A0I.getVisibility() == 0) {
            layoutParams.setMargins(0, KL.A0l, 0, 0);
        } else {
            layoutParams.setMargins(0, 0, 0, 0);
        }
        ((KL) this).A0I.setLayoutParams(layoutParams);
    }

    private void A03() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.width = (int) (getResources().getDisplayMetrics().widthPixels * 0.37f);
        layoutParams.addRule(13);
        ((KL) this).A0N.setLayoutParams(layoutParams);
    }

    private void A04() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((KL) this).A0U.getLayoutParams();
        layoutParams.setMargins(0, KL.A0l, 0, 0);
        layoutParams.addRule(3, ((Zv) this).A08.getId());
        ((KL) this).A0U.setLayoutParams(layoutParams);
    }

    private void A05(int i) {
        if (i == 1) {
            ((KL) this).A0M.addView(((Zv) this).A09);
            ((KL) this).A0M.addView(((KL) this).A0Q);
            ((KL) this).A0M.addView(((KL) this).A0P);
            ((KL) this).A0M.addView(((KL) this).A0I);
            ((KL) this).A0M.addView(((Zv) this).A08);
            ((KL) this).A0M.addView(((KL) this).A0U);
            A0u(((KL) this).A0M);
            ((KL) this).A0M.addView(((KL) this).A0K);
            ((KL) this).A0M.addView(((KL) this).A0J);
            if (((KL) this).A0Y && ((KL) this).A0W.get()) {
                A0n();
                return;
            }
            return;
        }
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
        if (!((KL) this).A0Y) {
            return;
        }
        A0n();
    }

    private void A06(int i) {
        if (i == 2) {
            ((KL) this).A0F.removeCallbacks(this.A00);
            ((KL) this).A0M.setLayoutTransition(null);
        }
    }

    private void A07(int i) {
        if (i == 1) {
            ((KL) this).A05 = new CU(((KL) this).A0M, 400, 100, 0);
            ((KL) this).A0W.set(false);
        }
    }

    private void A08(int i) {
        RelativeLayout.LayoutParams layoutParams;
        if (i == 1) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            ((KL) this).A0M.setGravity(80);
            layoutParams.setMargins(KL.A0l, 0, KL.A0l, 0);
            ((KL) this).A0M.setPadding(KL.A0n, 0, KL.A0n, 0);
            A00();
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            ((KL) this).A0M.setGravity(1);
            A0r(((KL) this).A0M, 0, null);
        }
        ((KL) this).A0M.setLayoutParams(layoutParams);
    }

    private void A09(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((KL) this).A0K.getLayoutParams();
        if (i == 1) {
            layoutParams.removeRule(12);
            layoutParams.removeRule(11);
            layoutParams.setMargins(0, KL.A0m, 0, 0);
            layoutParams.addRule(11);
            layoutParams.addRule(3, ((KL) this).A0U.getId());
        } else {
            layoutParams.setMargins(0, 0, KL.A0r, 0);
            layoutParams.addRule(12);
            layoutParams.addRule(11);
        }
        ((KL) this).A0K.setLayoutParams(layoutParams);
        ((KL) this).A0K.setPadding(KL.A0u, KL.A0u, 0, 0);
    }

    private void A0A(int i) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        if (i == 1) {
            layoutParams.removeRule(12);
            layoutParams.addRule(11);
            layoutParams.addRule(3, ((KL) this).A0U.getId());
            layoutParams.setMargins(0, KL.A0o, 0, KL.A0l);
            ((KL) this).A0J.setPadding(0, 0, 0, 0);
        } else {
            layoutParams.removeRule(3);
            layoutParams.setMargins(0, 0, KL.A0l, 0);
            layoutParams.addRule(12);
            layoutParams.addRule(11);
            ((KL) this).A0J.setPadding(0, 0, 0, KL.A0l);
        }
        ((KL) this).A0J.setLayoutParams(layoutParams);
    }

    private void A0B(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((KL) this).A0P.getLayoutParams();
        layoutParams.addRule(14);
        layoutParams.addRule(3, ((KL) this).A0Q.getId());
        layoutParams.setMargins(KL.A0u, KL.A0u, KL.A0u, 0);
        ((KL) this).A0P.setTextSize(18.0f);
        ((KL) this).A0P.setLayoutParams(layoutParams);
        if (i == 1) {
            boolean z = ((KL) this).A0W.get();
            if (A01[6].charAt(17) == 'p') {
                throw new RuntimeException();
            }
            A01[2] = "LwMNVJXewPVvHtT8EyPDkqGjMUrnRCOE";
            if (z) {
                ((KL) this).A0P.setVisibility(8);
                ((KL) this).A0P.setMaxLines(2);
                return;
            }
            return;
        }
        ((KL) this).A0P.setVisibility(0);
        ((KL) this).A0P.setMaxLines(2);
    }

    private void A0C(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((Zv) this).A09.getLayoutParams();
        if (i == 1) {
            if (((KL) this).A0W.get()) {
                ((Zv) this).A09.setVisibility(8);
            }
            layoutParams.width = KL.A0g;
            layoutParams.height = KL.A0g;
            layoutParams.setMargins(0, (-KL.A0g) / 2, 0, 0);
        } else {
            layoutParams.removeRule(3);
            layoutParams.removeRule(14);
            layoutParams.width = KL.A0h;
            layoutParams.height = KL.A0h;
            layoutParams.setMargins(0, KL.A0l, 0, 0);
            ((Zv) this).A09.setVisibility(0);
        }
        layoutParams.addRule(14);
        ((Zv) this).A09.setLayoutParams(layoutParams);
    }

    private void A0D(int i) {
        if (i == 1) {
            ((KL) this).A0O.setClipChildren(false);
            ((KL) this).A0O.setClipToPadding(false);
            String[] strArr = A01;
            if (strArr[1].charAt(21) == strArr[3].charAt(21)) {
                throw new RuntimeException();
            }
            A01[5] = "cGbvdTJNONPNbXLhpEbXT6xJPDu44esN";
            ((KL) this).A0O.setGravity(80);
            return;
        }
        ((KL) this).A0O.setGravity(8388659);
    }

    private void A0E(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ((KL) this).A0Q.getLayoutParams();
        layoutParams.addRule(14);
        layoutParams.addRule(3, ((Zv) this).A09.getId());
        layoutParams.setMargins(0, KL.A0m, 0, 0);
        ((KL) this).A0Q.setTypeface(Typeface.DEFAULT_BOLD);
        ((KL) this).A0Q.setTextSize(30.0f);
        ((KL) this).A0Q.setLayoutParams(layoutParams);
        if (i == 1) {
            AtomicBoolean atomicBoolean = ((KL) this).A0W;
            String[] strArr = A01;
            if (strArr[7].charAt(14) == strArr[4].charAt(14)) {
                throw new RuntimeException();
            }
            A01[5] = "mUrLjLxX8ps9KyyklEjsMvbvvfmlYgc4";
            if (atomicBoolean.get()) {
                TextView textView = ((KL) this).A0Q;
                if (A01[6].charAt(17) != 'p') {
                    A01[5] = "Ry88z4pj2pKB6I6ufE2OgGjTn2NC40NW";
                    textView.setVisibility(8);
                    return;
                } else {
                    A01[2] = "gqkT8dK3xSCWX8L5GFvNij0exRjeTiiQ";
                    textView.setVisibility(3);
                    return;
                }
            }
            return;
        }
        ((KL) this).A0Q.setVisibility(0);
    }

    private void A0F(TextView textView) {
        if (textView != null) {
            int visibility = textView.getVisibility();
            if (A01[6].charAt(17) == 'p') {
                throw new RuntimeException();
            }
            A01[6] = "mNXbhcpsRbbwGhDffCZ213OdU3Broeit";
            if (visibility != 0) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.addRule(3, ((KL) this).A0U.getId());
            layoutParams.setMargins(0, KL.A0u, 0, 0);
            textView.setLayoutParams(layoutParams);
        }
    }

    public final void A0h(int i) {
        super.A0h(i);
        A06(i);
        XP.A0Z(new View[]{((KL) this).A0N, ((Zv) this).A09, ((KL) this).A0Q, ((Zv) this).A08, ((KL) this).A0U, ((KL) this).A04, ((KL) this).A0P, ((KL) this).A0K, ((KL) this).A0J, ((KL) this).A0I});
        A0D(i);
        A08(i);
        A03();
        A0C(i);
        A0F(((KL) this).A04);
        A04();
        A02();
        A01();
        A0E(i);
        A0B(i);
        A09(i);
        A0A(i);
        A05(i);
    }

    public final void A0q(int i) {
        if (((KL) this).A05 == null || i == 2) {
            return;
        }
        ((KL) this).A05.A42(true, false);
        ((KL) this).A0W.set(true);
        ((KL) this).A0F.postDelayed(this.A00, 5000L);
    }

    public final void A0s(ViewGroup viewGroup, RelativeLayout relativeLayout, int i) {
    }

    public void setInfo(Mw mw, Mz mz, String str, String str2, Wv wv, a4 a4Var) {
        super.setInfo(mw, mz, str, str2, wv, a4Var);
    }
}
