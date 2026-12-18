package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class zPa extends vCE implements com.bytedance.sdk.component.adexpress.dynamic.MY {
    public boolean Cc() {
        return true;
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

    public zPa(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        ImageView imageView = new ImageView(context);
        ((Cc) this).ea = imageView;
        imageView.setTag(5);
        addView(((Cc) this).ea, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().pP()) {
            ((Cc) this).ea.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        super.DmF();
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(((Cc) this).bWL.mIsMute);
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            Drawable drawableIlO = com.bytedance.sdk.component.adexpress.tV.EO.IlO(getContext(), ((Cc) this).rp);
            if (drawableIlO != null) {
                ((ImageView) ((Cc) this).ea).setBackground(drawableIlO);
            }
        } else {
            ((ImageView) ((Cc) this).ea).setBackgroundDrawable(com.bytedance.sdk.component.adexpress.tV.lEW.IlO(0, Integer.valueOf(((Cc) this).rp.wPn()), new int[]{((Cc) this).lEW / 2}, null, null, null));
        }
        return true;
    }

    public void setSoundMute(boolean z) {
        int iTV;
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            if (z) {
                iTV = com.bytedance.sdk.component.utils.pP.tV(getContext(), "tt_reward_full_mute");
            } else {
                iTV = com.bytedance.sdk.component.utils.pP.tV(getContext(), "tt_reward_full_unmute");
            }
        } else if (z) {
            iTV = com.bytedance.sdk.component.utils.pP.tV(getContext(), "tt_mute");
        } else {
            iTV = com.bytedance.sdk.component.utils.pP.tV(getContext(), "tt_unmute");
        }
        ((ImageView) ((Cc) this).ea).setImageResource(iTV);
        if (((ImageView) ((Cc) this).ea).getDrawable() != null) {
            ((ImageView) ((Cc) this).ea).getDrawable().setAutoMirrored(true);
        }
    }
}
