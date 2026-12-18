package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.ads.internal.api.AdNativeComponentView;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.Wq;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0014Xz extends AdNativeComponentView {
    public static final int A01 = (int) (Wl.A02 * 1.0f);
    public final ImageView A00;

    public C0014Xz(dL dLVar) {
        super(dLVar);
        this.A00 = new YM(dLVar);
        this.A00.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Wq.A04(this.A00, Wq.A0B);
        addView(this.A00, new ViewGroup.LayoutParams(-1, -1));
        XP.A0K(this.A00, -2130706433);
        setPadding(A01, A01, A01, A01);
    }

    public View getAdContentsView() {
        return this.A00;
    }

    public ImageView getImageCardView() {
        return this.A00;
    }
}
