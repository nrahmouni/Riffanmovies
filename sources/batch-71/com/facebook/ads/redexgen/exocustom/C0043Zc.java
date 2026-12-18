package com.facebook.ads.redexgen.exocustom;

import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.0K;
import com.facebook.ads.redexgen.X.6h;
import com.facebook.ads.redexgen.X.L5;
import com.facebook.ads.redexgen.X.LD;
import com.facebook.ads.redexgen.X.LE;
import com.facebook.ads.redexgen.X.Mp;
import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.Sv;
import com.facebook.ads.redexgen.X.Sw;
import com.facebook.ads.redexgen.X.Wl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0043Zc extends RelativeLayout {
    public static InterfaceC0002Xn A05;
    public static byte[] A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public AbstractC0219fy A00;
    public dL A01;
    public 0K A02;
    public LE A03;
    public aJ A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 60);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A06 = new byte[]{2, 32, 51, 46, 52, 50, 36, 45, 97, 15, 32, 53, 40, 55, 36, 97, 55, 40, 36, 54, 97, 32, 37, 36, 49, 53, 36, 51, 97, 40, 50, 47, 102, 53, 97, 34, 51, 36, 32, 53, 36, 37, 97, 49, 51, 46, 49, 36, 51, 45, 56, 67, 65, 74, 65, 86, 77, 71};
    }

    static {
        A02();
        A08 = (int) (Wl.A02 * 8.0f);
        A07 = A08 * 10;
        A09 = (int) (Wl.A02 * 15.0f);
        A05 = new LD();
    }

    public C0043Zc(dL dLVar) {
        super(dLVar);
        this.A01 = dLVar;
        this.A02 = new 0K(dLVar);
        XP.A0I(this.A02);
        this.A00 = new 6h();
        this.A00.A0G(this.A02);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(this.A02, layoutParams);
    }

    private ArrayList<C0132cn> A01(AbstractC0263hy abstractC0263hy) {
        if (abstractC0263hy == null) {
            return new ArrayList<>();
        }
        List<Mp> listA27 = abstractC0263hy.A27();
        ArrayList<C0132cn> arrayList = new ArrayList<>(listA27.size());
        for (int i = 0; i < listA27.size(); i++) {
            arrayList.add(new C0132cn(i, listA27.size(), listA27.get(i)));
        }
        return arrayList;
    }

    public final void A04() {
        this.A02.setAdapter(null);
    }

    public final void A05(Qc qc, int i) {
        ArrayList<C0132cn> arrayListA01 = A01(qc.A10());
        this.A02.setCardsInfo(arrayListA01);
        this.A03 = new LE(this.A01, arrayListA01, qc.A10(), this.A01.A02().A0A(), qc, A05, qc.A10().A25(), this.A02.getCarouselCardBehaviorHelper(), null);
        this.A02.setAdapter(this.A03);
        if (i == 0) {
            i = Wl.A04.widthPixels;
        }
        this.A03.A0O(i - A07, 16, 0);
        this.A03.A0G();
        setupDotsLayout(qc, arrayListA01);
    }

    public final void A06(eX eXVar) {
        if (this.A03 != null) {
            this.A03.A0P(eXVar);
        } else {
            this.A01.A08().AAy(A00(51, 7, 24), Sv.A1v, new Sw(A00(0, 51, 125)));
        }
        this.A02.A20(eXVar);
    }

    public static InterfaceC0002Xn getDummyListener() {
        return A05;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (z && this.A03 != null) {
            this.A03.A0O((i3 - i) - A07, 16, 0);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUpLayoutForCardAtIndex(int i) {
        if (this.A04 != null) {
            this.A04.A00(i);
        }
    }

    private void setupDotsLayout(Qc qc, ArrayList<C0132cn> arrayList) {
        this.A02.getCarouselCardBehaviorHelper().A0Y(new L5(this));
        this.A04 = new aJ(this.A01, qc.A10().A1z().A01(), arrayList.size());
        XP.A0I(this.A04);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, this.A02.getId());
        layoutParams.setMargins(0, A09, 0, 0);
        addView(this.A04, layoutParams);
    }
}
