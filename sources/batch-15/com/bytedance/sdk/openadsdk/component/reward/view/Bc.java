package com.bytedance.sdk.openadsdk.component.reward.view;

import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class Bc extends com.bytedance.sdk.openadsdk.core.Cc.EO {
    private final com.bytedance.sdk.openadsdk.component.reward.IlO.IlO IlO;

    public void IlO(com.bytedance.sdk.openadsdk.component.reward.MY.MY my) {
        RFEndCardBackUpLayout rFEndCardBackUpLayoutLEW;
        my.IlO(this);
        if (this.IlO.IlO != 1 && (rFEndCardBackUpLayoutLEW = my.lEW()) != null) {
            addView(rFEndCardBackUpLayoutLEW, new FrameLayout.LayoutParams(-1, -1));
        }
        IlO(my.DmF(), this);
        IlO(my.NV(), this);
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

    public Bc(com.bytedance.sdk.openadsdk.component.reward.IlO.IlO ilO) {
        super(ilO.gQ);
        this.IlO = ilO;
        if (ilO.ED != null || Build.VERSION.SDK_INT < 35) {
            return;
        }
        setFitsSystemWindows(true);
    }

    private void IlO(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
