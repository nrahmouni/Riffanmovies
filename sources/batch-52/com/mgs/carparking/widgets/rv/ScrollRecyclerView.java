package com.mgs.carparking.widgets.rv;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class ScrollRecyclerView extends RecyclerView {
    public float a;
    public float b;

    public ScrollRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScrollRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float fAbs = Math.abs(motionEvent.getX() - this.a);
                    float fAbs2 = Math.abs(motionEvent.getY() - this.b);
                    if ((fAbs > 0.0f || fAbs2 > 0.0f) && fAbs > fAbs2) {
                        requestDisallowInterceptTouchEvent(true);
                        return true;
                    }
                    return zOnInterceptTouchEvent;
                }
                return zOnInterceptTouchEvent;
            }
            return false;
        }
        this.a = motionEvent.getX();
        this.b = motionEvent.getY();
        return zOnInterceptTouchEvent;
    }
}
