package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class DmF extends vCE {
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

    public DmF(Context context, @NonNull DynamicRootView dynamicRootView, @NonNull com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            ((Cc) this).ea = new ImageView(context);
        } else {
            ((Cc) this).ea = new com.bytedance.sdk.component.adexpress.vCE.DmF(context);
        }
        ((Cc) this).ea.setTag(3);
        addView(((Cc) this).ea, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(((Cc) this).ea);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        super.DmF();
        if (com.bytedance.sdk.component.adexpress.tV.MY()) {
            Drawable drawableIlO = com.bytedance.sdk.component.adexpress.tV.EO.IlO(getContext(), ((Cc) this).rp);
            if (drawableIlO != null) {
                ((Cc) this).ea.setBackground(drawableIlO);
            }
            int iTV = com.bytedance.sdk.component.utils.pP.tV(getContext(), "tt_close_btn");
            if (iTV > 0) {
                ((ImageView) ((Cc) this).ea).setImageResource(iTV);
            }
            ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        int iIlO = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((Cc) this).EV, ((Cc) this).rp.cl());
        View view = ((Cc) this).ea;
        if (view instanceof com.bytedance.sdk.component.adexpress.vCE.DmF) {
            ((com.bytedance.sdk.component.adexpress.vCE.DmF) view).setRadius((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((Cc) this).EV, ((Cc) this).rp.ea()));
            ((com.bytedance.sdk.component.adexpress.vCE.DmF) ((Cc) this).ea).setStrokeWidth(iIlO);
            ((com.bytedance.sdk.component.adexpress.vCE.DmF) ((Cc) this).ea).setStrokeColor(((Cc) this).rp.zPa());
            ((com.bytedance.sdk.component.adexpress.vCE.DmF) ((Cc) this).ea).setBgColor(((Cc) this).rp.wPn());
            ((com.bytedance.sdk.component.adexpress.vCE.DmF) ((Cc) this).ea).setDislikeColor(((Cc) this).rp.Bc());
            ((com.bytedance.sdk.component.adexpress.vCE.DmF) ((Cc) this).ea).setDislikeWidth((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(((Cc) this).EV, 1.0f));
        }
        return true;
    }
}
