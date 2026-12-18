package com.facebook.video.heroplayer.exocustom;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.Jw;
import com.facebook.ads.redexgen.X.Jy;
import com.facebook.ads.redexgen.X.Mp;
import com.facebook.ads.redexgen.X.Mu;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.Wg;
import com.facebook.ads.redexgen.X.Zs;
import com.facebook.ads.redexgen.X.Zv;
import com.facebook.ads.redexgen.X.ae;
import com.facebook.ads.redexgen.X.ai;
import com.facebook.ads.redexgen.X.aj;
import com.facebook.ads.redexgen.X.ak;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01315e extends Jw {
    public static byte[] A02;
    public static String[] A03 = {"ccLmdgMtf", "50lpHgsnQSuWf1CWCacJGyiAwAWsDUud", "Nq2vo108Bdlpu7LWCjcAC5dDG31maruF", "TAe0PaklKNA7XHBVlxrhZCtyBfgeydAO", "ouUdcivF6", "IAXVD4SBpgtyrGYWX4yc8p2wBrUpSeUf", "nA5GNdAWyE31pAGlKcdnPdOQEY7Q2fwD", "a5Dyr8HKQP9cZfy0xnx35qJg31dQk6"};
    public static final int A04;
    public final View A00;
    public final boolean A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A03[7].length() != 30) {
                throw new RuntimeException();
            }
            String[] strArr = A03;
            strArr[0] = "FT3046kmt";
            strArr[4] = "J6Q3a22Lt";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 71);
            i4++;
        }
    }

    public static void A01() {
        A02 = new byte[]{37, 33, 45, 43, 41};
    }

    static {
        A01();
        A04 = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public C01315e(ai aiVar, boolean z) {
        super(aiVar, true);
        this.A01 = z;
        this.A00 = aiVar.A02();
        A1R();
        if (this.A01) {
            addView(aiVar.A02(), new RelativeLayout.LayoutParams(-1, -1));
        } else {
            FrameLayout frameLayout = new FrameLayout(aiVar.A06());
            RelativeLayout.LayoutParams insideContainerParams = new RelativeLayout.LayoutParams(-1, -1);
            insideContainerParams.addRule(2, getAdDetailsView().getId());
            frameLayout.setLayoutParams(insideContainerParams);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            layoutParams.setMargins(ae.A07, 0, ae.A07, 0);
            frameLayout.addView(this.A00, layoutParams);
            addView(frameLayout);
        }
        Wg wgA02 = ((Jw) this).A09.A02(getAdDataBundle());
        aiVar.A06().A0H().A00(wgA02.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(((Jw) this).A09);
        if (this.A00 != null) {
            if (wgA02.A00) {
                this.A00.setOnClickListener(new aj(this));
            } else if (U7.A1I(getAdContextWrapper())) {
                Zs.A00(this.A00, U7.A1J(getAdContextWrapper()), new ak(this));
            }
        }
        getAdDetailsView().bringToFront();
    }

    public final boolean A0C() {
        return this.A01 && super.A0D();
    }

    public final boolean A0D() {
        return this.A01 && super.A0D();
    }

    public final void A1G(Mp mp, String str, double d, Bundle bundle) {
        super.A1G(mp, str, d, bundle);
        if (!this.A01 && d > 0.0d) {
            int mediaHeight = (int) (((double) (A04 - (ae.A07 * 2))) / d);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, mediaHeight);
            layoutParams.gravity = 17;
            int i = ae.A07;
            int mediaHeight2 = ae.A07;
            layoutParams.setMargins(i, 0, mediaHeight2, 0);
            this.A00.setLayoutParams(layoutParams);
        }
    }

    public final boolean A1M() {
        return this.A01;
    }

    public final Zv A1P(ai aiVar, Mp mp, String str) {
        return new Jy(aiVar.A06(), getCtaButton(), Jw.A0H, mp.A0I().A00() == Mu.A05, getColors(), mp.A0J().A06(), str, aiVar.A07(), aiVar.A0D(), aiVar.A0G(), aiVar.A0A(), aiVar.A05());
    }

    public final /* synthetic */ void A1W(View view) {
        getCtaButton().A0E(A00(0, 5, 11));
    }
}
