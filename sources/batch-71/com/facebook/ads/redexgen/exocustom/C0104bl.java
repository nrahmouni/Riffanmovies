package com.facebook.ads.redexgen.exocustom;

import android.text.TextUtils;
import android.widget.FrameLayout;
import com.facebook.ads.redexgen.X.2R;
import com.facebook.ads.redexgen.X.2Y;
import com.facebook.ads.redexgen.X.2p;
import com.facebook.ads.redexgen.X.3Q;
import com.facebook.ads.redexgen.X.3i;
import com.facebook.ads.redexgen.X.54;
import com.facebook.ads.redexgen.X.55;
import com.facebook.ads.redexgen.X.5A;
import com.facebook.ads.redexgen.X.5B;
import com.facebook.ads.redexgen.X.5E;
import com.facebook.ads.redexgen.X.5F;
import com.facebook.ads.redexgen.X.D4;
import com.facebook.ads.redexgen.X.DM;
import com.facebook.ads.redexgen.X.DN;
import com.facebook.ads.redexgen.X.DP;
import com.facebook.ads.redexgen.X.DR;
import com.facebook.ads.redexgen.X.DV;
import com.facebook.ads.redexgen.X.DX;
import com.facebook.ads.redexgen.X.E1;
import com.facebook.ads.redexgen.X.EG;
import com.facebook.ads.redexgen.X.I7;
import com.facebook.ads.redexgen.X.IB;
import com.facebook.ads.redexgen.X.IF;
import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.Tf;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Ua;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0104bl extends FrameLayout {
    public static byte[] A0L;
    public static String[] A0M = {"nL4f6tElOIWkWIMY", "pafc", "mmt", "r2KL", "cPD1EcNrMsc9Il", "HjHry0SxIHtlyHB0wW8GJ6CkWWRugdPq", "pjLQgfnHLp272wJByK44k5CENQyu64qM", "USuv5isgmNE5xLLzg"};
    public EnumC0146db A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final AbstractC0263hy A05;
    public final SF A06;
    public final dL A07;
    public final Ua A08;
    public final InterfaceC0002Xn A09;
    public final YY A0A;
    public final InterfaceC0103bk A0B;
    public final EG A0C;
    public final E1 A0D;
    public final 3i A0E;
    public final DX A0F;
    public final DV A0G;
    public final DR A0H;
    public final DP A0I;
    public final DN A0J;
    public final DM A0K;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0M[0].length() != 16) {
                throw new RuntimeException();
            }
            A0M[0] = "7kRjpWt7kPSYf5Zn";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 13);
            i4++;
        }
    }

    public static void A0C() {
        A0L = new byte[]{-112, -94, -97, -97, -110, -101, -95, -127, -106, -102, -110, -81, -64, -67, -84, -65, -76, -70, -71, -20, -12, -13, -28, -29, -14, -29, -9, -11, -25, -26, -60, -5, -41, -11, -25, -12, -19, -17, -20, -28, -17, -30, -16, -16};
    }

    static {
        A0C();
    }

    public C0104bl(dL dLVar, US us, AbstractC0263hy abstractC0263hy, SF sf, Ua ua, InterfaceC0002Xn interfaceC0002Xn, YY yy, InterfaceC0103bk interfaceC0103bk) {
        boolean z;
        super(dLVar);
        this.A0J = new 5F(this);
        this.A0I = new 5E(this);
        this.A0H = new 5B(this);
        this.A0K = new 5A(this);
        this.A0F = new 55(this);
        this.A0G = new 54(this);
        this.A03 = false;
        this.A04 = false;
        this.A02 = false;
        this.A01 = false;
        this.A07 = dLVar;
        this.A05 = abstractC0263hy;
        this.A06 = sf;
        this.A08 = ua;
        this.A09 = interfaceC0002Xn;
        this.A0A = yy;
        this.A0D = new E1(dLVar);
        this.A0B = interfaceC0103bk;
        this.A0D.setFunnelLoggingHandler(ua);
        this.A0D.getEventBus().A03(new Tf[]{this.A0J, this.A0I, this.A0H, this.A0K, this.A0F, this.A0G});
        this.A0E = new 3i(dLVar, us, this.A0D, abstractC0263hy.A25());
        if (U7.A1v(this.A07)) {
            z = true;
            this.A0C = new EG(dLVar, us, this.A0D, abstractC0263hy.A25(), false, this.A0E, null);
        } else {
            z = true;
            this.A0C = null;
        }
        A0B();
        this.A0D.setVideoURI(this.A06.A0T(this.A05.A20().A0H().A09()));
        A09();
        XP.A0K(this, this.A05.A1z().A01().A08(z));
        String videoUrl = abstractC0263hy.A20().A0H().A08();
        if (!TextUtils.isEmpty(videoUrl)) {
            aR.A00(dLVar, this, videoUrl);
        }
        addView(this.A0D, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject A03() {
        return A04(this.A0D.getCurrentPositionInMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject A04(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(A02(0, 11, 32), i);
            jSONObject.put(A02(11, 8, 62), this.A0D.getDuration());
            jSONObject.put(A02(19, 5, 114), this.A0D.A0p());
            jSONObject.put(A02(24, 12, 117), this.A0D.A0r());
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07() {
        if (this.A02) {
            return;
        }
        this.A02 = true;
    }

    private void A08() {
        this.A0D.postDelayed(new IF(this), U7.A0O(this.A07));
    }

    private void A09() {
        this.A0D.postDelayed(new IB(this), U7.A0P(this.A07));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0A() {
        this.A0B.AFh(A02(36, 8, 112), A03());
    }

    private void A0B() {
        if (!TextUtils.isEmpty(this.A05.A20().A0H().A08())) {
            2p r1 = new 2p(this.A07);
            this.A0D.A0i(r1);
            r1.setImage(this.A05.A20().A0H().A08());
        }
        2R r3 = new 2R(this.A07, true, this.A08);
        this.A0D.A0i(r3);
        this.A0D.A0i(new D4(r3, EnumC0160dr.A02, true));
        this.A0D.A0i(new 2Y(this.A07));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0H(3Q r5) {
        if (this.A0D.getState() == eU.A02 && U7.A1Z(this.A07)) {
            this.A0D.postDelayed(new I7(this, r5), 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0I(String str) {
        this.A07.A0F().A3S(str);
        if (U7.A1a(this.A07)) {
            A07();
        } else {
            this.A09.A4b(this.A0A.A7t());
            this.A09.A4b(this.A0A.A7o());
        }
    }

    public final void A0N() {
        this.A0D.setVolume(this.A05.A20().A0H().A0A() ? 0.0f : 1.0f);
        this.A0D.A0h(EnumC0146db.A02, 26);
        A08();
    }

    public final void A0O() {
        if (this.A0D != null) {
            if (!this.A02) {
                this.A0D.A0g(dT.A03);
            }
            this.A0D.getEventBus().A04(new Tf[]{this.A0J, this.A0I, this.A0H, this.A0K, this.A0F, this.A0G});
            this.A0D.A0Z();
        }
        if (this.A0C != null) {
            this.A0C.A07();
        }
        this.A0E.A0p();
    }

    public final void A0P() {
        this.A0D.A0e(9);
        XP.A0R(this);
        XP.A0F(this.A0D);
        XP.A0Z(this.A0D);
    }

    public final void A0Q() {
        this.A0D.A0g(dT.A04);
    }

    public final void A0R(boolean z) {
        if (z) {
            this.A0D.setVolume(0.0f);
        } else {
            this.A0D.setVolume(1.0f);
        }
        A0A();
    }

    public final void A0S(boolean z) {
        if (this.A0D.A0q()) {
            return;
        }
        this.A00 = this.A0D.getVideoStartReason();
        this.A01 = z;
        this.A0D.A0l(false, 19);
    }

    public final void A0T(boolean z) {
        if (this.A0D.A0r() || this.A02 || this.A0D.getState() == eU.A06 || this.A00 == null) {
            return;
        }
        if (!this.A01 || z) {
            this.A0D.A0h(this.A00, 27);
        }
    }

    public final void A0U(boolean z) {
        this.A0D.A0l(z, 18);
    }

    public final void A0V(boolean z) {
        this.A0D.A0h(EnumC0146db.A04, 25);
    }
}
