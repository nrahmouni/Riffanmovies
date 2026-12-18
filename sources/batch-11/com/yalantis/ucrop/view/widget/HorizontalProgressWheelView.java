package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.core.content.ContextCompat;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.R$color;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class HorizontalProgressWheelView extends View {
    public final Rect a;
    public a b;
    public float c;
    public Paint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f12e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13f;
    public int g;
    public int h;
    public boolean i;
    public float j;
    public int k;

    public interface a {
        void a();

        void b();

        void c(float f2, float f3);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Rect();
        a();
    }

    public final void b(MotionEvent motionEvent, float f2) {
        this.j -= f2;
        postInvalidate();
        this.c = motionEvent.getX();
        a aVar = this.b;
        if (aVar != null) {
            aVar.c(-f2, this.j);
        }
    }

    public void setMiddleLineColor(@ColorInt int i) {
        this.k = i;
        this.f12e.setColor(i);
        invalidate();
    }

    public void setScrollingListener(a aVar) {
        this.b = aVar;
    }

    public final void a() {
        this.k = ContextCompat.getColor(getContext(), R$color.ucrop_color_widget_rotate_mid_line);
        this.f13f = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_horizontal_wheel_progress_line);
        this.g = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_height_horizontal_wheel_progress_line);
        this.h = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_margin_horizontal_wheel_progress_line);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.d.setStrokeWidth(this.f13f);
        this.d.setColor(getResources().getColor(R$color.ucrop_color_progress_wheel_line));
        Paint paint2 = new Paint(this.d);
        this.f12e = paint2;
        paint2.setColor(this.k);
        this.f12e.setStrokeCap(Paint.Cap.ROUND);
        this.f12e.setStrokeWidth(getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_width_middle_wheel_progress_line));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.getClipBounds(this.a);
        int iWidth = this.a.width();
        int i = this.f13f;
        int i2 = this.h;
        int i3 = iWidth / (i + i2);
        float f2 = this.j % (i2 + i);
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = i3 / 4;
            if (i5 < i6) {
                this.d.setAlpha((int) ((i5 / i6) * 255.0f));
            } else if (i5 > (i3 * 3) / 4) {
                this.d.setAlpha((int) (((i3 - i5) / i6) * 255.0f));
            } else {
                this.d.setAlpha(255);
            }
            float f3 = -f2;
            Rect rect = this.a;
            float f4 = rect.left + f3 + ((this.f13f + this.h) * i5);
            float fCenterY = rect.centerY() - (this.g / 4.0f);
            Rect rect2 = this.a;
            canvas.drawLine(f4, fCenterY, f3 + rect2.left + ((this.f13f + this.h) * i5), rect2.centerY() + (this.g / 4.0f), this.d);
        }
        canvas.drawLine(this.a.centerX(), this.a.centerY() - (this.g / 2.0f), this.a.centerX(), (this.g / 2.0f) + this.a.centerY(), this.f12e);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x = motionEvent.getX() - this.c;
                    if (x != 0.0f) {
                        if (!this.i) {
                            this.i = true;
                            a aVar = this.b;
                            if (aVar != null) {
                                aVar.b();
                            }
                        }
                        b(motionEvent, x);
                    }
                }
            } else {
                a aVar2 = this.b;
                if (aVar2 != null) {
                    this.i = false;
                    aVar2.a();
                }
            }
        } else {
            this.c = motionEvent.getX();
        }
        return true;
    }
}
