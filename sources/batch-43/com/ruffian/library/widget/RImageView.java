package com.ruffian.library.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import gb.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class RImageView extends AppCompatImageView {
    public float a;
    public float b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f92d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f93e;
    public float f;
    public int g;
    public boolean h;
    public Drawable i;
    public ImageView.ScaleType j;
    public int k;
    public ColorFilter l;
    public PorterDuff.Mode m;

    public final PorterDuff.Mode g(int i) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return PorterDuff.Mode.SRC_ATOP;
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.k = 0;
        this.i = a.b(bitmap);
        f();
        super.setImageDrawable(this.i);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.k = 0;
        this.i = a.c(drawable);
        f();
        super.setImageDrawable(this.i);
    }

    public final void a() {
        if (this.i == null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (measuredWidth <= 0 || measuredHeight <= 0) {
                return;
            }
            Drawable background = getBackground();
            if (background == null) {
                setImageBitmap(Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ALPHA_8));
            } else {
                background.setBounds(0, 0, measuredWidth, measuredHeight);
                setImageDrawable(background);
            }
        }
    }

    public final void b(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RImageView);
        this.h = typedArrayObtainStyledAttributes.getBoolean(R.styleable.RImageView_is_circle, false);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RImageView_corner_radius, -1);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RImageView_corner_radius_top_left, 0);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RImageView_corner_radius_top_right, 0);
        this.f92d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RImageView_corner_radius_bottom_left, 0);
        this.f93e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RImageView_corner_radius_bottom_right, 0);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RImageView_border_width, 0);
        this.g = typedArrayObtainStyledAttributes.getColor(R.styleable.RImageView_border_color, -16777216);
        attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "tint", 0);
        int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "tintMode", 0);
        if (attributeIntValue != 0) {
            this.m = g(attributeIntValue);
        }
        setImageTintList(getImageTintList());
        typedArrayObtainStyledAttributes.recycle();
        f();
    }

    public void d() {
        Drawable drawable;
        ColorFilter colorFilter = this.l;
        if (colorFilter == null || (drawable = this.i) == null) {
            return;
        }
        drawable.setColorFilter(colorFilter);
    }

    public final void e(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof a) {
            ((a) drawable).e(scaleType, this.f, this.g, this.h, this.a, this.b, this.c, this.f92d, this.f93e);
            return;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                e(layerDrawable.getDrawable(i), scaleType);
            }
        }
    }

    public final void f() {
        e(this.i, this.j);
        d();
    }

    public int getBorderColor() {
        return this.g;
    }

    public float getBorderWidth() {
        return this.f;
    }

    public float getCorner() {
        return this.a;
    }

    public float getCornerBottomLeft() {
        return this.f92d;
    }

    public float getCornerBottomRight() {
        return this.f93e;
    }

    public float getCornerTopLeft() {
        return this.b;
    }

    public float getCornerTopRight() {
        return this.c;
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        if (this.k != i) {
            this.k = i;
            this.i = c();
            f();
            super.setImageDrawable(this.i);
        }
    }

    public RImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = -1.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.f92d = 0.0f;
        this.f93e = 0.0f;
        this.f = 0.0f;
        this.g = -16777216;
        this.h = false;
        this.m = PorterDuff.Mode.SRC_ATOP;
        b(context, attributeSet);
    }

    public final Drawable c() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.k;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception unused) {
                this.k = 0;
            }
        }
        return a.c(drawable);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        a();
    }

    @Override // android.widget.ImageView
    public void setImageTintList(@Nullable ColorStateList colorStateList) {
        super.setImageTintList(colorStateList);
        if (colorStateList != null) {
            this.l = new PorterDuffColorFilter(colorStateList.getDefaultColor(), this.m);
        }
        d();
    }

    @Override // android.widget.ImageView
    public void setImageTintMode(@Nullable PorterDuff.Mode mode) {
        super.setImageTintMode(mode);
        this.m = mode;
        d();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        super.setScaleType(scaleType);
        if (this.j != scaleType) {
            this.j = scaleType;
            f();
            invalidate();
        }
    }
}
