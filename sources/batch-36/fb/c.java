package fb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.StyleableRes;
import com.ruffian.library.widget.R;

/* JADX INFO: compiled from: RTextViewHelper.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c extends a<TextView> {
    public int A1;
    public int B1;
    public ColorStateList C1;
    public int[][] D1;
    public String E1;
    public boolean F1;
    public boolean G1;
    public boolean H1;
    public Drawable I0;
    public boolean I1;
    public Drawable J0;
    public boolean J1;
    public Drawable K0;
    public int K1;
    public Drawable L0;
    public int L1;
    public Drawable M0;
    public int M1;
    public Drawable N0;
    public int N1;
    public int O0;
    public String O1;
    public int P0;
    public String P1;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public int W0;
    public int X0;
    public int Y0;
    public Drawable Z0;
    public Drawable a1;
    public Drawable b1;
    public Drawable c1;
    public Drawable d1;
    public Drawable e1;
    public Drawable f1;
    public Drawable g1;
    public Drawable h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Drawable f12i1;
    public Drawable j1;
    public Drawable k1;
    public Drawable l1;
    public Drawable m1;
    public Drawable n1;
    public Drawable o1;
    public Drawable p1;
    public Drawable q1;
    public Drawable r1;
    public Drawable s1;
    public Drawable t1;
    public Drawable u1;
    public Drawable v1;
    public Drawable w1;
    public int x1;
    public int y1;
    public int z1;

    public boolean F() {
        return false;
    }

    public final void J(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            drawable.setBounds(0, 0, this.S0, this.R0);
        }
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.U0, this.T0);
        }
        if (drawable3 != null) {
            drawable3.setBounds(0, 0, this.W0, this.V0);
        }
        if (drawable4 != null) {
            drawable4.setBounds(0, 0, this.Y0, this.X0);
        }
        boolean zK = a.k();
        TextView textView = (TextView) ((a) this).F0;
        Drawable drawable5 = zK ? drawable2 : drawable;
        if (!zK) {
            drawable = drawable2;
        }
        textView.setCompoundDrawables(drawable5, drawable3, drawable, drawable4);
    }

    public void V() {
        int i = this.y1;
        ColorStateList colorStateList = new ColorStateList(this.D1, new int[]{this.z1, i, i, this.B1, this.A1, this.x1});
        this.C1 = colorStateList;
        ((TextView) ((a) this).F0).setTextColor(colorStateList);
    }

    @SuppressLint({"NewApi"})
    private void h(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            u();
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RTextView);
        this.a1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_normal_left);
        this.b1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_pressed_left);
        this.c1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_unable_left);
        this.d1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_selected_left);
        this.e1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_checked_left);
        this.s1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_normal_right);
        this.t1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_pressed_right);
        this.u1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_unable_right);
        this.v1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_selected_right);
        this.w1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_checked_right);
        this.g1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_normal_top);
        this.h1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_pressed_top);
        this.f12i1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_unable_top);
        this.j1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_selected_top);
        this.k1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_checked_top);
        this.m1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_normal_bottom);
        this.n1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_pressed_bottom);
        this.o1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_unable_bottom);
        this.p1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_selected_bottom);
        this.q1 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_checked_bottom);
        Drawable drawableZ = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_android_drawableLeft);
        Drawable drawableZ2 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_android_drawableRight);
        Drawable drawableZ3 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_android_drawableTop);
        Drawable drawableZ4 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_android_drawableBottom);
        Drawable drawableZ5 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_android_drawableStart);
        Drawable drawableZ6 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_android_drawableEnd);
        this.J0 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_src_normal);
        this.K0 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_src_pressed);
        this.L0 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_src_unable);
        this.M0 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_src_selected);
        this.N0 = z(context, typedArrayObtainStyledAttributes, R.styleable.RTextView_icon_src_checked);
        if (a.k()) {
            if (drawableZ6 != null) {
                drawableZ = drawableZ6;
            }
            if (drawableZ5 != null) {
                drawableZ2 = drawableZ5;
            }
        } else {
            if (drawableZ5 != null) {
                drawableZ = drawableZ5;
            }
            if (drawableZ6 != null) {
                drawableZ2 = drawableZ6;
            }
        }
        if (drawableZ != null) {
            this.a1 = drawableZ;
        }
        if (drawableZ2 != null) {
            this.s1 = drawableZ2;
        }
        if (drawableZ3 != null) {
            this.g1 = drawableZ3;
        }
        if (drawableZ4 != null) {
            this.m1 = drawableZ4;
        }
        this.S0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RTextView_icon_width_left, 0);
        this.R0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RTextView_icon_height_left, 0);
        this.U0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RTextView_icon_width_right, 0);
        this.T0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RTextView_icon_height_right, 0);
        this.Y0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RTextView_icon_width_bottom, 0);
        this.X0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RTextView_icon_height_bottom, 0);
        this.W0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RTextView_icon_width_top, 0);
        this.V0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RTextView_icon_height_top, 0);
        this.P0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RTextView_icon_width, 0);
        this.O0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.RTextView_icon_height, 0);
        this.Q0 = typedArrayObtainStyledAttributes.getInt(R.styleable.RTextView_icon_direction, 1);
        this.x1 = typedArrayObtainStyledAttributes.getColor(R.styleable.RTextView_text_color_normal, ((TextView) ((a) this).F0).getCurrentTextColor());
        this.y1 = typedArrayObtainStyledAttributes.getColor(R.styleable.RTextView_text_color_pressed, 0);
        this.z1 = typedArrayObtainStyledAttributes.getColor(R.styleable.RTextView_text_color_unable, 0);
        this.A1 = typedArrayObtainStyledAttributes.getColor(R.styleable.RTextView_text_color_selected, 0);
        this.B1 = typedArrayObtainStyledAttributes.getColor(R.styleable.RTextView_text_color_checked, 0);
        this.E1 = typedArrayObtainStyledAttributes.getString(R.styleable.RTextView_text_typeface);
        this.F1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.RTextView_icon_with_text, false);
        typedArrayObtainStyledAttributes.recycle();
        u();
    }

    private void u() {
        if (!((TextView) ((a) this).F0).isEnabled()) {
            this.I0 = this.L0;
            this.Z0 = this.c1;
            this.r1 = this.u1;
            this.f1 = this.f12i1;
            this.l1 = this.o1;
        } else if (((TextView) ((a) this).F0).isSelected()) {
            this.I0 = this.M0;
            this.Z0 = this.d1;
            this.r1 = this.v1;
            this.f1 = this.j1;
            this.l1 = this.p1;
        } else if (F()) {
            this.I0 = this.N0;
            this.Z0 = this.e1;
            this.r1 = this.w1;
            this.f1 = this.k1;
            this.l1 = this.q1;
        } else {
            this.I0 = this.J0;
            this.Z0 = this.a1;
            this.r1 = this.s1;
            this.f1 = this.g1;
            this.l1 = this.m1;
        }
        int[][] iArr = this.D1;
        iArr[0] = new int[]{-16842910};
        iArr[1] = new int[]{android.R.attr.state_focused};
        iArr[2] = new int[]{android.R.attr.state_pressed};
        iArr[3] = new int[]{android.R.attr.state_checked};
        iArr[4] = new int[]{android.R.attr.state_selected};
        iArr[5] = new int[]{android.R.attr.state_enabled};
        v(true);
        V();
        L();
        W();
    }

    private void v(boolean z) {
        if (z) {
            this.G1 = this.y1 != 0;
            this.H1 = this.z1 != 0;
            this.I1 = this.A1 != 0;
            this.J1 = this.B1 != 0;
        }
        if (!this.G1) {
            this.y1 = this.x1;
        }
        if (!this.H1) {
            this.z1 = this.x1;
        }
        if (!this.I1) {
            this.A1 = this.x1;
        }
        if (this.J1) {
            return;
        }
        this.B1 = this.x1;
    }

    @Deprecated
    public Drawable A() {
        return this.J0;
    }

    public Drawable B() {
        return this.m1;
    }

    public Drawable C() {
        return this.a1;
    }

    public Drawable D() {
        return this.s1;
    }

    public Drawable E() {
        return this.g1;
    }

    public boolean G() {
        return (this.J0 == null && this.K0 == null && this.L0 == null && this.M0 == null && this.N0 == null) ? false : true;
    }

    public void H(MotionEvent motionEvent) {
        if (!((TextView) ((a) this).F0).isEnabled() || F() || ((TextView) ((a) this).F0).isSelected()) {
            return;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            Drawable drawable = this.b1;
            if (drawable != null) {
                this.Z0 = drawable;
            }
            Drawable drawable2 = this.t1;
            if (drawable2 != null) {
                this.r1 = drawable2;
            }
            Drawable drawable3 = this.h1;
            if (drawable3 != null) {
                this.f1 = drawable3;
            }
            Drawable drawable4 = this.n1;
            if (drawable4 != null) {
                this.l1 = drawable4;
            }
            Drawable drawable5 = this.K0;
            if (drawable5 != null) {
                this.I0 = drawable5;
            }
            L();
            return;
        }
        if (action != 1) {
            if (action == 2) {
                if (j((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    this.Z0 = this.a1;
                    this.r1 = this.s1;
                    this.f1 = this.g1;
                    this.l1 = this.m1;
                    this.I0 = this.J0;
                    L();
                    return;
                }
                return;
            }
            if (action != 3) {
                return;
            }
        }
        this.Z0 = this.a1;
        this.r1 = this.s1;
        this.f1 = this.g1;
        this.l1 = this.m1;
        this.I0 = this.J0;
        L();
    }

    public void I(boolean z) {
        O(z ? this.e1 : C());
        P(z ? this.w1 : D());
        Q(z ? this.k1 : E());
        N(z ? this.q1 : B());
        M(z ? this.N0 : A());
    }

    public void K(boolean z) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        if (z || (drawable = this.c1) == null) {
            drawable = this.a1;
        }
        this.Z0 = drawable;
        if (z || (drawable2 = this.u1) == null) {
            drawable2 = this.s1;
        }
        this.r1 = drawable2;
        if (z || (drawable3 = this.f12i1) == null) {
            drawable3 = this.g1;
        }
        this.f1 = drawable3;
        if (z || (drawable4 = this.o1) == null) {
            drawable4 = this.m1;
        }
        this.l1 = drawable4;
        if (z || (drawable5 = this.L0) == null) {
            drawable5 = this.J0;
        }
        this.I0 = drawable5;
        L();
    }

    public final void L() {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        if (this.R0 == 0 && this.S0 == 0 && (drawable5 = this.Z0) != null) {
            this.S0 = drawable5.getIntrinsicWidth();
            this.R0 = this.Z0.getIntrinsicHeight();
        }
        if (this.T0 == 0 && this.U0 == 0 && (drawable4 = this.r1) != null) {
            this.U0 = drawable4.getIntrinsicWidth();
            this.T0 = this.r1.getIntrinsicHeight();
        }
        if (this.V0 == 0 && this.W0 == 0 && (drawable3 = this.f1) != null) {
            this.W0 = drawable3.getIntrinsicWidth();
            this.V0 = this.f1.getIntrinsicHeight();
        }
        if (this.X0 == 0 && this.Y0 == 0 && (drawable2 = this.l1) != null) {
            this.Y0 = drawable2.getIntrinsicWidth();
            this.X0 = this.l1.getIntrinsicHeight();
        }
        if (this.O0 == 0 && this.P0 == 0 && (drawable = this.I0) != null) {
            this.P0 = drawable.getIntrinsicWidth();
            this.O0 = this.I0.getIntrinsicHeight();
        }
        if (G()) {
            T(this.I0, this.P0, this.O0, this.Q0);
        } else {
            J(this.Z0, this.r1, this.f1, this.l1);
        }
    }

    @Deprecated
    public void M(Drawable drawable) {
        this.I0 = drawable;
        L();
    }

    public void N(Drawable drawable) {
        this.l1 = drawable;
        L();
    }

    public void O(Drawable drawable) {
        this.Z0 = drawable;
        L();
    }

    public void P(Drawable drawable) {
        this.r1 = drawable;
        L();
    }

    public void Q(Drawable drawable) {
        this.f1 = drawable;
        L();
    }

    public final void R() {
        View view;
        if (!this.F1 || (view = ((a) this).F0) == null || ((TextView) view).getWidth() == 0) {
            return;
        }
        int compoundDrawablePadding = ((TextView) ((a) this).F0).getCompoundDrawablePadding();
        int i = this.Z0 != null ? compoundDrawablePadding + 0 : 0;
        if (this.r1 != null) {
            i += compoundDrawablePadding;
        }
        int i2 = this.f1 != null ? compoundDrawablePadding + 0 : 0;
        if (this.l1 != null) {
            i2 += compoundDrawablePadding;
        }
        int i3 = i2;
        int i5 = this.S0 + this.U0;
        int i6 = this.V0 + this.X0;
        int width = ((int) ((((TextView) ((a) this).F0).getWidth() - (this.K1 + this.L1)) - ((ib.c.a().c((TextView) ((a) this).F0, i5, this.K1, this.L1, i) + i5) + i))) / 2;
        if (width < 0) {
            width = 0;
        }
        int height = ((int) ((((TextView) ((a) this).F0).getHeight() - (this.M1 + this.N1)) - ((Math.max(ib.c.a().b((TextView) ((a) this).F0, i6, this.M1, this.N1, i3), Math.max(this.R0, this.T0)) + i6) + i3))) / 2;
        int i7 = height >= 0 ? height : 0;
        StringBuilder sb = new StringBuilder();
        sb.append(((TextView) ((a) this).F0).getWidth());
        sb.append(((TextView) ((a) this).F0).getHeight());
        sb.append(width);
        sb.append(this.K1);
        sb.append(i7);
        sb.append(this.M1);
        sb.append(width);
        sb.append(this.L1);
        sb.append(i7);
        sb.append(this.N1);
        String string = sb.toString();
        if (string.equals(this.P1)) {
            return;
        }
        this.P1 = string;
        ((TextView) ((a) this).F0).setPadding(this.K1 + width, this.M1 + i7, width + this.L1, i7 + this.N1);
    }

    public void S(boolean z) {
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        if (((TextView) ((a) this).F0).isEnabled()) {
            if (!z || (drawable = this.d1) == null) {
                drawable = this.a1;
            }
            this.Z0 = drawable;
            if (!z || (drawable2 = this.v1) == null) {
                drawable2 = this.s1;
            }
            this.r1 = drawable2;
            if (!z || (drawable3 = this.j1) == null) {
                drawable3 = this.g1;
            }
            this.f1 = drawable3;
            if (!z || (drawable4 = this.p1) == null) {
                drawable4 = this.m1;
            }
            this.l1 = drawable4;
            if (!z || (drawable5 = this.M0) == null) {
                drawable5 = this.J0;
            }
            this.I0 = drawable5;
            L();
        }
    }

    @Deprecated
    public final void T(Drawable drawable, int i, int i2, int i3) {
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
        if (a.k()) {
            TextView textView = (TextView) ((a) this).F0;
            Drawable drawable2 = i3 == 3 ? drawable : null;
            Drawable drawable3 = i3 == 2 ? drawable : null;
            Drawable drawable4 = i3 == 1 ? drawable : null;
            if (i3 != 4) {
                drawable = null;
            }
            textView.setCompoundDrawables(drawable2, drawable3, drawable4, drawable);
            return;
        }
        TextView textView2 = (TextView) ((a) this).F0;
        Drawable drawable5 = i3 == 1 ? drawable : null;
        Drawable drawable6 = i3 == 2 ? drawable : null;
        Drawable drawable7 = i3 == 3 ? drawable : null;
        if (i3 != 4) {
            drawable = null;
        }
        textView2.setCompoundDrawables(drawable5, drawable6, drawable7, drawable);
    }

    public final void U() {
        View view;
        int i;
        if (!this.F1 || (view = ((a) this).F0) == null || ((TextView) view).getWidth() == 0) {
            return;
        }
        int compoundDrawablePadding = ((TextView) ((a) this).F0).getCompoundDrawablePadding();
        int i2 = this.P0;
        int i3 = this.O0;
        int i5 = this.Q0;
        if (i5 == 1 || i5 == 3) {
            i3 = 0;
            i = 0;
        } else {
            i = compoundDrawablePadding;
        }
        if (i5 == 2 || i5 == 4) {
            compoundDrawablePadding = 0;
            i2 = 0;
        }
        int width = ((int) ((((TextView) ((a) this).F0).getWidth() - (this.K1 + this.L1)) - ((ib.c.a().c((TextView) ((a) this).F0, i2, this.K1, this.L1, compoundDrawablePadding) + i2) + compoundDrawablePadding))) / 2;
        if (width < 0) {
            width = 0;
        }
        int height = ((int) ((((TextView) ((a) this).F0).getHeight() - (this.M1 + this.N1)) - ((Math.max(ib.c.a().b((TextView) ((a) this).F0, i3, this.M1, this.N1, i), Math.max(this.R0, this.T0)) + i3) + i))) / 2;
        int i6 = height >= 0 ? height : 0;
        StringBuilder sb = new StringBuilder();
        sb.append(((TextView) ((a) this).F0).getWidth());
        sb.append(((TextView) ((a) this).F0).getHeight());
        sb.append(width);
        sb.append(this.K1);
        sb.append(i6);
        sb.append(this.M1);
        sb.append(width);
        sb.append(this.L1);
        sb.append(i6);
        sb.append(this.N1);
        String string = sb.toString();
        if (string.equals(this.O1)) {
            return;
        }
        this.O1 = string;
        ((TextView) ((a) this).F0).setPadding(this.K1 + width, this.M1 + i6, width + this.L1, i6 + this.N1);
    }

    public final void W() {
        if (TextUtils.isEmpty(this.E1)) {
            return;
        }
        ((TextView) ((a) this).F0).setTypeface(Typeface.createFromAsset(((a) this).o0.getAssets(), this.E1));
    }

    public c(Context context, TextView textView, AttributeSet attributeSet) {
        super(context, textView, attributeSet);
        this.I0 = null;
        this.Z0 = null;
        this.f1 = null;
        this.l1 = null;
        this.r1 = null;
        this.x1 = 0;
        this.y1 = 0;
        this.z1 = 0;
        this.A1 = 0;
        this.B1 = 0;
        this.D1 = new int[6][];
        this.F1 = false;
        this.G1 = false;
        this.H1 = false;
        this.I1 = false;
        this.J1 = false;
        h(context, attributeSet);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        super.onGlobalLayout();
        this.K1 = ((TextView) ((a) this).F0).getPaddingLeft();
        this.L1 = ((TextView) ((a) this).F0).getPaddingRight();
        this.M1 = ((TextView) ((a) this).F0).getPaddingTop();
        this.N1 = ((TextView) ((a) this).F0).getPaddingBottom();
    }

    public void y() {
        if (G()) {
            U();
        } else {
            R();
        }
    }

    public final Drawable z(Context context, TypedArray typedArray, @StyleableRes int i) {
        return typedArray.getDrawable(i);
    }
}
