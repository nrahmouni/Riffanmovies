package com.facebook.ads.redexgen.exocustom;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.redexgen.X.KZ;
import com.facebook.ads.redexgen.X.N9;
import com.facebook.ads.redexgen.X.Wl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0131cm extends LinearLayout {
    public static final int A04 = (int) (Wl.A02 * 32.0f);
    public static final int A05 = (int) (Wl.A02 * 8.0f);
    public TextView A00;
    public TextView A01;
    public aK A02;
    public final dL A03;

    public C0131cm(dL dLVar) {
        super(dLVar);
        this.A03 = dLVar;
        A00(dLVar);
    }

    private final void A00(dL dLVar) {
        setGravity(16);
        this.A02 = new aK(dLVar);
        this.A02.setFullCircleCorners(true);
        LinearLayout.LayoutParams pageImageViewParams = new LinearLayout.LayoutParams(A04, A04);
        pageImageViewParams.setMargins(0, 0, A05, 0);
        addView(this.A02, pageImageViewParams);
        LinearLayout pageInfoView = new LinearLayout(dLVar);
        pageInfoView.setOrientation(1);
        this.A00 = new TextView(dLVar);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        XP.A0W(this.A00, true, 16);
        this.A00.setEllipsize(TextUtils.TruncateAt.END);
        this.A00.setSingleLine(true);
        this.A01 = new TextView(dLVar);
        XP.A0W(this.A01, false, 14);
        pageInfoView.addView(this.A00);
        pageInfoView.addView(this.A01);
        addView(pageInfoView, layoutParams);
    }

    public final void A01() {
        this.A02.setImageBitmap(null);
        this.A00.setText("");
        this.A01.setText("");
    }

    public final void A02(int i, int i2) {
        this.A00.setTextColor(i);
        this.A01.setTextColor(i2);
    }

    public void setPageDetails(N9 n9) {
        KZ kz = new KZ(this.A02, this.A03);
        kz.A05(A04, A04);
        kz.A07(n9.A01());
        this.A00.setText(n9.A02());
        this.A01.setText(n9.A03());
    }
}
