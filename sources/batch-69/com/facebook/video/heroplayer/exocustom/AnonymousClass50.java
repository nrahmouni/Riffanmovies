package com.facebook.video.heroplayer.exocustom;

import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.Is;
import com.facebook.ads.redexgen.X.JU;
import com.facebook.ads.redexgen.X.Jw;
import com.facebook.ads.redexgen.X.Jx;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.KZ;
import com.facebook.ads.redexgen.X.ME;
import com.facebook.ads.redexgen.X.MI;
import com.facebook.ads.redexgen.X.My;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.WQ;
import com.facebook.ads.redexgen.X.Wd;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.Xm;
import com.facebook.ads.redexgen.X.Xn;
import com.facebook.ads.redexgen.X.YY;
import com.facebook.ads.redexgen.X.ae;
import com.facebook.ads.redexgen.X.af;
import com.facebook.ads.redexgen.X.ah;
import com.facebook.ads.redexgen.X.cR;
import com.facebook.ads.redexgen.X.cT;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.hy;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.50, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class AnonymousClass50 extends AbstractC0439Hr {
    public static String[] A09 = {"48gXxVXafINQx", "X9eHMFtmNxkudREV2ga0mL63IUwpVFyn", "fDHVKSg", "BJ3S", "6p1nQLD", "GwvdfXoW7Tkcgx6xI32", "XjSW5yJHqMwpzXQP1hTrWYHuzeodWOV3", "mLwcnNPCnn6Mi"};
    public static final RelativeLayout.LayoutParams A0A = new RelativeLayout.LayoutParams(-1, -1);
    public Wd A00;
    public ae A01;
    public C0315Cw A02;
    public final int A03;
    public final ImageView A04;
    public final Ua A05;
    public final Xm A06;
    public final cT A07;
    public final AtomicBoolean A08;

    public AnonymousClass50(dL dLVar, YY yy, int i, US us, hy hyVar, Xn xn, Xm xm, Ua ua, boolean z, boolean z2, cT cTVar, int i2, int i3) {
        super(dLVar, yy, us, hyVar, i, z, z2, xn, i3);
        this.A08 = new AtomicBoolean(false);
        this.A03 = i2;
        this.A07 = cTVar;
        this.A04 = new ImageView(getContext());
        this.A06 = xm;
        this.A05 = ua;
        if (hyVar.A1U()) {
            this.A02 = new C0315Cw(dLVar, this.A03);
        }
        this.A04.setScaleType(ImageView.ScaleType.CENTER);
        this.A04.setAdjustViewBounds(true);
        new KZ(this.A04, dLVar).A05(hyVar.A20().A0H().A00(), hyVar.A20().A0H().A01()).A06(new C0432Hj(this)).A07(hyVar.A20().A0H().A08());
        A08(dLVar.getResources().getConfiguration().orientation);
    }

    private ae A02(int i) {
        if (this.A04.getParent() != null) {
            XP.A0H(this.A04);
        }
        boolean z = i != 2;
        ah ahVar = new ah(super.A07, super.A08, this.A0B, super.A06, this.A04, this.A0D, this.A0A);
        ah interstitialLayoutParamsBuilder = ahVar.A0K(this.A06.getToolbarHeight());
        interstitialLayoutParamsBuilder.A0R(this.A06).A0J(i).A0V(z).A0U(super.A00).A0N(this.A05);
        if (this.A02 != null) {
            ahVar.A0T(this.A02);
        }
        ahVar.A0M(MI.A00(super.A07, super.A08, "", WQ.A00(super.A06.A20().A0J().A05()), new HashMap(), super.A06.A21()));
        ahVar.A0S(this.A07);
        return af.A00(ahVar.A0W(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        if (this.A08.get()) {
            A1C();
        }
    }

    private void A08(int i) {
        XP.A0H(this.A01);
        this.A01 = A02(i);
        if (this.A01 instanceof JU) {
            ((JU) this.A01).setChildChainedAd(true);
        } else if (this.A01 instanceof Is) {
            ae aeVar = this.A01;
            String[] strArr = A09;
            if (strArr[1].charAt(0) != strArr[6].charAt(0)) {
                throw new RuntimeException();
            }
            A09[5] = "Sp2NSSouatJBlog5Q54";
            ((Is) aeVar).setChildChainedAd(true);
        }
        addView(this.A01, 0, A0A);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr
    public final ME A1A(String str) {
        return this.A01.A1A(str);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr
    public final void A1B() {
        if (U7.A1u(super.A07)) {
            super.A07.A0B().AJj(this.A04);
        }
        if (this.A01 != null) {
            this.A01.A1B();
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr
    public final void A1D() {
        if (this.A01 instanceof Jx) {
            ae aeVar = this.A01;
            String[] strArr = A09;
            if (strArr[7].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            A09[3] = "fHRV";
            ((Jx) aeVar).A1O();
            return;
        }
        if (this.A01 instanceof Is) {
            ((Is) this.A01).A1R(false);
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr
    public final void A1E() {
        int iA02 = super.A06.A20().A0H().A02();
        int secondsForNextCta = this.A03;
        if (secondsForNextCta > 0) {
            this.A00 = new Wd(this.A03, 100.0f, 100L, new Handler(Looper.getMainLooper()), new HV(this));
            this.A00.A07();
            if (iA02 >= 0) {
                this.A06.setProgressSpinnerInvisible(true);
            }
            if (iA02 != 0) {
                int secondsForNextCta2 = this.A03;
                if (iA02 < secondsForNextCta2) {
                    if (iA02 <= 0) {
                        return;
                    }
                    new Wd(iA02, new HS(this)).A07();
                    return;
                }
            }
            this.A06.setToolbarActionMode(8);
            return;
        }
        this.A07.AFE(false);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr
    public final void A1F(boolean z) {
        this.A01.setChainedWatchAndBrowseSkippableStatus(z);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr
    public final void A1G(boolean z) {
        if (this.A00 != null && this.A00.A05()) {
            this.A00.A06();
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr
    public final void A1H(boolean z) {
        if (this.A00 != null && !this.A00.A04()) {
            this.A00.A07();
        }
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr
    public final boolean A1I() {
        if (this.A01.A1K()) {
            if (!(this.A01 instanceof Jx) || ((Jx) this.A01).A1P()) {
                return (this.A01 instanceof Is) && !((Is) this.A01).A1T();
            }
            return true;
        }
        return false;
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr
    public final boolean A1J() {
        if (this.A01 instanceof Jx) {
            return ((Jx) this.A01).A1P();
        }
        boolean z = this.A01 instanceof Is;
        String[] strArr = A09;
        if (strArr[1].charAt(0) != strArr[6].charAt(0)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A09;
        strArr2[2] = "VUX6Wbk";
        strArr2[4] = "Kq1l7t9";
        if (z) {
            return ((Is) this.A01).A1T();
        }
        return false;
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr
    public final boolean A1K() {
        if (this.A01 instanceof Jx) {
            return ((Jx) this.A01).A1Q();
        }
        if (this.A01 instanceof Is) {
            return ((Is) this.A01).A1U();
        }
        return true;
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr
    public cR getFullScreenAdStyle() {
        My colors = this.A01.getColors();
        return new cR(this.A01.A1M(), cR.A07, colors, KE.A05(super.A06), colors.A08(this.A01.A1M() || (this.A01 instanceof Jw)), null);
    }

    @Override // com.facebook.video.heroplayer.exocustom.AbstractC0439Hr, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A01 instanceof Jx) {
            this.A01.onConfigurationChanged(configuration);
        } else if (!super.A06.A20().A0T()) {
            A08(configuration.orientation);
        }
    }
}
