package io.bidmachine.rendering.internal;

import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Build;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j extends Drawable {
    public static final a o = new a(null);
    private static final c p = c.TOP_BOTTOM;
    private b a;
    private final Path b;
    private final RectF c;
    private final Paint d;
    private Rect e;
    private Paint f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorFilter f60g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BlendModeColorFilter f61h;
    private int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Paint f62j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f63k;
    private Path l;
    private boolean m;
    private float n;

    public static final class b extends Drawable.ConstantState {
        private boolean A;
        private boolean B;
        private ColorStateList C;
        private BlendMode D;
        private int a;
        private int b;
        private int c;
        private int d;
        private c e;
        private ColorStateList f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private ColorStateList f64g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ColorStateList[] f65h;
        private float[] i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f66j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private float f67k;
        private float l;
        private float m;
        private float[] n;
        private Rect o;
        private int p;
        private int q;
        private float r;
        private float s;
        private int t;
        private int u;
        private boolean v;
        private float w;
        private float x;
        private float y;
        private int z;

        public static final class a extends Lambda implements vh.l {
            public static final a a = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public final Integer invoke(ColorStateList colorStateList) {
                if (colorStateList != null) {
                    return Integer.valueOf(colorStateList.getDefaultColor());
                }
                return null;
            }
        }

        public b(b bVar) {
            wh.p.g(bVar, "originalGradientState");
            this.f66j = -1;
            this.p = -1;
            this.q = -1;
            this.r = 3.0f;
            this.s = 9.0f;
            this.t = -1;
            this.u = -1;
            this.w = 0.5f;
            this.x = 0.5f;
            this.y = 0.5f;
            this.D = Build.VERSION.SDK_INT >= 29 ? BlendMode.SRC_IN : null;
            this.a = bVar.a;
            this.b = bVar.b;
            this.c = bVar.c;
            this.d = bVar.d;
            this.e = bVar.e;
            this.f = bVar.f;
            this.f64g = bVar.f64g;
            ColorStateList[] colorStateListArr = bVar.f65h;
            if (colorStateListArr != null) {
                this.f65h = (ColorStateList[]) colorStateListArr.clone();
            }
            float[] fArr = bVar.i;
            if (fArr != null) {
                this.i = (float[]) fArr.clone();
            }
            this.f66j = bVar.f66j;
            this.f67k = bVar.f67k;
            this.l = bVar.l;
            this.m = bVar.m;
            float[] fArr2 = bVar.n;
            if (fArr2 != null) {
                this.n = (float[]) fArr2.clone();
            }
            Rect rect = bVar.o;
            if (rect != null) {
                this.o = new Rect(rect);
            }
            this.p = bVar.p;
            this.q = bVar.q;
            this.r = bVar.r;
            this.s = bVar.s;
            this.t = bVar.t;
            this.u = bVar.u;
            this.v = bVar.v;
            this.w = bVar.w;
            this.x = bVar.x;
            this.y = bVar.y;
            this.z = bVar.z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
        }

        public final int A() {
            return this.f66j;
        }

        public final int B() {
            return this.u;
        }

        public final float C() {
            return this.s;
        }

        public final ColorStateList D() {
            return this.C;
        }

        public final int E() {
            return this.p;
        }

        public final void a() {
            Boolean boolValueOf;
            boolean z;
            boolean z2 = false;
            this.A = false;
            this.B = false;
            ColorStateList[] colorStateListArr = this.f65h;
            if (colorStateListArr == null && this.f == null) {
                return;
            }
            if (colorStateListArr != null) {
                int length = colorStateListArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        ColorStateList colorStateList = colorStateListArr[i];
                        if (colorStateList != null && !k.a(colorStateList.getDefaultColor())) {
                            z = true;
                            break;
                        }
                        i++;
                    } else {
                        z = false;
                        break;
                    }
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
            if (wh.p.b(boolValueOf, Boolean.TRUE)) {
                return;
            }
            this.B = true;
            if (this.b == 0 && this.m <= 0.0f && this.n == null) {
                z2 = true;
            }
            this.A = z2;
        }

        public final BlendMode b() {
            return this.D;
        }

        public final float c() {
            return this.w;
        }

        public final float d() {
            return this.x;
        }

        public final int e() {
            return this.a;
        }

        public final int[] f() {
            ColorStateList[] colorStateListArr = this.f65h;
            if (colorStateListArr != null) {
                return k.a(colorStateListArr, a.a);
            }
            return null;
        }

        public final boolean g() {
            return this.v;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            int i = this.a;
            ColorStateList colorStateList = this.f64g;
            int changingConfigurations = i | (colorStateList != null ? colorStateList.getChangingConfigurations() : 0);
            ColorStateList colorStateList2 = this.f;
            int changingConfigurations2 = changingConfigurations | (colorStateList2 != null ? colorStateList2.getChangingConfigurations() : 0);
            ColorStateList colorStateList3 = this.C;
            return changingConfigurations2 | (colorStateList3 != null ? colorStateList3.getChangingConfigurations() : 0);
        }

        public final ColorStateList[] h() {
            return this.f65h;
        }

        public final float i() {
            return this.y;
        }

        public final int j() {
            return this.z;
        }

        public final int k() {
            return this.c;
        }

        public final int l() {
            return this.q;
        }

        public final int m() {
            return this.t;
        }

        public final float n() {
            return this.r;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new j(this, (wh.i) null);
        }

        public final boolean o() {
            return this.A;
        }

        public final boolean p() {
            return this.B;
        }

        public final c q() {
            return this.e;
        }

        public final Rect r() {
            return this.o;
        }

        public final float[] s() {
            return this.i;
        }

        public final float t() {
            return this.m;
        }

        public final float[] u() {
            return this.n;
        }

        public final int v() {
            return this.b;
        }

        public final ColorStateList w() {
            return this.f;
        }

        public final ColorStateList x() {
            return this.f64g;
        }

        public final float y() {
            return this.l;
        }

        public final float z() {
            return this.f67k;
        }

        public b(c cVar, int[] iArr) {
            wh.p.g(cVar, "orientation");
            this.f66j = -1;
            this.p = -1;
            this.q = -1;
            this.r = 3.0f;
            this.s = 9.0f;
            this.t = -1;
            this.u = -1;
            this.w = 0.5f;
            this.x = 0.5f;
            this.y = 0.5f;
            this.D = Build.VERSION.SDK_INT >= 29 ? BlendMode.SRC_IN : null;
            this.e = cVar;
            a(iArr);
        }

        public final void a(BlendMode blendMode) {
            this.D = blendMode;
        }

        public final void b(int i) {
            this.c = i;
        }

        public final void a(int i) {
            this.a = i;
        }

        public final void b(ColorStateList colorStateList) {
            this.C = colorStateList;
        }

        public final void a(float f) {
            if (f < 0.0f) {
                f = 0.0f;
            }
            this.m = f;
            this.n = null;
            a();
        }

        public final void a(boolean z) {
            this.v = z;
        }

        public final void a(int[] iArr) {
            ColorStateList[] colorStateListArr;
            if (iArr != null) {
                colorStateListArr = this.f65h;
                if (colorStateListArr == null || colorStateListArr.length != iArr.length) {
                    colorStateListArr = new ColorStateList[iArr.length];
                }
                int length = iArr.length;
                for (int i = 0; i < length; i++) {
                    ColorStateList colorStateListValueOf = ColorStateList.valueOf(iArr[i]);
                    wh.p.f(colorStateListValueOf, "valueOf(it)");
                    colorStateListArr[i] = colorStateListValueOf;
                }
            } else {
                colorStateListArr = null;
            }
            this.f65h = colorStateListArr;
            this.f = null;
            a();
        }

        public final void a(float f, int i) {
            this.y = f;
            this.z = i;
        }

        public final void a(ColorStateList colorStateList) {
            this.f65h = null;
            this.f = colorStateList;
            a();
        }

        public final void a(int i, ColorStateList colorStateList, float f, float f2) {
            this.f66j = i;
            this.f64g = colorStateList;
            this.f67k = f;
            this.l = f2;
            a();
        }
    }

    public enum c {
        TOP_BOTTOM,
        TR_BL,
        RIGHT_LEFT,
        BR_TL,
        BOTTOM_TOP,
        BL_TR,
        LEFT_RIGHT,
        TL_BR
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.TOP_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.TR_BL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.RIGHT_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.BR_TL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.BOTTOM_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c.BL_TR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[c.LEFT_RIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public j() {
        this(new b(p, null));
    }

    private final void a() {
        b bVar = this.a;
        if (this.m) {
            b();
            this.b.reset();
            float[] fArrU = bVar.u();
            if (fArrU != null) {
                this.b.addRoundRect(this.c, fArrU, Path.Direction.CW);
            }
            this.m = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x011e */
    /* JADX WARN: Code duplicated, block: B:49:0x0123 */
    /* JADX WARN: Code duplicated, block: B:56:0x015e */
    /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0054. Please report as an issue. */
    private final boolean b() {
        double dWidth;
        float fHeight;
        float f;
        Paint paint;
        Shader radialGradient;
        float f2;
        float f3;
        float f5;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        if (this.f63k) {
            this.f63k = false;
            Paint paint2 = this.f;
            Rect bounds = getBounds();
            wh.p.f(bounds, "getBounds()");
            float strokeWidth = paint2 != null ? paint2.getStrokeWidth() * 0.5f : 0.0f;
            b bVar = this.a;
            this.c.set(bounds.left + strokeWidth, bounds.top + strokeWidth, bounds.right - strokeWidth, bounds.bottom - strokeWidth);
            int[] iArrF = bVar.f();
            if (iArrF != null) {
                RectF rectF = this.c;
                if (bVar.k() == 0) {
                    switch (d.a[bVar.q().ordinal()]) {
                        case 1:
                            f2 = rectF.left;
                            f3 = rectF.top;
                            f5 = rectF.bottom;
                            f14 = f5 * 1.0f;
                            f15 = f2;
                            f16 = f15;
                            f17 = f3;
                            break;
                        case 2:
                            f7 = rectF.right;
                            f8 = rectF.top;
                            f9 = rectF.left;
                            f18 = f9 * 1.0f;
                            f19 = rectF.bottom;
                            f14 = f19 * 1.0f;
                            f15 = f7;
                            f17 = f8;
                            f16 = f18;
                            break;
                        case 3:
                            f10 = rectF.right;
                            f11 = rectF.top;
                            f12 = rectF.left;
                            f16 = f12 * 1.0f;
                            f15 = f10;
                            f17 = f11;
                            f14 = f17;
                            break;
                        case 4:
                            f7 = rectF.right;
                            f8 = rectF.bottom;
                            f13 = rectF.left;
                            f18 = f13 * 1.0f;
                            f19 = rectF.top;
                            f14 = f19 * 1.0f;
                            f15 = f7;
                            f17 = f8;
                            f16 = f18;
                            break;
                        case 5:
                            f2 = rectF.left;
                            f3 = rectF.bottom;
                            f5 = rectF.top;
                            f14 = f5 * 1.0f;
                            f15 = f2;
                            f16 = f15;
                            f17 = f3;
                            break;
                        case 6:
                            f7 = rectF.left;
                            f8 = rectF.bottom;
                            f13 = rectF.right;
                            f18 = f13 * 1.0f;
                            f19 = rectF.top;
                            f14 = f19 * 1.0f;
                            f15 = f7;
                            f17 = f8;
                            f16 = f18;
                            break;
                        case 7:
                            f10 = rectF.left;
                            f11 = rectF.top;
                            f12 = rectF.right;
                            f16 = f12 * 1.0f;
                            f15 = f10;
                            f17 = f11;
                            f14 = f17;
                            break;
                        default:
                            f7 = rectF.left;
                            f8 = rectF.top;
                            f9 = rectF.right;
                            f18 = f9 * 1.0f;
                            f19 = rectF.bottom;
                            f14 = f19 * 1.0f;
                            f15 = f7;
                            f17 = f8;
                            f16 = f18;
                            break;
                    }
                    paint = this.d;
                    radialGradient = new LinearGradient(f15, f17, f16, f14, iArrF, bVar.s(), Shader.TileMode.CLAMP);
                } else {
                    if (bVar.k() == 1) {
                        float f20 = rectF.left;
                        float fC = f20 + ((rectF.right - f20) * bVar.c());
                        float f21 = rectF.top;
                        float fD = f21 + ((rectF.bottom - f21) * bVar.d());
                        float fI = bVar.i();
                        if (bVar.j() == 1) {
                            float fE = bVar.E() >= 0 ? bVar.E() : rectF.width();
                            fHeight = bVar.l() >= 0 ? bVar.l() : rectF.height();
                            dWidth = fE;
                        } else {
                            if (bVar.j() == 2) {
                                dWidth = rectF.width();
                                fHeight = rectF.height();
                            }
                            this.n = fI;
                            if (fI <= 0.0f) {
                                f = 0.001f;
                            } else {
                                f = fI;
                            }
                            paint = this.d;
                            radialGradient = new RadialGradient(fC, fD, f, iArrF, (float[]) null, Shader.TileMode.CLAMP);
                        }
                        fI *= (float) Math.min(dWidth, fHeight);
                        this.n = fI;
                        if (fI <= 0.0f) {
                            f = 0.001f;
                        } else {
                            f = fI;
                        }
                        paint = this.d;
                        radialGradient = new RadialGradient(fC, fD, f, iArrF, (float[]) null, Shader.TileMode.CLAMP);
                    } else if (bVar.k() == 2) {
                        float f22 = rectF.left;
                        float fC2 = f22 + ((rectF.right - f22) * bVar.c());
                        float f23 = rectF.top;
                        this.d.setShader(new SweepGradient(fC2, f23 + ((rectF.bottom - f23) * bVar.d()), iArrF, (float[]) null));
                    }
                    if (bVar.w() == null) {
                        this.d.setColor(-16777216);
                    }
                }
                paint.setShader(radialGradient);
                if (bVar.w() == null) {
                    this.d.setColor(-16777216);
                }
            }
        }
        return !this.c.isEmpty();
    }

    private final boolean c() {
        Paint paint = this.f;
        if (this.a.A() < 0 || paint == null || k.a(paint.getColor())) {
            return this.a.h() != null || k.a(this.d.getColor());
        }
        return false;
    }

    private final void d() {
        b bVar = this.a;
        ColorStateList colorStateListW = bVar.w();
        if (colorStateListW != null) {
            this.d.setColor(colorStateListW.getColorForState(getState(), 0));
        } else if (bVar.h() == null) {
            this.d.setColor(0);
        } else {
            this.d.setColor(-16777216);
        }
        this.e = bVar.r();
        int iA = bVar.A();
        if (iA >= 0) {
            Paint paint = this.f;
            if (paint == null) {
                paint = new Paint(1);
                this.f = paint;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(iA);
            }
            ColorStateList colorStateListX = bVar.x();
            if (colorStateListX != null) {
                paint.setColor(colorStateListX.getColorForState(getState(), 0));
            }
            float fZ = bVar.z();
            if (fZ != 0.0f) {
                paint.setPathEffect(new DashPathEffect(new float[]{fZ, bVar.y()}, 0.0f));
            }
        }
        this.f61h = a(this.f61h, bVar.D(), bVar.b());
        this.f63k = true;
        bVar.a();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint;
        Paint paint2;
        Paint paint3;
        Paint paint4;
        Paint paint5;
        Paint paint6;
        Paint paint7;
        Paint paint8;
        wh.p.g(canvas, "canvas");
        if (b()) {
            int alpha = this.d.getAlpha();
            Paint paint9 = this.f;
            int alpha2 = paint9 != null ? paint9.getAlpha() : 0;
            int iA = a(alpha);
            int iA2 = a(alpha2);
            Paint paint10 = this.f;
            float strokeWidth = paint10 != null ? paint10.getStrokeWidth() : 0.0f;
            boolean z = iA2 > 0 && strokeWidth > 0.0f;
            boolean z2 = iA > 0;
            b bVar = this.a;
            ColorFilter colorFilter = this.f60g;
            if (colorFilter == null) {
                colorFilter = this.f61h;
            }
            ColorFilter colorFilter2 = colorFilter;
            boolean z3 = z && z2 && bVar.v() != 2 && iA2 < 255 && (this.i < 255 || colorFilter2 != null);
            if (z3) {
                Paint paint11 = this.f62j;
                if (paint11 == null) {
                    paint11 = new Paint();
                    this.f62j = paint11;
                }
                Paint paint12 = paint11;
                paint12.setDither(bVar.g());
                paint12.setAlpha(this.i);
                paint12.setColorFilter(colorFilter2);
                RectF rectF = this.c;
                canvas.saveLayer(rectF.left - strokeWidth, rectF.top - strokeWidth, rectF.right + strokeWidth, rectF.bottom + strokeWidth, paint12);
                this.d.setColorFilter(null);
                Paint paint13 = this.f;
                if (paint13 != null) {
                    paint13.setColorFilter(null);
                }
            } else {
                this.d.setAlpha(iA);
                this.d.setDither(bVar.g());
                this.d.setColorFilter(colorFilter2);
                if (colorFilter2 != null && bVar.w() == null) {
                    this.d.setColor(this.i << 24);
                }
                if (z && (paint = this.f) != null) {
                    paint.setAlpha(iA2);
                    paint.setDither(bVar.g());
                    paint.setColorFilter(colorFilter2);
                }
            }
            int iV = bVar.v();
            if (iV != 0) {
                if (iV == 1) {
                    canvas.drawOval(this.c, this.d);
                    if (z && (paint6 = this.f) != null) {
                        canvas.drawOval(this.c, paint6);
                    }
                } else if (iV == 2) {
                    RectF rectF2 = this.c;
                    float fCenterY = rectF2.centerY();
                    if (z && (paint7 = this.f) != null) {
                        canvas.drawLine(rectF2.left, fCenterY, rectF2.right, fCenterY, paint7);
                    }
                } else if (iV == 3) {
                    Path pathA = a(bVar);
                    canvas.drawPath(pathA, this.d);
                    if (z && (paint8 = this.f) != null) {
                        canvas.drawPath(pathA, paint8);
                    }
                }
            } else if (bVar.u() != null) {
                a();
                canvas.drawPath(this.b, this.d);
                if (z && (paint4 = this.f) != null) {
                    canvas.drawPath(this.b, paint4);
                }
            } else if (bVar.t() > 0.0f) {
                float fMin = (float) Math.min(bVar.t(), Math.min(this.c.width(), this.c.height()) * ((double) 0.5f));
                canvas.drawRoundRect(this.c, fMin, fMin, this.d);
                if (z && (paint3 = this.f) != null) {
                    canvas.drawRoundRect(this.c, fMin, fMin, paint3);
                }
            } else {
                if (this.d.getColor() != 0 || colorFilter2 != null || this.d.getShader() != null) {
                    canvas.drawRect(this.c, this.d);
                }
                if (z && (paint2 = this.f) != null) {
                    canvas.drawRect(this.c, paint2);
                }
            }
            if (z3) {
                canvas.restore();
                return;
            }
            this.d.setAlpha(alpha);
            if (!z || (paint5 = this.f) == null) {
                return;
            }
            paint5.setAlpha(alpha2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.a.e();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f60g;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        b bVar = this.a;
        bVar.a(getChangingConfigurations());
        return bVar;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.a.l();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.a.E();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return (this.i == 255 && this.a.o() && c()) ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        wh.p.g(outline, "outline");
        b bVar = this.a;
        Paint paint = this.f;
        Rect bounds = getBounds();
        wh.p.f(bounds, "getBounds()");
        outline.setAlpha((bVar.p() && (this.a.A() <= 0 || paint == null || paint.getAlpha() == this.d.getAlpha())) ? a(this.d.getAlpha()) / 255.0f : 0.0f);
        int iV = bVar.v();
        if (iV != 0) {
            if (iV == 1) {
                outline.setOval(bounds);
                return;
            } else {
                if (iV != 2) {
                    return;
                }
                float strokeWidth = paint != null ? paint.getStrokeWidth() * 0.5f : 1.0E-4f;
                float fCenterY = bounds.centerY();
                outline.setRect(bounds.left, (int) Math.floor(fCenterY - strokeWidth), bounds.right, (int) Math.ceil(fCenterY + strokeWidth));
                return;
            }
        }
        float[] fArrU = bVar.u();
        if (fArrU == null) {
            outline.setRoundRect(bounds, bVar.t() > 0.0f ? (float) Math.min(bVar.t(), Math.min(bounds.width(), bounds.height()) * ((double) 0.5f)) : 0.0f);
            return;
        }
        a();
        if (Build.VERSION.SDK_INT >= 30) {
            sf.b.a(outline, this.b);
        } else {
            outline.setRoundRect(bounds, jh.n.T(fArrU));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        wh.p.g(rect, "padding");
        Rect rect2 = this.e;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        b bVar = this.a;
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateListW = bVar.w();
        if (colorStateListW != null && colorStateListW.isStateful()) {
            return true;
        }
        ColorStateList colorStateListX = bVar.x();
        if (colorStateListX != null && colorStateListX.isStateful()) {
            return true;
        }
        ColorStateList colorStateListD = bVar.D();
        return colorStateListD != null && colorStateListD.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (super.mutate() == this) {
            this.a = new b(this.a);
            d();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        wh.p.g(rect, "rect");
        super.onBoundsChange(rect);
        this.l = null;
        this.m = true;
        this.f63k = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        super.onLevelChange(i);
        this.f63k = true;
        this.m = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z;
        ColorStateList colorStateListX;
        int colorForState;
        int colorForState2;
        wh.p.g(iArr, "stateSet");
        b bVar = this.a;
        ColorStateList colorStateListW = bVar.w();
        if (colorStateListW == null || this.d.getColor() == (colorForState2 = colorStateListW.getColorForState(iArr, 0))) {
            z = false;
        } else {
            this.d.setColor(colorForState2);
            z = true;
        }
        Paint paint = this.f;
        if (paint != null && (colorStateListX = bVar.x()) != null && paint.getColor() != (colorForState = colorStateListX.getColorForState(iArr, 0))) {
            paint.setColor(colorForState);
            z = true;
        }
        if (bVar.D() != null && bVar.b() != null) {
            this.f61h = a(this.f61h, bVar.D(), bVar.b());
        } else if (!z) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.i != i) {
            this.i = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f60g != colorFilter) {
            this.f60g = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        if (this.a.g() != z) {
            this.a.a(z);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintBlendMode(BlendMode blendMode) {
        this.a.a(blendMode);
        this.f61h = a(this.f61h, this.a.D(), blendMode);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.a.b(colorStateList);
        this.f61h = a(this.f61h, colorStateList, this.a.b());
        invalidateSelf();
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    private j(b bVar) {
        this.b = new Path();
        this.c = new RectF();
        this.d = new Paint(1);
        this.i = 255;
        this.m = true;
        this.a = bVar;
        d();
    }

    private final Path a(b bVar) {
        Path path = this.l;
        if (path != null && !this.m) {
            return path;
        }
        this.m = false;
        float level = (getLevel() * 360.0f) / 10000.0f;
        RectF rectF = new RectF(this.c);
        float fWidth = rectF.width() / 2.0f;
        float fHeight = rectF.height() / 2.0f;
        float fB = bVar.B() != -1 ? bVar.B() : rectF.width() / bVar.C();
        float fM = bVar.m() != -1 ? bVar.m() : rectF.width() / bVar.n();
        RectF rectF2 = new RectF(rectF);
        rectF2.inset(fWidth - fM, fHeight - fM);
        RectF rectF3 = new RectF(rectF2);
        float f = -fB;
        rectF3.inset(f, f);
        Path path2 = this.l;
        if (path2 != null) {
            path2.reset();
        } else {
            path2 = new Path();
            this.l = path2;
        }
        if (level >= 360.0f || level <= -360.0f) {
            path2.addOval(rectF3, Path.Direction.CW);
            path2.addOval(rectF2, Path.Direction.CCW);
        } else {
            path2.setFillType(Path.FillType.EVEN_ODD);
            float f2 = fWidth + fM;
            path2.moveTo(f2, fHeight);
            path2.lineTo(f2 + fB, fHeight);
            path2.arcTo(rectF3, 0.0f, level, false);
            path2.arcTo(rectF2, level, -level, false);
            path2.close();
        }
        path2.addOval(rectF3, Path.Direction.CW);
        path2.addOval(rectF2, Path.Direction.CCW);
        return path2;
    }

    public final void b(int i) {
        this.a.a(ColorStateList.valueOf(i));
        this.d.setColor(i);
        invalidateSelf();
    }

    public final void c(int i) {
        this.a.b(i);
        this.f63k = true;
        invalidateSelf();
    }

    public /* synthetic */ j(b bVar, wh.i iVar) {
        this(bVar);
    }

    private final int a(int i) {
        int i2 = this.i;
        return (i * (i2 + (i2 >> 7))) >> 8;
    }

    private final void b(int i, int i2, float f, float f2) {
        Paint paint = this.f;
        if (paint == null) {
            paint = new Paint(1);
            this.f = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
        paint.setStrokeWidth(i);
        paint.setColor(i2);
        paint.setPathEffect(f > 0.0f ? new DashPathEffect(new float[]{f, f2}, 0.0f) : null);
        this.f63k = true;
        invalidateSelf();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(c cVar, int[] iArr) {
        this(new b(cVar, iArr));
        wh.p.g(cVar, "orientation");
    }

    public final void a(float f) {
        this.a.a(f);
        this.m = true;
        invalidateSelf();
    }

    public final void a(float f, int i) {
        this.a.a(f, i);
        this.f63k = true;
        invalidateSelf();
    }

    public static /* synthetic */ void a(j jVar, float f, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = 0.5f;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        jVar.a(f, i);
    }

    public final void a(int i, int i2, float f, float f2) {
        this.a.a(i, ColorStateList.valueOf(i2), f, f2);
        b(i, i2, f, f2);
    }

    public static /* synthetic */ void a(j jVar, int i, int i2, float f, float f2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            f = 0.0f;
        }
        if ((i3 & 8) != 0) {
            f2 = 0.0f;
        }
        jVar.a(i, i2, f, f2);
    }

    private final BlendModeColorFilter a(BlendModeColorFilter blendModeColorFilter, ColorStateList colorStateList, BlendMode blendMode) {
        if (colorStateList == null || blendMode == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return blendModeColorFilter;
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        return (blendModeColorFilter != null && blendModeColorFilter.getColor() == colorForState && blendModeColorFilter.getMode() == blendMode) ? blendModeColorFilter : new BlendModeColorFilter(colorForState, blendMode);
    }
}
