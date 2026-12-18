package com.mgs.carparking.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.mgs.carparking.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class PieProgressBar extends View {
    public Paint a;
    public int b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23e;

    public PieProgressBar(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PieProgressBar(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.d = 0;
        this.a = new Paint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PieProgressBar);
        this.b = typedArrayObtainStyledAttributes.getColor(2, Color.parseColor("#ffffff"));
        this.c = typedArrayObtainStyledAttributes.getColor(1, Color.parseColor("#ffffff"));
        this.f23e = typedArrayObtainStyledAttributes.getInt(0, 100);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getMaxProgress() {
        return this.f23e;
    }

    public void setMaxProgress(int i2) {
        if (i2 > 0) {
            this.f23e = i2;
        }
    }

    public void setProgress(int i2) {
        int i4 = this.f23e;
        if (i2 > i4) {
            i2 = i4;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        this.d = i2;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2;
        this.a.setColor(this.c);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(1.0f);
        canvas.drawCircle(width, width, width, this.a);
        this.a.setStyle(Paint.Style.FILL);
        this.a.setColor(this.c);
        float f = (width + width) - 3.0f;
        canvas.drawArc(new RectF(3.0f, 3.0f, f, f), -90.0f, (this.d * 360) / this.f23e, true, this.a);
    }
}
