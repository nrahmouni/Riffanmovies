package com.facebook.ads.redexgen.exocustom;

import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.ads.redexgen.X.N9;
import com.facebook.ads.redexgen.X.O2;
import com.facebook.ads.redexgen.X.O3;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Wl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class YG extends LinearLayout {
    public static final int A03 = (int) (Wl.A02 * 10.0f);
    public static final int A04 = (int) (Wl.A02 * 24.0f);
    public final ImageView A00;
    public final O2 A01;
    public final dL A02;

    public YG(dL dLVar) {
        super(dLVar);
        this.A02 = dLVar;
        this.A01 = O3.A00(dLVar.A02());
        this.A00 = new ImageView(dLVar);
        A02();
    }

    private void A02() {
        A03(this.A00, XX.REDESIGN_INFO_ICON);
        setPadding(A03, A03 / 3, A03, A03 / 3);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A04, A04);
        layoutParams.gravity = 16;
        addView(this.A00, layoutParams);
    }

    public static void A03(ImageView imageView, XX xx) {
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageBitmap(XY.A01(xx));
        imageView.setColorFilter(-1);
    }

    public void setAdDetails(N9 n9, String str, Ua ua, InterfaceC0002Xn interfaceC0002Xn) {
        setOnClickListener(new YF(this, ua, interfaceC0002Xn, str, n9));
    }

    public void setIconColors(int i) {
        this.A00.setColorFilter(i);
    }
}
