package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.Vl;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class aF implements View.OnClickListener {
    public final /* synthetic */ aI A00;

    public aF(aI aIVar) {
        this.A00 = aIVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A05.AE7();
            if (this.A00.A00 != null) {
                XP.A0J(this.A00.A00);
            }
            Iterator it = this.A00.A07.iterator();
            while (it.hasNext()) {
                XP.A0L((View) it.next(), 0);
            }
            XP.A0H(this.A00);
            if (this.A00.A06 == null) {
                return;
            }
            XP.A0L(this.A00.A06, 0);
            this.A00.A06.A0h(EnumC0146db.A02, 14);
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
