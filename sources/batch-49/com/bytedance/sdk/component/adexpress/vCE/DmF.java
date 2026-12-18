package com.bytedance.sdk.component.adexpress.vCE;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DmF extends View {
    private Paint Bc;
    private Paint Cc;
    private final RectF EO;
    private int IlO;
    private int MY;
    private int lEW;
    private Paint tV;
    private int vCE;

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.bytedance.sdk", this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    private void IlO() {
        Paint paint = new Paint();
        this.tV = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.Bc = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.Cc = paint3;
        paint3.setAntiAlias(true);
    }

    public void setBgColor(int i) {
        this.Cc.setStyle(Paint.Style.FILL);
        this.Cc.setColor(i);
    }

    public void setDislikeColor(int i) {
        this.Bc.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.Bc.setStrokeWidth(i);
    }

    public void setRadius(int i) {
        this.vCE = i;
    }

    public void setStrokeColor(int i) {
        this.tV.setStyle(Paint.Style.STROKE);
        this.tV.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.tV.setStrokeWidth(i);
        this.lEW = i;
    }

    public DmF(Context context) {
        super(context);
        this.EO = new RectF();
        IlO();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.EO;
        int i = this.vCE;
        canvas.drawRoundRect(rectF, i, i, this.Cc);
        RectF rectF2 = this.EO;
        int i2 = this.vCE;
        canvas.drawRoundRect(rectF2, i2, i2, this.tV);
        int i3 = this.IlO;
        int i4 = this.MY;
        canvas.drawLine(i3 * 0.3f, i4 * 0.3f, i3 * 0.7f, i4 * 0.7f, this.Bc);
        int i5 = this.IlO;
        int i6 = this.MY;
        canvas.drawLine(i5 * 0.7f, i6 * 0.3f, i5 * 0.3f, i6 * 0.7f, this.Bc);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.IlO = i;
        this.MY = i2;
        RectF rectF = this.EO;
        int i5 = this.lEW;
        rectF.set(i5, i5, i - i5, i2 - i5);
    }
}
