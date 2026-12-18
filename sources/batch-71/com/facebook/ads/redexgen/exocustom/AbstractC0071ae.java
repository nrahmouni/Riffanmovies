package com.facebook.ads.redexgen.exocustom;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.3Q;
import com.facebook.ads.redexgen.X.3d;
import com.facebook.ads.redexgen.X.DO;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.ME;
import com.facebook.ads.redexgen.X.MF;
import com.facebook.ads.redexgen.X.Mp;
import com.facebook.ads.redexgen.X.My;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Wl;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ae, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0071ae extends RelativeLayout {
    public My A00;
    public boolean A01;
    public final dL A02;
    public final US A03;
    public final KE A04;
    public final aQ A05;
    public final C0075ai A06;
    public static final int A07 = (int) (Wl.A02 * 16.0f);
    public static final int A08 = (int) (Wl.A02 * 28.0f);
    public static final int A0B = (int) (Wl.A02 * 2.0f);
    public static final int A0E = (int) (Wl.A02 * 4.0f);
    public static final int A0I = (int) (Wl.A02 * 8.0f);
    public static final int A09 = (int) (Wl.A02 * 12.0f);
    public static final int A0A = (int) (Wl.A02 * 16.0f);
    public static final int A0C = (int) (Wl.A02 * 20.0f);
    public static final int A0D = (int) (Wl.A02 * 24.0f);
    public static final int A0F = (int) (Wl.A02 * 44.0f);
    public static final int A0G = (int) (Wl.A02 * 48.0f);
    public static final int A0H = (int) (Wl.A02 * 64.0f);
    public static final int A0J = (int) (Wl.A02 * 32.0f);

    public abstract boolean A1M();

    public AbstractC0071ae(C0075ai c0075ai, boolean z) {
        My myA00;
        super(c0075ai.A06());
        this.A06 = c0075ai;
        this.A02 = c0075ai.A06();
        this.A03 = c0075ai.A07();
        if (c0075ai.A00() == 1) {
            myA00 = c0075ai.A05().A1z().A01();
        } else {
            myA00 = c0075ai.A05().A1z().A00();
        }
        this.A00 = myA00;
        this.A01 = z;
        this.A04 = new KE(c0075ai.A06(), c0075ai.A05(), this.A00, c0075ai.A07(), c0075ai.A0D(), c0075ai.A0G(), c0075ai.A0A(), c0075ai.A09());
        this.A04.setRoundedCornersEnabled(A01());
        this.A04.setViewShowsOverMedia(A0C());
        XP.A0E(1001, this.A04);
        this.A05 = new aQ(this.A02, this.A00, this.A01, A02(), A0D());
        XP.A0I(this.A05);
    }

    public final ImageView A00(dL dLVar, AbstractC0263hy abstractC0263hy, Ua ua, Z5 z5, InterfaceC0002Xn interfaceC0002Xn, Handler handler) {
        ImageView imageViewA01 = Z9.A01(dLVar, ua, abstractC0263hy, z5, interfaceC0002Xn, handler);
        XP.A0I(imageViewA01);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(A0A, 0, 0, A0A);
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        imageViewA01.setLayoutParams(layoutParams);
        return imageViewA01;
    }

    public boolean A01() {
        return true;
    }

    public boolean A02() {
        return true;
    }

    public final boolean A03() {
        return this.A06.A05().A1m() || this.A06.A05().A1o();
    }

    public boolean A0C() {
        return true;
    }

    public boolean A0D() {
        return true;
    }

    public ME A1A(String str) {
        return getCtaButton().A0E(str);
    }

    public void A1B() {
    }

    public void A1C() {
    }

    public void A1D() {
    }

    public void A1E() {
    }

    public void A1F() {
    }

    public void A1G(Mp mp, String str, double d, Bundle bundle) {
        this.A05.A04(mp.A0I().A0E(), mp.A0I().A04(), null, false, !A1M() && d > 0.0d && d < 1.0d);
        this.A04.setCta(mp.A0J(), str, new HashMap());
    }

    public void A1H(3d r1) {
    }

    public void A1I(DO r1) {
    }

    public void A1J(3Q r1, int i) {
    }

    public boolean A1K() {
        return false;
    }

    public boolean A1L() {
        return true;
    }

    public boolean A1N(boolean z) {
        return false;
    }

    public dL getAdContextWrapper() {
        return this.A02;
    }

    public US getAdEventManager() {
        return this.A03;
    }

    public int getCloseButtonStyle() {
        return 0;
    }

    public My getColors() {
        return this.A00;
    }

    public KE getCtaButton() {
        return this.A04;
    }

    public aQ getTitleDescContainer() {
        return this.A05;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        My myA00;
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 1) {
            myA00 = this.A06.A05().A1z().A01();
        } else {
            myA00 = this.A06.A05().A1z().A00();
        }
        this.A00 = myA00;
        this.A04.setViewShowsOverMedia(A0C());
        this.A04.setUpButtonColors(this.A00);
        this.A05.A03(this.A00, this.A01);
    }

    public void setAccidentalClickCappingListener(MF mf) {
        getCtaButton().getCtaActionHelper().A07(mf);
    }

    public void setChainedWatchAndBrowseSkippableStatus(boolean z) {
    }
}
