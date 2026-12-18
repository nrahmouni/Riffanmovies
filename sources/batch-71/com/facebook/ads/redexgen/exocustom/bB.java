package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.JS;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class bB implements View.OnClickListener {
    public final /* synthetic */ JS A00;

    public bB(JS js) {
        this.A00 = js;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (JS.A04(this.A00) != null) {
                JS.A04(this.A00).A9d();
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
