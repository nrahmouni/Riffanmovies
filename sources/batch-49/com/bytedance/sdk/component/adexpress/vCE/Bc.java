package com.bytedance.sdk.component.adexpress.vCE;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class Bc extends vAh {
    private AnimatorSet EO;
    private TextView IlO;
    private View MY;

    private void MY(Context context) {
        View viewIlO = com.bytedance.sdk.component.adexpress.EO.IlO.IlO(context);
        this.MY = viewIlO;
        addView(viewIlO);
        setClipChildren(false);
        this.IlO = (TextView) findViewById(2097610748);
    }

    public void IlO(Context context) {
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

    private void tV() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.MY, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.tV.Bc.IlO(getContext(), -3.0f));
        objectAnimatorOfFloat.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.MY, "alpha", 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.EO.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.EO.setDuration(1000L);
        this.EO.start();
    }

    public void setButtonText(String str) {
        if (this.IlO == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.IlO.setText(str);
    }

    public Bc(Context context) {
        super(context);
        this.EO = new AnimatorSet();
        MY(context);
    }

    public void IlO() {
        tV();
    }

    public void MY() {
        this.EO.cancel();
    }
}
