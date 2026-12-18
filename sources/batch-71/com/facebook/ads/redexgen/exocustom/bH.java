package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.JR;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class bH implements View.OnClickListener {
    public final /* synthetic */ JR A00;

    public bH(JR jr) {
        this.A00 = jr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (JR.A0F(this.A00) != null) {
                JR.A0F(this.A00).AJF();
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
