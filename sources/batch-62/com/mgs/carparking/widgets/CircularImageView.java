package com.mgs.carparking.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.mgs.carparking.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class CircularImageView extends ImageView {
    public static final String t = CircularImageView.class.getSimpleName();
    public boolean a;
    public boolean b;
    public boolean c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20e;
    public int f;
    public boolean g;
    public float h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f21i;
    public float j;
    public int k;
    public BitmapShader l;
    public Bitmap m;
    public Paint n;
    public Paint o;
    public Paint p;
    public ColorFilter q;
    public Context r;
    public Bitmap s;

    public CircularImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Bitmap a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            Log.i(t, "Bitmap drawable!");
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth > 0 && intrinsicHeight > 0) {
            try {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
                return bitmapCreateBitmap;
            } catch (OutOfMemoryError unused) {
                Log.e(t, "Encountered OutOfMemoryError while generating bitmap!");
            }
        }
        return null;
    }

    public void setIconModeEnabled(boolean z) {
    }

    public CircularImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.s = null;
        b(context, attributeSet, i2);
        this.r = context;
    }

    public final void b(Context context, AttributeSet attributeSet, int i2) {
        Paint paint = new Paint();
        this.n = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.o = paint2;
        paint2.setAntiAlias(true);
        this.o.setStyle(Paint.Style.STROKE);
        Paint paint3 = new Paint();
        this.p = paint3;
        paint3.setAntiAlias(true);
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircularImageView, i2, 0);
        this.a = typedArrayObtainStyledAttributes.getBoolean(0, false);
        this.b = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.g = typedArrayObtainStyledAttributes.getBoolean(7, false);
        if (this.a) {
            setBorderWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f)));
            setBorderColor(typedArrayObtainStyledAttributes.getColor(1, -1));
        }
        if (this.b) {
            int i4 = (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f);
            setSelectorColor(typedArrayObtainStyledAttributes.getColor(4, 0));
            setSelectorStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, i4));
            setSelectorStrokeColor(typedArrayObtainStyledAttributes.getColor(5, -16776961));
        }
        if (this.g) {
            this.h = typedArrayObtainStyledAttributes.getFloat(11, 4.0f);
            this.f21i = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            this.j = typedArrayObtainStyledAttributes.getFloat(10, 2.0f);
            this.k = typedArrayObtainStyledAttributes.getColor(8, -16777216);
            setShadowEnabled(true);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void e() {
        if (this.m == null) {
            return;
        }
        Bitmap bitmap = this.m;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.l = new BitmapShader(bitmap, tileMode, tileMode);
        if (this.f20e == this.m.getWidth() && this.f20e == this.m.getHeight()) {
            return;
        }
        Matrix matrix = new Matrix();
        float width = this.f20e / this.m.getWidth();
        matrix.setScale(width, width);
        this.l.setLocalMatrix(matrix);
    }

    public final void f() {
        float f = this.g ? this.h : 0.0f;
        this.o.setShadowLayer(f, this.f21i, this.j, this.k);
        this.p.setShadowLayer(f, this.f21i, this.j, this.k);
    }

    @Override // android.view.View
    public boolean isSelected() {
        return this.c;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int i2;
        int i4;
        int i5;
        Bitmap bitmap = this.m;
        if (bitmap == null || bitmap.getHeight() == 0 || this.m.getWidth() == 0) {
            return;
        }
        int i7 = this.f20e;
        int width = getWidth() < getHeight() ? getWidth() : getHeight();
        this.f20e = width;
        if (i7 != width) {
            e();
        }
        this.n.setShader(this.l);
        int i8 = this.f20e;
        int i9 = i8 / 2;
        if (!this.b || !this.c) {
            if (this.a) {
                i4 = this.d;
                i5 = (i8 - (i4 * 2)) / 2;
                this.n.setColorFilter(null);
                int i10 = i4 / 2;
                float f = i10 + 0;
                int i11 = this.f20e;
                canvas.drawArc(new RectF(f, f, i11 - i10, i11 - i10), 360.0f, 360.0f, false, this.o);
            } else {
                this.n.setColorFilter(null);
                i2 = 0;
            }
            float f3 = i9 + i2;
            canvas.drawCircle(f3, f3, (this.f20e - (i2 * 2)) / 2, this.n);
        }
        i4 = this.f;
        int i12 = i4 * 2;
        i5 = (i8 - i12) / 2;
        this.n.setColorFilter(this.q);
        float f4 = i5 + i4;
        canvas.drawCircle(f4, f4, (((this.f20e - i12) / 2) + i4) - 4.0f, this.p);
        int i13 = i4;
        i9 = i5;
        i2 = i13;
        float f5 = i9 + i2;
        canvas.drawCircle(f5, f5, (this.f20e - (i2 * 2)) / 2, this.n);
    }

    public void setBorderColor(int i2) {
        Paint paint = this.o;
        if (paint != null) {
            paint.setColor(i2);
        }
        invalidate();
    }

    public void setBorderWidth(int i2) {
        this.d = i2;
        Paint paint = this.o;
        if (paint != null) {
            paint.setStrokeWidth(i2);
        }
        requestLayout();
        invalidate();
    }

    public void setSelectorColor(int i2) {
        this.q = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_ATOP);
        invalidate();
    }

    public void setSelectorStrokeColor(int i2) {
        Paint paint = this.p;
        if (paint != null) {
            paint.setColor(i2);
        }
        invalidate();
    }

    public void setSelectorStrokeWidth(int i2) {
        this.f = i2;
        requestLayout();
        invalidate();
    }

    public void setShadowEnabled(boolean z) {
        this.g = z;
        f();
    }

    public final int c(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
            size = this.f20e;
        }
        return size + 2;
    }

    public final int d(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
            return this.f20e;
        }
        return size;
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isClickable()) {
            this.c = false;
            return super.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3 || action == 4 || action == 8) {
                this.c = false;
            }
        } else {
            this.c = true;
        }
        invalidate();
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i2, int i4) {
        setMeasuredDimension(d(i2), c(i4));
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        this.m = bitmap;
        if (this.f20e > 0) {
            e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        this.m = a(getDrawable());
        if (this.f20e > 0) {
            e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i2) {
        super.setImageResource(i2);
        this.m = a(getDrawable());
        if (this.f20e > 0) {
            e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        this.m = a(getDrawable());
        if (this.f20e > 0) {
            e();
        }
    }
}
