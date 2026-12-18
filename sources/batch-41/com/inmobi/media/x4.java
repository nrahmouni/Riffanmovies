package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x4 extends ImageView {
    public v4 a;
    public float b;
    public boolean c;
    public String d;

    public x4(Context context) {
        super(context, null);
        this.b = 1.0f;
        this.c = true;
        this.d = "unspecified";
        setLayerType(1, null);
    }

    private static /* synthetic */ void getMContentMode$annotations() {
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inmobi", this, me);
        return super.dispatchTouchEvent(me);
    }

    private final int getDensity() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (!(getContext() instanceof Activity)) {
            return 240;
        }
        Context context = getContext();
        wh.p.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.densityDpi;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        wh.p.g(canvas, "canvas");
        v4 v4Var = this.a;
        if (v4Var != null) {
            if (!v4Var.c()) {
                a(canvas);
                return;
            }
            v4Var.b();
            a(canvas);
            if (this.c) {
                postInvalidateOnAnimation();
            }
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        wh.p.g(view, "changedView");
        super.onVisibilityChanged(view, i);
        boolean z = i == 0;
        this.c = z;
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    public final void setContentMode(String str) {
        wh.p.g(str, "contentMode");
        this.d = str;
    }

    public final void setGifImpl(v4 v4Var) {
        this.a = v4Var;
        if (v4Var != null) {
            v4Var.a(this);
            v4Var.start();
        }
        requestLayout();
    }

    public final void setPaused(boolean z) {
        v4 v4Var = this.a;
        if (v4Var != null) {
            v4Var.a(z);
        }
    }

    private final float getScale() {
        float density = getContext().getResources().getDisplayMetrics().densityDpi / getDensity();
        this.b = density;
        if (density < 0.1f) {
            this.b = 0.1f;
        }
        if (this.b > 5.0f) {
            this.b = 5.0f;
        }
        return this.b;
    }

    public final void a(Canvas canvas) {
        int iD;
        float f;
        canvas.save();
        float f2 = this.b;
        canvas.scale(f2, f2);
        float width = getWidth();
        float height = getHeight();
        v4 v4Var = this.a;
        int iA = 0;
        if (v4Var != null) {
            iD = v4Var.d();
        } else {
            iD = 0;
        }
        float f3 = iD * this.b;
        v4 v4Var2 = this.a;
        if (v4Var2 != null) {
            iA = v4Var2.a();
        }
        float f4 = iA * this.b;
        String str = this.d;
        float f5 = 0.0f;
        if (wh.p.b(str, "aspectFill")) {
            float fMax = Math.max(height / f4, width / f3);
            float f6 = width - (f3 * fMax);
            float f7 = 2;
            float f8 = this.b * fMax;
            f5 = (f6 / f7) / f8;
            f = ((height - (f4 * fMax)) / f7) / f8;
            canvas.scale(fMax, fMax);
        } else if (wh.p.b(str, "aspectFit")) {
            float fMin = Math.min(height / f4, width / f3);
            float f9 = width - (f3 * fMin);
            float f10 = 2;
            float f11 = this.b * fMin;
            f5 = (f9 / f10) / f11;
            f = ((height - (f4 * fMin)) / f10) / f11;
            canvas.scale(fMin, fMin);
        } else {
            canvas.scale(width / f3, height / f4);
            f = 0.0f;
        }
        v4 v4Var3 = this.a;
        if (v4Var3 != null) {
            v4Var3.a(canvas, f5, f);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        super.onLayout(z, i, i2, i3, i4);
        if (getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        this.b = getScale();
        Drawable drawable = getDrawable();
        v4 v4Var = this.a;
        int i3 = 0;
        int i4 = 1;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth <= 0) {
                intrinsicWidth = 1;
            }
            if (intrinsicHeight > 0) {
                i4 = intrinsicHeight;
            }
            i3 = intrinsicWidth;
        } else if (v4Var != null) {
            int iD = v4Var.d();
            int iA = v4Var.a();
            if (iD <= 0) {
                iD = 1;
            }
            if (iA > 0) {
                i4 = iA;
            }
            i3 = iD;
        } else {
            i4 = 0;
        }
        setMeasuredDimension(View.resolveSize(Math.max(getPaddingLeft() + getPaddingRight() + i3, getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(getPaddingTop() + getPaddingBottom() + i4, getSuggestedMinimumHeight()), i2));
    }

    @Override // android.view.View
    public final void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        this.c = z;
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        boolean z;
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        if (z) {
            postInvalidateOnAnimation();
        }
    }
}
