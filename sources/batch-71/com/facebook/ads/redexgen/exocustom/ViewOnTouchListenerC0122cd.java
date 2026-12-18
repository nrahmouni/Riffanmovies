package com.facebook.ads.redexgen.exocustom;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.redexgen.X.3r;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ViewOnTouchListenerC0122cd implements View.OnTouchListener {
    public final /* synthetic */ 3r A00;

    public ViewOnTouchListenerC0122cd(3r r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getX() >= 3r.A05(this.A00).getX() && motionEvent.getX() <= 3r.A05(this.A00).getX() + 3r.A05(this.A00).getWidth() && motionEvent.getY() >= 3r.A05(this.A00).getY() && motionEvent.getY() <= 3r.A05(this.A00).getY() + 3r.A05(this.A00).getHeight()) {
            if (3r.A07(this.A00) != null) {
                3r.A07(this.A00).dispatchTouchEvent(motionEvent);
                return true;
            }
            return true;
        }
        return false;
    }
}
