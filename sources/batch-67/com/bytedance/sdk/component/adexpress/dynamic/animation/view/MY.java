package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.tV.Bc;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class MY extends ImageView implements IAnimation {
    private float Cc;
    private float EO;
    public EO IlO;
    private float MY;
    private float tV;
    private Bc vCE;

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    public Bc getBrickNativeValue() {
        return this.vCE;
    }

    public float getMarqueeValue() {
        return this.tV;
    }

    public float getRippleValue() {
        return this.MY;
    }

    public float getShineValue() {
        return this.EO;
    }

    public float getStretchValue() {
        return this.Cc;
    }

    public void setBrickNativeValue(Bc bc) {
        this.vCE = bc;
    }

    public void setMarqueeValue(float f) {
        this.tV = f;
        postInvalidate();
    }

    public void setRippleValue(float f) {
        this.MY = f;
        postInvalidate();
    }

    public void setShineValue(float f) {
        this.EO = f;
        postInvalidate();
    }

    public void setStretchValue(float f) {
        this.Cc = f;
        this.IlO.IlO(this, f);
    }

    public MY(Context context) {
        super(context);
        this.IlO = new EO();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Bc bc;
        super.onDraw(canvas);
        this.IlO.IlO(canvas, this, this);
        if (getRippleValue() != 0.0f && (bc = this.vCE) != null && bc.MY() > 0) {
            ((ViewGroup) getParent()).setClipChildren(false);
            ((ViewGroup) getParent().getParent()).setClipChildren(false);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.IlO.IlO(this, i, i2);
    }
}
