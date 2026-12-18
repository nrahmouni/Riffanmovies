package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.6g;
import com.facebook.ads.redexgen.X.Pl;
import com.facebook.ads.redexgen.X.Qg;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class g9 implements Pl {
    public static byte[] A01;
    public final /* synthetic */ 6g A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 72);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-26, 4, 15, 15, 8, 7, -61, 4, 23, 23, 4, 6, 11, -61, 18, 17, -61, 4, -61, 6, 11, 12, 15, 7, -61, 26, 11, 12, 6, 11, -61, 12, 22, -61, 17, 18, 23, -61, 7, 8, 23, 4, 6, 11, 8, 7, -35, -61, -53, -55, -44, -44, -51, -52, -120, -52, -51, -36, -55, -53, -48, -120, -41, -42, -120, -55, -42, -120, -55, -44, -38, -51, -55, -52, -31, -120, -52, -51, -36, -55, -53, -48, -51, -52, -120, -53, -48, -47, -44, -52, -120};
    }

    public g9(6g r1) {
        this.A00 = r1;
    }

    public final void A4C(View view, int i, ViewGroup.LayoutParams layoutParams) {
        Qg qgA0F = 6g.A0F(view);
        if (qgA0F != null) {
            if (qgA0F.A0i() || qgA0F.A0l()) {
                qgA0F.A0V();
            } else {
                throw new IllegalArgumentException(A00(0, 48, 91) + qgA0F + this.A00.A1J());
            }
        }
        6g.A0w(this.A00, view, i, layoutParams);
    }

    public final void A5o(int i) {
        Qg qgA0F;
        View view = A79(i);
        if (view != null && (qgA0F = 6g.A0F(view)) != null) {
            if (!qgA0F.A0i() || qgA0F.A0l()) {
                qgA0F.A0Z(256);
            } else {
                throw new IllegalArgumentException(A00(48, 43, 32) + qgA0F + this.A00.A1J());
            }
        }
        6g.A0u(this.A00, i);
    }

    public final View A79(int i) {
        return this.A00.getChildAt(i);
    }

    public final int A7A() {
        return this.A00.getChildCount();
    }

    public final Qg A7D(View view) {
        return 6g.A0F(view);
    }

    public final int A9z(View view) {
        return this.A00.indexOfChild(view);
    }

    public final void ADA(View view) {
        Qg qgA0F = 6g.A0F(view);
        if (qgA0F != null) {
            Qg.A0B(qgA0F, this.A00);
        }
    }

    public final void ADv(View view) {
        Qg qgA0F = 6g.A0F(view);
        if (qgA0F != null) {
            Qg.A0C(qgA0F, this.A00);
        }
    }

    public final void AHg() {
        int iA7A = A7A();
        for (int i = 0; i < iA7A; i++) {
            View viewA79 = A79(i);
            this.A00.A1g(viewA79);
            viewA79.clearAnimation();
        }
        this.A00.removeAllViews();
    }

    public final void AHm(int i) {
        View childAt = this.A00.getChildAt(i);
        if (childAt != null) {
            this.A00.A1g(childAt);
            childAt.clearAnimation();
        }
        this.A00.removeViewAt(i);
    }

    public final void addView(View view, int i) {
        this.A00.addView(view, i);
        this.A00.A1f(view);
    }
}
