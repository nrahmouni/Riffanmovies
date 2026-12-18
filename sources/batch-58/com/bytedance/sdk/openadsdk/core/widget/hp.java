package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@SuppressLint({"AppCompatCustomView"})
public class hp extends com.bytedance.sdk.openadsdk.core.Cc.tV {
    private Paint IlO;
    private RectF MY;

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    private void IlO() {
        Paint paint = new Paint();
        this.IlO = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.IlO.setColor(Color.parseColor("#99333333"));
        this.IlO.setAntiAlias(true);
        this.IlO.setStrokeWidth(0.0f);
        this.MY = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.MY;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.IlO);
        super.onDraw(canvas);
    }

    public hp(Context context) {
        super(context);
        IlO();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.MY.right != getMeasuredWidth() || this.MY.bottom != getMeasuredHeight()) {
            this.MY.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
    }
}
