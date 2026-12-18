package com.facebook.ads.redexgen.exocustom;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ZI implements View.OnTouchListener {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (motionEvent.getAction()) {
            case 0:
                XP.A0K(view, ZO.A0I);
                return false;
            case 1:
                XP.A0K(view, 0);
                return false;
            default:
                return false;
        }
    }
}
