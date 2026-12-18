package com.bytedance.sdk.component.adexpress.dynamic.EO.IlO;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class lEW implements View.OnTouchListener {
    private float Bc;
    private float Cc;
    private final int EO = 10;
    private final com.bytedance.sdk.component.adexpress.dynamic.EO.lEW IlO;
    private final boolean MY;
    private float tV;
    private float vCE;

    public lEW(com.bytedance.sdk.component.adexpress.dynamic.EO.lEW lew, boolean z) {
        this.IlO = lew;
        this.MY = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.EO.lEW lew;
        com.bytedance.sdk.component.adexpress.dynamic.EO.lEW lew2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.vCE = motionEvent.getX();
                this.Bc = motionEvent.getY();
                new StringBuilder(", mEndY: ").append(this.Bc);
                if (!this.MY && (lew2 = this.IlO) != null) {
                    lew2.IlO();
                } else {
                    float f = this.vCE - this.tV;
                    float f2 = this.Bc - this.Cc;
                    if (com.bytedance.sdk.component.adexpress.tV.Bc.MY(com.bytedance.sdk.component.adexpress.tV.IlO(), Math.abs((float) Math.sqrt((f * f) + (f2 * f2)))) > 10.0f && (lew = this.IlO) != null) {
                        lew.IlO();
                    }
                }
            }
        } else {
            this.tV = motionEvent.getX();
            this.Cc = motionEvent.getY();
            new StringBuilder(", mStartY: ").append(this.Cc);
        }
        return true;
    }
}
