package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class pP extends vCE {
    private int IlO;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void vCE() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((Cc) this).Bc, ((Cc) this).lEW);
        layoutParams.topMargin = ((Cc) this).NV;
        int i = ((Cc) this).DmF + this.IlO;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public pP(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        this.IlO = 0;
        com.bytedance.sdk.component.adexpress.vCE.pP pPVar = new com.bytedance.sdk.component.adexpress.vCE.pP(context, null);
        ((Cc) this).ea = pPVar;
        pPVar.setTag(Integer.valueOf(getClickArea()));
        addView(((Cc) this).ea, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        double d;
        DynamicRootView dynamicRootView;
        super.DmF();
        double dHp = ((Cc) this).rp.hp();
        if (com.bytedance.sdk.component.adexpress.tV.MY() && (dHp < 0.0d || dHp > 5.0d || ((dynamicRootView = ((Cc) this).bWL) != null && dynamicRootView.getRenderRequest() != null && ((Cc) this).bWL.getRenderRequest().NV() != 4))) {
            ((Cc) this).ea.setVisibility(8);
            return true;
        }
        if (dHp >= 0.0d && dHp <= 5.0d) {
            d = dHp;
        } else {
            d = 5.0d;
        }
        ((Cc) this).ea.setVisibility(0);
        ((com.bytedance.sdk.component.adexpress.vCE.pP) ((Cc) this).ea).IlO(d, ((Cc) this).rp.Bc(), (int) ((Cc) this).rp.Cc(), ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((Cc) this).EV, ((Cc) this).rp.MY())) + ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((Cc) this).EV, ((Cc) this).rp.IlO())) + ((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((Cc) this).EV, ((Cc) this).rp.Cc())));
        return true;
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        int iIlO = (int) ((com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.Cc()) * 5.0f) + com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.EO() + com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.tV())));
        if (((Cc) this).Bc > iIlO && 4 == ((Cc) this).rp.lEW()) {
            this.IlO = (((Cc) this).Bc - iIlO) / 2;
        }
        ((Cc) this).Bc = iIlO;
        return new FrameLayout.LayoutParams(((Cc) this).Bc, ((Cc) this).lEW);
    }
}
