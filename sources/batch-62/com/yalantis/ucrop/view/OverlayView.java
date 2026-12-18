package com.yalantis.ucrop.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.R$dimen;
import oc.d;
import sc.c;
import sc.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class OverlayView extends View {
    public boolean A;
    public d B;
    public ValueAnimator C;
    public boolean D;
    public final RectF a;
    public final RectF b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f44e;
    public float[] f;
    public int g;
    public int h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f45i;
    public float[] j;
    public boolean k;
    public boolean l;
    public boolean m;
    public int n;
    public Path o;
    public Paint p;
    public Paint q;
    public Paint r;
    public Paint s;
    public int t;
    public float u;
    public float v;
    public int w;
    public int x;
    public int y;
    public int z;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (OverlayView.this.B != null) {
                OverlayView.this.B.b(OverlayView.this.a);
            }
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public float a = 0.0f;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ RectF d;

        public b(int i2, int i4, RectF rectF) {
            this.b = i2;
            this.c = i4;
            this.d = rectF;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = this.b * ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float fFloatValue2 = this.c * ((Float) valueAnimator.getAnimatedValue()).floatValue();
            RectF rectF = OverlayView.this.a;
            RectF rectF2 = this.d;
            rectF.set(new RectF(rectF2.left + fFloatValue, rectF2.top + fFloatValue2, rectF2.right + fFloatValue, rectF2.bottom + fFloatValue2));
            OverlayView.this.n();
            OverlayView.this.postInvalidate();
            if (OverlayView.this.B != null) {
                OverlayView.this.B.a(this.b * (((Float) valueAnimator.getAnimatedValue()).floatValue() - this.a), this.c * (((Float) valueAnimator.getAnimatedValue()).floatValue() - this.a));
            }
            this.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
    }

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void g() {
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = new RectF();
        this.b = new RectF();
        this.j = null;
        this.o = new Path();
        this.p = new Paint(1);
        this.q = new Paint(1);
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.t = 0;
        this.u = -1.0f;
        this.v = -1.0f;
        this.w = -1;
        this.x = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.y = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_min_size);
        this.z = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        g();
    }

    public void d(@NonNull Canvas canvas) {
        if (this.l) {
            if (this.j == null && !this.a.isEmpty()) {
                this.j = new float[(this.g * 4) + (this.h * 4)];
                int i2 = 0;
                for (int i4 = 0; i4 < this.g; i4++) {
                    float[] fArr = this.j;
                    int i5 = i2 + 1;
                    RectF rectF = this.a;
                    fArr[i2] = rectF.left;
                    int i7 = i5 + 1;
                    float f = i4 + 1.0f;
                    float fHeight = rectF.height() * (f / (this.g + 1));
                    RectF rectF2 = this.a;
                    fArr[i5] = fHeight + rectF2.top;
                    float[] fArr2 = this.j;
                    int i8 = i7 + 1;
                    fArr2[i7] = rectF2.right;
                    i2 = i8 + 1;
                    fArr2[i8] = (rectF2.height() * (f / (this.g + 1))) + this.a.top;
                }
                for (int i9 = 0; i9 < this.h; i9++) {
                    float[] fArr3 = this.j;
                    int i10 = i2 + 1;
                    float f3 = i9 + 1.0f;
                    float fWidth = this.a.width() * (f3 / (this.h + 1));
                    RectF rectF3 = this.a;
                    fArr3[i2] = fWidth + rectF3.left;
                    float[] fArr4 = this.j;
                    int i11 = i10 + 1;
                    fArr4[i10] = rectF3.top;
                    int i12 = i11 + 1;
                    float fWidth2 = rectF3.width() * (f3 / (this.h + 1));
                    RectF rectF4 = this.a;
                    fArr4[i11] = fWidth2 + rectF4.left;
                    i2 = i12 + 1;
                    this.j[i12] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.j;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.q);
            }
        }
        if (this.k) {
            canvas.drawRect(this.a, this.r);
        }
        if (this.t != 0) {
            canvas.save();
            this.b.set(this.a);
            RectF rectF5 = this.b;
            int i13 = this.z;
            rectF5.inset(i13, -i13);
            canvas.clipRect(this.b, Region.Op.DIFFERENCE);
            this.b.set(this.a);
            RectF rectF6 = this.b;
            int i14 = this.z;
            rectF6.inset(-i14, i14);
            canvas.clipRect(this.b, Region.Op.DIFFERENCE);
            canvas.drawRect(this.a, this.s);
            canvas.restore();
        }
    }

    public final int f(float f, float f3) {
        double d = this.x;
        int i2 = -1;
        for (int i4 = 0; i4 < 8; i4 += 2) {
            double dSqrt = Math.sqrt(Math.pow(f - this.f44e[i4], 2.0d) + Math.pow(f3 - this.f44e[i4 + 1], 2.0d));
            if (dSqrt < d) {
                i2 = i4 / 2;
                d = dSqrt;
            }
        }
        if (this.t == 1 && i2 < 0 && this.a.contains(f, f3)) {
            return 4;
        }
        return i2;
    }

    @NonNull
    public RectF getCropViewRect() {
        return this.a;
    }

    public int getFreestyleCropMode() {
        return this.t;
    }

    public d getOverlayViewChangeListener() {
        return this.B;
    }

    public final void h(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R.styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_frame_stoke_width));
        int color = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(R.color.ucrop_color_default_crop_frame));
        this.r.setStrokeWidth(dimensionPixelSize);
        this.r.setColor(color);
        this.r.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(dimensionPixelSize * 3);
        this.s.setColor(color);
        this.s.setStyle(Paint.Style.STROKE);
    }

    public final void i(@NonNull TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R.styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_grid_stoke_width));
        int color = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(R.color.ucrop_color_default_crop_grid));
        this.q.setStrokeWidth(dimensionPixelSize);
        this.q.setColor(color);
        this.g = typedArray.getInt(R.styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.h = typedArray.getInt(R.styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }

    public void j(@NonNull TypedArray typedArray) {
        this.m = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        int color = typedArray.getColor(R.styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(R.color.ucrop_color_default_dimmed));
        this.n = color;
        this.p.setColor(color);
        this.p.setStyle(Paint.Style.STROKE);
        this.p.setStrokeWidth(c.a(getContext(), 1.0f));
        h(typedArray);
        this.k = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_frame, true);
        i(typedArray);
        this.l = typedArray.getBoolean(R.styleable.ucrop_UCropView_ucrop_show_grid, true);
    }

    public void k() {
        int i2 = this.c;
        float f = this.f45i;
        int i4 = (int) (i2 / f);
        int i5 = this.d;
        if (i4 > i5) {
            int i7 = (int) (i5 * f);
            int i8 = (i2 - i7) / 2;
            this.a.set(getPaddingLeft() + i8, getPaddingTop(), getPaddingLeft() + i7 + i8, getPaddingTop() + this.d);
        } else {
            int i9 = (i5 - i4) / 2;
            this.a.set(getPaddingLeft(), getPaddingTop() + i9, getPaddingLeft() + this.c, getPaddingTop() + i4 + i9);
        }
        d dVar = this.B;
        if (dVar != null) {
            dVar.b(this.a);
        }
        n();
    }

    public final void l() {
        Point point = new Point((getRight() + getLeft()) / 2, (getTop() + getBottom()) / 2);
        int iCenterY = (int) (point.y - this.a.centerY());
        int iCenterX = (int) (point.x - this.a.centerX());
        RectF rectF = new RectF(this.a);
        new RectF(this.a).offset(iCenterX, iCenterY);
        ValueAnimator valueAnimator = this.C;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.C.setInterpolator(new OvershootInterpolator(1.0f));
        this.C.addListener(new a());
        this.C.addUpdateListener(new b(iCenterX, iCenterY, rectF));
        this.C.start();
    }

    public final void m(float f, float f3) {
        this.b.set(this.a);
        int i2 = this.w;
        if (i2 == 0) {
            RectF rectF = this.b;
            RectF rectF2 = this.a;
            rectF.set(f, f3, rectF2.right, rectF2.bottom);
        } else if (i2 == 1) {
            RectF rectF3 = this.b;
            RectF rectF4 = this.a;
            rectF3.set(rectF4.left, f3, f, rectF4.bottom);
        } else if (i2 == 2) {
            RectF rectF5 = this.b;
            RectF rectF6 = this.a;
            rectF5.set(rectF6.left, rectF6.top, f, f3);
        } else if (i2 == 3) {
            RectF rectF7 = this.b;
            RectF rectF8 = this.a;
            rectF7.set(f, rectF8.top, rectF8.right, f3);
        } else if (i2 == 4) {
            this.b.offset(f - this.u, f3 - this.v);
            if (this.b.left <= getLeft() || this.b.top <= getTop() || this.b.right >= getRight() || this.b.bottom >= getBottom()) {
                return;
            }
            this.a.set(this.b);
            n();
            postInvalidate();
            return;
        }
        boolean z = this.b.height() >= ((float) this.y);
        boolean z2 = this.b.width() >= ((float) this.y);
        RectF rectF9 = this.a;
        rectF9.set(z2 ? this.b.left : rectF9.left, z ? this.b.top : rectF9.top, z2 ? this.b.right : rectF9.right, z ? this.b.bottom : rectF9.bottom);
        if (z || z2) {
            n();
            postInvalidate();
        }
    }

    public final void n() {
        this.f44e = g.b(this.a);
        this.f = g.a(this.a);
        this.j = null;
        this.o.reset();
        this.o.addCircle(this.a.centerX(), this.a.centerY(), Math.min(this.a.width(), this.a.height()) / 2.0f, Path.Direction.CW);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.isEmpty() && this.t != 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if ((motionEvent.getAction() & 255) == 0) {
                int iF = f(x, y);
                this.w = iF;
                boolean z = iF != -1;
                if (!z) {
                    this.u = -1.0f;
                    this.v = -1.0f;
                } else if (this.u < 0.0f) {
                    this.u = x;
                    this.v = y;
                }
                return z;
            }
            if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.w != -1) {
                float fMin = Math.min(Math.max(x, getPaddingLeft()), getWidth() - getPaddingRight());
                float fMin2 = Math.min(Math.max(y, getPaddingTop()), getHeight() - getPaddingBottom());
                m(fMin, fMin2);
                this.u = fMin;
                this.v = fMin2;
                return true;
            }
            if ((motionEvent.getAction() & 255) == 1) {
                this.u = -1.0f;
                this.v = -1.0f;
                this.w = -1;
                d dVar = this.B;
                if (dVar != null) {
                    dVar.b(this.a);
                }
                if (this.A) {
                    l();
                }
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z) {
        this.m = z;
    }

    public void setCircleStrokeColor(@ColorInt int i2) {
        this.p.setColor(i2);
    }

    public void setCropFrameColor(@ColorInt int i2) {
        this.r.setColor(i2);
    }

    public void setCropFrameStrokeWidth(@IntRange(from = 0) int i2) {
        this.r.setStrokeWidth(i2);
    }

    public void setCropGridColor(@ColorInt int i2) {
        this.q.setColor(i2);
    }

    public void setCropGridColumnCount(@IntRange(from = 0) int i2) {
        this.h = i2;
        this.j = null;
    }

    public void setCropGridRowCount(@IntRange(from = 0) int i2) {
        this.g = i2;
        this.j = null;
    }

    public void setCropGridStrokeWidth(@IntRange(from = 0) int i2) {
        this.q.setStrokeWidth(i2);
    }

    public void setDimmedColor(@ColorInt int i2) {
        this.n = i2;
    }

    public void setDimmedStrokeWidth(@IntRange(from = 0) int i2) {
        this.p.setStrokeWidth(i2);
    }

    public void setDragSmoothToCenter(boolean z) {
        this.A = z;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z) {
        this.t = z ? 1 : 0;
    }

    public void setFreestyleCropMode(int i2) {
        this.t = i2;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(d dVar) {
        this.B = dVar;
    }

    public void setShowCropFrame(boolean z) {
        this.k = z;
    }

    public void setShowCropGrid(boolean z) {
        this.l = z;
    }

    public void setTargetAspectRatio(float f) {
        this.f45i = f;
        if (this.c <= 0) {
            this.D = true;
        } else {
            k();
            postInvalidate();
        }
    }

    public void e(@NonNull Canvas canvas) {
        canvas.save();
        if (this.m) {
            canvas.clipPath(this.o, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.a, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.n);
        canvas.restore();
        if (this.m) {
            canvas.drawCircle(this.a.centerX(), this.a.centerY(), Math.min(this.a.width(), this.a.height()) / 2.0f, this.p);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        e(canvas);
        d(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i2, int i4, int i5, int i7) {
        super.onLayout(z, i2, i4, i5, i7);
        if (z) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.c = width - paddingLeft;
            this.d = height - paddingTop;
            if (this.D) {
                this.D = false;
                setTargetAspectRatio(this.f45i);
            }
        }
    }
}
