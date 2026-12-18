package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import android.view.View;
import com.facebook.ads.redexgen.X.7P;
import com.facebook.ads.redexgen.X.Is;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class bR implements View.OnClickListener {
    public final /* synthetic */ Is A00;

    public bR(Is is) {
        this.A00 = is;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Uri uriA0M;
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (Is.A09(this.A00) == null || (uriA0M = ((7P) Is.A09(this.A00)).A0M()) == null) {
                return;
            }
            if (!Is.A0y(this.A00)) {
                Is.A19(this.A00, true);
                Is.A0g(this.A00, uriA0M.toString());
                if (Is.A0H(this.A00).A0E() != null) {
                    Is.A0H(this.A00).A0E().ABr();
                }
                if (Is.A0A(this.A00).A0n() >= 0) {
                    Is.A05(this.A00).postDelayed(Is.A0I(this.A00), Is.A0A(this.A00).A0n());
                }
            }
            Is.A0h(this.A00, Is.A0y(this.A00) ? false : true);
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
