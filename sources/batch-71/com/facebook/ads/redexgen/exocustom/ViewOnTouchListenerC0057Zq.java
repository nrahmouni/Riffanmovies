package com.facebook.ads.redexgen.exocustom;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ViewOnTouchListenerC0057Zq implements View.OnTouchListener {
    public final /* synthetic */ ViewOnClickListenerC0058Zr A00;

    public ViewOnTouchListenerC0057Zq(ViewOnClickListenerC0058Zr viewOnClickListenerC0058Zr) {
        this.A00 = viewOnClickListenerC0058Zr;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.A00.A00(motionEvent.getX(), motionEvent.getY());
            return false;
        }
        return false;
    }
}
