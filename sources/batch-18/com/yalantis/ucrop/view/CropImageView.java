package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.util.AttributeSet;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yalantis.ucrop.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import oc.c;
import sc.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class CropImageView extends TransformImageView {
    public int A;
    public int B;
    public long C;
    public final RectF r;
    public final Matrix s;
    public float t;
    public float u;
    public c v;
    public Runnable w;
    public Runnable x;
    public float y;
    public float z;

    public static class a implements Runnable {
        public final WeakReference<CropImageView> a;
        public final long b;
        public final long c = System.currentTimeMillis();
        public final float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f21e;
        public final float f;
        public final float g;
        public final float h;
        public final float i;
        public final boolean j;

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.a.get();
            if (cropImageView == null) {
                return;
            }
            float fMin = Math.min(this.b, System.currentTimeMillis() - this.c);
            float fB = sc.b.b(fMin, 0.0f, this.f, this.b);
            float fB2 = sc.b.b(fMin, 0.0f, this.g, this.b);
            float fA = sc.b.a(fMin, 0.0f, this.i, this.b);
            if (fMin < this.b) {
                float[] fArr = ((TransformImageView) cropImageView).b;
                cropImageView.i(fB - (fArr[0] - this.d), fB2 - (fArr[1] - this.f21e));
                if (!this.j) {
                    cropImageView.C(this.h + fA, cropImageView.r.centerX(), cropImageView.r.centerY());
                }
                if (cropImageView.u()) {
                    return;
                }
                cropImageView.post(this);
            }
        }

        public a(CropImageView cropImageView, long j, float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
            this.a = new WeakReference<>(cropImageView);
            this.b = j;
            this.d = f;
            this.f21e = f2;
            this.f = f3;
            this.g = f4;
            this.h = f5;
            this.i = f6;
            this.j = z;
        }
    }

    public static class b implements Runnable {
        public final WeakReference<CropImageView> a;
        public final long b;
        public final long c = System.currentTimeMillis();
        public final float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f22e;
        public final float f;
        public final float g;

        @Override // java.lang.Runnable
        public void run() {
            CropImageView cropImageView = this.a.get();
            if (cropImageView == null) {
                return;
            }
            float fMin = Math.min(this.b, System.currentTimeMillis() - this.c);
            float fA = sc.b.a(fMin, 0.0f, this.f22e, this.b);
            if (fMin >= this.b) {
                cropImageView.y();
            } else {
                cropImageView.C(this.d + fA, this.f, this.g);
                cropImageView.post(this);
            }
        }

        public b(CropImageView cropImageView, long j, float f, float f2, float f3, float f4) {
            this.a = new WeakReference<>(cropImageView);
            this.b = j;
            this.d = f;
            this.f22e = f2;
            this.f = f3;
            this.g = f4;
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void t(@NonNull Bitmap.CompressFormat compressFormat, int i, @Nullable oc.a aVar) {
        s();
        setImageToWrapCropBounds(false);
        pc.c cVar = new pc.c(this.r, g.d(((TransformImageView) this).a), getCurrentScale(), getCurrentAngle());
        pc.a aVar2 = new pc.a(this.A, this.B, compressFormat, i, getImageInputPath(), getImageOutputPath(), getExifInfo());
        aVar2.j(getImageInputUri());
        aVar2.k(getImageOutputUri());
        new rc.a(getContext(), getViewBitmap(), cVar, aVar2, aVar).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public void y() {
        setImageToWrapCropBounds(true);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.r = new RectF();
        this.s = new Matrix();
        this.u = 10.0f;
        this.x = null;
        this.A = 0;
        this.B = 0;
        this.C = 500L;
    }

    public void B(float f) {
        C(f, this.r.centerX(), this.r.centerY());
    }

    public void D(float f) {
        E(f, this.r.centerX(), this.r.centerY());
    }

    @Nullable
    public c getCropBoundsChangeListener() {
        return this.v;
    }

    public float getMaxScale() {
        return this.y;
    }

    public float getMinScale() {
        return this.z;
    }

    public float getTargetAspectRatio() {
        return this.t;
    }

    public void h(float f, float f2, float f3) {
        if (f > 1.0f && getCurrentScale() * f <= getMaxScale()) {
            super.h(f, f2, f3);
        } else {
            if (f >= 1.0f || getCurrentScale() * f < getMinScale()) {
                return;
            }
            super.h(f, f2, f3);
        }
    }

    public final float[] p() {
        this.s.reset();
        this.s.setRotate(-getCurrentAngle());
        float[] fArr = ((TransformImageView) this).a;
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        float[] fArrB = g.b(this.r);
        this.s.mapPoints(fArrCopyOf);
        this.s.mapPoints(fArrB);
        RectF rectFD = g.d(fArrCopyOf);
        RectF rectFD2 = g.d(fArrB);
        float f = rectFD.left - rectFD2.left;
        float f2 = rectFD.top - rectFD2.top;
        float f3 = rectFD.right - rectFD2.right;
        float f4 = rectFD.bottom - rectFD2.bottom;
        float[] fArr2 = new float[4];
        if (f <= 0.0f) {
            f = 0.0f;
        }
        fArr2[0] = f;
        if (f2 <= 0.0f) {
            f2 = 0.0f;
        }
        fArr2[1] = f2;
        if (f3 >= 0.0f) {
            f3 = 0.0f;
        }
        fArr2[2] = f3;
        if (f4 >= 0.0f) {
            f4 = 0.0f;
        }
        fArr2[3] = f4;
        this.s.reset();
        this.s.setRotate(getCurrentAngle());
        this.s.mapPoints(fArr2);
        return fArr2;
    }

    public final void r(float f, float f2) {
        float fMin = Math.min(Math.min(this.r.width() / f, this.r.width() / f2), Math.min(this.r.height() / f2, this.r.height() / f));
        this.z = fMin;
        this.y = fMin * this.u;
    }

    public void s() {
        removeCallbacks(this.w);
        removeCallbacks(this.x);
    }

    public void setCropBoundsChangeListener(@Nullable c cVar) {
        this.v = cVar;
    }

    public void setImageToWrapCropBounds(boolean z) {
        float f;
        float fMax;
        float f2;
        if (!((TransformImageView) this).k || u()) {
            return;
        }
        float[] fArr = ((TransformImageView) this).b;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float currentScale = getCurrentScale();
        float fCenterX = this.r.centerX() - f3;
        float fCenterY = this.r.centerY() - f4;
        this.s.reset();
        this.s.setTranslate(fCenterX, fCenterY);
        float[] fArr2 = ((TransformImageView) this).a;
        float[] fArrCopyOf = Arrays.copyOf(fArr2, fArr2.length);
        this.s.mapPoints(fArrCopyOf);
        boolean zV = v(fArrCopyOf);
        if (zV) {
            float[] fArrP = p();
            float f5 = -(fArrP[0] + fArrP[2]);
            f2 = -(fArrP[1] + fArrP[3]);
            f = f5;
            fMax = 0.0f;
        } else {
            RectF rectF = new RectF(this.r);
            this.s.reset();
            this.s.setRotate(getCurrentAngle());
            this.s.mapRect(rectF);
            float[] fArrC = g.c(((TransformImageView) this).a);
            f = fCenterX;
            fMax = (Math.max(rectF.width() / fArrC[0], rectF.height() / fArrC[1]) * currentScale) - currentScale;
            f2 = fCenterY;
        }
        if (z) {
            a aVar = new a(this, this.C, f3, f4, f, f2, currentScale, fMax, zV);
            this.w = aVar;
            post(aVar);
        } else {
            i(f, f2);
            if (zV) {
                return;
            }
            C(currentScale + fMax, this.r.centerX(), this.r.centerY());
        }
    }

    public void setImageToWrapCropBoundsAnimDuration(@IntRange(from = 100) long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Animation duration cannot be negative value.");
        }
        this.C = j;
    }

    public void setMaxResultImageSizeX(@IntRange(from = 10) int i) {
        this.A = i;
    }

    public void setMaxResultImageSizeY(@IntRange(from = 10) int i) {
        this.B = i;
    }

    public void setMaxScaleMultiplier(float f) {
        this.u = f;
    }

    public boolean u() {
        return v(((TransformImageView) this).a);
    }

    public boolean v(float[] fArr) {
        this.s.reset();
        this.s.setRotate(-getCurrentAngle());
        float[] fArrCopyOf = Arrays.copyOf(fArr, fArr.length);
        this.s.mapPoints(fArrCopyOf);
        float[] fArrB = g.b(this.r);
        this.s.mapPoints(fArrB);
        return g.d(fArrCopyOf).contains(g.d(fArrB));
    }

    public void w(float f) {
        g(f, this.r.centerX(), this.r.centerY());
    }

    public void x(@NonNull TypedArray typedArray) {
        float fAbs = Math.abs(typedArray.getFloat(R.styleable.ucrop_UCropView_ucrop_aspect_ratio_x, 0.0f));
        float fAbs2 = Math.abs(typedArray.getFloat(R.styleable.ucrop_UCropView_ucrop_aspect_ratio_y, 0.0f));
        if (fAbs == 0.0f || fAbs2 == 0.0f) {
            this.t = 0.0f;
        } else {
            this.t = fAbs / fAbs2;
        }
    }

    public final void z(float f, float f2) {
        float fWidth = this.r.width();
        float fHeight = this.r.height();
        float fMax = Math.max(this.r.width() / f, this.r.height() / f2);
        RectF rectF = this.r;
        float f3 = ((fWidth - (f * fMax)) / 2.0f) + rectF.left;
        float f4 = ((fHeight - (f2 * fMax)) / 2.0f) + rectF.top;
        ((TransformImageView) this).d.reset();
        ((TransformImageView) this).d.postScale(fMax, fMax);
        ((TransformImageView) this).d.postTranslate(f3, f4);
        setImageMatrix(((TransformImageView) this).d);
    }

    public void A(float f, float f2, float f3, long j) {
        if (f > getMaxScale()) {
            f = getMaxScale();
        }
        float currentScale = getCurrentScale();
        b bVar = new b(this, j, currentScale, f - currentScale, f2, f3);
        this.x = bVar;
        post(bVar);
    }

    public void C(float f, float f2, float f3) {
        if (f <= getMaxScale()) {
            h(f / getCurrentScale(), f2, f3);
        }
    }

    public void E(float f, float f2, float f3) {
        if (f >= getMinScale()) {
            h(f / getCurrentScale(), f2, f3);
        }
    }

    public void f() {
        super.f();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (this.t == 0.0f) {
            this.t = intrinsicWidth / intrinsicHeight;
        }
        int i = ((TransformImageView) this).e;
        float f = this.t;
        int i2 = (int) (i / f);
        int i3 = ((TransformImageView) this).f;
        if (i2 > i3) {
            int i6 = (int) (i3 * f);
            int i7 = (i - i6) / 2;
            this.r.set(i7, 0.0f, i6 + i7, i3);
        } else {
            int i8 = (i3 - i2) / 2;
            this.r.set(0.0f, i8, i, i2 + i8);
        }
        r(intrinsicWidth, intrinsicHeight);
        z(intrinsicWidth, intrinsicHeight);
        c cVar = this.v;
        if (cVar != null) {
            cVar.a(this.t);
        }
        TransformImageView.c cVar2 = ((TransformImageView) this).g;
        if (cVar2 != null) {
            cVar2.c(getCurrentScale());
            ((TransformImageView) this).g.d(getCurrentAngle());
        }
    }

    public final void q() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        r(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    public void setCropRect(RectF rectF) {
        this.t = rectF.width() / rectF.height();
        this.r.set(rectF.left - getPaddingLeft(), rectF.top - getPaddingTop(), rectF.right - getPaddingRight(), rectF.bottom - getPaddingBottom());
        q();
        y();
    }

    public void setTargetAspectRatio(float f) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            this.t = f;
            return;
        }
        if (f == 0.0f) {
            this.t = drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        } else {
            this.t = f;
        }
        c cVar = this.v;
        if (cVar != null) {
            cVar.a(this.t);
        }
    }
}
