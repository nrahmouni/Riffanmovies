package com.bytedance.sdk.openadsdk.core.NV.MY.EO;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO extends com.bytedance.adsdk.ugeno.DmF.MY.IlO {
    private final com.bytedance.adsdk.ugeno.DmF.MY.IlO IlO;
    private final com.bytedance.adsdk.ugeno.DmF.MY.IlO MY;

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

    public com.bytedance.adsdk.ugeno.DmF.MY.IlO getVideoView() {
        return this.IlO;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.MY.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.MY.setOnTouchListener(onTouchListener);
    }

    public IlO(Context context) {
        super(context);
        com.bytedance.adsdk.ugeno.DmF.MY.IlO ilO = new com.bytedance.adsdk.ugeno.DmF.MY.IlO(context);
        this.IlO = ilO;
        addView(ilO, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.adsdk.ugeno.DmF.MY.IlO ilO2 = new com.bytedance.adsdk.ugeno.DmF.MY.IlO(context);
        this.MY = ilO2;
        ilO2.setBackgroundColor(0);
        addView(ilO2, new FrameLayout.LayoutParams(-1, -1));
    }
}
