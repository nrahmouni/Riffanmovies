package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class EO extends rp {
    public void IlO() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.EO.1
            @Override // java.lang.Runnable
            public void run() {
                EO eo = EO.this;
                if (((rp) eo).IlO != null) {
                    eo.setVisibility(0);
                }
            }
        });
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

    public void IlO(oeT oet, String str, int i, String str2, long j, boolean z, int i2, long j2) {
        if (getVisibility() != 8) {
            com.bytedance.sdk.openadsdk.tV.EO.IlO(oet, str, i, str2, SystemClock.elapsedRealtime() - j, z, i2, j2);
            super.MY();
        }
    }

    public EO(@NonNull Context context) {
        super(context);
        ((rp) this).MY = false;
    }
}
