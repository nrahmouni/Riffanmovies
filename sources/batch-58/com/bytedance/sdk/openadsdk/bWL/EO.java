package com.bytedance.sdk.openadsdk.bWL;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class EO extends NV {
    public EO(Context context) {
        this(context, null);
    }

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

    public EO(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void IlO(Context context) {
        com.bytedance.sdk.openadsdk.core.Cc.Cc cc = new com.bytedance.sdk.openadsdk.core.Cc.Cc(context);
        cc.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        cc.setOrientation(1);
        addView(cc);
        com.bytedance.sdk.openadsdk.core.Cc.EO eo = new com.bytedance.sdk.openadsdk.core.Cc.EO(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 337.0f;
        eo.setLayoutParams(layoutParams);
        cc.addView(eo);
        com.bytedance.sdk.openadsdk.core.Cc.EO eoCc = Cc(context);
        ((NV) this).IlO = eoCc;
        eoCc.setId(zPa.Aw);
        ((NV) this).IlO.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        eo.addView(((NV) this).IlO);
        com.bytedance.sdk.openadsdk.core.Cc.tV tVVarVCE = vCE(context);
        ((NV) this).MY = tVVarVCE;
        tVVarVCE.setId(zPa.La);
        ((NV) this).MY.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        eo.addView(((NV) this).MY);
        PAGLogoView pAGLogoViewLEW = lEW(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 80;
        int iMY = BS.MY(context, 10.0f);
        layoutParams2.leftMargin = iMY;
        layoutParams2.topMargin = iMY;
        layoutParams2.bottomMargin = iMY;
        pAGLogoViewLEW.setLayoutParams(layoutParams2);
        eo.addView(pAGLogoViewLEW);
        com.bytedance.sdk.openadsdk.core.Cc.Cc cc2 = new com.bytedance.sdk.openadsdk.core.Cc.Cc(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 263.0f;
        cc2.setLayoutParams(layoutParams3);
        cc2.setOrientation(1);
        cc2.setGravity(81);
        int iMY2 = BS.MY(context, 16.0f);
        cc2.setPadding(iMY2, iMY2, iMY2, iMY2);
        cc.addView(cc2);
        com.bytedance.sdk.openadsdk.core.widget.zPa zpaBc = Bc(context);
        ((NV) this).EO = zpaBc;
        zpaBc.setId(zPa.OW);
        int iMY3 = BS.MY(context, 45.0f);
        ((NV) this).EO.setLayoutParams(new LinearLayout.LayoutParams(iMY3, iMY3));
        cc2.addView(((NV) this).EO);
        com.bytedance.sdk.openadsdk.core.Cc.lEW lewMY = MY(context);
        ((NV) this).tV = lewMY;
        lewMY.setId(zPa.eeU);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = BS.MY(context, 4.0f);
        ((NV) this).tV.setLayoutParams(layoutParams4);
        cc2.addView(((NV) this).tV);
        com.bytedance.sdk.openadsdk.core.Cc.lEW lewEO = EO(context);
        ((NV) this).Cc = lewEO;
        lewEO.setId(zPa.BES);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = iMY;
        layoutParams5.bottomMargin = BS.MY(context, 25.0f);
        ((NV) this).Cc.setLayoutParams(layoutParams5);
        cc2.addView(((NV) this).Cc);
        com.bytedance.sdk.openadsdk.core.Cc.lEW lewTV = tV(context);
        ((NV) this).vCE = lewTV;
        lewTV.setId(zPa.tf);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, BS.MY(context, 32.0f));
        layoutParams6.topMargin = iMY2;
        ((NV) this).vCE.setLayoutParams(layoutParams6);
        cc2.addView(((NV) this).vCE);
    }

    public EO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public com.bytedance.sdk.openadsdk.core.Cc.lEW MY(Context context) {
        com.bytedance.sdk.openadsdk.core.Cc.lEW lewMY = super.MY(context);
        lewMY.setTextColor(-1);
        return lewMY;
    }
}
