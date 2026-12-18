package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class oc extends vCE implements com.bytedance.sdk.component.adexpress.dynamic.EO {
    private boolean IlO;

    public void IlO(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        setVisibility(i2);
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

    public oc(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        if (dynamicRootView.getRenderRequest() != null) {
            this.IlO = dynamicRootView.getRenderRequest().hp();
        }
        ((Cc) this).Bc = ((Cc) this).lEW;
        ImageView imageView = new ImageView(context);
        ((Cc) this).ea = imageView;
        imageView.setTag(Integer.valueOf(getClickArea()));
        addView(((Cc) this).ea, getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().pP()) {
            ((Cc) this).ea.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        Drawable drawableEO;
        super.DmF();
        ((ImageView) ((Cc) this).ea).setScaleType(ImageView.ScaleType.CENTER_CROP);
        Drawable drawableIlO = com.bytedance.sdk.component.adexpress.tV.EO.IlO(getContext(), ((Cc) this).rp);
        if (drawableIlO != null) {
            ((ImageView) ((Cc) this).ea).setBackground(drawableIlO);
        }
        if (this.IlO) {
            drawableEO = com.bytedance.sdk.component.utils.pP.EO(getContext(), "tt_close_btn");
        } else {
            drawableEO = com.bytedance.sdk.component.utils.pP.EO(getContext(), "tt_skip_btn");
            if (drawableEO != null) {
                drawableEO.setAutoMirrored(true);
            }
        }
        if (drawableEO != null) {
            ((ImageView) ((Cc) this).ea).setImageDrawable(drawableEO);
        }
        setVisibility(8);
        return true;
    }
}
