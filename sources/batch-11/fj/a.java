package fj;

import android.annotation.SuppressLint;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AndroidDisplayer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class a extends ej.a<Canvas, Typeface> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Canvas f46e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f47f;
    public int g;
    public float h;
    public Camera a = new Camera();
    public Matrix b = new Matrix();
    public final C0006a c = new C0006a();
    public b d = new i();
    public float i = 1.0f;
    public int j = 160;
    public float k = 1.0f;
    public int l = 0;
    public boolean m = true;
    public int n = 2048;
    public int o = 2048;

    /* JADX INFO: renamed from: fj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidDisplayer.java */
    public static class C0006a {
        public float a;
        public final TextPaint c;
        public final TextPaint d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f48e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Paint f49f;
        public Paint g;
        public boolean v;
        public final Map<Float, Float> b = new HashMap(10);
        public int h = 4;
        public float i = 4.0f;
        public float j = 3.5f;
        public float k = 1.0f;
        public float l = 1.0f;
        public int m = 204;
        public boolean n = false;
        public boolean o = false;
        public boolean p = true;
        public boolean q = true;
        public boolean r = false;
        public boolean s = false;
        public boolean t = true;
        public boolean u = true;
        public int w = ej.b.a;
        public float x = 1.0f;
        public boolean y = false;
        public int z = 0;
        public int A = 0;

        public void f(ej.c cVar, Paint paint, boolean z) {
            if (this.v) {
                if (z) {
                    paint.setStyle(this.s ? Paint.Style.FILL : Paint.Style.FILL_AND_STROKE);
                    paint.setColor(cVar.i & 16777215);
                    paint.setAlpha(this.s ? (int) (this.m * (this.w / ej.b.a)) : this.w);
                } else {
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(cVar.f & 16777215);
                    paint.setAlpha(this.w);
                }
            } else if (z) {
                paint.setStyle(this.s ? Paint.Style.FILL : Paint.Style.FILL_AND_STROKE);
                paint.setColor(cVar.i & 16777215);
                paint.setAlpha(this.s ? this.m : ej.b.a);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(cVar.f & 16777215);
                paint.setAlpha(ej.b.a);
            }
            if (cVar.getType() == 7) {
                paint.setAlpha(cVar.c());
            }
        }

        public final void g(ej.c cVar, Paint paint) {
            if (this.y) {
                Float fValueOf = this.b.get(Float.valueOf(cVar.k));
                if (fValueOf == null || this.a != this.x) {
                    float f2 = this.x;
                    this.a = f2;
                    fValueOf = Float.valueOf(cVar.k * f2);
                    this.b.put(Float.valueOf(cVar.k), fValueOf);
                }
                paint.setTextSize(fValueOf.floatValue());
            }
        }

        public void h() {
            this.b.clear();
        }

        public void i(boolean z) {
            this.q = this.p;
            this.o = this.n;
            this.s = this.r;
            this.u = this.t;
        }

        public Paint j(ej.c cVar) {
            this.g.setColor(cVar.l);
            return this.g;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0028 */
        public TextPaint k(ej.c cVar, boolean z) {
            TextPaint textPaint;
            int i;
            if (z) {
                textPaint = this.c;
            } else {
                textPaint = this.d;
                textPaint.set(this.c);
            }
            textPaint.setTextSize(cVar.k);
            g(cVar, textPaint);
            if (this.o) {
                float f2 = this.i;
                if (f2 <= 0.0f || (i = cVar.i) == 0) {
                    textPaint.clearShadowLayer();
                } else {
                    textPaint.setShadowLayer(f2, 0.0f, 0.0f, i);
                }
            } else {
                textPaint.clearShadowLayer();
            }
            textPaint.setAntiAlias(this.u);
            return textPaint;
        }

        public float l() {
            boolean z = this.o;
            if (z && this.q) {
                return Math.max(this.i, this.j);
            }
            if (z) {
                return this.i;
            }
            if (this.q) {
                return this.j;
            }
            return 0.0f;
        }

        public Paint m(ej.c cVar) {
            this.f49f.setColor(cVar.j);
            return this.f49f;
        }

        public boolean n(ej.c cVar) {
            return (this.q || this.s) && this.j > 0.0f && cVar.i != 0;
        }

        public void o(float f2, float f3, int i) {
            if (this.k == f2 && this.l == f3 && this.m == i) {
                return;
            }
            if (f2 <= 1.0f) {
                f2 = 1.0f;
            }
            this.k = f2;
            if (f3 <= 1.0f) {
                f3 = 1.0f;
            }
            this.l = f3;
            if (i < 0) {
                i = 0;
            } else if (i > 255) {
                i = 255;
            }
            this.m = i;
        }

        public void p(float f2) {
            this.y = f2 != 1.0f;
            this.x = f2;
        }

        public void q(float f2) {
            this.i = f2;
        }

        public void r(float f2) {
            this.c.setStrokeWidth(f2);
            this.j = f2;
        }

        public C0006a() {
            TextPaint textPaint = new TextPaint();
            this.c = textPaint;
            textPaint.setStrokeWidth(this.j);
            this.d = new TextPaint(textPaint);
            this.f48e = new Paint();
            Paint paint = new Paint();
            this.f49f = paint;
            paint.setStrokeWidth(this.h);
            this.f49f.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.g = paint2;
            paint2.setStyle(Paint.Style.STROKE);
            this.g.setStrokeWidth(4.0f);
        }
    }

    public final synchronized TextPaint C(ej.c cVar, boolean z) {
        return this.c.k(cVar, z);
    }

    public void c(int i, float[] fArr) {
        if (i != -1) {
            if (i == 0) {
                C0006a c0006a = this.c;
                c0006a.n = false;
                c0006a.p = false;
                c0006a.r = false;
                return;
            }
            if (i == 1) {
                C0006a c0006a2 = this.c;
                c0006a2.n = true;
                c0006a2.p = false;
                c0006a2.r = false;
                L(fArr[0]);
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                C0006a c0006a3 = this.c;
                c0006a3.n = false;
                c0006a3.p = false;
                c0006a3.r = true;
                K(fArr[0], fArr[1], (int) fArr[2]);
                return;
            }
        }
        C0006a c0006a4 = this.c;
        c0006a4.n = false;
        c0006a4.p = true;
        c0006a4.r = false;
        J(fArr[0]);
    }

    /* JADX INFO: renamed from: y, reason: from bridge method before code generation */
    public synchronized void s(ej.c cVar, Canvas canvas, float f2, float f3, boolean z) {
        b bVar = this.d;
        if (bVar != null) {
            bVar.c(cVar, canvas, f2, f3, z, this.c);
        }
    }

    private void update(Canvas canvas) {
        this.f46e = canvas;
        if (canvas != null) {
            this.f47f = canvas.getWidth();
            this.g = canvas.getHeight();
            if (this.m) {
                this.n = B(canvas);
                this.o = A(canvas);
            }
        }
    }

    public float D() {
        return this.c.l();
    }

    public final int G(ej.c cVar, Canvas canvas, float f2, float f3) {
        this.a.save();
        float f4 = this.h;
        if (f4 != 0.0f) {
            this.a.setLocation(0.0f, 0.0f, f4);
        }
        this.a.rotateY(-cVar.h);
        this.a.rotateZ(-cVar.g);
        this.a.getMatrix(this.b);
        this.b.preTranslate(-f2, -f3);
        this.b.postTranslate(f2, f3);
        this.a.restore();
        int iSave = canvas.save();
        canvas.concat(this.b);
        return iSave;
    }

    public final void H(ej.c cVar, float f2, float f3) {
        int i = cVar.m;
        float f4 = f2 + (i * 2);
        float f5 = f3 + (i * 2);
        if (cVar.l != 0) {
            float f6 = 8;
            f4 += f6;
            f5 += f6;
        }
        cVar.o = f4 + D();
        cVar.p = f5;
    }

    public void J(float f2) {
        this.c.r(f2);
    }

    public void K(float f2, float f3, int i) {
        this.c.o(f2, f3, i);
    }

    public void L(float f2) {
        this.c.q(f2);
    }

    public void b(ej.c cVar, boolean z) {
        b bVar = this.d;
        if (bVar != null) {
            bVar.e(cVar, z);
        }
    }

    public void d(float f2, int i, float f3) {
        this.i = f2;
        this.j = i;
        this.k = f3;
    }

    public int f() {
        return this.j;
    }

    public float g() {
        return this.k;
    }

    public int getHeight() {
        return this.g;
    }

    public int getMargin() {
        return this.c.z;
    }

    public int getWidth() {
        return this.f47f;
    }

    public float h() {
        return this.i;
    }

    public void i(ej.c cVar) {
        b bVar = this.d;
        if (bVar != null) {
            bVar.f(cVar);
        }
    }

    public boolean isHardwareAccelerated() {
        return this.m;
    }

    public void j(int i) {
        this.c.z = i;
    }

    public int k() {
        return this.o;
    }

    public void l(boolean z) {
        this.m = z;
    }

    public int m() {
        return this.c.A;
    }

    public int n() {
        return this.l;
    }

    public int p() {
        return this.n;
    }

    public void q(int i, int i2) {
        this.f47f = i;
        this.g = i2;
        this.h = (float) (((double) (i / 2.0f)) / Math.tan(0.4799655442984406d));
    }

    public void r() {
        this.d.a();
        this.c.h();
    }

    public b t() {
        return this.d;
    }

    public void w(float f2) {
        this.c.p(f2);
    }

    public final void x(ej.c cVar, TextPaint textPaint, boolean z) {
        this.d.d(cVar, textPaint, z);
        H(cVar, cVar.o, cVar.p);
    }

    /* JADX INFO: renamed from: z, reason: from bridge method before code generation */
    public Canvas u() {
        return this.f46e;
    }

    @SuppressLint({"NewApi"})
    public static final int A(Canvas canvas) {
        return canvas.getMaximumBitmapHeight();
    }

    @SuppressLint({"NewApi"})
    public static final int B(Canvas canvas) {
        return canvas.getMaximumBitmapWidth();
    }

    public final void E(Paint paint) {
        int alpha = paint.getAlpha();
        int i = ej.b.a;
        if (alpha != i) {
            paint.setAlpha(i);
        }
    }

    public final void F(Canvas canvas) {
        canvas.restore();
    }

    /* JADX INFO: renamed from: I, reason: from bridge method before code generation */
    public void v(Canvas canvas) {
        update(canvas);
    }

    public void a(float f2) {
        float fMax = Math.max(f2, getWidth() / 682.0f) * 25.0f;
        this.l = (int) fMax;
        if (f2 > 1.0f) {
            this.l = (int) (fMax * f2);
        }
    }

    public int e(ej.c cVar) {
        Paint paint;
        boolean z;
        boolean z2;
        float fL = cVar.l();
        float fG = cVar.g();
        if (this.f46e == null) {
            return 0;
        }
        Paint paint2 = null;
        int i = 1;
        if (cVar.getType() == 7) {
            if (cVar.c() == ej.b.b) {
                return 0;
            }
            if (cVar.g == 0.0f && cVar.h == 0.0f) {
                z2 = false;
            } else {
                G(cVar, this.f46e, fG, fL);
                z2 = true;
            }
            if (cVar.c() != ej.b.a) {
                paint2 = this.c.f48e;
                paint2.setAlpha(cVar.c());
            }
            paint = paint2;
            z = z2;
        } else {
            paint = null;
            z = false;
        }
        if (paint != null && paint.getAlpha() == ej.b.b) {
            return 0;
        }
        if (!this.d.b(cVar, this.f46e, fG, fL, paint, this.c.c)) {
            if (paint != null) {
                this.c.c.setAlpha(paint.getAlpha());
                this.c.d.setAlpha(paint.getAlpha());
            } else {
                E(this.c.c);
            }
            s(cVar, this.f46e, fG, fL, false);
            i = 2;
        }
        if (z) {
            F(this.f46e);
        }
        return i;
    }

    public void o(ej.c cVar, boolean z) {
        TextPaint textPaintC = C(cVar, z);
        if (this.c.q) {
            this.c.f(cVar, textPaintC, true);
        }
        x(cVar, textPaintC, z);
        if (this.c.q) {
            this.c.f(cVar, textPaintC, false);
        }
    }
}
