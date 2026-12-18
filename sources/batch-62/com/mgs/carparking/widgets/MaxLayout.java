package com.mgs.carparking.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.mgs.carparking.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class MaxLayout extends FrameLayout {
    public Context a;
    public float b;
    public float c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f22e;

    public MaxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaxLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.b = -1.0f;
        this.c = -1.0f;
        this.a = context;
        c(attributeSet);
    }

    public final int a(int i2) {
        float f = this.b;
        return (f > -1.0f && ((float) i2) > f) ? (int) f : i2;
    }

    public final int b(int i2) {
        float f = this.c;
        return (f > -1.0f && ((float) i2) > f) ? (int) f : i2;
    }

    public final void c(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(attributeSet, R.styleable.MaxLayout);
        this.b = typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
        this.c = typedArrayObtainStyledAttributes.getDimension(0, -1.0f);
        this.d = typedArrayObtainStyledAttributes.getInt(3, 0);
        this.f22e = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean d() {
        int i2;
        return this.f22e > 0.0f && ((i2 = this.d) == 1 || i2 == 2);
    }

    public float getMaxHeight() {
        return this.b;
    }

    public float getMaxWidth() {
        return this.c;
    }

    public float getRatio() {
        return this.f22e;
    }

    public int getRatioStandrad() {
        return this.d;
    }

    public void setMaxHeight(float f) {
        this.b = f;
    }

    public void setMaxWidth(float f) {
        this.c = f;
    }

    public void setRatio(float f) {
        this.f22e = f;
    }

    public void setRatioStandrad(int i2) {
        this.d = i2;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i4) {
        int iB;
        int iA;
        boolean zD = d();
        if (this.c <= -1.0f && this.b <= -1.0f && !zD) {
            super.onMeasure(i2, i4);
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        Log.d("MaxLayout", "origin onMeasure: widthSize =" + size2 + "heightSize = " + size);
        int i5 = this.d;
        if (i5 == 1) {
            iB = b(size2);
            float f = this.f22e;
            if (f >= 0.0f) {
                size = (int) (iB * f);
            }
            iA = a(size);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iB, mode2), View.MeasureSpec.makeMeasureSpec(iA, 1073741824));
        } else if (i5 == 2) {
            iA = a(size);
            float f3 = this.f22e;
            if (f3 >= 0.0f) {
                size2 = (int) (iA * f3);
            }
            iB = b(size2);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iB, 1073741824), View.MeasureSpec.makeMeasureSpec(iA, mode));
        } else {
            iB = b(size2);
            iA = a(size);
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iB, mode2), View.MeasureSpec.makeMeasureSpec(iA, mode));
        }
        Log.d("MaxLayout", "adjust onMeasure: widthSize =" + iB + "heightSize = " + iA);
    }
}
