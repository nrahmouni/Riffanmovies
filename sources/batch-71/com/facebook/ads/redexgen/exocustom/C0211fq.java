package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.6M;
import com.facebook.ads.redexgen.X.72;
import com.facebook.ads.redexgen.X.Ki;
import com.facebook.ads.redexgen.X.MP;
import com.facebook.ads.redexgen.X.MQ;
import com.facebook.ads.redexgen.X.Qz;
import com.facebook.ads.redexgen.X.R7;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.V8;
import com.facebook.ads.redexgen.X.Vk;
import com.facebook.ads.redexgen.X.XG;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0211fq extends MQ {
    public static byte[] A03;
    public static String[] A04 = {"G2rh", "Fb5x", "6CyVQJjLjUxkB4NOtEwwqOuY7kB2daf", "v2svMG5ZVzKjVXyH1MXvdM9krQWCKsNq", "oRWr7RpHwOoI3beQIRyDA09DO9LlUwST", "SjgxBMhR0kRV74MEQavsGpgIJGrbvWLl", "8l9W", "lapvzpZuNASF"};
    public View A00;
    public final Qz A01;
    public final 6M A02;

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 16);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        byte[] bArr = {69, 103, 104, 104, 105, 114, 38, 118, 116, 99, 117, 99, 104, 114, 38, 104, 115, 106, 106, 38, 103, 98, 80, 111, 99, 113};
        if (A04[7].length() == 31) {
            throw new RuntimeException();
        }
        A04[0] = "ScK1";
        A03 = bArr;
    }

    static {
        A03();
    }

    public C0211fq(Qz qz) {
        this.A02 = qz.A09();
        this.A01 = qz;
    }

    public final void A0C() {
        this.A02.A0R().A4M();
        Vk.A00(new C0213fs(this));
    }

    public final void A0D() {
        this.A02.A0R().A4P();
        Vk.A00(new C0212fr(this));
    }

    public final void A0E(View view) {
        if (view != null) {
            6M r3 = this.A02;
            String[] strArr = A04;
            if (strArr[6].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A04[0] = "eqHc";
            r3.A0R().A4O();
            this.A00 = view;
            this.A01.A07().removeAllViews();
            this.A01.A07().addView(this.A00);
            if ((this.A00 instanceof Ki) || (this.A00 instanceof Y9)) {
                V8.A01(this.A01.A05(), this.A00, this.A01.A0A());
            }
            72 controller = this.A01.A08();
            if (controller != null) {
                controller.A0L();
            }
            Vk.A00(new C0214ft(this));
            this.A01.A0B(this.A01.A07(), this.A00);
            if (U7.A1B(this.A01.A07().getContext())) {
                C0053Zm c0053Zm = new C0053Zm();
                this.A01.A0D(c0053Zm);
                c0053Zm.A0C(this.A01.getPlacementId());
                c0053Zm.A0B(this.A01.A07().getContext().getPackageName());
                if (this.A01.A08() != null && this.A01.A08().A0J() != null) {
                    c0053Zm.A09(this.A01.A08().A0J().A0C());
                }
                if (this.A00 instanceof Ki) {
                    c0053Zm.A0A(((Ki) this.A00).getViewabilityChecker());
                }
                this.A00.setOnLongClickListener(new R7(this, c0053Zm));
                this.A00.getOverlay().add(c0053Zm);
                return;
            }
            return;
        }
        throw new IllegalStateException(A02(0, 26, 22));
    }

    public final void A0F(MP mp) {
        this.A02.A0R().A4N(this.A01.A08() != null);
        if (this.A01.A08() != null) {
            this.A01.A08().A0M();
        }
    }

    public final void A0G(V1 v1) {
        this.A02.A0R().A3F(XG.A01(this.A01.A04()), v1.A03().getErrorCode(), v1.A04());
        Vk.A00(new C0215fu(this, v1));
    }
}
