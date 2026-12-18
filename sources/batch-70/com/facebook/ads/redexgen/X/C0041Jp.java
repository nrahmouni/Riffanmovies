package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0041Jp extends ae implements Wf {
    public static byte[] A05;
    public static final int A06;
    public final hy A00;
    public final C0363Wh A01;
    public final Xn A02;
    public final bA A03;
    public final cm A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 86);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{38, 42, 30, 36, 34};
    }

    static {
        A01();
        A06 = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public C0041Jp(ai aiVar, boolean z) {
        int id;
        int iA01;
        super(aiVar, z);
        this.A02 = aiVar.A0D();
        this.A00 = aiVar.A05();
        this.A03 = new bA(aiVar.A06(), aiVar.A02());
        this.A03.A01(getTitleDescContainer(), z);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.setMargins(ae.A07, ae.A07, ae.A07, ae.A07);
        getCtaButton().setLayoutParams(layoutParams);
        if (aiVar.A0I()) {
            this.A04 = new cm(aiVar.A06());
            this.A04.setPageDetails(aiVar.A05().A23());
            XP.A0E(1007, this.A04);
            RelativeLayout.LayoutParams pageDetailsParams = new RelativeLayout.LayoutParams(-2, -2);
            pageDetailsParams.addRule(2, getCtaButton().getId());
            pageDetailsParams.setMargins(ae.A07, ae.A07 - (ae.A07 / 2), ae.A07, 0);
            this.A04.setLayoutParams(pageDetailsParams);
            id = this.A04.getId();
            iA01 = aiVar.A01() - (ae.A07 / 2);
        } else {
            id = getCtaButton().getId();
            iA01 = aiVar.A01();
            this.A04 = null;
        }
        FrameLayout insideContainerLayout = new FrameLayout(aiVar.A06());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(10);
        layoutParams2.addRule(2, id);
        layoutParams2.setMargins(0, iA01, 0, 0);
        insideContainerLayout.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 17;
        layoutParams3.setMargins(ae.A07, 0, ae.A07, 0);
        insideContainerLayout.addView(this.A03, layoutParams3);
        addView(insideContainerLayout);
        if (this.A04 != null) {
            addView(this.A04);
        }
        addView(getCtaButton());
        getCtaButton().A0F(aiVar.A05(), aiVar.A0C());
        View viewA02 = aiVar.A02();
        this.A01 = C0363Wh.A00(aiVar.A06(), this.A00, this);
        C0362Wg c0362WgA02 = this.A01.A02(this.A00);
        aiVar.A06().A0H().A00(c0362WgA02.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(this.A01);
        if (viewA02 != null && c0362WgA02.A00) {
            viewA02.setOnClickListener(new ao(this));
        } else if (viewA02 != null && U7.A1I(getAdContextWrapper())) {
            Zs.A00(viewA02, U7.A1J(getAdContextWrapper()), new ap(this));
        }
        if (U7.A17(aiVar.A06())) {
            getTitleDescContainer().setCTAClickListener(getCtaButton());
            if (aiVar.A0C() != null) {
                aiVar.A0C().setCTAClickListener(getCtaButton());
            }
        }
        if (this.A04 != null && U7.A18(aiVar.A06())) {
            this.A04.setOnClickListener(getCtaButton());
        }
    }

    public final boolean A0C() {
        return false;
    }

    public final boolean A0D() {
        return false;
    }

    public final void A1B() {
        super.A1B();
        this.A01.A03();
    }

    public final void A1G(C0118Mp c0118Mp, String str, double d, Bundle bundle) {
        super.A1G(c0118Mp, str, d, bundle);
        if (d > 0.0d) {
            int mediaHeight = (int) (((double) (A06 - (ae.A07 * 2))) / d);
            this.A03.A00(mediaHeight);
        }
    }

    public final boolean A1M() {
        return false;
    }

    public final /* synthetic */ void A1O(View view) {
        getCtaButton().A0E(A00(0, 5, 103));
    }
}
