package com.facebook.video.heroplayer.exocustom;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.R0;
import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Uc;
import com.facebook.ads.redexgen.X.Vt;
import com.facebook.ads.redexgen.X.Wd;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.XB;
import com.facebook.ads.redexgen.X.XC;
import com.facebook.ads.redexgen.X.XH;
import com.facebook.ads.redexgen.X.Xm;
import com.facebook.ads.redexgen.X.Xn;
import com.facebook.ads.redexgen.X.Xo;
import com.facebook.ads.redexgen.X.YY;
import com.facebook.ads.redexgen.X.Zp;
import com.facebook.ads.redexgen.X.cV;
import com.facebook.ads.redexgen.X.cX;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.eW;
import com.facebook.ads.redexgen.X.eX;
import com.facebook.ads.redexgen.X.hy;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class G2 extends FrameLayout implements Xo {
    public boolean A00;
    public boolean A01;
    public final hy A02;
    public final SF A03;
    public final dL A04;
    public final US A05;
    public final Ua A06;
    public final XH A07;
    public final Xm A08;
    public final Xn A09;
    public final YY A0A;
    public final eX A0B;
    public final XC A0C;
    public final eW A0D;
    public static final int A0F = (int) (Wl.A02 * 48.0f);
    public static final int A0G = (int) (Wl.A02 * 64.0f);
    public static final RelativeLayout.LayoutParams A0E = new RelativeLayout.LayoutParams(-1, -1);

    public abstract Xm A0b();

    public abstract void A0e();

    public abstract void A0f();

    public abstract void A0h(R0 r0);

    public abstract boolean A0i();

    public abstract boolean A0j();

    public G2(dL dLVar, YY yy, US us, hy hyVar, SF sf, Xn xn) {
        super(dLVar);
        this.A01 = false;
        this.A0D = new G7(this);
        this.A07 = new XH();
        this.A00 = false;
        this.A04 = dLVar;
        this.A0A = yy;
        this.A05 = us;
        this.A02 = hyVar;
        this.A03 = sf;
        this.A09 = xn;
        this.A06 = new Ua(this.A02.A25(), this.A05);
        this.A0B = new eX(this, 1, new WeakReference(this.A0D), this.A04);
        this.A0B.A0W(this.A02.A0i());
        this.A0B.A0X(this.A02.A0j());
        this.A08 = A0Z();
        this.A0C = new XC(this);
        this.A0C.A05(XB.A02);
        if (!A0j() && Build.VERSION.SDK_INT >= 35) {
            setFitsSystemWindows(true);
        }
    }

    private Xm A0Z() {
        Xm xmA0b = A0b();
        xmA0b.setFullscreen(true);
        int iA04 = this.A02.A20().A0H().A04();
        xmA0b.setPageDetails(this.A02.A23(), this.A02.A25(), iA04, this.A02.A24());
        xmA0b.A0A(this.A02.A1z().A01(), KE.A05(this.A02));
        if (this.A02.A20().A0H().A02() == 0) {
            this.A01 = true;
            xmA0b.setToolbarActionMode(8);
        } else if (iA04 < 0 && this.A02.A20().A0S()) {
            xmA0b.setToolbarActionMode(4);
        }
        if (this.A02.A20().A0H().A02() >= 0) {
            xmA0b.setProgressSpinnerInvisible(true);
        }
        xmA0b.setToolbarListener(new G3(this));
        return xmA0b;
    }

    private void A0a() {
        if (this.A02.A20().A0W()) {
            cX cXVarA0F = new cV(this.A04, this.A02.A20().A0I(), this.A02.A23()).A0A(this.A02.A1z().A01()).A0F();
            Uc.A04(cXVarA0F, this.A06, UZ.A0U);
            addView(cXVarA0F, A0E);
            cXVarA0F.A04(new G5(this));
            return;
        }
        A0f();
    }

    public final void A0c() {
        if (!this.A00) {
            this.A0B.A0U();
            this.A00 = true;
        }
    }

    public final void A0d() {
        if (this.A08.getToolbarActionMode() == 8) {
            this.A08.setToolbarActionMode(2);
        }
        this.A02.A2B(false);
        this.A02.A20().A0M(-1);
    }

    public final void A0g(int i, Vt vt, C0315Cw c0315Cw) {
        new Wd(i, new G6(this, i, c0315Cw, vt)).A07();
    }

    public final void AAl(Intent intent, Bundle bundle, R0 r0) {
        this.A09.A3x(this, A0E);
        A0h(r0);
        A0a();
    }

    public final void AIB(Bundle bundle) {
    }

    public String getCurrentClientToken() {
        return this.A02.A25();
    }

    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!A0j() && Build.VERSION.SDK_INT >= 35) {
            setFitsSystemWindows(true);
        }
    }

    public void onDestroy() {
        this.A0C.A03();
        if (!TextUtils.isEmpty(this.A02.A25())) {
            this.A05.AAt(this.A02.A25(), new Zp().A03(this.A0B).A02(this.A07).A05());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A07.A06(this.A04, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setListener(Xn xn) {
    }

    public void setUpFullscreenMode(boolean z) {
        XB xb;
        if (z) {
            xb = XB.A03;
        } else {
            xb = XB.A02;
        }
        this.A0C.A05(xb);
    }
}
