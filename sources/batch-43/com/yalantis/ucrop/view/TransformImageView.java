package com.yalantis.ucrop.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import sc.e;
import sc.g;
import sc.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class TransformImageView extends AppCompatImageView {
    public final float[] a;
    public final float[] b;
    public final float[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f104e;
    public int f;
    public c g;
    public float[] h;
    public float[] i;
    public boolean j;
    public boolean k;
    public int l;
    public String m;
    public String n;
    public Uri o;
    public Uri p;
    public pc.b q;

    public class a implements nc.c.a<Bitmap> {
        public final /* synthetic */ Uri a;
        public final /* synthetic */ Uri b;

        public a(Uri uri, Uri uri2) {
            this.a = uri;
            this.b = uri2;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(Bitmap bitmap) {
            if (bitmap == null) {
                TransformImageView.this.n(this.a, this.b);
            } else {
                TransformImageView.this.j(bitmap.copy(bitmap.getConfig(), true), new pc.b(0, 0, 0), this.a, this.b);
            }
        }
    }

    public class b implements oc.b {
        public b() {
        }

        @Override // oc.b
        public void a(@NonNull Bitmap bitmap, @NonNull pc.b bVar, @NonNull Uri uri, @Nullable Uri uri2) {
            TransformImageView.this.j(bitmap, bVar, uri, uri2);
        }

        @Override // oc.b
        public void onFailure(@NonNull Exception exc) {
            Log.e("TransformImageView", "onFailure: setImageUri", exc);
            c cVar = TransformImageView.this.g;
            if (cVar != null) {
                cVar.b(exc);
            }
        }
    }

    public interface c {
        void a();

        void b(@NonNull Exception exc);

        void c(float f);

        void d(float f);
    }

    public TransformImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public float b(@NonNull Matrix matrix) {
        return (float) (-(Math.atan2(d(matrix, 1), d(matrix, 0)) * 57.29577951308232d));
    }

    public float c(@NonNull Matrix matrix) {
        return (float) Math.sqrt(Math.pow(d(matrix, 0), 2.0d) + Math.pow(d(matrix, 3), 2.0d));
    }

    public void g(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f103d.postRotate(f, f2, f3);
            setImageMatrix(this.f103d);
            c cVar = this.g;
            if (cVar != null) {
                cVar.d(b(this.f103d));
            }
        }
    }

    public void h(float f, float f2, float f3) {
        if (f != 0.0f) {
            this.f103d.postScale(f, f, f2, f3);
            setImageMatrix(this.f103d);
            c cVar = this.g;
            if (cVar != null) {
                cVar.c(c(this.f103d));
            }
        }
    }

    public void i(float f, float f2) {
        if (f == 0.0f && f2 == 0.0f) {
            return;
        }
        this.f103d.postTranslate(f, f2);
        setImageMatrix(this.f103d);
    }

    public TransformImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new float[8];
        this.b = new float[2];
        this.c = new float[9];
        this.f103d = new Matrix();
        this.j = false;
        this.k = false;
        this.l = 0;
        e();
    }

    public float d(@NonNull Matrix matrix, @IntRange(from = 0, to = 9) int i) {
        matrix.getValues(this.c);
        return this.c[i];
    }

    public void e() {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public float getCurrentAngle() {
        return b(this.f103d);
    }

    public float getCurrentScale() {
        return c(this.f103d);
    }

    public pc.b getExifInfo() {
        return this.q;
    }

    public String getImageInputPath() {
        return this.m;
    }

    public Uri getImageInputUri() {
        return this.o;
    }

    public String getImageOutputPath() {
        return this.n;
    }

    public Uri getImageOutputUri() {
        return this.p;
    }

    public int getMaxBitmapSize() {
        if (this.l <= 0) {
            this.l = sc.a.a(getContext());
        }
        return this.l;
    }

    public void j(@NonNull Bitmap bitmap, @NonNull pc.b bVar, @NonNull Uri uri, @Nullable Uri uri2) {
        String string;
        this.o = uri;
        this.p = uri2;
        this.m = j.j(uri.toString()) ? uri.toString() : uri.getPath();
        if (uri2 != null) {
            string = j.j(uri2.toString()) ? uri2.toString() : uri2.getPath();
        } else {
            string = null;
        }
        this.n = string;
        this.q = bVar;
        this.j = true;
        setImageBitmap(bitmap);
    }

    public void k(@NonNull Uri uri, @Nullable Uri uri2, boolean z) {
        if (nc.b.a == null || !z) {
            n(uri, uri2);
        } else {
            m(uri, uri2);
        }
    }

    public final void l() {
        this.f103d.mapPoints(this.a, this.h);
        this.f103d.mapPoints(this.b, this.i);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageDrawable(new e(bitmap));
    }

    public void setMaxBitmapSize(int i) {
        this.l = i;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        } else {
            Log.w("TransformImageView", "Invalid ScaleType. Only ScaleType.MATRIX can be used");
        }
    }

    public void setTransformImageListener(c cVar) {
        this.g = cVar;
    }

    public void f() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        Log.d("TransformImageView", String.format("Image size: [%d:%d]", Integer.valueOf((int) intrinsicWidth), Integer.valueOf((int) intrinsicHeight)));
        RectF rectF = new RectF(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
        this.h = g.b(rectF);
        this.i = g.a(rectF);
        this.k = true;
        c cVar = this.g;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Nullable
    public Bitmap getViewBitmap() {
        if (getDrawable() != null && (getDrawable() instanceof e)) {
            return ((e) getDrawable()).a();
        }
        return null;
    }

    public final void m(@NonNull Uri uri, @Nullable Uri uri2) {
        int[] iArrI = sc.a.i(getContext(), uri);
        if (iArrI[0] > 0 && iArrI[1] > 0) {
            nc.b.a.b(getContext(), uri, iArrI[0], iArrI[1], new a(uri, uri2));
        } else {
            n(uri, uri2);
        }
    }

    public final void n(@NonNull Uri uri, @Nullable Uri uri2) {
        int maxBitmapSize = getMaxBitmapSize();
        sc.a.e(getContext(), uri, uri2, maxBitmapSize, maxBitmapSize, new b());
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i5) {
        super.onLayout(z, i, i2, i3, i5);
        if (z || (this.j && !this.k)) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.f104e = width - paddingLeft;
            this.f = height - paddingTop;
            f();
        }
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        super.setImageMatrix(matrix);
        this.f103d.set(matrix);
        l();
    }
}
