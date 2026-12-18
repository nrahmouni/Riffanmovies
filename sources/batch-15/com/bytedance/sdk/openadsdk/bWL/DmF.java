package com.bytedance.sdk.openadsdk.bWL;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.zPa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class DmF extends NV {
    public DmF(Context context) {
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

    public DmF(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void IlO(Context context) {
        int iMY = BS.MY(context, 10.0f);
        int iMY2 = BS.MY(context, 6.0f);
        int iMY3 = BS.MY(context, 16.0f);
        int iMY4 = BS.MY(context, 15.0f);
        com.bytedance.sdk.openadsdk.core.Cc.Bc bc = new com.bytedance.sdk.openadsdk.core.Cc.Bc(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        bc.setLayoutParams(layoutParams);
        addView(bc);
        com.bytedance.sdk.openadsdk.core.Cc.EO eoCc = Cc(context);
        ((NV) this).IlO = eoCc;
        eoCc.setId(zPa.Aw);
        ((NV) this).IlO.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        bc.addView(((NV) this).IlO);
        com.bytedance.sdk.openadsdk.core.Cc.tV tVVarVCE = vCE(context);
        ((NV) this).MY = tVVarVCE;
        tVVarVCE.setId(zPa.La);
        ((NV) this).MY.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        bc.addView(((NV) this).MY);
        com.bytedance.sdk.openadsdk.core.Cc.Bc bc2 = new com.bytedance.sdk.openadsdk.core.Cc.Bc(context);
        int i = zPa.tU;
        bc2.setId(i);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, BS.MY(context, 48.0f));
        layoutParams2.addRule(12);
        bc2.setLayoutParams(layoutParams2);
        bc2.setBackgroundColor(Color.parseColor("#26000000"));
        bc2.setGravity(16);
        bc2.setPadding(iMY4, 0, 0, 0);
        bc.addView(bc2);
        com.bytedance.sdk.openadsdk.core.widget.zPa zpaBc = Bc(context);
        ((NV) this).EO = zpaBc;
        int i2 = zPa.OW;
        zpaBc.setId(i2);
        int iMY5 = BS.MY(context, 40.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iMY5, iMY5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        layoutParams3.leftMargin = iMY;
        layoutParams3.setMarginStart(iMY);
        ((NV) this).EO.setLayoutParams(layoutParams3);
        bc2.addView(((NV) this).EO);
        com.bytedance.sdk.openadsdk.core.Cc.Cc cc = new com.bytedance.sdk.openadsdk.core.Cc.Cc(context);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(17, i2);
        layoutParams4.addRule(1, i2);
        cc.setLayoutParams(layoutParams4);
        cc.setGravity(16);
        cc.setOrientation(1);
        bc2.addView(cc);
        com.bytedance.sdk.openadsdk.core.Cc.lEW lewMY = MY(context);
        ((NV) this).tV = lewMY;
        lewMY.setId(zPa.eeU);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(BS.MY(context, 130.0f), BS.MY(context, 20.0f));
        layoutParams5.leftMargin = iMY2;
        layoutParams5.setMarginStart(iMY2);
        ((NV) this).tV.setLayoutParams(layoutParams5);
        cc.addView(((NV) this).tV);
        com.bytedance.sdk.openadsdk.core.Cc.lEW lewEO = EO(context);
        ((NV) this).Cc = lewEO;
        lewEO.setId(zPa.BES);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.leftMargin = iMY2;
        layoutParams6.setMarginStart(iMY2);
        ((NV) this).Cc.setLayoutParams(layoutParams6);
        cc.addView(((NV) this).Cc);
        com.bytedance.sdk.openadsdk.core.Cc.lEW lewTV = tV(context);
        ((NV) this).vCE = lewTV;
        lewTV.setId(zPa.tf);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(BS.MY(context, 80.0f), BS.MY(context, 30.0f));
        layoutParams7.addRule(21);
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        layoutParams7.rightMargin = iMY;
        layoutParams7.setMarginEnd(iMY);
        ((NV) this).vCE.setLayoutParams(layoutParams7);
        bc2.addView(((NV) this).vCE);
        PAGLogoView pAGLogoViewLEW = lEW(context);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(2, i);
        layoutParams8.leftMargin = iMY3;
        layoutParams8.bottomMargin = iMY;
        pAGLogoViewLEW.setLayoutParams(layoutParams8);
        bc.addView(pAGLogoViewLEW);
    }

    public com.bytedance.sdk.openadsdk.core.Cc.lEW MY(Context context) {
        com.bytedance.sdk.openadsdk.core.Cc.lEW lew = new com.bytedance.sdk.openadsdk.core.Cc.lEW(context);
        lew.setEllipsize(TextUtils.TruncateAt.END);
        lew.setGravity(16);
        lew.setMaxWidth(BS.MY(context, 153.0f));
        lew.setSingleLine();
        lew.setText("Pangle");
        lew.setTextColor(-1);
        lew.setTextSize(2, 14.0f);
        return lew;
    }

    public DmF(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public com.bytedance.sdk.openadsdk.core.Cc.lEW EO(Context context) {
        com.bytedance.sdk.openadsdk.core.Cc.lEW lewEO = super.EO(context);
        lewEO.setGravity(16);
        lewEO.setMaxWidth(BS.MY(context, 153.0f));
        lewEO.setTextColor(-1);
        lewEO.setTextSize(2, 13.0f);
        return lewEO;
    }

    public com.bytedance.sdk.openadsdk.core.Cc.lEW tV(Context context) {
        com.bytedance.sdk.openadsdk.core.Cc.lEW lewTV = super.tV(context);
        lewTV.setBackground(com.bytedance.sdk.openadsdk.utils.EV.IlO(context, "tt_download_corner_bg"));
        lewTV.setTextSize(2, 14.0f);
        return lewTV;
    }
}
