package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.KZ;
import com.facebook.ads.redexgen.X.Mw;
import com.facebook.ads.redexgen.X.My;
import com.facebook.ads.redexgen.X.Mz;
import com.facebook.ads.redexgen.X.N3;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Wv;
import com.facebook.ads.redexgen.X.XH;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0062Zv extends LinearLayout {
    public static byte[] A0A;
    public static final LinearLayout.LayoutParams A0B;
    public LinearLayout A00;
    public TextView A01;
    public String A02;
    public boolean A03;
    public final int A04;
    public final View.OnClickListener A05;
    public final RelativeLayout A06;
    public final dL A07;
    public final KE A08;
    public final aK A09;

    public static String A0d(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 11);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0e() {
        A0A = new byte[]{-96, -93, -93, -92, -77, -96, -88, -85, -78};
    }

    public abstract void A0h(int i);

    static {
        A0e();
        A0B = new LinearLayout.LayoutParams(-2, -2);
    }

    public AbstractC0062Zv(dL dLVar, KE ke, int i, My my, boolean z, String str, US us, InterfaceC0002Xn interfaceC0002Xn, eX eXVar, XH xh, N3 n3, boolean z2, String str2) {
        super(dLVar);
        this.A02 = A0d(0, 0, 37);
        XP.A0I(this);
        this.A07 = dLVar;
        this.A04 = i;
        this.A03 = z2;
        this.A02 = str2;
        this.A09 = new aK(dLVar);
        XP.A0K(this.A09, 0);
        XP.A0I(this.A09);
        if (z2) {
            this.A00 = new LinearLayout(dLVar);
            this.A01 = new TextView(dLVar);
            XP.A0I(this.A01);
        }
        if (ke == null) {
            this.A08 = new KE(dLVar, str, my, z, us, interfaceC0002Xn, eXVar, xh, n3);
        } else {
            this.A08 = ke;
        }
        XP.A0E(1001, this.A08);
        this.A05 = aV.A03(this.A08, A0d(0, 9, 52));
        this.A06 = new RelativeLayout(dLVar);
        this.A06.setLayoutParams(A0B);
        XP.A0I(this.A06);
    }

    public void A0f() {
    }

    public void A0g() {
        this.A09.setOnClickListener(this.A05);
    }

    public final KE getCTAButton() {
        return this.A08;
    }

    public View getExpandableLayout() {
        return null;
    }

    public final ImageView getIconView() {
        return this.A09;
    }

    public void setInfo(Mw mw, Mz mz, String str, String str2, Wv wv, a4 a4Var) {
        this.A08.setCta(mz, str, new HashMap(), wv, a4Var);
        new KZ(this.A09, this.A07).A05(this.A04, this.A04).A07(str2);
    }

    public void setTitleMaxLines(int i) {
    }
}
