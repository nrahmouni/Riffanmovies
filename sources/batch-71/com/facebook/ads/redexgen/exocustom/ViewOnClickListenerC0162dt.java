package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.D1;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ViewOnClickListenerC0162dt implements View.OnClickListener {
    public final /* synthetic */ D1 A00;

    public ViewOnClickListenerC0162dt(D1 d1) {
        this.A00 = d1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            D1.A01(this.A00).A04(UZ.A0l, null);
            D1.A00(this.A00).A0F().A3e();
            if (D1.A02(this.A00) == null) {
                return;
            }
            if (D1.A08(this.A00)) {
                D1.A02(this.A00).setVolume(1.0f);
            } else {
                D1.A02(this.A00).setVolume(0.0f);
            }
            this.A00.A09();
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
