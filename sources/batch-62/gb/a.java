package gb;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: RoundDrawable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a extends Drawable {
    public Bitmap a;
    public final int b;
    public final int c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f59e;
    public final Paint f;
    public final RectF g;
    public final RectF h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Path f60i;
    public RectF j;
    public final RectF k;
    public final RectF l;
    public boolean m;
    public final Matrix n;
    public ImageView.ScaleType o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float[] u;
    public float v;
    public int w;
    public boolean x;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: gb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RoundDrawable.java */
    public static /* synthetic */ class C0002a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageView.ScaleType.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static a b(Bitmap bitmap) {
        if (bitmap != null) {
            return new a(bitmap);
        }
        return null;
    }

    public static Drawable c(Drawable drawable) {
        if (drawable == null || (drawable instanceof a)) {
            return drawable;
        }
        if (!(drawable instanceof LayerDrawable)) {
            Bitmap bitmapA = a(drawable);
            return bitmapA != null ? new a(bitmapA) : drawable;
        }
        Drawable.ConstantState constantState = drawable.mutate().getConstantState();
        if (constantState != null) {
            drawable = constantState.newDrawable();
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable.setDrawableByLayerId(layerDrawable.getId(i2), c(layerDrawable.getDrawable(i2)));
        }
        return layerDrawable;
    }

    public static Matrix.ScaleToFit d(ImageView.ScaleType scaleType) {
        int i2 = C0002a.a[scaleType.ordinal()];
        if (i2 == 4) {
            return Matrix.ScaleToFit.CENTER;
        }
        if (i2 == 5) {
            return Matrix.ScaleToFit.END;
        }
        if (i2 != 6) {
            return i2 != 7 ? Matrix.ScaleToFit.CENTER : Matrix.ScaleToFit.FILL;
        }
        return Matrix.ScaleToFit.START;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (this.m) {
            Bitmap bitmap = this.a;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            bitmapShader.setLocalMatrix(this.n);
            this.f59e.setShader(bitmapShader);
            this.m = false;
        }
        if (!this.x) {
            i();
            canvas.drawPath(this.f60i, this.f59e);
            if (this.v > 0.0f) {
                g();
                canvas.drawPath(this.f60i, this.f);
                return;
            }
            return;
        }
        float fWidth = this.h.width() / 2.0f;
        RectF rectF = this.h;
        float f = fWidth + rectF.left;
        float fHeight = rectF.height() / 2.0f;
        RectF rectF2 = this.h;
        canvas.drawCircle(f, fHeight + rectF2.top, Math.min(Math.min(this.c, this.b), Math.min(rectF2.width() / 2.0f, this.h.height() / 2.0f)), this.f59e);
        if (this.v > 0.0f) {
            float fWidth2 = this.g.width() / 2.0f;
            RectF rectF3 = this.g;
            float f3 = fWidth2 + rectF3.left;
            float fHeight2 = rectF3.height() / 2.0f;
            RectF rectF4 = this.g;
            canvas.drawCircle(f3, fHeight2 + rectF4.top, Math.min(Math.min(this.c, this.b), Math.min(rectF4.width() / 2.0f, this.g.height() / 2.0f)), this.f);
        }
    }

    public void e(ImageView.ScaleType scaleType, float f, int i2, boolean z, float f3, float f4, float f5, float f6, float f7) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.o != scaleType) {
            this.o = scaleType;
        }
        this.v = f;
        this.w = i2;
        f();
        this.x = z;
        this.p = f3;
        this.q = f4;
        this.r = f5;
        this.s = f6;
        this.t = f7;
        h();
        j();
        invalidateSelf();
    }

    public final void f() {
        this.f.setColor(this.w);
        this.f.setStrokeWidth(this.v);
    }

    public final void g() {
        this.f60i.reset();
        this.f60i.addRoundRect(this.g, this.u, Path.Direction.CCW);
    }

    public final void h() {
        float f = this.p;
        int i2 = 0;
        if (f < 0.0f) {
            if (f < 0.0f) {
                float[] fArr = this.u;
                float f3 = this.q;
                fArr[0] = f3;
                fArr[1] = f3;
                float f4 = this.r;
                fArr[2] = f4;
                fArr[3] = f4;
                float f5 = this.t;
                fArr[4] = f5;
                fArr[5] = f5;
                float f6 = this.s;
                fArr[6] = f6;
                fArr[7] = f6;
                return;
            }
            return;
        }
        while (true) {
            float[] fArr2 = this.u;
            if (i2 >= fArr2.length) {
                return;
            }
            fArr2[i2] = this.p;
            i2++;
        }
    }

    public final void i() {
        this.f60i.reset();
        this.f60i.addRoundRect(this.h, this.u, Path.Direction.CCW);
    }

    public final void j() {
        float fMin;
        float fHeight;
        int i2;
        float fWidth;
        float fWidth2;
        float fHeight2;
        float f = this.v / 2.0f;
        this.k.set(this.l);
        int i4 = C0002a.a[this.o.ordinal()];
        if (i4 != 1) {
            float fWidth3 = 0.0f;
            if (i4 == 2) {
                float fMin2 = Math.min(this.k.height(), this.d.height());
                float fMin3 = Math.min(this.k.width(), this.d.width());
                float fHeight3 = (this.k.height() - this.d.height()) / 2.0f;
                float fWidth4 = (this.k.width() - this.d.width()) / 2.0f;
                float f3 = fHeight3 > 0.0f ? fHeight3 : 0.0f;
                fWidth3 = fWidth4 > 0.0f ? fWidth4 : 0.0f;
                RectF rectF = new RectF(fWidth3, f3, fMin3 + fWidth3, fMin2 + f3);
                this.j = rectF;
                boolean z = this.x;
                rectF.inset(z ? this.v : f, z ? this.v : f);
                this.n.reset();
                this.n.postTranslate(((int) (fWidth4 + 0.5f)) + f, ((int) (fHeight3 + 0.5f)) + f);
            } else if (i4 == 3) {
                this.j.set(this.k);
                RectF rectF2 = this.j;
                boolean z2 = this.x;
                rectF2.inset(z2 ? this.v : f, z2 ? this.v : f);
                if (this.b * this.j.height() > this.j.width() * this.c) {
                    fWidth2 = this.j.height() / this.c;
                    fWidth3 = (this.j.width() - (this.b * fWidth2)) * 0.5f;
                    fHeight2 = 0.0f;
                } else {
                    fWidth2 = this.j.width() / this.b;
                    fHeight2 = (this.j.height() - (this.c * fWidth2)) * 0.5f;
                }
                this.n.reset();
                this.n.setScale(fWidth2, fWidth2);
                this.n.postTranslate(((int) (fWidth3 + 0.5f)) + f, ((int) (fHeight2 + 0.5f)) + f);
            } else if (i4 != 7) {
                RectF rectF3 = this.k;
                boolean z3 = this.x;
                rectF3.inset(z3 ? this.v : f, z3 ? this.v : f);
                this.j.set(this.d);
                this.n.setRectToRect(this.d, this.k, d(this.o));
                this.n.mapRect(this.j);
                this.n.setRectToRect(this.d, this.j, Matrix.ScaleToFit.FILL);
            } else {
                RectF rectF4 = this.k;
                boolean z4 = this.x;
                rectF4.inset(z4 ? this.v : f, z4 ? this.v : f);
                this.j.set(this.k);
                this.n.reset();
                this.n.setRectToRect(this.d, this.j, Matrix.ScaleToFit.FILL);
            }
        } else {
            if (this.b > this.k.width() || this.c > this.k.height()) {
                fMin = Math.min(this.k.width() / this.b, this.k.height() / this.c);
                if (this.k.height() < this.k.width()) {
                    fHeight = this.k.height();
                    i2 = this.b;
                } else if (this.k.height() > this.k.width()) {
                    fHeight = this.c * fMin;
                    fWidth = this.k.width();
                } else {
                    fHeight = this.c * fMin;
                    i2 = this.b;
                }
                fWidth = i2 * fMin;
            } else {
                fMin = 1.0f;
                fHeight = this.c;
                fWidth = this.b;
            }
            float fWidth5 = (int) (((this.k.width() - (this.b * fMin)) * 0.5f) + 0.5f);
            float fHeight4 = (int) (((this.k.height() - (this.c * fMin)) * 0.5f) + 0.5f);
            RectF rectF5 = new RectF(fWidth5, fHeight4, fWidth + fWidth5, fHeight + fHeight4);
            this.j = rectF5;
            boolean z5 = this.x;
            rectF5.inset(z5 ? this.v : f, z5 ? this.v : f);
            this.n.reset();
            this.n.setScale(fMin, fMin);
            this.n.postTranslate(fWidth5, fHeight4);
        }
        if (this.x) {
            RectF rectF6 = this.g;
            RectF rectF7 = this.j;
            rectF6.set(rectF7.left - f, rectF7.top - f, rectF7.right + f, rectF7.bottom + f);
        } else {
            this.g.set(this.l);
            this.g.inset(f, f);
        }
        this.h.set(this.j);
        this.m = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        this.f59e.setAlpha(i2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f59e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public a(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.d = rectF;
        this.g = new RectF();
        this.h = new RectF();
        this.f60i = new Path();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = true;
        this.n = new Matrix();
        this.o = ImageView.ScaleType.FIT_CENTER;
        this.p = -1.0f;
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.t = 0.0f;
        this.u = new float[8];
        this.v = 0.0f;
        this.w = -16777216;
        this.x = true;
        this.a = bitmap;
        int width = bitmap.getWidth();
        this.b = width;
        int height = bitmap.getHeight();
        this.c = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint(1);
        this.f59e = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.f = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        f();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.l.set(rect);
        j();
        h();
    }
}
