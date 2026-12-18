package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.pP;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class vCE extends com.bytedance.sdk.openadsdk.core.Cc.tV {
    private float IlO;
    private int MY;

    public vCE(Context context) {
        super(context);
        this.IlO = 2.25f;
        this.MY = 12;
        IlO();
    }

    private void IlO() {
        setBackground(tV.IlO());
        setImageResource(pP.tV(getContext(), "tt_close_btn"));
        int iMY = BS.MY(getContext(), this.IlO);
        setPadding(iMY, iMY, iMY, iMY);
        setScaleType(ImageView.ScaleType.FIT_XY);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public static com.bytedance.sdk.openadsdk.core.Cc.tV MY(Context context) {
        return new vCE(context, 28, 5.0f);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            int iMY = BS.MY(getContext(), this.MY);
            layoutParams.width = iMY;
            layoutParams.height = iMY;
        }
        super.setLayoutParams(layoutParams);
    }

    public vCE(Context context, int i, float f) {
        super(context);
        this.IlO = f;
        this.MY = i;
        IlO();
    }

    public static com.bytedance.sdk.openadsdk.core.Cc.tV IlO(Context context) {
        return new vCE(context);
    }
}
