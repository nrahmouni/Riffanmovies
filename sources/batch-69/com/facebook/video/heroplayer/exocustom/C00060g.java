package com.facebook.video.heroplayer.exocustom;

import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.My;
import com.facebook.ads.redexgen.X.N3;
import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.XH;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.Xn;
import com.facebook.ads.redexgen.X.Zc;
import com.facebook.ads.redexgen.X.ai;
import com.facebook.ads.redexgen.X.cn;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.eX;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0g, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00060g extends C01345h {
    public KE A00;
    public cn A01;
    public final US A02;
    public final Qc A03;
    public final C01455s A04;
    public final String A05;
    public static String[] A06 = {"q", "A73Xi2G3GXsP7eqOYxzIEC2a49UqAHwv", "tzkKnItTrh", "5yGem34VUXIU78ICazF0QaKYuuceWMlm", "d26mhKEOwDnFCjn", "V", "vFFUszWLQFPwstqQ2PhnuKwIvdRc", "cQLhl1S6XoLnT945hQssVDVRJiee0FVC"};
    public static final int A08 = (int) (Wl.A02 * (-4.0f));
    public static final int A07 = (int) (Wl.A02 * 6.0f);

    public C00060g(ai aiVar, Qc qc, boolean z, String str, C01455s c01455s) {
        super(aiVar, z, str, c01455s);
        this.A03 = qc;
        this.A05 = str;
        this.A04 = c01455s;
        this.A02 = this.A0I.A06().A02().A0A();
        this.A03.A1L(this);
    }

    public void setupNativeCtaExtension(cn cnVar) {
        N3 n3A21;
        this.A01 = cnVar;
        int iA0Q = U7.A0Q(this.A0I.A06());
        My myA01 = this.A03.A10().A1z().A01();
        dL dLVarA06 = this.A0I.A06();
        String strA0r = this.A03.A10().A0r();
        US us = this.A02;
        Xn dummyListener = Zc.getDummyListener();
        eX eXVarA0b = this.A04.A0b();
        XH xhA1A = this.A03.A1A();
        if (this.A03.A10() == null) {
            n3A21 = null;
        } else {
            n3A21 = this.A03.A10().A21();
        }
        this.A00 = new KE(dLVarA06, strA0r, myA01, us, dummyListener, eXVarA0b, xhA1A, n3A21);
        this.A00.setCta(cnVar.A03().A0J(), this.A05, new HashMap());
        this.A03.A1L(this.A00);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (iA0Q == 1) {
            layoutParams.addRule(12);
            String[] strArr = A06;
            String str = strArr[5];
            String str2 = strArr[0];
            int length = str.length();
            int extensionVariant = str2.length();
            if (length != extensionVariant) {
                throw new RuntimeException();
            }
            A06[4] = "cEnNLXyXCc05OsZ";
            XP.A0N(this.A00, A07, 5, myA01.A0A(false));
            this.A06.addView(this.A00, layoutParams);
            return;
        }
        if (iA0Q == 2) {
            layoutParams.addRule(3, this.A06.getId());
            int extensionVariant2 = A08;
            layoutParams.setMargins(0, extensionVariant2, 0, 0);
            addView(this.A00, 0, layoutParams);
            this.A06.bringToFront();
        }
    }
}
