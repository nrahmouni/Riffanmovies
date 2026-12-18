package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.internal.view.FullScreenAdToolbar;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ViewOnClickListenerC0011Xw implements View.OnClickListener {
    public final /* synthetic */ FullScreenAdToolbar A00;

    public ViewOnClickListenerC0011Xw(FullScreenAdToolbar fullScreenAdToolbar) {
        this.A00 = fullScreenAdToolbar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (FullScreenAdToolbar.A00(this.A00) != null && FullScreenAdToolbar.A01(this.A00).A06()) {
                FullScreenAdToolbar.A00(this.A00).ACC(this.A00);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
