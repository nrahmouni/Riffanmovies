package com.scwang.smart.refresh.footer;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.scwang.smart.refresh.footer.ball.R;
import lb.c;
import lb.f;
import ob.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class BallPulseFooter extends b implements c {
    public boolean d;
    public boolean e;
    public Paint f;
    public int g;
    public int h;
    public float i;
    public long j;
    public boolean k;
    public TimeInterpolator l;

    public BallPulseFooter(Context context) {
        this(context, null);
    }

    public int c(@NonNull f fVar, boolean z) {
        this.k = false;
        this.j = 0L;
        this.f.setColor(this.g);
        return 0;
    }

    public BallPulseFooter(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.g = -1118482;
        this.h = -1615546;
        this.j = 0L;
        this.k = false;
        this.l = new AccelerateDecelerateInterpolator();
        setMinimumHeight(pb.b.c(60.0f));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BallPulseFooter);
        Paint paint = new Paint();
        this.f = paint;
        paint.setColor(-1);
        this.f.setStyle(Paint.Style.FILL);
        this.f.setAntiAlias(true);
        mb.b bVar = mb.b.d;
        ((b) this).b = bVar;
        ((b) this).b = mb.b.i[typedArrayObtainStyledAttributes.getInt(R.styleable.BallPulseFooter_srlClassicsSpinnerStyle, bVar.a)];
        int i = R.styleable.BallPulseFooter_srlNormalColor;
        if (typedArrayObtainStyledAttributes.hasValue(i)) {
            s(typedArrayObtainStyledAttributes.getColor(i, 0));
        }
        int i2 = R.styleable.BallPulseFooter_srlAnimatingColor;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            r(typedArrayObtainStyledAttributes.getColor(i2, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.i = pb.b.c(4.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        float fMin = Math.min(width, height);
        float f = this.i;
        float f2 = (fMin - (f * 2.0f)) / 6.0f;
        float f3 = f2 * 2.0f;
        float f4 = (width / 2.0f) - (f + f3);
        float f5 = height / 2.0f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        while (i < 3) {
            int i2 = i + 1;
            long j = (jCurrentTimeMillis - this.j) - ((long) (i2 * com.safedk.android.analytics.brandsafety.b.v));
            float interpolation = this.l.getInterpolation(j > 0 ? (j % 750) / 750.0f : 0.0f);
            canvas.save();
            float f6 = i;
            canvas.translate((f3 * f6) + f4 + (this.i * f6), f5);
            if (interpolation < 0.5d) {
                float f7 = 1.0f - ((interpolation * 2.0f) * 0.7f);
                canvas.scale(f7, f7);
            } else {
                float f8 = ((interpolation * 2.0f) * 0.7f) - 0.4f;
                canvas.scale(f8, f8);
            }
            canvas.drawCircle(0.0f, 0.0f, f2, this.f);
            canvas.restore();
            i = i2;
        }
        super.dispatchDraw(canvas);
        if (this.k) {
            invalidate();
        }
    }

    public void o(@NonNull f fVar, int i, int i2) {
        if (this.k) {
            return;
        }
        invalidate();
        this.k = true;
        this.j = System.currentTimeMillis();
        this.f.setColor(this.h);
    }

    public BallPulseFooter r(@ColorInt int i) {
        this.h = i;
        this.e = true;
        if (this.k) {
            this.f.setColor(i);
        }
        return this;
    }

    public BallPulseFooter s(@ColorInt int i) {
        this.g = i;
        this.d = true;
        if (!this.k) {
            this.f.setColor(i);
        }
        return this;
    }

    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (!this.e && iArr.length > 1) {
            r(iArr[0]);
            this.e = false;
        }
        if (this.d) {
            return;
        }
        if (iArr.length > 1) {
            s(iArr[1]);
        } else if (iArr.length > 0) {
            s(ColorUtils.compositeColors(-1711276033, iArr[0]));
        }
        this.d = false;
    }
}
