package com.facebook.ads.redexgen.exocustom;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.redexgen.X.DH;
import com.facebook.ads.redexgen.X.E1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class dP implements View.OnTouchListener {
    public final /* synthetic */ E1 A00;

    public dP(E1 e1) {
        this.A00 = e1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        E1.A0A(this.A00).A02(new DH(view, motionEvent));
        return false;
    }
}
