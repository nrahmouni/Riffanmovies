package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class vAh extends vCE implements com.bytedance.sdk.component.adexpress.dynamic.EO {
    private int IlO;
    private int MY;
    private int xF;

    public void IlO(CharSequence charSequence, boolean z, int i, boolean z2) {
        this.xF = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    private void IlO() {
        List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> listEV = ((Cc) this).hp.EV();
        if (listEV == null || listEV.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew : listEV) {
            if (lew.NV().IlO() == 21) {
                this.IlO = (int) (((Cc) this).Bc - com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((Cc) this).EV, lew.lEW()));
            }
            if (lew.NV().IlO() == 20) {
                this.MY = (int) (((Cc) this).Bc - com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((Cc) this).EV, lew.lEW()));
            }
        }
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public void vCE() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i = ((Cc) this).DmF;
        layoutParams.leftMargin = i;
        layoutParams.topMargin = ((Cc) this).NV;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public vAh(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        IlO();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        setBackground(getBackgroundDrawable());
        setPadding((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.EO()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.MY()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.tV()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.IlO()));
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.xF == 0) {
            setMeasuredDimension(this.MY, ((Cc) this).lEW);
        } else {
            setMeasuredDimension(this.IlO, ((Cc) this).lEW);
        }
    }
}
