package xa;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;

/* JADX INFO: compiled from: WaterDropView.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b extends View {
    public static int g = 2;
    public xa.a a;
    public xa.a b;
    public Path c;
    public Paint d;
    public int e;
    public int f;

    /* JADX INFO: compiled from: WaterDropView.java */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            b.this.c(((Float) valueAnimator.getAnimatedValue()).floatValue());
            b.this.postInvalidate();
        }
    }

    public ValueAnimator a() {
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.001f).setDuration(180L);
        duration.setInterpolator(new DecelerateInterpolator());
        duration.addUpdateListener(new a());
        return duration;
    }

    public void e(int i, int i2) {
    }

    public void b() {
        this.c.reset();
        Path path = this.c;
        xa.a aVar = this.a;
        path.addCircle(aVar.a, aVar.b, aVar.c, Path.Direction.CCW);
        if (this.b.b > this.a.b + pb.b.c(1.0f)) {
            Path path2 = this.c;
            xa.a aVar2 = this.b;
            path2.addCircle(aVar2.a, aVar2.b, aVar2.c, Path.Direction.CCW);
            double angle = getAngle();
            xa.a aVar3 = this.a;
            float fCos = (float) (((double) aVar3.a) - (((double) aVar3.c) * Math.cos(angle)));
            xa.a aVar4 = this.a;
            float fSin = (float) (((double) aVar4.b) + (((double) aVar4.c) * Math.sin(angle)));
            xa.a aVar5 = this.a;
            float fCos2 = (float) (((double) aVar5.a) + (((double) aVar5.c) * Math.cos(angle)));
            xa.a aVar6 = this.b;
            float fCos3 = (float) (((double) aVar6.a) - (((double) aVar6.c) * Math.cos(angle)));
            xa.a aVar7 = this.b;
            float fSin2 = (float) (((double) aVar7.b) + (((double) aVar7.c) * Math.sin(angle)));
            xa.a aVar8 = this.b;
            float fCos4 = (float) (((double) aVar8.a) + (((double) aVar8.c) * Math.cos(angle)));
            Path path3 = this.c;
            xa.a aVar9 = this.a;
            path3.moveTo(aVar9.a, aVar9.b);
            this.c.lineTo(fCos, fSin);
            Path path4 = this.c;
            xa.a aVar10 = this.b;
            path4.quadTo(aVar10.a - aVar10.c, (aVar10.b + this.a.b) / 2.0f, fCos3, fSin2);
            this.c.lineTo(fCos4, fSin2);
            Path path5 = this.c;
            xa.a aVar11 = this.b;
            path5.quadTo(aVar11.a + aVar11.c, (aVar11.b + fSin) / 2.0f, fCos2, fSin);
        }
        this.c.close();
    }

    public void c(float f) {
        int i = this.e;
        float f2 = (float) (((double) i) - ((((double) f) * 0.25d) * ((double) i)));
        float f3 = ((this.f - i) * f) + i;
        float f4 = f * 4.0f * i;
        xa.a aVar = this.a;
        aVar.c = f2;
        xa.a aVar2 = this.b;
        aVar2.c = f3;
        aVar2.b = aVar.b + f4;
    }

    public double getAngle() {
        xa.a aVar = this.b;
        float f = aVar.c;
        xa.a aVar2 = this.a;
        float f2 = aVar2.c;
        if (f > f2) {
            return 0.0d;
        }
        return Math.asin((f2 - f) / (aVar.b - aVar2.b));
    }

    public xa.a getBottomCircle() {
        return this.b;
    }

    public int getIndicatorColor() {
        return this.d.getColor();
    }

    public int getMaxCircleRadius() {
        return this.e;
    }

    public xa.a getTopCircle() {
        return this.a;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.e;
        int i4 = g;
        xa.a aVar = this.b;
        super.setMeasuredDimension(((i3 + i4) * 2) + getPaddingLeft() + getPaddingRight(), View.resolveSize(((int) Math.ceil(aVar.b + aVar.c + (i4 * 2))) + getPaddingTop() + getPaddingBottom(), i2));
    }

    public void setIndicatorColor(@ColorInt int i) {
        this.d.setColor(i);
    }

    public b(Context context) {
        super(context);
        this.a = new xa.a();
        this.b = new xa.a();
        this.c = new Path();
        Paint paint = new Paint();
        this.d = paint;
        paint.setColor(-7829368);
        this.d.setAntiAlias(true);
        this.d.setStyle(Paint.Style.FILL_AND_STROKE);
        Paint paint2 = this.d;
        int iC = pb.b.c(1.0f);
        g = iC;
        paint2.setStrokeWidth(iC);
        Paint paint3 = this.d;
        int i = g;
        paint3.setShadowLayer(i, i / 2.0f, i, -1728053248);
        setLayerType(1, null);
        int i2 = g * 4;
        setPadding(i2, i2, i2, i2);
        this.d.setColor(-7829368);
        int iC2 = pb.b.c(20.0f);
        this.e = iC2;
        this.f = iC2 / 5;
        xa.a aVar = this.a;
        aVar.c = iC2;
        xa.a aVar2 = this.b;
        aVar2.c = iC2;
        int i3 = g;
        aVar.a = i3 + iC2;
        aVar.b = i3 + iC2;
        aVar2.a = i3 + iC2;
        aVar2.b = i3 + iC2;
    }

    public void d(int i) {
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i2 = this.e;
        float f = (i2 * 2) + paddingTop + paddingBottom;
        float f2 = i;
        if (f2 < f) {
            xa.a aVar = this.a;
            aVar.c = i2;
            xa.a aVar2 = this.b;
            aVar2.c = i2;
            aVar2.b = aVar.b;
            return;
        }
        float fPow = (float) (((double) (i2 - this.f)) * (1.0d - Math.pow(100.0d, (-Math.max(0.0f, f2 - f)) / pb.b.c(200.0f))));
        xa.a aVar3 = this.a;
        int i3 = this.e;
        aVar3.c = i3 - (fPow / 4.0f);
        xa.a aVar4 = this.b;
        float f3 = i3 - fPow;
        aVar4.c = f3;
        aVar4.b = ((i - paddingTop) - paddingBottom) - f3;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        canvas.save();
        float f = height;
        float f2 = this.a.c;
        float f3 = paddingTop;
        float f4 = paddingBottom;
        if (f <= (f2 * 2.0f) + f3 + f4) {
            canvas.translate(paddingLeft, (f - (f2 * 2.0f)) - f4);
            xa.a aVar = this.a;
            canvas.drawCircle(aVar.a, aVar.b, aVar.c, this.d);
        } else {
            canvas.translate(paddingLeft, f3);
            b();
            canvas.drawPath(this.c, this.d);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        d(getHeight());
    }
}
