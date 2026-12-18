package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class OOq extends Bc implements com.bytedance.sdk.component.adexpress.dynamic.EO {
    private boolean IlO;
    private boolean MY;
    private boolean xF;

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EO
    public void IlO(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (z2 || this.xF) {
            ((TextView) ((Cc) this).ea).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z && ((Cc) this).bWL.getRenderRequest().IlO() && com.bytedance.sdk.component.adexpress.tV.vCE.MY(((Cc) this).bWL.getRenderRequest().tV())) {
            if (com.bytedance.sdk.component.adexpress.tV.MY()) {
                ((TextView) ((Cc) this).ea).setText(i + "s");
            } else {
                ((TextView) ((Cc) this).ea).setText(String.format(com.bytedance.sdk.component.utils.pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_full_skip"), Integer.valueOf(i)));
            }
            this.IlO = true;
            return;
        }
        if (com.bytedance.sdk.component.adexpress.tV.MY() && !"open_ad".equals(((Cc) this).bWL.getRenderRequest().tV()) && ((Cc) this).bWL.getRenderRequest().IlO()) {
            this.xF = true;
            setVisibility(8);
            return;
        }
        if ("timedown".equals(((Cc) this).hp.NV().MY())) {
            ((TextView) ((Cc) this).ea).setText(charSequence);
            return;
        }
        ((TextView) ((Cc) this).ea).setText(((Object) charSequence) + "s");
        this.MY = true;
        if (this.IlO) {
            CharSequence text = ((TextView) ((Cc) this).ea).getText();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (com.bytedance.sdk.component.adexpress.dynamic.Cc.EV.MY(text != null ? text.toString() : "", ((Cc) this).rp.Cc(), true)[0] + com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.EO() + ((Cc) this).rp.tV())), ((Cc) this).lEW);
            layoutParams.gravity = 8388629;
            ((Cc) this).ea.setLayoutParams(layoutParams);
            this.IlO = false;
            requestLayout();
        }
    }

    public void vCE() {
        if (!TextUtils.equals("skip-with-countdowns-video-countdown", ((Cc) this).hp.NV().MY()) && !TextUtils.equals("skip-with-time-countdown", ((Cc) this).hp.NV().MY())) {
            super.vCE();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((Cc) this).Bc, ((Cc) this).lEW);
        layoutParams.gravity = 8388627;
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            layoutParams.leftMargin = ((Cc) this).DmF;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public OOq(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(lew.NV().MY())) {
            dynamicRootView.setTimedown(((Cc) this).lEW);
        }
    }

    public boolean DmF() {
        super.DmF();
        if (com.bytedance.sdk.component.adexpress.tV.vCE.MY(((Cc) this).bWL.getRenderRequest().tV())) {
            setVisibility(8);
        }
        if ("timedown".equals(((Cc) this).hp.NV().MY())) {
            ((TextView) ((Cc) this).ea).setText(String.valueOf((int) Double.parseDouble(((Cc) this).rp.NV())));
            return true;
        }
        ((TextView) ((Cc) this).ea).setText(((int) Double.parseDouble(((Cc) this).rp.NV())) + "s");
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) ((Cc) this).ea).getText())) {
            setMeasuredDimension(0, ((Cc) this).lEW);
        }
    }
}
