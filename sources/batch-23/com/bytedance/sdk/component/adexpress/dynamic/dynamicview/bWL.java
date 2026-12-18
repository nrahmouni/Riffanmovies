package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class bWL extends vCE {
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

    public bWL(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        ImageView imageView = new ImageView(context);
        ((Cc) this).ea = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            ((Cc) this).lEW = Math.max(dynamicRootView.getLogoUnionHeight(), ((Cc) this).lEW);
        }
        addView(((Cc) this).ea, getWidgetLayoutParams());
    }

    public boolean DmF() {
        super.DmF();
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }
        DynamicRootView dynamicRootView = ((Cc) this).bWL;
        if (dynamicRootView != null && dynamicRootView.getRenderRequest() != null && !TextUtils.isEmpty(((Cc) this).bWL.getRenderRequest().tl())) {
            String strTl = ((Cc) this).bWL.getRenderRequest().tl();
            if (strTl.equals("logo")) {
                ((ImageView) ((Cc) this).ea).setImageResource(com.bytedance.sdk.component.utils.pP.tV(getContext(), "tt_ad_logo"));
            } else {
                com.bytedance.sdk.component.Cc.NV nvCc = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().Cc().IlO(strTl).IlO(((Cc) this).Bc).MY(((Cc) this).lEW).tV(((Cc) this).Bc).Cc(((Cc) this).lEW);
                String strBWL = ((Cc) this).bWL.getRenderRequest().bWL();
                if (!TextUtils.isEmpty(strBWL)) {
                    nvCc.MY(strBWL);
                }
                nvCc.IlO((ImageView) ((Cc) this).ea);
            }
        } else {
            setVisibility(8);
        }
        ((ImageView) ((Cc) this).ea).setColorFilter(((Cc) this).rp.Bc(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}
