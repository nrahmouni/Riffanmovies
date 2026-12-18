package com.bytedance.adsdk.ugeno.vCE;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class MY extends IlO<com.bytedance.adsdk.ugeno.MY.EO> {
    private com.bytedance.adsdk.ugeno.tV tV;

    public void IlO(com.bytedance.adsdk.ugeno.tV tVVar) {
        this.tV = tVVar;
    }

    public View NV(int i) {
        return ((com.bytedance.adsdk.ugeno.MY.EO) ((IlO) this).IlO.get(i)).EV();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.vCE();
        }
        super.onLayout(z, i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.tV tVVar2 = this.tV;
        if (tVVar2 != null) {
            tVVar2.IlO(i, i2, i3, i4);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.tV tVVar = this.tV;
        if (tVVar != null) {
            int[] iArrIlO = tVVar.IlO(i, i2);
            super.onMeasure(iArrIlO[0], iArrIlO[1]);
        } else {
            super.onMeasure(i, i2);
        }
        com.bytedance.adsdk.ugeno.tV tVVar2 = this.tV;
        if (tVVar2 != null) {
            tVVar2.Cc();
        }
    }

    public MY(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.Bc();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.lEW();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.tV tVVar = this.tV;
        if (tVVar != null) {
            tVVar.MY(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }
}
