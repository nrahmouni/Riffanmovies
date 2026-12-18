package com.luck.picture.lib.magical;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.transition.ChangeBounds;
import android.transition.ChangeImageTransform;
import android.transition.ChangeTransform;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import androidx.viewpager2.widget.ViewPager2;
import com.luck.picture.lib.config.PictureSelectionConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class MagicalView extends FrameLayout {
    public float a;
    public final long b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public final FrameLayout q;
    public final View r;
    public final f8.b s;
    public final boolean t;
    public int u;
    public int v;
    public f8.c w;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MagicalView magicalView = MagicalView.this;
            magicalView.H(fFloatValue, magicalView.d, MagicalView.this.j, MagicalView.this.c, MagicalView.this.m, MagicalView.this.f, MagicalView.this.k, MagicalView.this.e, MagicalView.this.l);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MagicalView.this.E();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TransitionManager.beginDelayedTransition((ViewGroup) MagicalView.this.q.getParent(), new TransitionSet().setDuration(250L).addTransition(new ChangeBounds()).addTransition(new ChangeTransform()).addTransition(new ChangeImageTransform()));
            MagicalView.this.w(true);
            MagicalView.this.q.setTranslationX(0.0f);
            MagicalView.this.q.setTranslationY(0.0f);
            MagicalView.this.s.d(MagicalView.this.f);
            MagicalView.this.s.a(MagicalView.this.e);
            MagicalView.this.s.c(MagicalView.this.d);
            MagicalView.this.s.b(MagicalView.this.c);
            MagicalView.this.y(true);
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (MagicalView.this.w != null) {
                MagicalView.this.w.c();
            }
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MagicalView.this.p = true;
            MagicalView.this.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MagicalView.this.r.setAlpha(MagicalView.this.a);
            if (MagicalView.this.w != null) {
                MagicalView.this.w.d(MagicalView.this.a);
            }
        }
    }

    public class f extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public f(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MagicalView.this.p = false;
            if (!this.a || MagicalView.this.w == null) {
                return;
            }
            MagicalView.this.w.c();
        }
    }

    public MagicalView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void D() {
        this.q.getLocationOnScreen(new int[2]);
        this.m = 0;
        int i = this.g;
        int i2 = this.h;
        float f2 = i / i2;
        int i3 = this.n;
        int i4 = this.o;
        if (f2 < i3 / i4) {
            this.k = i;
            int i5 = (int) (i * (i4 / i3));
            this.l = i5;
            this.j = (i2 - i5) / 2;
        } else {
            this.l = i2;
            int i6 = (int) (i2 * (i3 / i4));
            this.k = i6;
            this.j = 0;
            this.m = (i - i6) / 2;
        }
        this.s.d(this.f);
        this.s.a(this.e);
        this.s.b(this.c);
        this.s.c(this.d);
    }

    public final void E() {
        this.p = false;
        z();
        f8.c cVar = this.w;
        if (cVar != null) {
            cVar.b(this, false);
        }
    }

    public final void G(float f2, float f3, float f4, float f5) {
        I(true, 0.0f, 0.0f, f2, 0.0f, f3, 0.0f, f4, 0.0f, f5);
    }

    public final void H(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        I(false, f2, f3, f4, f5, f6, f7, f8, f9, f10);
    }

    public MagicalView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0.0f;
        this.b = 250L;
        this.p = false;
        this.t = PictureSelectionConfig.c().K;
        this.i = l8.e.d(getContext());
        getScreenSize();
        View view = new View(context);
        this.r = view;
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        view.setAlpha(this.a);
        addView(view);
        FrameLayout frameLayout = new FrameLayout(context);
        this.q = frameLayout;
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.s = new f8.b(frameLayout);
    }

    public void A(int i, int i2, boolean z) {
        int i3;
        int i4;
        if (this.t || (i3 = this.g) > (i4 = this.h)) {
            return;
        }
        if (((int) (i3 / (i / i2))) > i4) {
            this.h = this.i;
            if (z) {
                this.s.d(i3);
                this.s.a(this.h);
            }
        }
    }

    public void F(int i, int i2, int i3, int i4, int i5, int i6) {
        this.n = i5;
        this.o = i6;
        this.c = i;
        this.d = i2;
        this.f = i3;
        this.e = i4;
    }

    public final void I(boolean z, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        if (z) {
            this.s.d(f8);
            this.s.a(f10);
            this.s.b((int) f6);
            this.s.c((int) f4);
            return;
        }
        float f11 = (f6 - f5) * f2;
        float f12 = (f8 - f7) * f2;
        float f13 = (f10 - f9) * f2;
        this.s.d(f7 + f12);
        this.s.a(f9 + f13);
        this.s.b((int) (f5 + f11));
        this.s.c((int) (f3 + (f2 * (f4 - f3))));
    }

    public void J(boolean z) {
        float f2;
        if (z) {
            f2 = 1.0f;
            this.a = 1.0f;
        } else {
            f2 = 0.0f;
        }
        this.a = f2;
        this.r.setAlpha(f2);
        setVisibility(0);
        D();
        x(z);
    }

    public void K(int i, int i2, boolean z) {
        this.n = i;
        this.o = i2;
        this.c = 0;
        this.d = 0;
        this.f = 0;
        this.e = 0;
        setVisibility(0);
        D();
        G(this.j, this.m, this.k, this.l);
        if (z) {
            this.a = 1.0f;
            this.r.setAlpha(1.0f);
        } else {
            this.a = 0.0f;
            this.r.setAlpha(0.0f);
            this.q.setAlpha(0.0f);
            this.q.animate().alpha(1.0f).setDuration(250L).start();
            this.r.animate().alpha(1.0f).setDuration(250L).start();
        }
        E();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004d */
    /* JADX WARN: Code duplicated, block: B:21:0x004f */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View childAt = this.q.getChildAt(0);
        ViewPager2 viewPager2 = childAt instanceof ViewPager2 ? (ViewPager2) childAt : null;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.u = (int) motionEvent.getX();
            this.v = (int) motionEvent.getY();
            if (viewPager2 != null) {
                viewPager2.setUserInputEnabled(true);
            }
        } else if (action == 1) {
            if (viewPager2 != null) {
                viewPager2.setUserInputEnabled(true);
            }
        } else if (action == 2) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (Math.abs(x - this.u) > Math.abs(y - this.v)) {
                if (viewPager2 != null) {
                    viewPager2.setUserInputEnabled(true);
                }
            } else if (viewPager2 != null) {
                viewPager2.setUserInputEnabled(canScrollVertically(this.v - y));
            }
        } else if (action == 3) {
            if (viewPager2 != null) {
                viewPager2.setUserInputEnabled(true);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setBackgroundAlpha(float f2) {
        this.a = f2;
        this.r.setAlpha(f2);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.r.setBackgroundColor(i);
    }

    public void setMagicalContent(View view) {
        this.q.addView(view);
    }

    public void setOnMojitoViewCallback(f8.c cVar) {
        this.w = cVar;
    }

    public void t() {
        if (this.p) {
            return;
        }
        if (this.f == 0 || this.e == 0) {
            v();
            return;
        }
        f8.c cVar = this.w;
        if (cVar != null) {
            cVar.e();
        }
        w(false);
        u();
    }

    @RequiresApi(api = 21)
    public final void u() {
        this.q.post(new c());
    }

    public final void v() {
        this.q.animate().alpha(0.0f).setDuration(250L).setListener(new d()).start();
        this.r.animate().alpha(0.0f).setDuration(250L).start();
    }

    public final void w(boolean z) {
        if (z) {
            this.w.a(true);
        }
    }

    public final void x(boolean z) {
        Interpolator interpolatorA;
        if (z) {
            this.a = 1.0f;
            this.r.setAlpha(1.0f);
            G(this.j, this.m, this.k, this.l);
            E();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a());
        valueAnimatorOfFloat.addListener(new b());
        w7.d dVar = PictureSelectionConfig.l1;
        if (dVar != null && (interpolatorA = dVar.a()) != null) {
            valueAnimatorOfFloat.setInterpolator(interpolatorA);
        }
        valueAnimatorOfFloat.setDuration(250L).start();
        y(false);
    }

    public final void y(boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.a, z ? 0.0f : 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new e());
        valueAnimatorOfFloat.addListener(new f(z));
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.start();
    }

    public final void z() {
        int i = this.h;
        this.l = i;
        this.k = this.g;
        this.j = 0;
        this.s.a(i);
        this.s.d(this.g);
        this.s.c(0);
        this.s.b(0);
    }

    private void getScreenSize() {
        this.g = l8.e.e(getContext());
        if (this.t) {
            this.h = l8.e.d(getContext());
        } else {
            this.h = l8.e.g(getContext());
        }
    }

    public void B() {
        getScreenSize();
        J(true);
    }

    public void C(int i, int i2, boolean z) {
        getScreenSize();
        K(i, i2, z);
    }
}
