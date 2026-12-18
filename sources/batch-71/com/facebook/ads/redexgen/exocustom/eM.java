package com.facebook.ads.redexgen.exocustom;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.redexgen.X.CM;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class eM implements View.OnTouchListener {
    public final /* synthetic */ CM A00;

    public eM(CM cm) {
        this.A00 = cm;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (CM.A00(this.A00) != null && motionEvent.getAction() == 1) {
            if (CM.A00(this.A00).isShowing()) {
                CM.A00(this.A00).hide();
            } else {
                CM.A00(this.A00).show();
            }
        }
        return true;
    }
}
