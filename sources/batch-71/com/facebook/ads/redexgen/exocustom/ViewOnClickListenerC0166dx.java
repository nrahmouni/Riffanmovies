package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.2R;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ViewOnClickListenerC0166dx implements View.OnClickListener {
    public final /* synthetic */ 2R A00;

    public ViewOnClickListenerC0166dx(2R r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
        }
        try {
            if (2R.A02(this.A00) == null) {
                return;
            }
            if (2R.A01(this.A00) != null) {
                2R.A01(this.A00).A04(UZ.A0x, null);
            }
            2R.A00(this.A00).A0F().A3Y();
            switch (2R.A03(this.A00).getState()) {
                case A07:
                case A04:
                case A05:
                case A06:
                    2R.A04(this.A00).A0h(EnumC0146db.A04, 12);
                    break;
                case A0A:
                    2R.A05(this.A00).A0l(true, 8);
                    break;
                default:
                    break;
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
