package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class EO extends vCE {
    private boolean AXM;
    public ObjectAnimator IlO;
    public ObjectAnimator MY;
    private Runnable oeT;
    private int xF;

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

    /* JADX INFO: Access modifiers changed from: private */
    public void IlO() {
        final View childAt;
        final View childAt2 = getChildAt(this.xF);
        if (childAt2 == null) {
            return;
        }
        int i = this.xF;
        if (i == 0) {
            this.AXM = false;
        }
        if (i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.xF + 1)).getChildCount() <= 0) {
            this.AXM = true;
            childAt = getChildAt(this.xF - 1);
            this.IlO = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (((Cc) this).Bc + getChildAt(this.xF).getWidth()) / 2);
        } else {
            childAt = getChildAt(this.xF + 1);
            this.IlO = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (-(((Cc) this).Bc + getChildAt(this.xF).getWidth())) / 2);
        }
        if (childAt == null) {
            return;
        }
        this.IlO.setInterpolator(new LinearInterpolator());
        this.IlO.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.EO.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt2.setVisibility(8);
            }
        });
        if (this.AXM) {
            this.MY = ObjectAnimator.ofFloat(childAt, "translationX", (-(((Cc) this).Bc + childAt.getWidth())) / 2, 0.0f);
        } else {
            this.MY = ObjectAnimator.ofFloat(childAt, "translationX", (((Cc) this).Bc + childAt.getWidth()) / 2, 0.0f);
        }
        this.MY.setInterpolator(new LinearInterpolator());
        this.MY.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.EO.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt.setVisibility(0);
            }
        });
        this.IlO.setDuration(500L);
        this.MY.setDuration(500L);
        this.IlO.start();
        this.MY.start();
        if (this.AXM) {
            this.xF--;
        } else {
            this.xF++;
        }
        postDelayed(this.oeT, 2000L);
    }

    public void MY() {
        removeCallbacks(this.oeT);
        ObjectAnimator objectAnimator = this.IlO;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.IlO.cancel();
        }
        ObjectAnimator objectAnimator2 = this.MY;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.MY.cancel();
        }
        super.MY();
    }

    public EO(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lew) {
        super(context, dynamicRootView, lew);
        this.xF = 0;
        this.AXM = false;
        this.oeT = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.EO.1
            @Override // java.lang.Runnable
            public void run() {
                EO.this.IlO();
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (((Cc) this).lEW - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.oeT, 2500L);
    }
}
