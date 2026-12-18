package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.7P;
import com.facebook.ads.redexgen.X.JU;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class b7 implements View.OnClickListener {
    public final /* synthetic */ JU A00;

    public b7(JU ju) {
        this.A00 = ju;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (!JU.A0n(this.A00)) {
                JU.A0y(this.A00, true);
                JU.A0d(this.A00, ((7P) JU.A09(this.A00)).A0M().toString());
                if (JU.A0A(this.A00).A0n() >= 0) {
                    JU.A06(this.A00).postDelayed(JU.A0I(this.A00), JU.A0A(this.A00).A0n());
                }
            }
            JU.A0e(this.A00, JU.A0n(this.A00) ? false : true);
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
