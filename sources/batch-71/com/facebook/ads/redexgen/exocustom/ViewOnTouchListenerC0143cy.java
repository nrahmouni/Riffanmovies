package com.facebook.ads.redexgen.exocustom;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.redexgen.X.3p;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class ViewOnTouchListenerC0143cy implements View.OnTouchListener {
    public final /* synthetic */ C0144cz A00;

    public ViewOnTouchListenerC0143cy(C0144cz c0144cz) {
        this.A00 = c0144cz;
    }

    public /* synthetic */ ViewOnTouchListenerC0143cy(C0144cz c0144cz, 3p r2) {
        this(c0144cz);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.A00.A01 = System.currentTimeMillis();
            C0144cz.A00(this.A00);
            this.A00.A07.ABJ(this.A00.A04.A25(), new C0056Zp().A03(this.A00.getViewabilityChecker()).A02(this.A00.getTouchDataRecorder()).A05());
            return false;
        }
        return false;
    }
}
