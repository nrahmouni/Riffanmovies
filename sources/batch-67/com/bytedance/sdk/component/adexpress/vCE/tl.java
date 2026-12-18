package com.bytedance.sdk.component.adexpress.vCE;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class tl extends ImageView {
    private int EO;
    private Paint IlO;
    private int MY;
    private Matrix tV;

    public tl(Context context) {
        this(context, null);
    }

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

    public tl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Bitmap IlO(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public void setXRound(int i) {
        this.MY = i;
        postInvalidate();
    }

    public void setYRound(int i) {
        this.EO = i;
        postInvalidate();
    }

    public tl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.MY = 25;
        this.EO = 25;
        Paint paint = new Paint();
        this.IlO = paint;
        paint.setAntiAlias(true);
        this.IlO.setFilterBitmap(true);
        this.tV = new Matrix();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && (drawable instanceof AnimatedImageDrawable)) {
            super.onDraw(canvas);
            return;
        }
        if (drawable != null) {
            Bitmap bitmapIlO = IlO(drawable);
            if (bitmapIlO != null) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(bitmapIlO, tileMode, tileMode);
                float fMax = 1.0f;
                if (bitmapIlO.getWidth() != getWidth() || bitmapIlO.getHeight() != getHeight()) {
                    fMax = Math.max((getWidth() * 1.0f) / bitmapIlO.getWidth(), (getHeight() * 1.0f) / bitmapIlO.getHeight());
                }
                this.tV.setScale(fMax, fMax);
                bitmapShader.setLocalMatrix(this.tV);
                this.IlO.setShader(bitmapShader);
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.MY, this.EO, this.IlO);
                return;
            }
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }
}
