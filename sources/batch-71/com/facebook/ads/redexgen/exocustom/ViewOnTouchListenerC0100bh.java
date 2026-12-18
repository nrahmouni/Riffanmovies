package com.facebook.ads.redexgen.exocustom;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.redexgen.X.5K;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ViewOnTouchListenerC0100bh implements View.OnTouchListener {
    public final /* synthetic */ 5K A00;

    public ViewOnTouchListenerC0100bh(5K r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        5K.A08(this.A00).dispatchTouchEvent(MotionEvent.obtain(motionEvent));
        return false;
    }
}
