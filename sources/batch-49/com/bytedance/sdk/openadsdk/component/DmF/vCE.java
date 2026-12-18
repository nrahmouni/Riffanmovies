package com.bytedance.sdk.openadsdk.component.DmF;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ea;
import com.bytedance.sdk.openadsdk.core.widget.zPa;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.bytedance.sdk.openadsdk.utils.EV;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class vCE extends EO {
    private final ea bWL;
    private final com.bytedance.sdk.openadsdk.core.Cc.Cc hp;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    public com.bytedance.sdk.openadsdk.core.Cc.tV getAdIconView() {
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.Cc.lEW getAdTitleTextView() {
        return null;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public vCE(Context context, oeT oet) {
        super(context);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor("#EDFCFF"), Color.parseColor("#FFF6FD")}));
        com.bytedance.sdk.openadsdk.core.Cc.Cc cc = new com.bytedance.sdk.openadsdk.core.Cc.Cc(context);
        this.hp = cc;
        cc.setId(520093758);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = BS.MY(context, 24.0f);
        layoutParams.topMargin = BS.MY(context, 56.0f);
        cc.setLayoutParams(layoutParams);
        cc.setClickable(false);
        cc.setGravity(16);
        cc.setOrientation(0);
        zPa zpa = new zPa(context);
        ((EO) this).vCE = zpa;
        zpa.setId(520093759);
        ((EO) this).vCE.setLayoutParams(new LinearLayout.LayoutParams(BS.MY(context, 24.0f), BS.MY(context, 24.0f)));
        com.bytedance.sdk.openadsdk.core.Cc.lEW lew = new com.bytedance.sdk.openadsdk.core.Cc.lEW(context);
        ((EO) this).Bc = lew;
        lew.setId(520093761);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = BS.MY(context, 8.0f);
        ((EO) this).Bc.setLayoutParams(layoutParams2);
        ((EO) this).Bc.setEllipsize(TextUtils.TruncateAt.END);
        ((EO) this).Bc.setMaxLines(2);
        ((EO) this).Bc.setTextColor(Color.parseColor("#161823"));
        ((EO) this).Bc.setTextSize(12.0f);
        com.bytedance.sdk.openadsdk.core.Cc.Bc bc = new com.bytedance.sdk.openadsdk.core.Cc.Bc(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(BS.MY(context, 327.0f), -2);
        layoutParams3.addRule(13);
        layoutParams3.leftMargin = BS.MY(context, 24.0f);
        layoutParams3.rightMargin = BS.MY(context, 24.0f);
        bc.setLayoutParams(layoutParams3);
        zPa zpa2 = new zPa(context);
        ((EO) this).DmF = zpa2;
        int i = com.bytedance.sdk.openadsdk.utils.zPa.SU;
        zpa2.setId(i);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(BS.MY(context, 80.0f), BS.MY(context, 80.0f));
        layoutParams4.addRule(14);
        ((EO) this).DmF.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.Cc.lEW lew2 = new com.bytedance.sdk.openadsdk.core.Cc.lEW(context);
        ((EO) this).NV = lew2;
        int i2 = com.bytedance.sdk.openadsdk.utils.zPa.pbX;
        lew2.setId(i2);
        ((EO) this).NV.setTextSize(24.0f);
        ((EO) this).NV.setTextColor(Color.parseColor("#161823"));
        ((EO) this).NV.setGravity(17);
        ((EO) this).NV.setMaxLines(1);
        ((EO) this).NV.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, i);
        layoutParams5.topMargin = BS.MY(context, 12.0f);
        layoutParams5.addRule(14);
        ((EO) this).NV.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.Cc.lEW lew3 = new com.bytedance.sdk.openadsdk.core.Cc.lEW(context);
        ((EO) this).EV = lew3;
        int i3 = com.bytedance.sdk.openadsdk.utils.zPa.ey;
        lew3.setId(i3);
        ((EO) this).EV.setTextSize(16.0f);
        ((EO) this).EV.setTextColor(Color.parseColor("#80161823"));
        ((EO) this).EV.setGravity(17);
        ((EO) this).EV.setMaxLines(2);
        ((EO) this).EV.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, i2);
        layoutParams6.topMargin = BS.MY(context, 4.0f);
        layoutParams6.addRule(14);
        ((EO) this).EV.setLayoutParams(layoutParams6);
        ea eaVar = new ea(context);
        this.bWL = eaVar;
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(14);
        layoutParams7.topMargin = BS.MY(context, 12.0f);
        eaVar.setLayoutParams(layoutParams7);
        com.bytedance.sdk.openadsdk.core.Cc.lEW lew4 = new com.bytedance.sdk.openadsdk.core.Cc.lEW(context);
        ((EO) this).Cc = lew4;
        lew4.setId(520093717);
        ((EO) this).Cc.setBackground(EV.IlO(context, "tt_reward_full_video_backup_btn_bg"));
        ((EO) this).Cc.setEllipsize(TextUtils.TruncateAt.END);
        ((EO) this).Cc.setLines(1);
        ((EO) this).Cc.setGravity(17);
        ((EO) this).Cc.setTextColor(-1);
        ((EO) this).Cc.setTextSize(16.0f);
        ((EO) this).Cc.setTag("open_ad_click_button_tag");
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, BS.MY(context, 44.0f));
        layoutParams8.addRule(3, i3);
        layoutParams8.topMargin = BS.MY(context, 54.0f);
        layoutParams8.addRule(14);
        ((EO) this).Cc.setLayoutParams(layoutParams8);
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, oet);
        ((EO) this).tV = pAGLogoViewCreatePAGLogoViewByMaterial;
        pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093757);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, BS.MY(context, 14.0f));
        layoutParams9.leftMargin = BS.MY(context, 16.0f);
        layoutParams9.bottomMargin = BS.MY(context, 24.0f);
        layoutParams9.addRule(12);
        ((EO) this).tV.setLayoutParams(layoutParams9);
        addView(((EO) this).lEW);
        cc.addView(((EO) this).vCE);
        cc.addView(((EO) this).Bc);
        addView(cc);
        bc.addView(((EO) this).DmF);
        bc.addView(((EO) this).NV);
        bc.addView(((EO) this).EV);
        bc.addView(eaVar);
        bc.addView(((EO) this).Cc);
        addView(bc);
        addView(((EO) this).tV);
    }

    public ea getScoreBar() {
        return this.bWL;
    }

    public View getUserInfo() {
        return this.hp;
    }
}
