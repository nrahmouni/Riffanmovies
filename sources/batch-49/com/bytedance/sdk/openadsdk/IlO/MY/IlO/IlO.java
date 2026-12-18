package com.bytedance.sdk.openadsdk.IlO.MY.IlO;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.lEW.xF;
import com.bytedance.sdk.openadsdk.core.model.bWL;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class IlO extends com.bytedance.sdk.openadsdk.core.lEW.IlO {
    private xF IlO;
    private com.bytedance.sdk.openadsdk.IlO.MY.IlO hp;

    public void IlO(View view, int i, bWL bwl) {
        xF xFVar = this.IlO;
        if (xFVar != null) {
            xFVar.IlO(view, i, bwl);
        }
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

    public void setExtraFuncationHelper(com.bytedance.sdk.openadsdk.IlO.MY.IlO ilO) {
        this.hp = ilO;
    }

    public IlO(@NonNull Context context) {
        super(context);
    }

    public void IlO(xF xFVar) {
        this.IlO = xFVar;
        xFVar.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }
}
