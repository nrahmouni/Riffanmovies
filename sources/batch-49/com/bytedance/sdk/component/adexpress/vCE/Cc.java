package com.bytedance.sdk.component.adexpress.vCE;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Cc extends FrameLayout {
    private ImageView IlO;
    private AnimatorSet MY;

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
        ImageView imageView = new ImageView(getContext());
        this.IlO = imageView;
        imageView.setImageResource(com.bytedance.sdk.component.utils.pP.tV(getContext(), "tt_white_hand"));
        int iIlO = (int) com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), 20.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iIlO, iIlO);
        layoutParams.gravity = 17;
        addView(this.IlO, layoutParams);
    }

    private void tV() {
        this.MY = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.IlO, "scaleX", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.IlO, "scaleY", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(2000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.MY.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void IlO() {
        AnimatorSet animatorSet = this.MY;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public void MY() {
        AnimatorSet animatorSet = this.MY;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public Cc(Context context) {
        super(context);
        EO();
        tV();
    }
}
