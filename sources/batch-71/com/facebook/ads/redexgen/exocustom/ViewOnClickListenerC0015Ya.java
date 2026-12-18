package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ya, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ViewOnClickListenerC0015Ya implements View.OnClickListener {
    public final /* synthetic */ C0017Yc A00;

    public ViewOnClickListenerC0015Ya(C0017Yc c0017Yc) {
        this.A00 = c0017Yc;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A04.AAg();
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
