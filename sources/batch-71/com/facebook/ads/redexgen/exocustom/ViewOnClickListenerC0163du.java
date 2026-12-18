package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.D0;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.du, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ViewOnClickListenerC0163du implements View.OnClickListener {
    public final /* synthetic */ D0 A00;

    public ViewOnClickListenerC0163du(D0 d0) {
        this.A00 = d0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            D0.A01(this.A00).A04(UZ.A0l, null);
            D0.A00(this.A00).A0F().A3e();
            if (D0.A02(this.A00) == null) {
                return;
            }
            if (D0.A08(this.A00)) {
                D0.A02(this.A00).setVolume(1.0f);
            } else {
                D0.A02(this.A00).setVolume(0.0f);
            }
            this.A00.A09();
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
