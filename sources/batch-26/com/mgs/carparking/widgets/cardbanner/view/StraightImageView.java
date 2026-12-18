package com.mgs.carparking.widgets.cardbanner.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: StraightImageView.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@SuppressLint({"AppCompatCustomView"})
public final class StraightImageView extends ImageView {
    public static final a i = new a(null);
    public int a;
    public int b;
    public final Paint c;
    public int d;
    public final Matrix e;
    public BitmapShader f;
    public int g;
    public RectF h;

    /* JADX INFO: compiled from: StraightImageView.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(i iVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StraightImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        p.g(context, "context");
        this.a = 1;
        this.e = new Matrix();
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
    }

    public final Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            p.f(bitmap, "getBitmap(...)");
            return bitmap;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        p.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        p.g(canvas, "canvas");
        Log.e("TAG", "onDraw");
        if (getDrawable() == null) {
            return;
        }
        b();
        if (this.a != 1) {
            int i2 = this.d;
            canvas.drawCircle(i2, i2, i2, this.c);
        } else {
            RectF rectF = this.h;
            p.d(rectF);
            int i3 = this.b;
            canvas.drawRoundRect(rectF, i3, i3, this.c);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        p.g(parcelable, "state");
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("state_instance"));
        this.a = bundle.getInt("state_type");
        this.b = bundle.getInt("state_border_radius");
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("state_instance", super.onSaveInstanceState());
        bundle.putInt("state_type", this.a);
        bundle.putInt("state_border_radius", this.b);
        return bundle;
    }

    public final void setBorderRadius(int i2) {
        ra.a aVar = ra.a.a;
        Context context = getContext();
        p.f(context, "getContext(...)");
        int iA = aVar.a(context, i2);
        if (this.b != iA) {
            this.b = iA;
            invalidate();
        }
    }

    public final void setType(int i2) {
        if (this.a != i2) {
            this.a = i2;
            if (i2 != 1 && i2 != 0) {
                this.a = 0;
            }
            requestLayout();
        }
    }

    public final void b() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        Bitmap bitmapA = a(drawable);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f = new BitmapShader(bitmapA, tileMode, tileMode);
        int i2 = this.a;
        float fMax = 1.0f;
        if (i2 == 0) {
            fMax = (this.g * 1.0f) / Math.min(bitmapA.getWidth(), bitmapA.getHeight());
        } else if (i2 == 1 && (bitmapA.getWidth() != getWidth() || bitmapA.getHeight() != getHeight())) {
            fMax = Math.max((getWidth() * 1.0f) / bitmapA.getWidth(), (getHeight() * 1.0f) / bitmapA.getHeight());
        }
        this.e.setScale(fMax, fMax);
        BitmapShader bitmapShader = this.f;
        p.d(bitmapShader);
        bitmapShader.setLocalMatrix(this.e);
        this.c.setShader(this.f);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.a == 0) {
            int iMin = Math.min(getMeasuredWidth(), getMeasuredHeight());
            this.g = iMin;
            this.d = iMin / 2;
            setMeasuredDimension(iMin, iMin);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this.a == 1) {
            this.h = new RectF(0.0f, 0.0f, i2, i3);
        }
    }
}
