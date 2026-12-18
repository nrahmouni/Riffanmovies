package com.facebook.video.heroplayer.exocustom;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.LX;
import com.facebook.ads.redexgen.X.Lc;
import com.facebook.ads.redexgen.X.NB;
import com.facebook.ads.redexgen.X.R0;
import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.XB;
import com.facebook.ads.redexgen.X.XC;
import com.facebook.ads.redexgen.X.Xn;
import com.facebook.ads.redexgen.X.Xo;
import com.facebook.ads.redexgen.X.YY;
import com.facebook.ads.redexgen.X.cz;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.hy;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class FL extends FrameLayout implements Xo {
    public static byte[] A0B;
    public static final RelativeLayout.LayoutParams A0C;
    public R0 A00;
    public Intent A01;
    public Bundle A02;
    public Xo A03;
    public final hy A04;
    public final hy A05;
    public final R0 A06;
    public final dL A07;
    public final US A08;
    public final XC A09;
    public final Xn A0A;

    public static String A08(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A0B = new byte[]{117, 105, 100, 102, 96, 104, 96, 107, 113};
    }

    static {
        A0A();
        A0C = new RelativeLayout.LayoutParams(-1, -1);
    }

    public FL(dL dLVar, US us, hy hyVar, hy hyVar2, Xn xn, R0 r0) {
        super(dLVar);
        this.A07 = dLVar;
        this.A08 = us;
        this.A05 = hyVar;
        this.A04 = hyVar2;
        this.A0A = xn;
        this.A06 = r0;
        this.A09 = new XC(this);
        this.A09.A05(XB.A02);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Lc A05(cz czVar, YY yy) {
        return new Lc(this.A07, this.A08, this.A0A, this.A04, this.A04.A1A(), yy, true, czVar);
    }

    private C00923r A06() {
        if (this.A04.A20().A0H().A07() != null) {
            this.A05.A1M(this.A04.A20().A0H().A07().A0N());
            this.A05.A1N(this.A04.A20().A0H().A07().A0P());
        }
        LX lx = new LX();
        cz czVarA07 = A07(lx, this.A04);
        C00923r c00923r = new C00923r(this.A07, lx, this.A08, this.A05, new SF(this.A07), this.A0A);
        c00923r.setVideoLeadingPlayableAdListener(new FM(this, czVarA07, lx));
        return c00923r;
    }

    private cz A07(YY yy, hy hyVar) {
        NB nbA07 = hyVar.A20().A0H().A07();
        if (nbA07 == null || !nbA07.A0M()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(A08(0, 9, 37), yy.A8d());
        return new cz(this.A07, hyVar, nbA07, this.A08, null, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09() {
        if (this.A03 != null) {
            this.A03.onDestroy();
            if (this.A03 instanceof View) {
                ((View) this.A03).setVisibility(8);
                removeView((View) this.A03);
            }
        }
    }

    private final void A0B(Intent intent, Bundle bundle, R0 r0) {
        this.A03 = A06();
        this.A03.AAl(intent, bundle, r0);
    }

    public final void AAl(Intent intent, Bundle bundle, R0 r0) {
        this.A01 = intent;
        this.A02 = bundle;
        this.A00 = r0;
        this.A0A.A3x(this, A0C);
        A0B(intent, bundle, r0);
    }

    public final void AEV(boolean z) {
    }

    public final void AF0(boolean z) {
    }

    public final void AIB(Bundle bundle) {
    }

    public Xo getContentView() {
        return this.A03;
    }

    public String getCurrentClientToken() {
        return this.A05.A25();
    }

    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    public final void onDestroy() {
    }

    public void setListener(Xn xn) {
    }
}
