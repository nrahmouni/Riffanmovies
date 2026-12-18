package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.Lc;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class YC implements View.OnClickListener {
    public final /* synthetic */ Lc A00;

    public YC(Lc lc) {
        this.A00 = lc;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            Lc.A04(this.A00).A04(UZ.A07, null);
            Lc.A06(this.A00).A4b(Lc.A08(this.A00).A7o());
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
