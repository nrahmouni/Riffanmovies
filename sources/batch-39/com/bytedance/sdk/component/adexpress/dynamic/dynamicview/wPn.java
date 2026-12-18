package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class wPn extends vCE implements com.bytedance.sdk.component.adexpress.dynamic.EO {
    private int AXM;
    public int IlO;
    public boolean MY;
    private boolean oeT;
    private int xF;

    private void IlO() {
        List<com.bytedance.sdk.component.adexpress.dynamic.tV.lEW> listEV = ((Cc) this).hp.EV();
        if (listEV == null || listEV.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew : listEV) {
            if (TextUtils.equals("skip-with-time-skip-btn", lew.NV().MY())) {
                int iIlO = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((Cc) this).EV, lew.lEW() + (com.bytedance.sdk.component.adexpress.tV.MY() ? lew.hp() : 0));
                this.xF = iIlO;
                this.IlO = ((Cc) this).Bc - iIlO;
                break;
            }
        }
        this.AXM = ((Cc) this).Bc - this.IlO;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    public boolean DmF() {
        if (com.bytedance.sdk.component.adexpress.tV.vCE.MY(((Cc) this).bWL.getRenderRequest().tV())) {
            return true;
        }
        super.DmF();
        setPadding((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.EO()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.MY()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.tV()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.IlO()));
        return true;
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public void vCE() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.MY) {
            layoutParams.leftMargin = ((Cc) this).DmF;
        } else {
            layoutParams.leftMargin = ((Cc) this).DmF + this.AXM;
        }
        if (this.oeT && ((Cc) this).rp != null) {
            layoutParams.leftMargin = ((((Cc) this).DmF + this.AXM) - ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.EO()))) - ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.tV()));
        }
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            layoutParams.topMargin = ((Cc) this).NV - ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.MY()));
        } else {
            layoutParams.topMargin = ((Cc) this).NV;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public wPn(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        this.AXM = 0;
        setTag(Integer.valueOf(getClickArea()));
        IlO();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().pP()) {
            View view = ((Cc) this).ea;
            if (view != null) {
                view.setVisibility(8);
            }
            setVisibility(8);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.oeT && ((Cc) this).rp != null) {
            setMeasuredDimension(this.xF + ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.EO())) + ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.tV())), ((Cc) this).lEW);
        } else if (this.MY) {
            setMeasuredDimension(((Cc) this).Bc, ((Cc) this).lEW);
        } else {
            setMeasuredDimension(this.IlO, ((Cc) this).lEW);
        }
    }

    public void IlO(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (z2 && this.oeT != z2) {
            this.oeT = z2;
            vCE();
            return;
        }
        if (z && this.MY != z) {
            this.MY = z;
            vCE();
        }
        this.MY = z;
    }
}
