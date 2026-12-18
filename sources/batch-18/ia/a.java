package ia;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MaterialProgressDrawable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a extends Drawable implements Animatable {
    public static final Interpolator j = new LinearInterpolator();
    public static final Interpolator k = new FastOutSlowInInterpolator();
    public static final int[] l = {-16777216};
    public final List<Animation> a = new ArrayList();
    public final c b = new c();
    public float c;
    public View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Animation f35e;
    public float f;
    public float g;
    public float h;
    public boolean i;

    /* JADX INFO: renamed from: ia.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialProgressDrawable.java */
    public class C0014a extends Animation {
        public final /* synthetic */ c a;

        public C0014a(c cVar) {
            this.a = cVar;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f, Transformation transformation) {
            a aVar = a.this;
            if (aVar.i) {
                aVar.a(f, this.a);
                return;
            }
            float fC = aVar.c(this.a);
            c cVar = this.a;
            float f2 = cVar.l;
            float f3 = cVar.k;
            float f4 = cVar.m;
            a.this.l(f, cVar);
            if (f <= 0.5f) {
                this.a.d = f3 + ((0.8f - fC) * a.k.getInterpolation(f / 0.5f));
            }
            if (f > 0.5f) {
                this.a.f36e = f2 + ((0.8f - fC) * a.k.getInterpolation((f - 0.5f) / 0.5f));
            }
            a.this.f(f4 + (0.25f * f));
            a aVar2 = a.this;
            aVar2.g((f * 216.0f) + ((aVar2.f / 5.0f) * 1080.0f));
        }
    }

    /* JADX INFO: compiled from: MaterialProgressDrawable.java */
    public class b implements Animation.AnimationListener {
        public final /* synthetic */ c a;

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        public b(c cVar) {
            this.a = cVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            this.a.j();
            this.a.f();
            c cVar = this.a;
            cVar.d = cVar.f36e;
            a aVar = a.this;
            if (!aVar.i) {
                aVar.f = (aVar.f + 1.0f) % 5.0f;
                return;
            }
            aVar.i = false;
            animation.setDuration(1332L);
            a.this.k(false);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            a.this.f = 0.0f;
        }
    }

    /* JADX INFO: compiled from: MaterialProgressDrawable.java */
    public class c {
        public final RectF a = new RectF();
        public final Paint b;
        public final Paint c;
        public float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f36e;
        public float f;
        public float g;
        public float h;
        public int[] i;
        public int j;
        public float k;
        public float l;
        public float m;
        public boolean n;
        public Path o;
        public float p;
        public double q;
        public int r;
        public int s;
        public int t;

        public void g() {
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 0.0f;
            this.d = 0.0f;
            this.f36e = 0.0f;
            this.f = 0.0f;
        }

        public c() {
            Paint paint = new Paint();
            this.b = paint;
            Paint paint2 = new Paint();
            this.c = paint2;
            this.d = 0.0f;
            this.f36e = 0.0f;
            this.f = 0.0f;
            this.g = 5.0f;
            this.h = 2.5f;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
        }

        public void a(Canvas canvas, Rect rect) {
            RectF rectF = this.a;
            rectF.set(rect);
            float f = this.h;
            rectF.inset(f, f);
            float f2 = this.d;
            float f3 = this.f;
            float f4 = (f2 + f3) * 360.0f;
            float f5 = ((this.f36e + f3) * 360.0f) - f4;
            if (f5 != 0.0f) {
                this.b.setColor(this.t);
                canvas.drawArc(rectF, f4, f5, false, this.b);
            }
            b(canvas, f4, f5, rect);
        }

        public final void b(Canvas canvas, float f, float f2, Rect rect) {
            if (this.n) {
                Path path = this.o;
                if (path == null) {
                    Path path2 = new Path();
                    this.o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float f3 = (((int) this.h) / 2) * this.p;
                float fCos = (float) ((this.q * Math.cos(0.0d)) + ((double) rect.exactCenterX()));
                float fSin = (float) ((this.q * Math.sin(0.0d)) + ((double) rect.exactCenterY()));
                this.o.moveTo(0.0f, 0.0f);
                this.o.lineTo(this.r * this.p, 0.0f);
                Path path3 = this.o;
                float f4 = this.r;
                float f5 = this.p;
                path3.lineTo((f4 * f5) / 2.0f, this.s * f5);
                this.o.offset(fCos - f3, fSin);
                this.o.close();
                this.c.setColor(this.t);
                canvas.rotate((f + f2) - 5.0f, rect.exactCenterX(), rect.exactCenterY());
                canvas.drawPath(this.o, this.c);
            }
        }

        public int c() {
            return this.i[d()];
        }

        public final int d() {
            return (this.j + 1) % this.i.length;
        }

        public int e() {
            return this.i[this.j];
        }

        public void h(int i) {
            this.j = i;
            this.t = this.i[i];
        }

        public void j() {
            this.k = this.d;
            this.l = this.f36e;
            this.m = this.f;
        }

        public void f() {
            h(d());
        }

        public void i(int i, int i2) {
            double dCeil;
            float fMin = Math.min(i, i2);
            double d = this.q;
            if (d > 0.0d && fMin >= 0.0f) {
                dCeil = ((double) (fMin / 2.0f)) - d;
            } else {
                dCeil = Math.ceil(this.g / 2.0f);
            }
            this.h = (float) dCeil;
        }
    }

    public final int b(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i6 = (i >> 16) & 255;
        int i7 = (i >> 8) & 255;
        int i8 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i6 + ((int) ((((i2 >> 16) & 255) - i6) * f))) << 16) | ((i7 + ((int) ((((i2 >> 8) & 255) - i7) * f))) << 8) | (i8 + ((int) (f * ((i2 & 255) - i8))));
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    public float c(c cVar) {
        return (float) Math.toRadians(((double) cVar.g) / (cVar.q * 6.283185307179586d));
    }

    public void d(float f) {
        c cVar = this.b;
        if (cVar.p != f) {
            cVar.p = f;
            invalidateSelf();
        }
    }

    public void e(@ColorInt int... iArr) {
        c cVar = this.b;
        cVar.i = iArr;
        cVar.h(0);
    }

    public void f(float f) {
        this.b.f = f;
        invalidateSelf();
    }

    public void g(float f) {
        this.c = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) this.g;
    }

    public void i(float f, float f2) {
        c cVar = this.b;
        cVar.d = f;
        cVar.f36e = f2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        List<Animation> list = this.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Animation animation = list.get(i);
            if (animation.hasStarted() && !animation.hasEnded()) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        c cVar = this.b;
        C0014a c0014a = new C0014a(cVar);
        c0014a.setRepeatCount(-1);
        c0014a.setRepeatMode(1);
        c0014a.setInterpolator(j);
        c0014a.setAnimationListener(new b(cVar));
        this.f35e = c0014a;
    }

    public void k(boolean z) {
        c cVar = this.b;
        if (cVar.n != z) {
            cVar.n = z;
            invalidateSelf();
        }
    }

    public void l(float f, c cVar) {
        if (f > 0.75f) {
            cVar.t = b((f - 0.75f) / 0.25f, cVar.e(), cVar.c());
        }
    }

    public void m(int i) {
        if (i == 0) {
            h(56, 56, 12.5f, 3.0f, 12.0f, 6.0f);
        } else {
            h(40, 40, 8.75f, 2.5f, 10.0f, 5.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f35e.reset();
        this.b.j();
        c cVar = this.b;
        if (cVar.f36e != cVar.d) {
            this.i = true;
            this.f35e.setDuration(666L);
            this.d.startAnimation(this.f35e);
        } else {
            cVar.h(0);
            this.b.g();
            this.f35e.setDuration(1332L);
            this.d.startAnimation(this.f35e);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.d.clearAnimation();
        this.b.h(0);
        this.b.g();
        k(false);
        g(0.0f);
    }

    public a(View view) {
        this.d = view;
        e(l);
        m(1);
        j();
    }

    public void a(float f, c cVar) {
        l(f, cVar);
        float fFloor = (float) (Math.floor(cVar.m / 0.8f) + 1.0d);
        float fC = c(cVar);
        float f2 = cVar.k;
        float f3 = cVar.l;
        i(f2 + (((f3 - fC) - f2) * f), f3);
        float f4 = cVar.m;
        f(f4 + ((fFloor - f4) * f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.rotate(this.c, bounds.exactCenterX(), bounds.exactCenterY());
        this.b.a(canvas, bounds);
        canvas.restoreToCount(iSave);
    }

    public final void h(int i, int i2, float f, float f2, float f3, float f4) {
        float f5 = Resources.getSystem().getDisplayMetrics().density;
        this.g = i * f5;
        this.h = i2 * f5;
        this.b.h(0);
        float f6 = f2 * f5;
        this.b.b.setStrokeWidth(f6);
        c cVar = this.b;
        cVar.g = f6;
        cVar.q = f * f5;
        cVar.r = (int) (f3 * f5);
        cVar.s = (int) (f4 * f5);
        cVar.i((int) this.g, (int) this.h);
        invalidateSelf();
    }
}
