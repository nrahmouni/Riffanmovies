package fb;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import androidx.annotation.RequiresApi;
import androidx.annotation.StyleableRes;
import androidx.core.text.TextUtilsCompat;
import java.util.Locale;

/* JADX INFO: compiled from: RBaseHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a<T extends View> implements ViewTreeObserver.OnGlobalLayoutListener {
    public int[] B;
    public int[] C;
    public int[] D;
    public int[] E;
    public int[] F;
    public T F0;
    public GradientDrawable G;
    public GradientDrawable H;
    public GradientDrawable I;
    public GradientDrawable J;
    public GradientDrawable K;
    public Drawable L;
    public Drawable M;
    public Drawable N;
    public Drawable O;
    public Drawable P;
    public float R;
    public float S;
    public float T;
    public hb.a V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public boolean b0;
    public int c0;
    public Drawable d0;
    public int e0;
    public float f;
    public float g;
    public float h;
    public float i;
    public Drawable i0;
    public float j;
    public Drawable j0;
    public StateListDrawable l0;
    public int n0;
    public Context o0;
    public final int a = 0;
    public final int b = -1;
    public int c = 1;
    public int d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29e = 3;
    public float k = -1.0f;
    public float l = -1.0f;
    public int m = -1;
    public int n = -1;
    public int o = -1;
    public int p = -1;
    public int q = -1;
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public int u = 0;
    public int v = 0;
    public int w = 0;
    public int x = 0;
    public int y = 0;
    public int z = 0;
    public int A = 0;
    public int Q = 0;
    public GradientDrawable.Orientation U = GradientDrawable.Orientation.TOP_BOTTOM;
    public boolean a0 = true;
    public final int f0 = 1;
    public final int g0 = 2;
    public final int h0 = 3;
    public int[][] k0 = new int[6][];
    public float[] m0 = new float[8];
    public boolean p0 = false;
    public boolean q0 = false;
    public boolean r0 = false;
    public boolean s0 = false;
    public boolean t0 = false;
    public boolean u0 = false;
    public boolean v0 = false;
    public boolean w0 = false;
    public boolean x0 = false;
    public boolean y0 = false;
    public boolean z0 = false;
    public boolean A0 = false;
    public boolean B0 = false;
    public boolean C0 = false;
    public boolean D0 = false;
    public boolean E0 = false;
    public eb.a G0 = new eb.a();
    public boolean H0 = false;

    /* JADX INFO: renamed from: fb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RBaseHelper.java */
    public class ViewOnAttachStateChangeListenerC0009a implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0009a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(a.this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.getViewTreeObserver().removeGlobalOnLayoutListener(a.this);
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: compiled from: RBaseHelper.java */
    public class b implements eb.b.a {
        public b() {
        }

        public Path a(int i, int i2) {
            Path path = new Path();
            path.addRoundRect(new RectF(0.0f, 0.0f, i, i2), a.this.m0, Path.Direction.CCW);
            return path;
        }
    }

    @RequiresApi(api = 21)
    public final Object[] g(boolean z, int i) {
        Object obj;
        Drawable shapeDrawable = null;
        if (z) {
            obj = this.L;
            if (obj == null) {
                obj = this.G;
            }
        } else {
            obj = null;
        }
        int i2 = this.e0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    shapeDrawable = this.d0;
                }
            } else if (z) {
                Drawable drawable = this.L;
                shapeDrawable = drawable != null ? drawable : new ShapeDrawable(new RoundRectShape(this.m0, null, null));
            } else {
                shapeDrawable = new ShapeDrawable(new RectShape());
            }
        }
        return new Object[]{new ib.b(obj, shapeDrawable).a(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_focused}, new int[]{R.attr.state_activated}, new int[0]}, new int[]{i, i, i, i})), Boolean.valueOf(obj == null && shapeDrawable == null)};
    }

    public final void v(boolean z) {
        if (z) {
            this.p0 = (this.x == 0 && this.C == null) ? false : true;
            this.r0 = (this.y == 0 && this.D == null) ? false : true;
            this.t0 = (this.z == 0 && this.E == null) ? false : true;
            this.u0 = (this.A == 0 && this.F == null) ? false : true;
            this.q0 = this.M != null;
            this.s0 = this.N != null;
            this.v0 = this.O != null;
            this.w0 = this.P != null;
            this.x0 = this.s != 0;
            this.y0 = this.t != 0;
            this.z0 = this.u != 0;
            this.A0 = this.v != 0;
            this.B0 = this.n != -1;
            this.C0 = this.o != -1;
            this.D0 = this.p != -1;
            this.E0 = this.q != -1;
        }
        if (!this.p0) {
            this.x = this.w;
            this.C = this.B;
        }
        if (!this.q0) {
            this.M = this.L;
        }
        if (!this.r0) {
            this.y = this.w;
            this.D = this.B;
        }
        if (!this.s0) {
            this.N = this.L;
        }
        if (!this.t0) {
            this.z = this.w;
            this.E = this.B;
        }
        if (!this.u0) {
            this.A = this.w;
            this.F = this.B;
        }
        if (!this.v0) {
            this.O = this.L;
        }
        if (!this.w0) {
            this.P = this.L;
        }
        int[] iArr = this.B;
        if (iArr == null || iArr.length <= 0) {
            GradientDrawable gradientDrawable = this.G;
            int i = this.w;
            this.G = p(gradientDrawable, new int[]{i, i});
        } else {
            this.G = p(this.G, iArr);
        }
        int[] iArr2 = this.C;
        if (iArr2 == null || iArr2.length <= 0) {
            GradientDrawable gradientDrawable2 = this.H;
            int i2 = this.x;
            this.H = p(gradientDrawable2, new int[]{i2, i2});
        } else {
            this.H = p(this.H, iArr2);
        }
        int[] iArr3 = this.D;
        if (iArr3 == null || iArr3.length <= 0) {
            GradientDrawable gradientDrawable3 = this.I;
            int i3 = this.y;
            this.I = p(gradientDrawable3, new int[]{i3, i3});
        } else {
            this.I = p(this.I, iArr3);
        }
        int[] iArr4 = this.E;
        if (iArr4 == null || iArr4.length <= 0) {
            GradientDrawable gradientDrawable4 = this.J;
            int i6 = this.z;
            this.J = p(gradientDrawable4, new int[]{i6, i6});
        } else {
            this.J = p(this.J, iArr4);
        }
        int[] iArr5 = this.F;
        if (iArr5 == null || iArr5.length <= 0) {
            GradientDrawable gradientDrawable5 = this.K;
            int i7 = this.A;
            this.K = p(gradientDrawable5, new int[]{i7, i7});
        } else {
            this.K = p(this.K, iArr5);
        }
        if (!this.B0) {
            this.n = this.m;
        }
        if (!this.C0) {
            this.o = this.m;
        }
        if (!this.D0) {
            this.p = this.m;
        }
        if (!this.E0) {
            this.q = this.m;
        }
        if (!this.x0) {
            this.s = this.r;
        }
        if (!this.y0) {
            this.t = this.r;
        }
        if (!this.z0) {
            this.u = this.r;
        }
        if (this.A0) {
            return;
        }
        this.v = this.r;
    }

    public final void b() {
        T t = this.F0;
        if (t == null) {
            return;
        }
        t.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0009a());
    }

    public void c(Canvas canvas) {
        this.G0.c(canvas);
    }

    public final Object[] e(TypedArray typedArray, @StyleableRes int i) {
        Drawable drawable;
        int color;
        int i2 = this.c;
        int resourceId = typedArray.getResourceId(i, 0);
        int[] iArr = null;
        if (resourceId != 0) {
            String resourceTypeName = this.o0.getResources().getResourceTypeName(resourceId);
            if ("array".equals(resourceTypeName)) {
                i2 = this.d;
                String[] stringArray = this.o0.getResources().getStringArray(resourceId);
                int[] intArray = this.o0.getResources().getIntArray(resourceId);
                int iMin = Math.min(intArray.length, stringArray.length);
                int[] iArr2 = new int[iMin];
                for (int i3 = 0; i3 < iMin; i3++) {
                    String str = stringArray[i3];
                    int color2 = intArray[i3];
                    if (!TextUtils.isEmpty(str)) {
                        color2 = Color.parseColor(str);
                    }
                    iArr2[i3] = color2;
                }
                color = 0;
                drawable = null;
                iArr = iArr2;
            } else if ("color".equals(resourceTypeName)) {
                color = typedArray.getColor(i, 0);
                i2 = this.c;
            } else if ("mipmap".equals(resourceTypeName) || "drawable".equals(resourceTypeName)) {
                i2 = this.f29e;
                drawable = typedArray.getDrawable(i);
                color = 0;
            } else {
                color = 0;
            }
            return new Object[]{Integer.valueOf(i2), Integer.valueOf(color), iArr, drawable};
        }
        color = typedArray.getColor(i, 0);
        i2 = this.c;
        drawable = null;
        return new Object[]{Integer.valueOf(i2), Integer.valueOf(color), iArr, drawable};
    }

    public final GradientDrawable.Orientation f(TypedArray typedArray) {
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.BL_TR;
        switch (typedArray.getInt(com.ruffian.library.widget.R.styleable.RBaseView_gradient_orientation, 0)) {
            case 0:
                return GradientDrawable.Orientation.TOP_BOTTOM;
            case 1:
                return GradientDrawable.Orientation.TR_BL;
            case 2:
                return GradientDrawable.Orientation.RIGHT_LEFT;
            case 3:
                return GradientDrawable.Orientation.BR_TL;
            case 4:
                return GradientDrawable.Orientation.BOTTOM_TOP;
            case 5:
                return GradientDrawable.Orientation.BL_TR;
            case 6:
                return GradientDrawable.Orientation.LEFT_RIGHT;
            case 7:
                return GradientDrawable.Orientation.TL_BR;
            default:
                return orientation;
        }
    }

    public final void h(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            u();
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = this.F0.getContext().obtainStyledAttributes(attributeSet, com.ruffian.library.widget.R.styleable.RBaseView);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_corner_radius, -1);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_corner_radius_top_left, 0);
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_corner_radius_top_right, 0);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_corner_radius_bottom_left, 0);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_corner_radius_bottom_right, 0);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_border_dash_width, -1);
        this.l = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_border_dash_gap, -1);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_border_width_normal, -1);
        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_border_width_pressed, -1);
        this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_border_width_unable, -1);
        this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_border_width_checked, -1);
        this.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_border_width_selected, -1);
        this.r = typedArrayObtainStyledAttributes.getColor(com.ruffian.library.widget.R.styleable.RBaseView_border_color_normal, 0);
        this.s = typedArrayObtainStyledAttributes.getColor(com.ruffian.library.widget.R.styleable.RBaseView_border_color_pressed, 0);
        this.t = typedArrayObtainStyledAttributes.getColor(com.ruffian.library.widget.R.styleable.RBaseView_border_color_unable, 0);
        this.u = typedArrayObtainStyledAttributes.getColor(com.ruffian.library.widget.R.styleable.RBaseView_border_color_checked, 0);
        this.v = typedArrayObtainStyledAttributes.getColor(com.ruffian.library.widget.R.styleable.RBaseView_border_color_selected, 0);
        Object[] objArrE = e(typedArrayObtainStyledAttributes, com.ruffian.library.widget.R.styleable.RBaseView_background_normal);
        this.w = ((Integer) objArrE[1]).intValue();
        this.B = (int[]) objArrE[2];
        this.L = (Drawable) objArrE[3];
        Object[] objArrE2 = e(typedArrayObtainStyledAttributes, com.ruffian.library.widget.R.styleable.RBaseView_background_pressed);
        this.x = ((Integer) objArrE2[1]).intValue();
        this.C = (int[]) objArrE2[2];
        this.M = (Drawable) objArrE2[3];
        Object[] objArrE3 = e(typedArrayObtainStyledAttributes, com.ruffian.library.widget.R.styleable.RBaseView_background_unable);
        this.y = ((Integer) objArrE3[1]).intValue();
        this.D = (int[]) objArrE3[2];
        this.N = (Drawable) objArrE3[3];
        Object[] objArrE4 = e(typedArrayObtainStyledAttributes, com.ruffian.library.widget.R.styleable.RBaseView_background_checked);
        this.z = ((Integer) objArrE4[1]).intValue();
        this.E = (int[]) objArrE4[2];
        this.O = (Drawable) objArrE4[3];
        Object[] objArrE5 = e(typedArrayObtainStyledAttributes, com.ruffian.library.widget.R.styleable.RBaseView_background_selected);
        this.A = ((Integer) objArrE5[1]).intValue();
        this.F = (int[]) objArrE5[2];
        this.P = (Drawable) objArrE5[3];
        this.Q = typedArrayObtainStyledAttributes.getInt(com.ruffian.library.widget.R.styleable.RBaseView_gradient_type, 0);
        this.U = f(typedArrayObtainStyledAttributes);
        this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_gradient_radius, -1);
        this.S = typedArrayObtainStyledAttributes.getFloat(com.ruffian.library.widget.R.styleable.RBaseView_gradient_centerX, 0.5f);
        this.T = typedArrayObtainStyledAttributes.getFloat(com.ruffian.library.widget.R.styleable.RBaseView_gradient_centerY, 0.5f);
        this.a0 = typedArrayObtainStyledAttributes.getBoolean(com.ruffian.library.widget.R.styleable.RBaseView_enabled, true);
        this.b0 = typedArrayObtainStyledAttributes.getBoolean(com.ruffian.library.widget.R.styleable.RBaseView_ripple, false);
        this.c0 = typedArrayObtainStyledAttributes.getColor(com.ruffian.library.widget.R.styleable.RBaseView_ripple_color, -65536);
        this.d0 = typedArrayObtainStyledAttributes.getDrawable(com.ruffian.library.widget.R.styleable.RBaseView_ripple_mask);
        this.e0 = typedArrayObtainStyledAttributes.getInt(com.ruffian.library.widget.R.styleable.RBaseView_ripple_mask_style, 2);
        this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_shadow_dx, 0);
        this.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_shadow_dy, 0);
        this.Y = typedArrayObtainStyledAttributes.getColor(com.ruffian.library.widget.R.styleable.RBaseView_shadow_color, -7829368);
        this.Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.ruffian.library.widget.R.styleable.RBaseView_shadow_radius, -1);
        this.H0 = typedArrayObtainStyledAttributes.getBoolean(com.ruffian.library.widget.R.styleable.RBaseView_clip_layout, false);
        typedArrayObtainStyledAttributes.recycle();
        u();
    }

    public final void i() {
        this.G0.e(this.F0, this.H0, new b());
    }

    public boolean j(int i, int i2) {
        if (i >= 0 - this.n0) {
            int width = this.F0.getWidth();
            int i3 = this.n0;
            if (i < width + i3 && i2 >= 0 - i3 && i2 < this.F0.getHeight() + this.n0) {
                return false;
            }
        }
        return true;
    }

    public final boolean l() {
        return this.b0;
    }

    public void m(boolean z, int i, int i2, int i3, int i6) {
        this.G0.f(z, i, i2, i3, i6);
    }

    public final void n() {
        boolean z = (!(this.w == 0 && this.y == 0 && this.x == 0 && this.z == 0 && this.A == 0) || !(this.B == null && this.D == null && this.C == null && this.E == null && this.F == null) || !(this.L == null && this.M == null && this.N == null && this.O == null && this.P == null)) || ((this.f > (-1.0f) ? 1 : (this.f == (-1.0f) ? 0 : -1)) != 0 || (this.g > 0.0f ? 1 : (this.g == 0.0f ? 0 : -1)) != 0 || (this.h > 0.0f ? 1 : (this.h == 0.0f ? 0 : -1)) != 0 || (this.i > 0.0f ? 1 : (this.i == 0.0f ? 0 : -1)) != 0 || (this.j > 0.0f ? 1 : (this.j == 0.0f ? 0 : -1)) != 0) || ((this.k > (-1.0f) ? 1 : (this.k == (-1.0f) ? 0 : -1)) != 0 || (this.l > (-1.0f) ? 1 : (this.l == (-1.0f) ? 0 : -1)) != 0 || this.m != -1 || this.n != -1 || this.o != -1 || this.p != -1 || this.q != -1 || this.r != 0 || this.s != 0 || this.t != 0 || this.u != 0 || this.v != 0);
        if (z || x() || w()) {
            this.j0 = d(z, this.c0);
            if (x()) {
                if (this.V == null) {
                    this.V = new hb.a();
                }
                this.V.c(this.Y, this.Z, this.W, this.X, this.m0);
                int iAbs = this.Z + Math.abs(this.W);
                int iAbs2 = this.Z + Math.abs(this.W);
                int iAbs3 = this.Z + Math.abs(this.X);
                int iAbs4 = this.Z + Math.abs(this.X);
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.V, this.j0});
                layerDrawable.setLayerInset(1, iAbs, iAbs3, iAbs2, iAbs4);
                this.j0 = layerDrawable;
            }
        } else {
            this.j0 = this.i0;
        }
        this.F0.setBackground(this.j0);
    }

    public final void o() {
        this.G.setStroke(this.m, this.r, this.k, this.l);
        this.H.setStroke(this.n, this.s, this.k, this.l);
        this.I.setStroke(this.o, this.t, this.k, this.l);
        this.J.setStroke(this.p, this.u, this.k, this.l);
        this.K.setStroke(this.q, this.v, this.k, this.l);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.F0.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        if (this.R <= 0.0f) {
            r(Math.min(this.F0.getWidth(), this.F0.getHeight()) / 2.0f);
        }
        i();
    }

    public final GradientDrawable p(GradientDrawable gradientDrawable, int[] iArr) {
        if (gradientDrawable == null) {
            gradientDrawable = new GradientDrawable();
        }
        gradientDrawable.setOrientation(this.U);
        gradientDrawable.setColors(iArr);
        return gradientDrawable;
    }

    public final void q() {
        this.G.setGradientType(this.Q);
        this.G.setGradientRadius(this.R);
        this.G.setGradientCenter(this.S, this.T);
        this.H.setGradientType(this.Q);
        this.H.setGradientRadius(this.R);
        this.H.setGradientCenter(this.S, this.T);
        this.I.setGradientType(this.Q);
        this.I.setGradientRadius(this.R);
        this.I.setGradientCenter(this.S, this.T);
        this.J.setGradientType(this.Q);
        this.J.setGradientRadius(this.R);
        this.J.setGradientCenter(this.S, this.T);
        this.K.setGradientType(this.Q);
        this.K.setGradientRadius(this.R);
        this.K.setGradientCenter(this.S, this.T);
    }

    public a r(float f) {
        this.R = f;
        q();
        n();
        return this;
    }

    public final void s() {
        float f = this.f;
        if (f >= 0.0f) {
            float[] fArr = this.m0;
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f;
            fArr[5] = f;
            fArr[6] = f;
            fArr[7] = f;
        } else {
            boolean zK = k();
            float[] fArr2 = this.m0;
            fArr2[0] = zK ? this.h : this.g;
            fArr2[1] = zK ? this.h : this.g;
            fArr2[2] = zK ? this.g : this.h;
            fArr2[3] = zK ? this.g : this.h;
            fArr2[4] = zK ? this.i : this.j;
            fArr2[5] = zK ? this.i : this.j;
            fArr2[6] = zK ? this.j : this.i;
            fArr2[7] = zK ? this.j : this.i;
        }
        this.G.setCornerRadii(this.m0);
        this.H.setCornerRadii(this.m0);
        this.I.setCornerRadii(this.m0);
        this.J.setCornerRadii(this.m0);
        this.K.setCornerRadii(this.m0);
    }

    public final void t() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.l0 = stateListDrawable;
        Drawable drawable = this.N;
        if (drawable == null) {
            stateListDrawable.addState(this.k0[0], this.I);
        } else {
            stateListDrawable.addState(this.k0[0], drawable);
        }
        Drawable drawable2 = this.M;
        if (drawable2 == null) {
            this.l0.addState(this.k0[1], this.H);
        } else {
            this.l0.addState(this.k0[1], drawable2);
        }
        Drawable drawable3 = this.M;
        if (drawable3 == null) {
            this.l0.addState(this.k0[2], this.H);
        } else {
            this.l0.addState(this.k0[2], drawable3);
        }
        Drawable drawable4 = this.O;
        if (drawable4 == null) {
            this.l0.addState(this.k0[3], this.J);
        } else {
            this.l0.addState(this.k0[3], drawable4);
        }
        Drawable drawable5 = this.P;
        if (drawable5 == null) {
            this.l0.addState(this.k0[4], this.K);
        } else {
            this.l0.addState(this.k0[4], drawable5);
        }
        Drawable drawable6 = this.L;
        if (drawable6 == null) {
            this.l0.addState(this.k0[5], this.G);
        } else {
            this.l0.addState(this.k0[5], drawable6);
        }
    }

    public final void u() {
        if (this.F0.isEnabled()) {
            this.F0.setEnabled(this.a0);
        }
        this.G = new GradientDrawable();
        this.H = new GradientDrawable();
        this.I = new GradientDrawable();
        this.J = new GradientDrawable();
        this.K = new GradientDrawable();
        this.i0 = this.F0.getBackground();
        this.l0 = new StateListDrawable();
        int[][] iArr = this.k0;
        iArr[0] = new int[]{-16842910};
        iArr[1] = new int[]{R.attr.state_focused};
        iArr[2] = new int[]{R.attr.state_pressed};
        iArr[3] = new int[]{R.attr.state_checked};
        iArr[4] = new int[]{R.attr.state_selected};
        iArr[5] = new int[]{R.attr.state_enabled};
        v(true);
        q();
        t();
        o();
        s();
        n();
    }

    public boolean w() {
        return this.b0;
    }

    public boolean x() {
        return this.Z >= 0;
    }

    public a(Context context, T t, AttributeSet attributeSet) {
        this.F0 = t;
        this.o0 = context;
        this.n0 = ViewConfiguration.get(context).getScaledTouchSlop();
        h(context, attributeSet);
        b();
    }

    public static boolean k() {
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            return true;
        }
        return false;
    }

    public final Drawable d(boolean z, int i) {
        if (!l()) {
            return this.l0;
        }
        Object[] objArrG = g(z, i);
        RippleDrawable rippleDrawable = (RippleDrawable) objArrG[0];
        if (((Boolean) objArrG[1]).booleanValue()) {
            return rippleDrawable;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {-16842910};
        int[][] iArr2 = {iArr, new int[]{R.attr.state_checked}, new int[]{R.attr.state_selected}, new int[]{R.attr.state_enabled}};
        Drawable drawable = this.N;
        if (drawable == null) {
            stateListDrawable.addState(iArr, this.I);
        } else {
            stateListDrawable.addState(iArr, drawable);
        }
        Drawable drawable2 = this.O;
        if (drawable2 == null) {
            stateListDrawable.addState(iArr2[1], this.J);
        } else {
            stateListDrawable.addState(iArr2[1], drawable2);
        }
        Drawable drawable3 = this.P;
        if (drawable3 == null) {
            stateListDrawable.addState(iArr2[2], this.K);
        } else {
            stateListDrawable.addState(iArr2[2], drawable3);
        }
        stateListDrawable.addState(iArr2[3], rippleDrawable);
        return stateListDrawable;
    }
}
