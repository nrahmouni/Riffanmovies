package io.bidmachine.rendering.internal;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class u extends Drawable {
    public static final a u = new a(null);
    private static final ImageView.ScaleType v = ImageView.ScaleType.FIT_CENTER;
    private final Bitmap a;
    private final RectF b;
    private final RectF c;
    private final int d;
    private final int e;
    private final RectF f;
    private final Paint g;
    private final RectF h;
    private final Paint i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Matrix f5j;
    private final RectF k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Shader.TileMode f6l;
    private Shader.TileMode m;
    private boolean n;
    private float o;
    private final boolean[] p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7q;
    private float r;
    private ColorStateList s;
    private ImageView.ScaleType t;

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public u(Bitmap bitmap) {
        wh.p.g(bitmap, "bitmap");
        this.a = bitmap;
        this.b = new RectF();
        this.c = new RectF();
        int width = bitmap.getWidth();
        this.d = width;
        int height = bitmap.getHeight();
        this.e = height;
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, width, height);
        this.f = rectF;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        this.g = paint;
        this.h = new RectF();
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.i = paint2;
        this.f5j = new Matrix();
        this.k = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f6l = tileMode;
        this.m = tileMode;
        this.n = true;
        this.p = new boolean[]{true, true, true, true};
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(0);
        wh.p.f(colorStateListValueOf, "valueOf(DEFAULT_BORDER_COLOR)");
        this.s = colorStateListValueOf;
        this.t = v;
        paint2.setColor(colorStateListValueOf.getColorForState(getState(), 0));
        paint2.setStrokeWidth(this.r);
    }

    private final boolean a(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return false;
            }
        }
        return true;
    }

    private final boolean b(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF;
        Paint paint;
        wh.p.g(canvas, "canvas");
        if (this.n) {
            BitmapShader bitmapShader = new BitmapShader(this.a, this.f6l, this.m);
            Shader.TileMode tileMode = this.f6l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.m == tileMode2) {
                bitmapShader.setLocalMatrix(this.f5j);
            }
            this.g.setShader(bitmapShader);
            this.n = false;
        }
        if (this.f7q) {
            if (this.r > 0.0f) {
                canvas.drawOval(this.c, this.g);
                rectF = this.h;
                paint = this.i;
            } else {
                rectF = this.c;
                paint = this.g;
            }
            canvas.drawOval(rectF, paint);
            return;
        }
        if (!b(this.p)) {
            canvas.drawRect(this.c, this.g);
            if (this.r > 0.0f) {
                canvas.drawRect(this.h, this.i);
                return;
            }
            return;
        }
        float f = this.o;
        if (this.r <= 0.0f) {
            canvas.drawRoundRect(this.c, f, f, this.g);
            a(canvas);
        } else {
            canvas.drawRoundRect(this.c, f, f, this.g);
            canvas.drawRoundRect(this.h, f, f, this.i);
            a(canvas);
            b(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.g.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.g.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.s.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        wh.p.g(rect, "bounds");
        super.onBoundsChange(rect);
        this.b.set(rect);
        a();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        wh.p.g(iArr, "state");
        int colorForState = this.s.getColorForState(iArr, 0);
        if (this.i.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.i.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.g.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.g.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.g.setDither(z);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.g.setFilterBitmap(z);
        invalidateSelf();
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    private final void a(Canvas canvas) {
        if (a(this.p) || this.o == 0.0f) {
            return;
        }
        RectF rectF = this.c;
        float f = rectF.left;
        float f2 = rectF.top;
        float fWidth = rectF.width() + f;
        float fHeight = this.c.height() + f2;
        float f3 = this.o;
        if (!this.p[0]) {
            this.k.set(f, f2, f + f3, f2 + f3);
            canvas.drawRect(this.k, this.g);
        }
        if (!this.p[1]) {
            this.k.set(fWidth - f3, f2, fWidth, f3);
            canvas.drawRect(this.k, this.g);
        }
        if (!this.p[2]) {
            this.k.set(fWidth - f3, fHeight - f3, fWidth, fHeight);
            canvas.drawRect(this.k, this.g);
        }
        if (this.p[3]) {
            return;
        }
        this.k.set(f, fHeight - f3, f3 + f, fHeight);
        canvas.drawRect(this.k, this.g);
    }

    private final void b(Canvas canvas) {
        float f;
        if (a(this.p) || this.o == 0.0f) {
            return;
        }
        RectF rectF = this.c;
        float f2 = rectF.left;
        float f3 = rectF.top;
        float fWidth = rectF.width() + f2;
        float fHeight = f3 + this.c.height();
        float f4 = this.o;
        float f5 = this.r / 2;
        if (!this.p[0]) {
            canvas.drawLine(f2 - f5, f3, f2 + f4, f3, this.i);
            canvas.drawLine(f2, f3 - f5, f2, f3 + f4, this.i);
        }
        if (!this.p[1]) {
            canvas.drawLine((fWidth - f4) - f5, f3, fWidth, f3, this.i);
            canvas.drawLine(fWidth, f3 - f5, fWidth, f3 + f4, this.i);
        }
        if (this.p[2]) {
            f = f4;
        } else {
            f = f4;
            canvas.drawLine((fWidth - f4) - f5, fHeight, fWidth + f5, fHeight, this.i);
            canvas.drawLine(fWidth, fHeight - f, fWidth, fHeight, this.i);
        }
        if (this.p[3]) {
            return;
        }
        canvas.drawLine(f2 - f5, fHeight, f2 + f, fHeight, this.i);
        canvas.drawLine(f2, fHeight - f, f2, fHeight, this.i);
    }

    public final u a(int i) {
        return a(ColorStateList.valueOf(i));
    }

    public final u b(float f) {
        a(f, f, f, f);
        return this;
    }

    public final u a(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
            wh.p.f(colorStateList, "valueOf(0)");
        }
        this.s = colorStateList;
        this.i.setColor(colorStateList.getColorForState(getState(), 0));
        return this;
    }

    public final u a(float f) {
        this.r = f;
        this.i.setStrokeWidth(f);
        return this;
    }

    public final u a(float f, float f2, float f3, float f4) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f));
        hashSet.add(Float.valueOf(f2));
        hashSet.add(Float.valueOf(f3));
        hashSet.add(Float.valueOf(f4));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() <= 1) {
            if (hashSet.isEmpty()) {
                this.o = 0.0f;
            } else {
                float fFloatValue = ((Number) hashSet.iterator().next()).floatValue();
                if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue) && fFloatValue >= 0.0f) {
                    this.o = fFloatValue;
                }
            }
            boolean[] zArr = this.p;
            zArr[0] = f > 0.0f;
            zArr[1] = f2 > 0.0f;
            zArr[2] = f3 > 0.0f;
            zArr[3] = f4 > 0.0f;
        }
        return this;
    }

    public final u a(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = v;
        }
        if (this.t != scaleType) {
            this.t = scaleType;
            a();
        }
        return this;
    }

    private final void a() {
        float fWidth;
        float fWidth2;
        Matrix matrix;
        RectF rectF;
        RectF rectF2;
        Matrix.ScaleToFit scaleToFit;
        int i = b.a[this.t.ordinal()];
        if (i == 1) {
            this.h.set(this.b);
            RectF rectF3 = this.h;
            float f = this.r / 2;
            rectF3.inset(f, f);
            this.f5j.reset();
            this.f5j.setTranslate(((this.h.width() - this.d) * 0.5f) + 0.5f, ((this.h.height() - this.e) * 0.5f) + 0.5f);
        } else if (i != 2) {
            if (i != 3) {
                if (i == 5) {
                    this.h.set(this.f);
                    matrix = this.f5j;
                    rectF = this.f;
                    rectF2 = this.b;
                    scaleToFit = Matrix.ScaleToFit.END;
                } else if (i != 6) {
                    if (i != 7) {
                        this.h.set(this.f);
                        matrix = this.f5j;
                        rectF = this.f;
                        rectF2 = this.b;
                        scaleToFit = Matrix.ScaleToFit.CENTER;
                    } else {
                        this.h.set(this.b);
                        RectF rectF4 = this.h;
                        float f2 = this.r / 2;
                        rectF4.inset(f2, f2);
                        this.f5j.reset();
                    }
                    this.f5j.setRectToRect(this.f, this.h, Matrix.ScaleToFit.FILL);
                } else {
                    this.h.set(this.f);
                    matrix = this.f5j;
                    rectF = this.f;
                    rectF2 = this.b;
                    scaleToFit = Matrix.ScaleToFit.START;
                }
                matrix.setRectToRect(rectF, rectF2, scaleToFit);
            } else {
                this.f5j.reset();
                float fMin = (((float) this.d) > this.b.width() || ((float) this.e) > this.b.height()) ? Math.min(this.b.width() / this.d, this.b.height() / this.e) : 1.0f;
                float fWidth3 = ((this.b.width() - (this.d * fMin)) * 0.5f) + 0.5f;
                float fHeight = ((this.b.height() - (this.e * fMin)) * 0.5f) + 0.5f;
                this.f5j.setScale(fMin, fMin);
                this.f5j.postTranslate(fWidth3, fHeight);
                this.h.set(this.f);
            }
            this.f5j.mapRect(this.h);
            RectF rectF5 = this.h;
            float f3 = this.r / 2;
            rectF5.inset(f3, f3);
            this.f5j.setRectToRect(this.f, this.h, Matrix.ScaleToFit.FILL);
        } else {
            this.h.set(this.b);
            RectF rectF6 = this.h;
            float f4 = 2;
            float f5 = this.r / f4;
            rectF6.inset(f5, f5);
            this.f5j.reset();
            float fHeight2 = 0.0f;
            if (this.d * this.h.height() > this.h.width() * this.e) {
                fWidth = this.h.height() / this.e;
                fWidth2 = (this.h.width() - (this.d * fWidth)) * 0.5f;
            } else {
                fWidth = this.h.width() / this.d;
                fWidth2 = 0.0f;
                fHeight2 = (this.h.height() - (this.e * fWidth)) * 0.5f;
            }
            this.f5j.setScale(fWidth, fWidth);
            Matrix matrix2 = this.f5j;
            float f6 = this.r / f4;
            matrix2.postTranslate(((int) (fWidth2 + 0.5f)) + f6, ((int) (fHeight2 + 0.5f)) + f6);
        }
        this.c.set(this.h);
        this.n = true;
    }
}
