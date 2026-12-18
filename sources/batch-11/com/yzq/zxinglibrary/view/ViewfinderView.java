package com.yzq.zxinglibrary.view;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.yzq.zxinglibrary.R$color;
import com.yzq.zxinglibrary.bean.ZxingConfig;
import io.bidmachine.media3.common.C;
import java.util.ArrayList;
import java.util.List;
import uc.c;
import w5.j;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ViewfinderView extends View {
    public c a;
    public Paint b;
    public Paint c;
    public Paint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f14e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f15f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public List<j> m;
    public List<j> n;
    public int o;
    public ZxingConfig p;
    public ValueAnimator q;
    public Rect r;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewfinderView.this.o = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ViewfinderView.this.invalidate();
        }
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final int c(int i) {
        return (int) TypedValue.applyDimension(1, i, getResources().getDisplayMetrics());
    }

    public ViewfinderView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.l = -1;
        this.g = ContextCompat.getColor(getContext(), R$color.viewfinder_mask);
        this.h = ContextCompat.getColor(getContext(), R$color.result_view);
        this.i = ContextCompat.getColor(getContext(), R$color.possible_result_points);
        this.m = new ArrayList(10);
        this.n = null;
    }

    public void b(j jVar) {
        List<j> list = this.m;
        synchronized (list) {
            list.add(jVar);
            int size = list.size();
            if (size > 20) {
                list.subList(0, size - 10).clear();
            }
        }
    }

    public final void d(Canvas canvas, Rect rect) {
        if (this.l != -1) {
            canvas.drawRect(rect, this.f14e);
        }
        int iWidth = (int) (((double) rect.width()) * 0.07d);
        int i = (int) (((double) iWidth) * 0.2d);
        if (i > 15) {
            i = 15;
        }
        int i2 = rect.left;
        int i3 = rect.top;
        canvas.drawRect(i2 - i, i3, i2, i3 + iWidth, this.d);
        int i5 = rect.left;
        int i6 = rect.top;
        canvas.drawRect(i5 - i, i6 - i, i5 + iWidth, i6, this.d);
        int i7 = rect.right;
        int i8 = rect.top;
        canvas.drawRect(i7, i8, i7 + i, i8 + iWidth, this.d);
        int i10 = rect.right;
        int i11 = rect.top;
        canvas.drawRect(i10 - iWidth, i11 - i, i10 + i, i11, this.d);
        int i12 = rect.left;
        int i13 = rect.bottom;
        canvas.drawRect(i12 - i, i13 - iWidth, i12, i13, this.d);
        int i14 = rect.left;
        int i15 = rect.bottom;
        canvas.drawRect(i14 - i, i15, i14 + iWidth, i15 + i, this.d);
        int i16 = rect.right;
        int i17 = rect.bottom;
        canvas.drawRect(i16, i17 - iWidth, i16 + i, i17, this.d);
        int i18 = rect.right;
        int i19 = rect.bottom;
        canvas.drawRect(i18 - iWidth, i19, i18 + i, i19 + i, this.d);
    }

    public final void e(Canvas canvas, Rect rect, int i, int i2) {
        this.b.setColor(this.f15f != null ? this.h : this.g);
        float f2 = i;
        canvas.drawRect(0.0f, 0.0f, f2, rect.top, this.b);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.b);
        canvas.drawRect(rect.right + 1, rect.top, f2, rect.bottom + 1, this.b);
        canvas.drawRect(0.0f, rect.bottom + 1, f2, i2, this.b);
    }

    public final void f(Canvas canvas, Rect rect) {
        float f2 = rect.left;
        int i = this.o;
        canvas.drawLine(f2, i, rect.right, i, this.c);
    }

    public void g() {
        Bitmap bitmap = this.f15f;
        this.f15f = null;
        if (bitmap != null) {
            bitmap.recycle();
        }
        invalidate();
    }

    public final void h() {
        if (this.q == null) {
            Rect rect = this.r;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(rect.top, rect.bottom);
            this.q = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            this.q.setInterpolator(new DecelerateInterpolator());
            this.q.setRepeatMode(1);
            this.q.setRepeatCount(-1);
            this.q.addUpdateListener(new a());
            this.q.start();
        }
    }

    public final void i() {
        this.b = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setColor(this.j);
        this.d.setStyle(Paint.Style.FILL);
        this.d.setStrokeWidth(c(1));
        if (this.l != -1) {
            Paint paint2 = new Paint(1);
            this.f14e = paint2;
            paint2.setColor(ContextCompat.getColor(getContext(), this.p.getFrameLineColor()));
            this.f14e.setStrokeWidth(c(1));
            this.f14e.setStyle(Paint.Style.STROKE);
        }
        Paint paint3 = new Paint(1);
        this.c = paint3;
        paint3.setStrokeWidth(c(2));
        this.c.setStyle(Paint.Style.FILL);
        this.c.setDither(true);
        this.c.setColor(this.k);
    }

    public void j() {
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.end();
            this.q.cancel();
            this.q = null;
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        c cVar = this.a;
        if (cVar == null) {
            return;
        }
        this.r = cVar.c();
        Rect rectD = this.a.d();
        if (this.r == null || rectD == null) {
            return;
        }
        h();
        e(canvas, this.r, canvas.getWidth(), canvas.getHeight());
        d(canvas, this.r);
        if (this.f15f == null) {
            f(canvas, this.r);
        } else {
            this.b.setAlpha(160);
            canvas.drawBitmap(this.f15f, (Rect) null, this.r, this.b);
        }
    }

    public void setCameraManager(c cVar) {
        this.a = cVar;
    }

    public void setZxingConfig(ZxingConfig zxingConfig) {
        this.p = zxingConfig;
        this.j = ContextCompat.getColor(getContext(), zxingConfig.getReactColor());
        if (zxingConfig.getFrameLineColor() != -1) {
            this.l = ContextCompat.getColor(getContext(), zxingConfig.getFrameLineColor());
        }
        this.k = ContextCompat.getColor(getContext(), zxingConfig.getScanLineColor());
        i();
    }
}
