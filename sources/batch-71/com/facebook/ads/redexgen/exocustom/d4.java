package com.facebook.ads.redexgen.exocustom;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.ads.redexgen.X.6g;
import com.facebook.ads.redexgen.X.Eb;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.KZ;
import com.facebook.ads.redexgen.X.Ml;
import com.facebook.ads.redexgen.X.Mw;
import com.facebook.ads.redexgen.X.N0;
import com.facebook.ads.redexgen.X.N9;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Uc;
import com.facebook.ads.redexgen.X.Wl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class d4 {
    public KE A00;
    public final Ml A01;
    public final Mw A02;
    public final N0 A03;
    public final N9 A04;
    public final dL A05;
    public final Ua A06;
    public static final int A09 = (int) (Wl.A02 * 4.0f);
    public static final int A07 = (int) (Wl.A02 * 72.0f);
    public static final int A08 = (int) (Wl.A02 * 8.0f);

    public d4(dL dLVar, US us, AbstractC0263hy abstractC0263hy) {
        this.A05 = dLVar;
        this.A06 = new Ua(abstractC0263hy.A25(), us);
        this.A01 = abstractC0263hy.A1z();
        this.A02 = abstractC0263hy.A20().A0I();
        this.A04 = abstractC0263hy.A23();
        this.A03 = abstractC0263hy.A20().A0K();
    }

    private View A00(KE ke) {
        aQ aQVar = new aQ(this.A05, this.A01.A01(), true, false, false);
        aQVar.A04(this.A02.A0F(), this.A02.A04(), null, false, true);
        aQVar.setAlignment(17);
        aK aKVar = new aK(this.A05);
        XP.A0K(aKVar, 0);
        aKVar.setRadius(50);
        new KZ(aKVar, this.A05).A04().A07(this.A04.A01());
        LinearLayout linearLayout = new LinearLayout(this.A05);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(aKVar, new LinearLayout.LayoutParams(A07, A07));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A08, 0, A08);
        linearLayout.addView(aQVar, layoutParams);
        if (ke != null) {
            XP.A0H(ke);
            linearLayout.addView(ke, layoutParams);
            if (TextUtils.isEmpty(ke.getText())) {
                XP.A0F(ke);
            }
        }
        return linearLayout;
    }

    private 6g A01() {
        6g r5 = new 6g(this.A05);
        r5.setLayoutManager(new gI(this.A05, 0, false));
        r5.setAdapter(new Eb(this.A05, this.A03.A02(), A09, this.A00));
        return r5;
    }

    private final d3 A02() {
        if (!this.A03.A02().isEmpty()) {
            return d3.A03;
        }
        return d3.A02;
    }

    public final Pair<d3, View> A03(KE ke) {
        View viewA01;
        this.A00 = ke;
        d3 d3VarA02 = A02();
        switch (d3VarA02) {
            case A03:
                viewA01 = A01();
                break;
            default:
                viewA01 = A00(this.A00);
                break;
        }
        Uc.A04(viewA01, this.A06, UZ.A0S);
        return new Pair<>(d3VarA02, viewA01);
    }
}
