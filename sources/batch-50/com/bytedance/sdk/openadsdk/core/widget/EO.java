package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.BS;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class EO extends com.bytedance.sdk.openadsdk.core.Cc.tV {
    private void IlO() {
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.zPa.fHv);
    }

    @Override // com.bytedance.sdk.openadsdk.core.Cc.tV, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.Cc.tV, android.widget.ImageView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public EO(Context context) {
        super(context);
        IlO();
    }

    public void IlO(int i, oeT oet) {
        if (oet.xJ() || (oet.Os() && oet.bWL())) {
            BS.IlO(this, 0);
            com.bytedance.sdk.openadsdk.cL.Bc.IlO().IlO((int) BS.IlO(getContext(), i, true), this, oet);
        }
    }
}
