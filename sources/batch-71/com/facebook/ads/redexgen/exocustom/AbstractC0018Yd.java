package com.facebook.ads.redexgen.exocustom;

import android.widget.FrameLayout;
import com.facebook.ads.redexgen.X.LW;
import com.facebook.ads.redexgen.X.MW;
import com.facebook.ads.redexgen.X.N9;
import com.facebook.ads.redexgen.X.O2;
import com.facebook.ads.redexgen.X.O3;
import com.facebook.ads.redexgen.X.O4;
import com.facebook.ads.redexgen.X.O5;
import com.facebook.ads.redexgen.X.O6;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Ua;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0018Yd extends FrameLayout {
    public static String[] A0C = {"5RNIIKEidNz4CxH4JgV5654XoKm2WCRJ", "1p9zA", "TyFhTVOKfwCiarLUW0", "qGg1KSsP6zNQFhXHIMmjZGXDOHal5qmq", "ysvkaelauuCqE6L7ICudiIGq1Ejo0wOd", "BlsqFJOSCgQfST", "dpiEaUs9Aor9er1WGZ", "tfv9H94"};
    public int A00;
    public O4 A01;
    public O5 A02;
    public O6 A03;
    public final O2 A04;
    public final dL A05;
    public final US A06;
    public final InterfaceC0002Xn A07;
    public final InterfaceC0003Xo A08;
    public final String A09;
    public final N9 A0A;
    public final InterfaceC0020Yf A0B;

    public abstract void A0N();

    public abstract void A0O();

    public abstract void A0P(O6 o6, O4 o4);

    public abstract void A0Q(O6 o6, O4 o4);

    public abstract boolean A0R();

    public AbstractC0018Yd(dL dLVar, US us, String str) {
        this(dLVar, us, str, null, null, null);
    }

    public AbstractC0018Yd(dL dLVar, US us, String str, N9 n9, InterfaceC0003Xo interfaceC0003Xo, InterfaceC0002Xn interfaceC0002Xn) {
        super(dLVar);
        this.A00 = 0;
        this.A01 = O4.A05;
        this.A03 = null;
        this.A0B = new LW(this);
        this.A05 = dLVar;
        this.A06 = us;
        this.A08 = interfaceC0003Xo;
        this.A07 = interfaceC0002Xn;
        this.A09 = str;
        this.A0A = n9;
        this.A04 = O3.A00(this.A05.A02());
    }

    public static /* synthetic */ int A02(AbstractC0018Yd abstractC0018Yd) {
        int i = abstractC0018Yd.A00;
        abstractC0018Yd.A00 = i + 1;
        return i;
    }

    public static /* synthetic */ int A03(AbstractC0018Yd abstractC0018Yd) {
        int i = abstractC0018Yd.A00;
        abstractC0018Yd.A00 = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D() {
        if (this.A02.A0A()) {
            this.A06.AAp(this.A09, this.A02.A02());
            this.A02.A03();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E() {
        this.A03 = null;
        this.A02.A05();
        A0N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F(O6 o6) {
        this.A02.A08(this.A01);
        A0P(o6, this.A01);
        MW.A01(this.A05).A0L();
        if (A0R()) {
            A0D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0G(O6 o6) {
        this.A03 = o6;
        this.A02.A09(this.A01, this.A00);
        A0Q(o6, this.A01);
    }

    public final void A0L() {
        A0D();
    }

    public final void A0M() {
        this.A02 = new O5(new Ua(this.A09, this.A06));
        if (this.A08 != null) {
            InterfaceC0003Xo interfaceC0003Xo = this.A08;
            if (A0C[0].charAt(22) == 'O') {
                throw new RuntimeException();
            }
            A0C[7] = "FLAi4P2";
            interfaceC0003Xo.AEV(true);
        }
        A0E();
    }
}
