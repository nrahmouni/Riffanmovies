package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class NV extends Bc {
    private long IlO;
    private long MY;

    public boolean IlO() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public void EO() {
        setVisibility(8);
        if (this.IlO != 0) {
            this.MY = SystemClock.elapsedRealtime();
        }
    }

    public long getDisplayDuration() {
        if (this.IlO == 0) {
            return 0L;
        }
        if (this.MY == 0) {
            this.MY = SystemClock.elapsedRealtime();
        }
        return this.MY - this.IlO;
    }

    public boolean tV() {
        return this.IlO > 0 && this.MY > 0;
    }

    public NV(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setClickable(true);
    }

    public void MY(oeT oet, int i) {
        if (isShown()) {
            return;
        }
        MY();
        setVisibility(0);
        this.IlO = SystemClock.elapsedRealtime();
        IlO(oet, i);
    }
}
