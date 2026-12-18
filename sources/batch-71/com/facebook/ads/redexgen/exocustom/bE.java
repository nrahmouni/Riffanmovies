package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.JR;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class bE implements View.OnClickListener {
    public final /* synthetic */ JR A00;

    public bE(JR jr) {
        this.A00 = jr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (JR.A02(this.A00) != null && JR.A02(this.A00).getVisibility() == 8) {
                JR.A0j(this.A00, 0);
                JR.A00(this.A00).postDelayed(JR.A0I(this.A00), 1500L);
            } else {
                JR.A0i(this.A00);
                JR.A00(this.A00).removeCallbacks(JR.A0I(this.A00));
                JR.A0j(this.A00, 8);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
