package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class NV extends vCE {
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

    public NV(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            ImageView imageView = new ImageView(context);
            ((Cc) this).ea = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            ((Cc) this).Bc = ((Cc) this).lEW;
        } else {
            ((Cc) this).ea = new TextView(context);
        }
        ((Cc) this).ea.setTag(3);
        addView(((Cc) this).ea, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(((Cc) this).ea);
        if (dynamicRootView.getRenderRequest() != null) {
            if (!dynamicRootView.getRenderRequest().lEW() || !dynamicRootView.getRenderRequest().pP()) {
                ((Cc) this).ea.setVisibility(8);
                setVisibility(8);
            }
        }
    }

    public boolean DmF() {
        super.DmF();
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            Drawable drawableIlO = com.bytedance.sdk.component.adexpress.tV.EO.IlO(getContext(), ((Cc) this).rp);
            if (drawableIlO != null) {
                ((ImageView) ((Cc) this).ea).setBackground(drawableIlO);
            }
            ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int iTV = com.bytedance.sdk.component.utils.pP.tV(getContext(), "tt_reward_full_feedback");
            if (iTV > 0) {
                ((ImageView) ((Cc) this).ea).setImageResource(iTV);
            }
            return true;
        }
        ((TextView) ((Cc) this).ea).setText(getText());
        ((Cc) this).ea.setTextAlignment(((Cc) this).rp.lEW());
        ((TextView) ((Cc) this).ea).setTextColor(((Cc) this).rp.Bc());
        ((TextView) ((Cc) this).ea).setTextSize(((Cc) this).rp.Cc());
        ((Cc) this).ea.setBackground(getBackgroundDrawable());
        if (!((Cc) this).rp.oeT()) {
            ((TextView) ((Cc) this).ea).setMaxLines(1);
            ((TextView) ((Cc) this).ea).setGravity(17);
            ((TextView) ((Cc) this).ea).setEllipsize(TextUtils.TruncateAt.END);
        } else {
            int iVAh = ((Cc) this).rp.vAh();
            if (iVAh > 0) {
                ((TextView) ((Cc) this).ea).setLines(iVAh);
                ((TextView) ((Cc) this).ea).setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        ((Cc) this).ea.setPadding((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.EO()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.MY()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.tV()), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), ((Cc) this).rp.IlO()));
        ((TextView) ((Cc) this).ea).setGravity(17);
        return true;
    }

    public String getText() {
        return com.bytedance.sdk.component.utils.pP.IlO(com.bytedance.sdk.component.adexpress.tV.IlO(), "tt_reward_feedback");
    }
}
