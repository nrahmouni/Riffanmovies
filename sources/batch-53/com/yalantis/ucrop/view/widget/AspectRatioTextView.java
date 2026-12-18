package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class AspectRatioTextView extends AppCompatTextView {
    public final float a;
    public final Rect b;
    public Paint c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f51d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f52e;
    public String f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f53h;

    public AspectRatioTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void c(@NonNull TypedArray typedArray) {
        setGravity(1);
        this.f = typedArray.getString(R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_title);
        this.g = typedArray.getFloat(R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_x, 0.0f);
        float f = typedArray.getFloat(R.styleable.ucrop_AspectRatioTextView_ucrop_artv_ratio_y, 0.0f);
        this.f53h = f;
        float f2 = this.g;
        if (f2 == 0.0f || f == 0.0f) {
            this.f52e = 0.0f;
        } else {
            this.f52e = f2 / f;
        }
        this.f51d = getContext().getResources().getDimensionPixelSize(R.dimen.ucrop_size_dot_scale_text_view);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.FILL);
        d();
        a(getResources().getColor(R.color.ucrop_color_widget_active));
        typedArray.recycle();
    }

    public AspectRatioTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 1.5f;
        this.b = new Rect();
        c(context.obtainStyledAttributes(attributeSet, R.styleable.ucrop_AspectRatioTextView));
    }

    public final void a(@ColorInt int i) {
        Paint paint = this.c;
        if (paint != null) {
            paint.setColor(i);
        }
        setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[]{0}}, new int[]{i, ContextCompat.getColor(getContext(), R.color.ucrop_color_widget)}));
    }

    public float b(boolean z) {
        if (z) {
            e();
            d();
        }
        return this.f52e;
    }

    public final void d() {
        if (TextUtils.isEmpty(this.f)) {
            setText(String.format(Locale.US, "%d:%d", Integer.valueOf((int) this.g), Integer.valueOf((int) this.f53h)));
        } else {
            setText(this.f);
        }
    }

    public final void e() {
        if (this.f52e != 0.0f) {
            float f = this.g;
            float f2 = this.f53h;
            this.g = f2;
            this.f53h = f;
            this.f52e = f2 / f;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isSelected()) {
            canvas.getClipBounds(this.b);
            Rect rect = this.b;
            float f = (rect.right - rect.left) / 2.0f;
            float f2 = rect.bottom - (rect.top / 2.0f);
            int i = this.f51d;
            canvas.drawCircle(f, f2 - (i * 1.5f), i / 2.0f, this.c);
        }
    }

    public void setActiveColor(@ColorInt int i) {
        a(i);
        invalidate();
    }

    public void setAspectRatio(@NonNull AspectRatio aspectRatio) {
        this.f = aspectRatio.a();
        this.g = aspectRatio.b();
        float fC = aspectRatio.c();
        this.f53h = fC;
        float f = this.g;
        if (f != 0.0f && fC != 0.0f) {
            this.f52e = f / fC;
        } else {
            this.f52e = 0.0f;
        }
        d();
    }
}
