package com.bytedance.sdk.component.DmF;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class EO implements View.OnTouchListener {
    private ViewConfiguration IlO;
    private int MY = -1;

    public abstract void IlO(View.OnTouchListener onTouchListener);

    public boolean IlO(float f, float f2, float f3, float f4, Context context) {
        if (this.IlO == null) {
            this.IlO = ViewConfiguration.get(context);
        }
        if (this.MY == -1) {
            this.MY = this.IlO.getScaledTouchSlop();
        }
        return Math.abs(f - f3) <= ((float) this.MY) && Math.abs(f2 - f4) <= ((float) this.MY);
    }
}
