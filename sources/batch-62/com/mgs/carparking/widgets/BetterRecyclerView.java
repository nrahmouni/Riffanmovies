package com.mgs.carparking.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class BetterRecyclerView extends RecyclerView {
    public int a;
    public int b;
    public int c;
    public int d;

    public BetterRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BetterRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = -1;
        this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 2) {
                if (actionMasked != 5) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                this.a = MotionEventCompat.getPointerId(motionEvent, actionIndex);
                this.b = (int) (MotionEventCompat.getX(motionEvent, actionIndex) + 0.5f);
                this.c = (int) (MotionEventCompat.getY(motionEvent, actionIndex) + 0.5f);
                return super.onInterceptTouchEvent(motionEvent);
            }
            int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.a);
            if (iFindPointerIndex < 0) {
                return false;
            }
            int x = (int) (MotionEventCompat.getX(motionEvent, iFindPointerIndex) + 0.5f);
            int y = (int) (MotionEventCompat.getY(motionEvent, iFindPointerIndex) + 0.5f);
            if (getScrollState() != 1) {
                int i2 = x - this.b;
                int i4 = y - this.c;
                boolean zCanScrollHorizontally = getLayoutManager().canScrollHorizontally();
                boolean zCanScrollVertically = getLayoutManager().canScrollVertically();
                if (zCanScrollHorizontally && Math.abs(i2) > this.d && (Math.abs(i2) >= Math.abs(i4) || zCanScrollVertically)) {
                    z = true;
                } else {
                    z = false;
                }
                if (zCanScrollVertically && Math.abs(i4) > this.d && (Math.abs(i4) >= Math.abs(i2) || zCanScrollHorizontally)) {
                    z = true;
                }
                if (!z || !super.onInterceptTouchEvent(motionEvent)) {
                    return false;
                }
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        this.a = MotionEventCompat.getPointerId(motionEvent, 0);
        this.b = (int) (motionEvent.getX() + 0.5f);
        this.c = (int) (motionEvent.getY() + 0.5f);
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setScrollingTouchSlop(int i2) {
        super.setScrollingTouchSlop(i2);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 != 0) {
            if (i2 == 1) {
                this.d = ViewConfigurationCompat.getScaledPagingTouchSlop(viewConfiguration);
                return;
            }
            return;
        }
        this.d = viewConfiguration.getScaledTouchSlop();
    }
}
