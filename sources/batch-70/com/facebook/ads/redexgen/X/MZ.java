package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class MZ extends Y3 {
    public final Zl A00;

    public MZ(dL dLVar, View.OnClickListener onClickListener) {
        super(dLVar, onClickListener);
        this.A00 = new Zl(dLVar);
        addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
    }

    public final MZ A0F(String str) {
        new KZ(this.A00, ((Y3) this).A01).A05(this.A00.getHeight(), this.A00.getWidth()).A06(new C0116Mm(this)).A07(str);
        A0C();
        return this;
    }

    public int getMediaViewId() {
        return this.A00.getId();
    }
}
