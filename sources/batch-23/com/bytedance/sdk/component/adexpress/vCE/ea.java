package com.bytedance.sdk.component.adexpress.vCE;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class ea extends FrameLayout {
    private boolean Cc;
    private kBB EO;
    private Context IlO;
    private ImageView MY;
    private AnimatorSet tV;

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

    private void EO() {
        this.EO = new kBB(this.IlO);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.IlO, 40.0f), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.IlO, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.EO, layoutParams);
        this.MY = new ImageView(this.IlO);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.IlO, 62.0f), (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(this.IlO, 62.0f));
        layoutParams2.gravity = 16;
        this.MY.setImageResource(com.bytedance.sdk.component.utils.pP.tV(this.IlO, "tt_splash_hand"));
        addView(this.MY, layoutParams2);
    }

    private void tV() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.MY, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.vCE.ea.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (ea.this.Cc) {
                    ea.this.EO.IlO();
                }
                ea eaVar = ea.this;
                eaVar.Cc = !eaVar.Cc;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(ea.this.MY, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat2.start();
                ea.this.MY.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.MY, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(800L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.tV.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void MY() {
        AnimatorSet animatorSet = this.tV;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        kBB kbb = this.EO;
        if (kbb != null) {
            kbb.MY();
        }
        ImageView imageView = this.MY;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public ea(@NonNull Context context) {
        super(context);
        this.Cc = true;
        this.IlO = context;
        this.tV = new AnimatorSet();
        EO();
        tV();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.vCE.ea.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ea.this.MY.getLayoutParams();
                layoutParams.topMargin = (int) ((ea.this.EO.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.tV.Bc.IlO(ea.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((ea.this.EO.getMeasuredWidth() / 2.0f) - com.bytedance.sdk.component.adexpress.tV.Bc.IlO(ea.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (((-ea.this.EO.getMeasuredHeight()) / 2.0f) + com.bytedance.sdk.component.adexpress.tV.Bc.IlO(ea.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-ea.this.EO.getMeasuredWidth()) / 2.0f) + com.bytedance.sdk.component.adexpress.tV.Bc.IlO(ea.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                ea.this.MY.setLayoutParams(layoutParams);
            }
        });
    }

    public void IlO() {
        this.tV.start();
    }
}
