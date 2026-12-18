package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class DmF extends RelativeLayout {
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void IlO() {
        setId(com.bytedance.sdk.openadsdk.utils.zPa.Hg);
        setBackgroundColor(-1);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, BS.MY(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.Cc.tV tVVar = new com.bytedance.sdk.openadsdk.core.Cc.tV(context);
        int i = com.bytedance.sdk.openadsdk.utils.zPa.qz;
        tVVar.setId(i);
        tVVar.setClickable(true);
        tVVar.setFocusable(true);
        tVVar.setPadding(BS.MY(context, 12.0f), BS.MY(context, 14.0f), BS.MY(context, 12.0f), BS.MY(context, 14.0f));
        tVVar.setImageResource(pP.tV(context, "tt_ad_xmark"));
        addView(tVVar, new RelativeLayout.LayoutParams(BS.MY(context, 40.0f), BS.MY(context, 44.0f)));
        com.bytedance.sdk.openadsdk.core.Cc.tV tVVar2 = new com.bytedance.sdk.openadsdk.core.Cc.tV(context);
        int i2 = com.bytedance.sdk.openadsdk.utils.zPa.ts;
        tVVar2.setId(i2);
        tVVar2.setPadding(BS.MY(context, 8.0f), BS.MY(context, 10.0f), BS.MY(context, 8.0f), BS.MY(context, 10.0f));
        tVVar2.setImageResource(pP.tV(context, "tt_ad_feedback"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(BS.MY(context, 40.0f), BS.MY(context, 44.0f));
        layoutParams.addRule(11);
        addView(tVVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.Cc.lEW lew = new com.bytedance.sdk.openadsdk.core.Cc.lEW(context);
        lew.setId(com.bytedance.sdk.openadsdk.utils.zPa.qvT);
        lew.setSingleLine(true);
        lew.setEllipsize(TextUtils.TruncateAt.END);
        lew.setGravity(17);
        lew.setTextColor(Color.parseColor("#222222"));
        lew.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(BS.MY(context, 191.0f), BS.MY(context, 24.0f));
        layoutParams2.addRule(15);
        layoutParams2.addRule(0, i2);
        layoutParams2.addRule(1, i);
        int iMY = BS.MY(context, 10.0f);
        layoutParams2.leftMargin = iMY;
        layoutParams2.rightMargin = iMY;
        addView(lew, layoutParams2);
        com.bytedance.sdk.openadsdk.core.Cc.vCE vce = new com.bytedance.sdk.openadsdk.core.Cc.vCE(context, null, R.style.Widget.ProgressBar.Horizontal);
        vce.setId(com.bytedance.sdk.openadsdk.utils.zPa.BO);
        vce.setProgress(1);
        vce.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.EV.IlO(context, "tt_privacy_progress_style"));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, BS.MY(context, 2.0f));
        layoutParams3.addRule(12);
        addView(vce, layoutParams3);
        View view = new View(context);
        view.setBackgroundColor(Color.parseColor("#1F161823"));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, BS.MY(context, 0.5f));
        layoutParams4.addRule(12);
        addView(view, layoutParams4);
    }

    public DmF(Context context) {
        super(context);
        IlO();
    }
}
