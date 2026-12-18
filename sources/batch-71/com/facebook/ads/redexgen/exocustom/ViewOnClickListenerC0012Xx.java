package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.Nr;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ViewOnClickListenerC0012Xx implements View.OnClickListener {
    public final /* synthetic */ Nr A00;

    public ViewOnClickListenerC0012Xx(Nr nr) {
        this.A00 = nr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (Nr.A00(this.A00) != null && Nr.A01(this.A00).A02()) {
                Nr.A00(this.A00).ACC(this.A00);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
