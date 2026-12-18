package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.QJ;
import com.facebook.ads.redexgen.X.QK;
import com.facebook.ads.redexgen.X.Qg;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class g0 extends QK {
    public static String[] A01 = {"ofgeN", "GcYePxlnDkyLzFZQt8gXTfFAd", "bIohWxIGlUqKJ41hMBKnFxYrg", "ROugplE3NXuve66PKoPS6E1ZAyp", "eD20R2wAf", "s8oLKbIochRuLWrY7HR296xJjla", "faP6eJ6K6STeOEuOEXCJ6OuUaXzDbpLW", "oXM2gF3tn"};
    public boolean A00 = true;

    public abstract boolean A0X(Qg qg);

    public abstract boolean A0Y(Qg qg);

    public abstract boolean A0Z(Qg qg, int i, int i2, int i3, int i4);

    public abstract boolean A0a(Qg qg, Qg qg2, int i, int i2, int i3, int i4);

    public final boolean A0N(Qg qg) {
        return !this.A00 || qg.A0f();
    }

    public final boolean A0O(Qg qg, QJ qj, QJ qj2) {
        if (qj != null && (qj.A01 != qj2.A01 || qj.A03 != qj2.A03)) {
            return A0Z(qg, qj.A01, qj.A03, qj2.A01, qj2.A03);
        }
        return A0X(qg);
    }

    public final boolean A0P(Qg qg, QJ qj, QJ qj2) {
        int i = qj.A01;
        int oldLeft = qj.A03;
        View view = qg.A0H;
        int oldTop = qj2 == null ? view.getLeft() : qj2.A01;
        String[] strArr = A01;
        if (strArr[7].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[7] = "jyZdeafgD";
        strArr2[4] = "NUmje91r8";
        int top = qj2 == null ? view.getTop() : qj2.A03;
        if (!qg.A0g() && (i != oldTop || oldLeft != top)) {
            view.layout(oldTop, top, view.getWidth() + oldTop, view.getHeight() + top);
            return A0Z(qg, i, oldLeft, oldTop, top);
        }
        return A0Y(qg);
    }

    public final boolean A0Q(Qg qg, QJ qj, QJ qj2) {
        if (qj.A01 != qj2.A01 || qj.A03 != qj2.A03) {
            return A0Z(qg, qj.A01, qj.A03, qj2.A01, qj2.A03);
        }
        A0U(qg);
        return false;
    }

    public final boolean A0R(Qg qg, Qg qg2, QJ qj, QJ qj2) {
        int i;
        int i2;
        int i3 = qj.A01;
        int i4 = qj.A03;
        if (qg2.A0l()) {
            i = qj.A01;
            i2 = qj.A03;
        } else {
            i = qj2.A01;
            i2 = qj2.A03;
        }
        return A0a(qg, qg2, i3, i4, i, i2);
    }

    public final void A0T(Qg qg) {
        A0K(qg);
    }

    public final void A0U(Qg qg) {
        A0K(qg);
    }

    public final void A0V(Qg qg) {
        A0K(qg);
    }

    public final void A0W(Qg qg, boolean z) {
        A0K(qg);
    }
}
