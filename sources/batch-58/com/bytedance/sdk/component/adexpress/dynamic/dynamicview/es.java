package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import androidx.annotation.ColorInt;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class es extends vCE {
    public MY IlO;

    public MY IlO(Bitmap bitmap) {
        IlO ilO = new IlO(bitmap, this.IlO);
        this.IlO = ilO;
        return ilO;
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

    public GradientDrawable IlO(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        MY my = new MY(orientation, iArr);
        this.IlO = my;
        return my;
    }

    public GradientDrawable getDrawable() {
        MY my = new MY();
        this.IlO = my;
        return my;
    }

    public es(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YA
    public boolean DmF() {
        return super.DmF();
    }
}
