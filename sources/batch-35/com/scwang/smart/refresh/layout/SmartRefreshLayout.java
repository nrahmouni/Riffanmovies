package com.scwang.smart.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.kernel.R;
import com.scwang.smart.refresh.layout.kernel.R$styleable;
import com.vungle.ads.internal.load.MraidJsLoader;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@SuppressLint({"RestrictedApi"})
public class SmartRefreshLayout extends ViewGroup implements lb.f, NestedScrollingParent {
    public static nb.b O0;
    public static nb.c P0;
    public static nb.d Q0;
    public static ViewGroup.MarginLayoutParams R0 = new ViewGroup.MarginLayoutParams(-1, -1);
    public int[] A;
    public lb.e A0;
    public boolean B;
    public RefreshState B0;
    public boolean C;
    public RefreshState C0;
    public boolean D;
    public long D0;
    public boolean E;
    public int E0;
    public boolean F;
    public int F0;
    public boolean G;
    public boolean G0;
    public boolean H;
    public boolean H0;
    public boolean I;
    public boolean I0;
    public boolean J;
    public boolean J0;
    public boolean K;
    public boolean K0;
    public boolean L;
    public MotionEvent L0;
    public boolean M;
    public Runnable M0;
    public boolean N;
    public ValueAnimator N0;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int a;
    public boolean a0;
    public int b;
    public nb.g b0;
    public int c;
    public nb.e c0;
    public int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public nb.f f0d0;
    public int e;
    public nb.i e0;
    public int f;
    public int f0;
    public int g;
    public boolean g0;
    public float h;
    public int[] h0;
    public float i;
    public NestedScrollingChildHelper i0;
    public float j;
    public NestedScrollingParentHelper j0;
    public float k;
    public int k0;
    public float l;
    public mb.a l0;
    public char m;
    public int m0;
    public boolean n;
    public mb.a n0;
    public boolean o;
    public int o0;
    public boolean p;
    public int p0;
    public int q;
    public float q0;
    public int r;
    public float r0;
    public int s;
    public float s0;
    public int t;
    public float t0;
    public int u;
    public float u0;
    public int v;
    public lb.a v0;
    public int w;
    public lb.a w0;
    public Scroller x;
    public lb.b x0;
    public VelocityTracker y;
    public Paint y0;
    public Interpolator z;
    public Handler z0;

    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public b(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.a);
            }
        }
    }

    public class c extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public c(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.D0 = System.currentTimeMillis();
                SmartRefreshLayout.this.D(RefreshState.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                nb.g gVar = smartRefreshLayout.b0;
                if (gVar != null) {
                    if (this.a) {
                        gVar.c(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.f0d0 == null) {
                    smartRefreshLayout.t(3000);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                lb.a aVar = smartRefreshLayout2.v0;
                if (aVar != null) {
                    float f = smartRefreshLayout2.q0;
                    if (f < 10.0f) {
                        f *= smartRefreshLayout2.k0;
                    }
                    aVar.o(smartRefreshLayout2, smartRefreshLayout2.k0, (int) f);
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                nb.f fVar = smartRefreshLayout3.f0d0;
                if (fVar == null || !(smartRefreshLayout3.v0 instanceof lb.d)) {
                    return;
                }
                if (this.a) {
                    fVar.c(smartRefreshLayout3);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                float f2 = smartRefreshLayout4.q0;
                if (f2 < 10.0f) {
                    f2 *= smartRefreshLayout4.k0;
                }
                smartRefreshLayout4.f0d0.f((lb.d) smartRefreshLayout4.v0, smartRefreshLayout4.k0, (int) f2);
            }
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            RefreshState refreshState;
            RefreshState refreshState2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.N0 = null;
                if (smartRefreshLayout.b == 0 && (refreshState = smartRefreshLayout.B0) != (refreshState2 = RefreshState.None) && !refreshState.isOpening && !refreshState.isDragging) {
                    smartRefreshLayout.D(refreshState2);
                    return;
                }
                RefreshState refreshState3 = smartRefreshLayout.B0;
                if (refreshState3 != smartRefreshLayout.C0) {
                    smartRefreshLayout.setViceState(refreshState3);
                }
            }
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.A0.f(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            nb.e eVar = smartRefreshLayout.c0;
            if (eVar != null) {
                eVar.b(smartRefreshLayout);
            } else if (smartRefreshLayout.f0d0 == null) {
                smartRefreshLayout.o(2000);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            nb.f fVar = smartRefreshLayout2.f0d0;
            if (fVar != null) {
                fVar.b(smartRefreshLayout2);
            }
        }
    }

    public class g implements Runnable {
        public int a = 0;
        public final /* synthetic */ int b;
        public final /* synthetic */ Boolean c;
        public final /* synthetic */ boolean d;

        public g(int i, Boolean bool, boolean z) {
            this.b = i;
            this.c = bool;
            this.d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.a;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout.B0;
                RefreshState refreshState2 = RefreshState.None;
                if (refreshState == refreshState2 && smartRefreshLayout.C0 == RefreshState.Refreshing) {
                    smartRefreshLayout.C0 = refreshState2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.N0;
                    if (valueAnimator != null && refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.N0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.N0 = null;
                        if (smartRefreshLayout2.A0.b(0) == null) {
                            SmartRefreshLayout.this.D(refreshState2);
                        } else {
                            SmartRefreshLayout.this.D(RefreshState.PullDownCanceled);
                        }
                    } else if (refreshState == RefreshState.Refreshing && smartRefreshLayout.v0 != null && smartRefreshLayout.x0 != null) {
                        this.a = i + 1;
                        smartRefreshLayout.z0.postDelayed(this, this.b);
                        SmartRefreshLayout.this.D(RefreshState.RefreshFinish);
                        if (this.c == Boolean.FALSE) {
                            SmartRefreshLayout.this.J(false);
                        }
                    }
                }
                if (this.c == Boolean.TRUE) {
                    SmartRefreshLayout.this.J(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int iC = smartRefreshLayout3.v0.c(smartRefreshLayout3, this.d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            nb.f fVar = smartRefreshLayout4.f0d0;
            if (fVar != null) {
                lb.a aVar = smartRefreshLayout4.v0;
                if (aVar instanceof lb.d) {
                    fVar.n((lb.d) aVar, this.d);
                }
            }
            if (iC < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                if (smartRefreshLayout5.n || smartRefreshLayout5.g0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.n) {
                        float f = smartRefreshLayout6.k;
                        smartRefreshLayout6.i = f;
                        smartRefreshLayout6.d = 0;
                        smartRefreshLayout6.n = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout6.j, (f + smartRefreshLayout6.b) - (smartRefreshLayout6.a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout7.j, smartRefreshLayout7.k + smartRefreshLayout7.b, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.g0) {
                        smartRefreshLayout8.f0 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout8.j, smartRefreshLayout8.k, 0));
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        smartRefreshLayout9.g0 = false;
                        smartRefreshLayout9.d = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout10.b;
                if (i2 <= 0) {
                    if (i2 < 0) {
                        smartRefreshLayout10.i(0, iC, smartRefreshLayout10.z, smartRefreshLayout10.f);
                        return;
                    } else {
                        smartRefreshLayout10.A0.f(0, false);
                        SmartRefreshLayout.this.A0.g(RefreshState.None);
                        return;
                    }
                }
                ValueAnimator valueAnimatorI = smartRefreshLayout10.i(0, iC, smartRefreshLayout10.z, smartRefreshLayout10.f);
                SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerC = smartRefreshLayout11.O ? smartRefreshLayout11.x0.c(smartRefreshLayout11.b) : null;
                if (valueAnimatorI == null || animatorUpdateListenerC == null) {
                    return;
                }
                valueAnimatorI.addUpdateListener(animatorUpdateListenerC);
            }
        }
    }

    public class h implements Runnable {
        public int a = 0;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ boolean d;

        public class a implements Runnable {
            public final /* synthetic */ int a;

            /* JADX INFO: renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a, reason: collision with other inner class name */
            public class C0013a extends AnimatorListenerAdapter {
                public C0013a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        h hVar = h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.J0 = false;
                        if (hVar.c) {
                            smartRefreshLayout.J(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.B0 == RefreshState.LoadFinish) {
                            smartRefreshLayout2.D(RefreshState.None);
                        }
                    }
                }
            }

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListenerC;
                ValueAnimator valueAnimatorB;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.N || this.a >= 0) {
                    animatorUpdateListenerC = null;
                } else {
                    animatorUpdateListenerC = smartRefreshLayout.x0.c(smartRefreshLayout.b);
                    if (animatorUpdateListenerC != null) {
                        animatorUpdateListenerC.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C0013a c0013a = new C0013a();
                h hVar = h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.b;
                if (i > 0) {
                    valueAnimatorB = smartRefreshLayout2.A0.b(0);
                } else {
                    if (animatorUpdateListenerC != null || i == 0) {
                        ValueAnimator valueAnimator = smartRefreshLayout2.N0;
                        if (valueAnimator != null) {
                            valueAnimator.setDuration(0L);
                            SmartRefreshLayout.this.N0.cancel();
                            SmartRefreshLayout.this.N0 = null;
                        }
                        SmartRefreshLayout.this.A0.f(0, false);
                        SmartRefreshLayout.this.A0.g(RefreshState.None);
                    } else if (hVar.c && smartRefreshLayout2.H) {
                        int i2 = smartRefreshLayout2.m0;
                        if (i >= (-i2)) {
                            smartRefreshLayout2.D(RefreshState.None);
                        } else {
                            valueAnimatorB = smartRefreshLayout2.A0.b(-i2);
                        }
                    } else {
                        valueAnimatorB = smartRefreshLayout2.A0.b(0);
                    }
                    valueAnimatorB = null;
                }
                if (valueAnimatorB != null) {
                    valueAnimatorB.addListener(c0013a);
                } else {
                    c0013a.onAnimationEnd(null);
                }
            }
        }

        public h(int i, boolean z, boolean z2) {
            this.b = i;
            this.c = z;
            this.d = z2;
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00b3 */
        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            int i = this.a;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout.B0;
                RefreshState refreshState2 = RefreshState.None;
                if (refreshState == refreshState2 && smartRefreshLayout.C0 == RefreshState.Loading) {
                    smartRefreshLayout.C0 = refreshState2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.N0;
                    if (valueAnimator != null && ((refreshState.isDragging || refreshState == RefreshState.LoadReleased) && refreshState.isFooter)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.N0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.N0 = null;
                        if (smartRefreshLayout2.A0.b(0) == null) {
                            SmartRefreshLayout.this.D(refreshState2);
                        } else {
                            SmartRefreshLayout.this.D(RefreshState.PullUpCanceled);
                        }
                    } else if (refreshState == RefreshState.Loading && smartRefreshLayout.w0 != null && smartRefreshLayout.x0 != null) {
                        this.a = i + 1;
                        smartRefreshLayout.z0.postDelayed(this, this.b);
                        SmartRefreshLayout.this.D(RefreshState.LoadFinish);
                        return;
                    }
                }
                if (this.c) {
                    SmartRefreshLayout.this.J(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int iC = smartRefreshLayout3.w0.c(smartRefreshLayout3, this.d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            nb.f fVar = smartRefreshLayout4.f0d0;
            if (fVar != null) {
                lb.a aVar = smartRefreshLayout4.w0;
                if (aVar instanceof lb.c) {
                    fVar.h((lb.c) aVar, this.d);
                }
            }
            if (iC < Integer.MAX_VALUE) {
                if (this.c) {
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    z = smartRefreshLayout5.H && smartRefreshLayout5.b < 0 && smartRefreshLayout5.x0.f();
                }
                SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout6.b;
                int iMax = i2 - (z ? Math.max(i2, -smartRefreshLayout6.m0) : 0);
                SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                if (smartRefreshLayout7.n || smartRefreshLayout7.g0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.n) {
                        float f = smartRefreshLayout8.k;
                        smartRefreshLayout8.i = f;
                        smartRefreshLayout8.d = smartRefreshLayout8.b - iMax;
                        smartRefreshLayout8.n = false;
                        float f2 = smartRefreshLayout8.G ? iMax : 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 0, smartRefreshLayout8.j, f + f2 + (smartRefreshLayout8.a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 2, smartRefreshLayout9.j, smartRefreshLayout9.k + f2, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                    if (smartRefreshLayout10.g0) {
                        smartRefreshLayout10.f0 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(jCurrentTimeMillis, jCurrentTimeMillis, 1, smartRefreshLayout10.j, smartRefreshLayout10.k, 0));
                        SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                        smartRefreshLayout11.g0 = false;
                        smartRefreshLayout11.d = 0;
                    }
                }
                SmartRefreshLayout.this.z0.postDelayed(new a(iMax), SmartRefreshLayout.this.b < 0 ? iC : 0L);
            }
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ float a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (smartRefreshLayout.N0 == null || smartRefreshLayout.v0 == null) {
                    return;
                }
                smartRefreshLayout.A0.f(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
            }
        }

        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    smartRefreshLayout.N0 = null;
                    if (smartRefreshLayout.v0 == null) {
                        smartRefreshLayout.A0.g(RefreshState.None);
                        return;
                    }
                    RefreshState refreshState = smartRefreshLayout.B0;
                    RefreshState refreshState2 = RefreshState.ReleaseToRefresh;
                    if (refreshState != refreshState2) {
                        smartRefreshLayout.A0.g(refreshState2);
                    }
                    i iVar = i.this;
                    SmartRefreshLayout.this.setStateRefreshing(!iVar.c);
                }
            }
        }

        public i(float f, int i, boolean z) {
            this.a = f;
            this.b = i;
            this.c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.C0 != RefreshState.Refreshing) {
                return;
            }
            ValueAnimator valueAnimator = smartRefreshLayout.N0;
            if (valueAnimator != null) {
                valueAnimator.setDuration(0L);
                SmartRefreshLayout.this.N0.cancel();
                SmartRefreshLayout.this.N0 = null;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            smartRefreshLayout2.j = smartRefreshLayout2.getMeasuredWidth() / 2.0f;
            SmartRefreshLayout.this.A0.g(RefreshState.PullDownToRefresh);
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int i = smartRefreshLayout3.k0;
            float f = i == 0 ? smartRefreshLayout3.s0 : i;
            float f2 = this.a;
            if (f2 < 10.0f) {
                f2 *= f;
            }
            smartRefreshLayout3.N0 = ValueAnimator.ofInt(smartRefreshLayout3.b, (int) f2);
            SmartRefreshLayout.this.N0.setDuration(this.b);
            SmartRefreshLayout.this.N0.setInterpolator(new pb.b(pb.b.b));
            SmartRefreshLayout.this.N0.addUpdateListener(new a());
            SmartRefreshLayout.this.N0.addListener(new b());
            SmartRefreshLayout.this.N0.start();
        }
    }

    public class j implements Runnable {
        public int c;
        public float f;
        public int a = 0;
        public int b = 10;
        public float e = 0.0f;
        public long d = AnimationUtils.currentAnimationTimeMillis();

        public j(float f, int i) {
            this.f = f;
            this.c = i;
            SmartRefreshLayout.this.z0.postDelayed(this, this.b);
            if (f > 0.0f) {
                SmartRefreshLayout.this.A0.g(RefreshState.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.A0.g(RefreshState.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.M0 != this || smartRefreshLayout.B0.isFinishing) {
                return;
            }
            if (Math.abs(smartRefreshLayout.b) < Math.abs(this.c)) {
                double d = this.f;
                int i = this.a + 1;
                this.a = i;
                this.f = (float) (d * Math.pow(0.949999988079071d, i * 2));
            } else if (this.c != 0) {
                double d3 = this.f;
                int i2 = this.a + 1;
                this.a = i2;
                this.f = (float) (d3 * Math.pow(0.44999998807907104d, i2 * 2));
            } else {
                double d4 = this.f;
                int i3 = this.a + 1;
                this.a = i3;
                this.f = (float) (d4 * Math.pow(0.8500000238418579d, i3 * 2));
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.f * (((jCurrentAnimationTimeMillis - this.d) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.d = jCurrentAnimationTimeMillis;
                float f2 = this.e + f;
                this.e = f2;
                SmartRefreshLayout.this.C(f2);
                SmartRefreshLayout.this.z0.postDelayed(this, this.b);
                return;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            RefreshState refreshState = smartRefreshLayout2.C0;
            boolean z = refreshState.isDragging;
            if (z && refreshState.isHeader) {
                smartRefreshLayout2.A0.g(RefreshState.PullDownCanceled);
            } else if (z && refreshState.isFooter) {
                smartRefreshLayout2.A0.g(RefreshState.PullUpCanceled);
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            smartRefreshLayout3.M0 = null;
            if (Math.abs(smartRefreshLayout3.b) >= Math.abs(this.c)) {
                int iMin = Math.min(Math.max((int) pb.b.i(Math.abs(SmartRefreshLayout.this.b - this.c)), 30), 100) * 10;
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.i(this.c, 0, smartRefreshLayout4.z, iMin);
            }
        }
    }

    public class k implements Runnable {
        public int a;
        public float d;
        public int b = 0;
        public int c = 10;
        public float e = 0.98f;
        public long f = 0L;
        public long g = AnimationUtils.currentAnimationTimeMillis();

        public k(float f) {
            this.d = f;
            this.a = SmartRefreshLayout.this.b;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x004b */
        /* JADX WARN: Code duplicated, block: B:33:0x0059 */
        /* JADX WARN: Code duplicated, block: B:36:0x0065 */
        /* JADX WARN: Code duplicated, block: B:40:0x0093 */
        /* JADX WARN: Code duplicated, block: B:48:0x00a3 */
        /* JADX WARN: Code duplicated, block: B:52:0x008b */
        public Runnable a() {
            SmartRefreshLayout smartRefreshLayout;
            int i;
            int i2;
            float fPow;
            int i3;
            float f;
            RefreshState refreshState;
            RefreshState refreshState2;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            RefreshState refreshState3 = smartRefreshLayout2.B0;
            if (refreshState3.isFinishing) {
                return null;
            }
            if (smartRefreshLayout2.b != 0) {
                if (refreshState3.isOpening || (smartRefreshLayout2.T && smartRefreshLayout2.H && smartRefreshLayout2.U && smartRefreshLayout2.y(smartRefreshLayout2.C))) {
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.B0 == RefreshState.Loading || (smartRefreshLayout3.T && smartRefreshLayout3.H && smartRefreshLayout3.U && smartRefreshLayout3.y(smartRefreshLayout3.C))) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        if (smartRefreshLayout4.b >= (-smartRefreshLayout4.m0)) {
                            smartRefreshLayout = SmartRefreshLayout.this;
                            if (smartRefreshLayout.B0 == RefreshState.Refreshing && smartRefreshLayout.b > smartRefreshLayout.k0) {
                                i = 0;
                                i2 = SmartRefreshLayout.this.b;
                                fPow = this.d;
                                i3 = i2;
                                while (i2 * i3 > 0) {
                                    i++;
                                    fPow = (float) (((double) fPow) * Math.pow(this.e, (this.c * i) / 10.0f));
                                    f = ((this.c * 1.0f) / 1000.0f) * fPow;
                                    if (Math.abs(f) < 1.0f) {
                                        SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                                        refreshState = smartRefreshLayout5.B0;
                                        if (!refreshState.isOpening && ((refreshState != (refreshState2 = RefreshState.Refreshing) || i3 <= smartRefreshLayout5.k0) && (refreshState == refreshState2 || i3 >= (-smartRefreshLayout5.m0)))) {
                                            break;
                                            break;
                                        }
                                        return null;
                                    }
                                    i3 = (int) (i3 + f);
                                }
                            }
                        } else {
                            i = 0;
                            i2 = SmartRefreshLayout.this.b;
                            fPow = this.d;
                            i3 = i2;
                            while (i2 * i3 > 0) {
                                i++;
                                fPow = (float) (((double) fPow) * Math.pow(this.e, (this.c * i) / 10.0f));
                                f = ((this.c * 1.0f) / 1000.0f) * fPow;
                                if (Math.abs(f) < 1.0f) {
                                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                                    refreshState = smartRefreshLayout6.B0;
                                    if (!refreshState.isOpening) {
                                    }
                                    return null;
                                }
                                i3 = (int) (i3 + f);
                            }
                        }
                    } else {
                        smartRefreshLayout = SmartRefreshLayout.this;
                        if (smartRefreshLayout.B0 == RefreshState.Refreshing) {
                            i = 0;
                            i2 = SmartRefreshLayout.this.b;
                            fPow = this.d;
                            i3 = i2;
                            while (i2 * i3 > 0) {
                                i++;
                                fPow = (float) (((double) fPow) * Math.pow(this.e, (this.c * i) / 10.0f));
                                f = ((this.c * 1.0f) / 1000.0f) * fPow;
                                if (Math.abs(f) < 1.0f) {
                                    SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                                    refreshState = smartRefreshLayout7.B0;
                                    if (!refreshState.isOpening) {
                                    }
                                    return null;
                                }
                                i3 = (int) (i3 + f);
                            }
                        }
                    }
                } else {
                    i = 0;
                    i2 = SmartRefreshLayout.this.b;
                    fPow = this.d;
                    i3 = i2;
                    while (i2 * i3 > 0) {
                        i++;
                        fPow = (float) (((double) fPow) * Math.pow(this.e, (this.c * i) / 10.0f));
                        f = ((this.c * 1.0f) / 1000.0f) * fPow;
                        if (Math.abs(f) < 1.0f) {
                            SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                            refreshState = smartRefreshLayout8.B0;
                            if (!refreshState.isOpening) {
                            }
                            return null;
                        }
                        i3 = (int) (i3 + f);
                    }
                }
            }
            this.f = AnimationUtils.currentAnimationTimeMillis();
            SmartRefreshLayout.this.z0.postDelayed(this, this.c);
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.M0 != this || smartRefreshLayout.B0.isFinishing) {
                return;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = jCurrentAnimationTimeMillis - this.g;
            float fPow = (float) (((double) this.d) * Math.pow(this.e, (jCurrentAnimationTimeMillis - this.f) / (1000.0f / this.c)));
            this.d = fPow;
            float f = fPow * ((j * 1.0f) / 1000.0f);
            if (Math.abs(f) <= 1.0f) {
                SmartRefreshLayout.this.M0 = null;
                return;
            }
            this.g = jCurrentAnimationTimeMillis;
            int i = (int) (this.a + f);
            this.a = i;
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            if (smartRefreshLayout2.b * i > 0) {
                smartRefreshLayout2.A0.f(i, true);
                SmartRefreshLayout.this.z0.postDelayed(this, this.c);
                return;
            }
            smartRefreshLayout2.M0 = null;
            smartRefreshLayout2.A0.f(0, true);
            pb.b.d(SmartRefreshLayout.this.x0.h(), (int) (-this.d));
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            if (!smartRefreshLayout3.J0 || f <= 0.0f) {
                return;
            }
            smartRefreshLayout3.J0 = false;
        }
    }

    public class l implements lb.e {
        public l() {
        }

        public lb.e a(@NonNull lb.a aVar) {
            if (aVar.equals(SmartRefreshLayout.this.v0)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                mb.a aVar2 = smartRefreshLayout.l0;
                if (aVar2.b) {
                    smartRefreshLayout.l0 = aVar2.c();
                }
            } else if (aVar.equals(SmartRefreshLayout.this.w0)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                mb.a aVar3 = smartRefreshLayout2.n0;
                if (aVar3.b) {
                    smartRefreshLayout2.n0 = aVar3.c();
                }
            }
            return this;
        }

        public ValueAnimator b(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.i(i, 0, smartRefreshLayout.z, smartRefreshLayout.f);
        }

        @NonNull
        public lb.f c() {
            return SmartRefreshLayout.this;
        }

        public lb.e d() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.B0 == RefreshState.TwoLevel) {
                smartRefreshLayout.A0.g(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.b == 0) {
                    f(0, false);
                    SmartRefreshLayout.this.D(RefreshState.None);
                } else {
                    b(0).setDuration(SmartRefreshLayout.this.e);
                }
            }
            return this;
        }

        public lb.e e(@NonNull lb.a aVar, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.y0 == null && i != 0) {
                smartRefreshLayout.y0 = new Paint();
            }
            if (aVar.equals(SmartRefreshLayout.this.v0)) {
                SmartRefreshLayout.this.E0 = i;
            } else if (aVar.equals(SmartRefreshLayout.this.w0)) {
                SmartRefreshLayout.this.F0 = i;
            }
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:50:0x009f */
        public lb.e f(int i, boolean z) {
            int i2;
            nb.f fVar;
            nb.f fVar2;
            int i3;
            boolean z2;
            lb.a aVar;
            lb.a aVar2;
            lb.a aVar3;
            lb.a aVar4;
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.b == i && (((aVar3 = smartRefreshLayout.v0) == null || !aVar3.e()) && ((aVar4 = SmartRefreshLayout.this.w0) == null || !aVar4.e()))) {
                return this;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            int i4 = smartRefreshLayout2.b;
            smartRefreshLayout2.b = i;
            if (z) {
                RefreshState refreshState = smartRefreshLayout2.C0;
                if (refreshState.isDragging || refreshState.isOpening) {
                    float f = i;
                    float f2 = smartRefreshLayout2.s0;
                    if (f2 < 10.0f) {
                        f2 *= smartRefreshLayout2.k0;
                    }
                    if (f <= f2) {
                        float f3 = -i;
                        float f4 = smartRefreshLayout2.t0;
                        if (f4 < 10.0f) {
                            f4 *= smartRefreshLayout2.m0;
                        }
                        if (f3 > f4 && !smartRefreshLayout2.T) {
                            smartRefreshLayout2.A0.g(RefreshState.ReleaseToLoad);
                        } else if (i < 0 && !smartRefreshLayout2.T) {
                            smartRefreshLayout2.A0.g(RefreshState.PullUpToLoad);
                        } else if (i > 0) {
                            smartRefreshLayout2.A0.g(RefreshState.PullDownToRefresh);
                        }
                    } else if (smartRefreshLayout2.B0 != RefreshState.ReleaseToTwoLevel) {
                        smartRefreshLayout2.A0.g(RefreshState.ReleaseToRefresh);
                    }
                }
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            if (smartRefreshLayout3.x0 != null) {
                if (i < 0) {
                    i3 = 0;
                    z2 = false;
                } else {
                    if (smartRefreshLayout3.z(smartRefreshLayout3.F, smartRefreshLayout3.v0)) {
                        i3 = i;
                    } else if (i4 < 0) {
                        i3 = 0;
                    } else {
                        i3 = 0;
                        z2 = false;
                    }
                    z2 = true;
                }
                if (i <= 0) {
                    SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                    if (smartRefreshLayout4.z(smartRefreshLayout4.G, smartRefreshLayout4.w0)) {
                        i3 = i;
                    } else if (i4 > 0) {
                        i3 = 0;
                    }
                    z2 = true;
                }
                if (z2) {
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    smartRefreshLayout5.x0.d(i3, smartRefreshLayout5.s, smartRefreshLayout5.t);
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.T && smartRefreshLayout6.U && smartRefreshLayout6.H) {
                        lb.a aVar5 = smartRefreshLayout6.w0;
                        if ((aVar5 instanceof lb.c) && aVar5.getSpinnerStyle() == mb.b.d) {
                            SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                            if (smartRefreshLayout7.y(smartRefreshLayout7.C)) {
                                SmartRefreshLayout.this.w0.getView().setTranslationY(Math.max(0, i3));
                            }
                        }
                    }
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    boolean z3 = (smartRefreshLayout8.D && (aVar2 = smartRefreshLayout8.v0) != null && aVar2.getSpinnerStyle() == mb.b.f) || SmartRefreshLayout.this.E0 != 0;
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    boolean z4 = (smartRefreshLayout9.E && (aVar = smartRefreshLayout9.w0) != null && aVar.getSpinnerStyle() == mb.b.f) || SmartRefreshLayout.this.F0 != 0;
                    if ((z3 && (i3 >= 0 || i4 > 0)) || (z4 && (i3 <= 0 || i4 < 0))) {
                        smartRefreshLayout2.invalidate();
                    }
                }
            }
            if ((i >= 0 || i4 > 0) && SmartRefreshLayout.this.v0 != null) {
                int iMax = Math.max(i, 0);
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                int i5 = smartRefreshLayout10.k0;
                float f5 = smartRefreshLayout10.q0;
                if (f5 < 10.0f) {
                    f5 *= i5;
                }
                int i6 = (int) f5;
                float f6 = iMax * 1.0f;
                float f7 = smartRefreshLayout10.s0;
                if (f7 < 10.0f) {
                    f7 *= i5;
                }
                float f8 = f6 / f7;
                if (smartRefreshLayout10.y(smartRefreshLayout10.B) || (SmartRefreshLayout.this.B0 == RefreshState.RefreshFinish && !z)) {
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (i4 != smartRefreshLayout11.b) {
                        if (smartRefreshLayout11.v0.getSpinnerStyle() == mb.b.d) {
                            SmartRefreshLayout.this.v0.getView().setTranslationY(SmartRefreshLayout.this.b);
                            SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                            if (smartRefreshLayout12.E0 != 0 && smartRefreshLayout12.y0 != null && !smartRefreshLayout12.z(smartRefreshLayout12.F, smartRefreshLayout12.v0)) {
                                smartRefreshLayout2.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.v0.getSpinnerStyle().c) {
                            View view = SmartRefreshLayout.this.v0.getView();
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : SmartRefreshLayout.R0;
                            view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((SmartRefreshLayout.this.b - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                            int i7 = marginLayoutParams.leftMargin;
                            int i8 = marginLayoutParams.topMargin + SmartRefreshLayout.this.o0;
                            view.layout(i7, i8, view.getMeasuredWidth() + i7, view.getMeasuredHeight() + i8);
                        }
                        i2 = i6;
                        SmartRefreshLayout.this.v0.p(z, f8, iMax, i5, i2);
                    } else {
                        i2 = i6;
                    }
                    if (z && SmartRefreshLayout.this.v0.e()) {
                        int i9 = (int) SmartRefreshLayout.this.j;
                        int width = smartRefreshLayout2.getWidth();
                        SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                        smartRefreshLayout13.v0.d(smartRefreshLayout13.j / (width == 0 ? 1 : width), i9, width);
                    }
                } else {
                    i2 = i6;
                    i5 = i5;
                }
                SmartRefreshLayout smartRefreshLayout14 = SmartRefreshLayout.this;
                if (i4 != smartRefreshLayout14.b && (fVar = smartRefreshLayout14.f0d0) != null) {
                    lb.a aVar6 = smartRefreshLayout14.v0;
                    if (aVar6 instanceof lb.d) {
                        fVar.a((lb.d) aVar6, z, f8, iMax, i5, i2);
                    }
                }
            }
            if ((i <= 0 || i4 < 0) && SmartRefreshLayout.this.w0 != null) {
                int i10 = -Math.min(i, 0);
                SmartRefreshLayout smartRefreshLayout15 = SmartRefreshLayout.this;
                int i11 = smartRefreshLayout15.m0;
                float f9 = smartRefreshLayout15.r0;
                if (f9 < 10.0f) {
                    f9 *= i11;
                }
                int i12 = (int) f9;
                float f10 = i10 * 1.0f;
                float f11 = smartRefreshLayout15.t0;
                if (f11 < 10.0f) {
                    f11 *= i11;
                }
                float f12 = f10 / f11;
                if (smartRefreshLayout15.y(smartRefreshLayout15.C) || (SmartRefreshLayout.this.B0 == RefreshState.LoadFinish && !z)) {
                    SmartRefreshLayout smartRefreshLayout16 = SmartRefreshLayout.this;
                    if (i4 != smartRefreshLayout16.b) {
                        if (smartRefreshLayout16.w0.getSpinnerStyle() == mb.b.d) {
                            SmartRefreshLayout.this.w0.getView().setTranslationY(SmartRefreshLayout.this.b);
                            SmartRefreshLayout smartRefreshLayout17 = SmartRefreshLayout.this;
                            if (smartRefreshLayout17.F0 != 0 && smartRefreshLayout17.y0 != null && !smartRefreshLayout17.z(smartRefreshLayout17.G, smartRefreshLayout17.w0)) {
                                smartRefreshLayout2.invalidate();
                            }
                        } else if (SmartRefreshLayout.this.w0.getSpinnerStyle().c) {
                            View view2 = SmartRefreshLayout.this.w0.getView();
                            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : SmartRefreshLayout.R0;
                            view2.measure(View.MeasureSpec.makeMeasureSpec(view2.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(((-SmartRefreshLayout.this.b) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0), 1073741824));
                            int i13 = marginLayoutParams2.leftMargin;
                            int measuredHeight = (marginLayoutParams2.topMargin + smartRefreshLayout2.getMeasuredHeight()) - SmartRefreshLayout.this.p0;
                            view2.layout(i13, measuredHeight - view2.getMeasuredHeight(), view2.getMeasuredWidth() + i13, measuredHeight);
                        }
                        SmartRefreshLayout.this.w0.p(z, f12, i10, i11, i12);
                    }
                    if (z && SmartRefreshLayout.this.w0.e()) {
                        int i14 = (int) SmartRefreshLayout.this.j;
                        int width2 = smartRefreshLayout2.getWidth();
                        SmartRefreshLayout smartRefreshLayout18 = SmartRefreshLayout.this;
                        smartRefreshLayout18.w0.d(smartRefreshLayout18.j / (width2 == 0 ? 1 : width2), i14, width2);
                    }
                }
                SmartRefreshLayout smartRefreshLayout19 = SmartRefreshLayout.this;
                if (i4 != smartRefreshLayout19.b && (fVar2 = smartRefreshLayout19.f0d0) != null) {
                    lb.a aVar7 = smartRefreshLayout19.w0;
                    if (aVar7 instanceof lb.c) {
                        fVar2.j((lb.c) aVar7, z, f12, i10, i11, i12);
                    }
                }
            }
            return this;
        }

        public lb.e g(@NonNull RefreshState refreshState) {
            switch (a.a[refreshState.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    RefreshState refreshState2 = smartRefreshLayout.B0;
                    RefreshState refreshState3 = RefreshState.None;
                    if (refreshState2 != refreshState3 && smartRefreshLayout.b == 0) {
                        smartRefreshLayout.D(refreshState3);
                    } else if (smartRefreshLayout.b != 0) {
                        b(0);
                    }
                    break;
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.B0.isOpening && smartRefreshLayout2.y(smartRefreshLayout2.B)) {
                        SmartRefreshLayout.this.D(RefreshState.PullDownToRefresh);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                    }
                    break;
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.y(smartRefreshLayout3.C)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        RefreshState refreshState4 = smartRefreshLayout4.B0;
                        if (!refreshState4.isOpening && !refreshState4.isFinishing && (!smartRefreshLayout4.T || !smartRefreshLayout4.H || !smartRefreshLayout4.U)) {
                            smartRefreshLayout4.D(RefreshState.PullUpToLoad);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                    break;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout5.B0.isOpening && smartRefreshLayout5.y(smartRefreshLayout5.B)) {
                        SmartRefreshLayout.this.D(RefreshState.PullDownCanceled);
                        g(RefreshState.None);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                    }
                    break;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.y(smartRefreshLayout6.C)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.B0.isOpening && (!smartRefreshLayout7.T || !smartRefreshLayout7.H || !smartRefreshLayout7.U)) {
                            smartRefreshLayout7.D(RefreshState.PullUpCanceled);
                            g(RefreshState.None);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                    break;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout8.B0.isOpening && smartRefreshLayout8.y(smartRefreshLayout8.B)) {
                        SmartRefreshLayout.this.D(RefreshState.ReleaseToRefresh);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                    }
                    break;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.y(smartRefreshLayout9.C)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        RefreshState refreshState5 = smartRefreshLayout10.B0;
                        if (!refreshState5.isOpening && !refreshState5.isFinishing && (!smartRefreshLayout10.T || !smartRefreshLayout10.H || !smartRefreshLayout10.U)) {
                            smartRefreshLayout10.D(RefreshState.ReleaseToLoad);
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                    break;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout11.B0.isOpening && smartRefreshLayout11.y(smartRefreshLayout11.B)) {
                        SmartRefreshLayout.this.D(RefreshState.ReleaseToTwoLevel);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                    }
                    break;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout12.B0.isOpening && smartRefreshLayout12.y(smartRefreshLayout12.B)) {
                        SmartRefreshLayout.this.D(RefreshState.RefreshReleased);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                    }
                    break;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout13.B0.isOpening && smartRefreshLayout13.y(smartRefreshLayout13.C)) {
                        SmartRefreshLayout.this.D(RefreshState.LoadReleased);
                    } else {
                        SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                    }
                    break;
                case MraidJsLoader.MRAID_INVALID_ENDPOINT /* 11 */:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    break;
                case MraidJsLoader.MRAID_DOWNLOAD_FAILED /* 12 */:
                    SmartRefreshLayout.this.setStateLoading(true);
                    break;
                default:
                    SmartRefreshLayout.this.D(refreshState);
                    break;
            }
            return null;
        }
    }

    public lb.f F() {
        return J(false);
    }

    public lb.f G(boolean z) {
        this.V = true;
        this.C = z;
        return this;
    }

    public lb.f N(@NonNull lb.c cVar) {
        return O(cVar, 0, 0);
    }

    public lb.f P(@NonNull lb.d dVar) {
        return Q(dVar, 0, 0);
    }

    public boolean R(float f2) {
        if (f2 == 0.0f) {
            f2 = this.w;
        }
        if (Math.abs(f2) > this.u) {
            int i2 = this.b;
            if (i2 * f2 < 0.0f) {
                RefreshState refreshState = this.B0;
                if (refreshState == RefreshState.Refreshing || refreshState == RefreshState.Loading || (i2 < 0 && this.T)) {
                    this.M0 = new k(f2).a();
                    return true;
                }
                if (refreshState.isReleaseToOpening) {
                    return true;
                }
            }
            if ((f2 < 0.0f && ((this.J && (this.C || this.K)) || ((this.B0 == RefreshState.Loading && i2 >= 0) || (this.L && y(this.C))))) || (f2 > 0.0f && ((this.J && this.B) || this.K || (this.B0 == RefreshState.Refreshing && this.b <= 0)))) {
                this.K0 = false;
                this.x.fling(0, 0, 0, (int) (-f2), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.x.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    public lb.f a(@ColorRes int... iArr) {
        int[] iArr2 = new int[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            iArr2[i2] = ContextCompat.getColor(getContext(), iArr[i2]);
        }
        M(iArr2);
        return this;
    }

    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    public lb.f n() {
        return q(true);
    }

    public lb.f o(int i2) {
        return p(i2, true, false);
    }

    public lb.f s() {
        return v(true);
    }

    public lb.f v(boolean z) {
        return z ? u(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.D0))), 300) << 16, true, Boolean.FALSE) : u(0, false, null);
    }

    public boolean x(int i2) {
        if (i2 == 0) {
            if (this.N0 != null) {
                RefreshState refreshState = this.B0;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased || refreshState == RefreshState.RefreshReleased || refreshState == RefreshState.LoadReleased) {
                    return true;
                }
                if (refreshState == RefreshState.PullDownCanceled) {
                    this.A0.g(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    this.A0.g(RefreshState.PullUpToLoad);
                }
                this.N0.setDuration(0L);
                this.N0.cancel();
                this.N0 = null;
            }
            this.M0 = null;
        }
        return this.N0 != null;
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RefreshState.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RefreshState.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RefreshState.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RefreshState.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RefreshState.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RefreshState.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RefreshState.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[RefreshState.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[RefreshState.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static void setDefaultRefreshFooterCreator(@NonNull nb.b bVar) {
        O0 = bVar;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull nb.c cVar) {
        P0 = cVar;
    }

    public static void setDefaultRefreshInitializer(@NonNull nb.d dVar) {
        Q0 = dVar;
    }

    public boolean A() {
        return this.B0 == RefreshState.Loading;
    }

    public boolean B() {
        return this.B0 == RefreshState.Refreshing;
    }

    public void C(float f2) {
        RefreshState refreshState;
        float f3 = (!this.g0 || this.P || f2 >= 0.0f || this.x0.f()) ? f2 : 0.0f;
        if (f3 > this.g * 5 && getTag() == null) {
            int i2 = R.id.srl_tag;
            if (getTag(i2) == null) {
                float f4 = this.k;
                int i3 = this.g;
                if (f4 < i3 / 6.0f && this.j < i3 / 16.0f) {
                    Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                    setTag(i2, "你这么死拉，臣妾做不到啊！");
                }
            }
        }
        RefreshState refreshState2 = this.B0;
        if (refreshState2 == RefreshState.TwoLevel && f3 > 0.0f) {
            this.A0.f(Math.min((int) f3, getMeasuredHeight()), true);
        } else if (refreshState2 == RefreshState.Refreshing && f3 >= 0.0f) {
            int i4 = this.k0;
            if (f3 < i4) {
                this.A0.f((int) f3, true);
            } else {
                float f5 = this.q0;
                if (f5 < 10.0f) {
                    f5 *= i4;
                }
                double d3 = f5 - i4;
                int iMax = Math.max((this.g * 4) / 3, getHeight());
                int i5 = this.k0;
                double d4 = iMax - i5;
                double dMax = Math.max(0.0f, (f3 - i5) * this.l);
                double d5 = -dMax;
                if (d4 == 0.0d) {
                    d4 = 1.0d;
                }
                this.A0.f(((int) Math.min(d3 * (1.0d - Math.pow(100.0d, d5 / d4)), dMax)) + this.k0, true);
            }
        } else if (f3 < 0.0f && (refreshState2 == RefreshState.Loading || ((this.H && this.T && this.U && y(this.C)) || (this.L && !this.T && y(this.C))))) {
            int i6 = this.m0;
            if (f3 > (-i6)) {
                this.A0.f((int) f3, true);
            } else {
                float f6 = this.r0;
                if (f6 < 10.0f) {
                    f6 *= i6;
                }
                double d6 = f6 - i6;
                int iMax2 = Math.max((this.g * 4) / 3, getHeight());
                int i7 = this.m0;
                double d7 = iMax2 - i7;
                double d8 = -Math.min(0.0f, (i7 + f3) * this.l);
                double d10 = -d8;
                if (d7 == 0.0d) {
                    d7 = 1.0d;
                }
                this.A0.f(((int) (-Math.min(d6 * (1.0d - Math.pow(100.0d, d10 / d7)), d8))) - this.m0, true);
            }
        } else if (f3 >= 0.0f) {
            float f7 = this.q0;
            double d11 = f7 < 10.0f ? this.k0 * f7 : f7;
            double dMax2 = Math.max(this.g / 2, getHeight());
            double dMax3 = Math.max(0.0f, this.l * f3);
            double d12 = -dMax3;
            if (dMax2 == 0.0d) {
                dMax2 = 1.0d;
            }
            this.A0.f((int) Math.min(d11 * (1.0d - Math.pow(100.0d, d12 / dMax2)), dMax3), true);
        } else {
            float f8 = this.r0;
            double d13 = f8 < 10.0f ? this.m0 * f8 : f8;
            double dMax4 = Math.max(this.g / 2, getHeight());
            double d14 = -Math.min(0.0f, this.l * f3);
            this.A0.f((int) (-Math.min(d13 * (1.0d - Math.pow(100.0d, (-d14) / (dMax4 == 0.0d ? 1.0d : dMax4))), d14)), true);
        }
        if (!this.L || this.T || !y(this.C) || f3 >= 0.0f || (refreshState = this.B0) == RefreshState.Refreshing || refreshState == RefreshState.Loading || refreshState == RefreshState.LoadFinish) {
            return;
        }
        if (this.S) {
            this.M0 = null;
            this.A0.b(-this.m0);
        }
        setStateDirectLoading(false);
        this.z0.postDelayed(new f(), this.f);
    }

    public void D(RefreshState refreshState) {
        RefreshState refreshState2 = this.B0;
        if (refreshState2 == refreshState) {
            if (this.C0 != refreshState2) {
                this.C0 = refreshState2;
                return;
            }
            return;
        }
        this.B0 = refreshState;
        this.C0 = refreshState;
        lb.a aVar = this.v0;
        lb.a aVar2 = this.w0;
        nb.f fVar = this.f0d0;
        if (aVar != null) {
            aVar.g(this, refreshState2, refreshState);
        }
        if (aVar2 != null) {
            aVar2.g(this, refreshState2, refreshState);
        }
        if (fVar != null) {
            fVar.g(this, refreshState2, refreshState);
        }
        if (refreshState == RefreshState.LoadFinish) {
            this.J0 = false;
        }
    }

    public void E() {
        RefreshState refreshState = this.B0;
        if (refreshState == RefreshState.TwoLevel) {
            if (this.w <= -1000 || this.b <= getHeight() / 2) {
                if (this.n) {
                    this.A0.d();
                    return;
                }
                return;
            } else {
                ValueAnimator valueAnimatorB = this.A0.b(getHeight());
                if (valueAnimatorB != null) {
                    valueAnimatorB.setDuration(this.e);
                    return;
                }
                return;
            }
        }
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState == refreshState2 || (this.H && this.T && this.U && this.b < 0 && y(this.C))) {
            int i2 = this.b;
            int i3 = this.m0;
            if (i2 < (-i3)) {
                this.A0.b(-i3);
                return;
            } else {
                if (i2 > 0) {
                    this.A0.b(0);
                    return;
                }
                return;
            }
        }
        RefreshState refreshState3 = this.B0;
        RefreshState refreshState4 = RefreshState.Refreshing;
        if (refreshState3 == refreshState4) {
            int i4 = this.b;
            int i5 = this.k0;
            if (i4 > i5) {
                this.A0.b(i5);
                return;
            } else {
                if (i4 < 0) {
                    this.A0.b(0);
                    return;
                }
                return;
            }
        }
        if (refreshState3 == RefreshState.PullDownToRefresh) {
            this.A0.g(RefreshState.PullDownCanceled);
            return;
        }
        if (refreshState3 == RefreshState.PullUpToLoad) {
            this.A0.g(RefreshState.PullUpCanceled);
            return;
        }
        if (refreshState3 == RefreshState.ReleaseToRefresh) {
            this.A0.g(refreshState4);
            return;
        }
        if (refreshState3 == RefreshState.ReleaseToLoad) {
            this.A0.g(refreshState2);
            return;
        }
        if (refreshState3 == RefreshState.ReleaseToTwoLevel) {
            this.A0.g(RefreshState.TwoLevelReleased);
            return;
        }
        if (refreshState3 == RefreshState.RefreshReleased) {
            if (this.N0 == null) {
                this.A0.b(this.k0);
            }
        } else if (refreshState3 == RefreshState.LoadReleased) {
            if (this.N0 == null) {
                this.A0.b(-this.m0);
            }
        } else {
            if (refreshState3 == RefreshState.LoadFinish || this.b == 0) {
                return;
            }
            this.A0.b(0);
        }
    }

    public lb.f H(boolean z) {
        this.J = z;
        return this;
    }

    public lb.f I(boolean z) {
        this.B = z;
        return this;
    }

    public lb.f J(boolean z) {
        RefreshState refreshState = this.B0;
        if (refreshState == RefreshState.Refreshing && z) {
            w();
        } else if (refreshState == RefreshState.Loading && z) {
            r();
        } else if (this.T != z) {
            this.T = z;
            lb.a aVar = this.w0;
            if (aVar instanceof lb.c) {
                if (((lb.c) aVar).b(z)) {
                    this.U = true;
                    if (this.T && this.H && this.b > 0 && this.w0.getSpinnerStyle() == mb.b.d && y(this.C) && z(this.B, this.v0)) {
                        this.w0.getView().setTranslationY(this.b);
                    }
                } else {
                    this.U = false;
                    new RuntimeException("Footer:" + this.w0 + " NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])").printStackTrace();
                }
            }
        }
        return this;
    }

    public lb.f K(nb.e eVar) {
        this.c0 = eVar;
        this.C = this.C || !(this.V || eVar == null);
        return this;
    }

    public lb.f L(nb.g gVar) {
        this.b0 = gVar;
        return this;
    }

    public lb.f M(@ColorInt int... iArr) {
        lb.a aVar = this.v0;
        if (aVar != null) {
            aVar.setPrimaryColors(iArr);
        }
        lb.a aVar2 = this.w0;
        if (aVar2 != null) {
            aVar2.setPrimaryColors(iArr);
        }
        this.A = iArr;
        return this;
    }

    public lb.f O(@NonNull lb.c cVar, int i2, int i3) {
        lb.a aVar;
        lb.a aVar2 = this.w0;
        if (aVar2 != null) {
            super.removeView(aVar2.getView());
        }
        this.w0 = cVar;
        this.J0 = false;
        this.F0 = 0;
        this.U = false;
        this.H0 = false;
        this.n0 = mb.a.c;
        this.C = !this.V || this.C;
        if (i2 == 0) {
            i2 = -1;
        }
        if (i3 == 0) {
            i3 = -2;
        }
        LayoutParams layoutParams = new LayoutParams(i2, i3);
        ViewGroup.LayoutParams layoutParams2 = cVar.getView().getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        if (this.w0.getSpinnerStyle().b) {
            super.addView(this.w0.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(this.w0.getView(), 0, layoutParams);
        }
        int[] iArr = this.A;
        if (iArr != null && (aVar = this.w0) != null) {
            aVar.setPrimaryColors(iArr);
        }
        return this;
    }

    public lb.f Q(@NonNull lb.d dVar, int i2, int i3) {
        lb.a aVar;
        lb.a aVar2 = this.v0;
        if (aVar2 != null) {
            super.removeView(aVar2.getView());
        }
        this.v0 = dVar;
        this.E0 = 0;
        this.G0 = false;
        this.l0 = mb.a.c;
        if (i2 == 0) {
            i2 = -1;
        }
        if (i3 == 0) {
            i3 = -2;
        }
        LayoutParams layoutParams = new LayoutParams(i2, i3);
        ViewGroup.LayoutParams layoutParams2 = dVar.getView().getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        if (this.v0.getSpinnerStyle().b) {
            super.addView(this.v0.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(this.v0.getView(), 0, layoutParams);
        }
        int[] iArr = this.A;
        if (iArr != null && (aVar = this.v0) != null) {
            aVar.setPrimaryColors(iArr);
        }
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.x.getCurrY();
        if (this.x.computeScrollOffset()) {
            int finalY = this.x.getFinalY();
            if ((finalY >= 0 || !((this.B || this.K) && this.x0.i())) && (finalY <= 0 || !((this.C || this.K) && this.x0.f()))) {
                this.K0 = true;
                invalidate();
            } else {
                if (this.K0) {
                    j(finalY > 0 ? -this.x.getCurrVelocity() : this.x.getCurrVelocity());
                }
                this.x.forceFinished(true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0163 */
    /* JADX WARN: Code duplicated, block: B:123:0x0169 */
    /* JADX WARN: Code duplicated, block: B:132:0x0187 */
    /* JADX WARN: Code duplicated, block: B:134:0x018b */
    /* JADX WARN: Code duplicated, block: B:149:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:151:0x01bb */
    /* JADX WARN: Code duplicated, block: B:154:0x01c7 */
    /* JADX WARN: Code duplicated, block: B:159:0x01d1 */
    /* JADX WARN: Code duplicated, block: B:162:0x01de */
    /* JADX WARN: Code duplicated, block: B:165:0x01e7 */
    /* JADX WARN: Code duplicated, block: B:177:0x020b */
    /* JADX WARN: Code duplicated, block: B:180:0x0240 */
    /* JADX WARN: Code duplicated, block: B:186:0x024f */
    /* JADX WARN: Code duplicated, block: B:193:0x026d */
    /* JADX WARN: Code duplicated, block: B:194:0x026f */
    /* JADX WARN: Code duplicated, block: B:201:0x028d */
    /* JADX WARN: Code duplicated, block: B:204:0x0294 */
    /* JADX WARN: Code duplicated, block: B:205:0x0296 */
    /* JADX WARN: Code duplicated, block: B:210:0x02a0 */
    /* JADX WARN: Code duplicated, block: B:214:0x02a8 */
    /* JADX WARN: Code duplicated, block: B:218:0x02b9 */
    /* JADX WARN: Code duplicated, block: B:225:0x02cb */
    /* JADX WARN: Code duplicated, block: B:228:0x02f3 */
    /* JADX WARN: Code duplicated, block: B:231:0x0311 */
    /* JADX WARN: Code duplicated, block: B:235:0x0319 */
    /* JADX WARN: Code duplicated, block: B:243:0x0359 */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc */
    /* JADX WARN: Code duplicated, block: B:71:0x00d0 */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6 */
    /* JADX WARN: Code duplicated, block: B:75:0x00da */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6 */
    /* JADX WARN: Code duplicated, block: B:93:0x0102 */
    /* JADX WARN: Code duplicated, block: B:95:0x0105 */
    /* JADX WARN: Code duplicated, block: B:97:0x0108 */
    /* JADX WARN: Code duplicated, block: B:99:0x010c */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00dc, code lost:
    
        if (r2.isFooter != false) goto L246;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instruction units count: 867
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        Paint paint;
        Paint paint2;
        lb.b bVar = this.x0;
        View view2 = bVar != null ? bVar.getView() : null;
        lb.a aVar = this.v0;
        if (aVar != null && aVar.getView() == view) {
            if (!y(this.B) || (!this.I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMax = Math.max(view2.getTop() + view2.getPaddingTop() + this.b, view.getTop());
                int i2 = this.E0;
                if (i2 != 0 && (paint2 = this.y0) != null) {
                    paint2.setColor(i2);
                    if (this.v0.getSpinnerStyle().c) {
                        iMax = view.getBottom();
                    } else if (this.v0.getSpinnerStyle() == mb.b.d) {
                        iMax = view.getBottom() + this.b;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), iMax, this.y0);
                }
                if ((this.D && this.v0.getSpinnerStyle() == mb.b.f) || this.v0.getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), iMax);
                    boolean zDrawChild = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return zDrawChild;
                }
            }
        }
        lb.a aVar2 = this.w0;
        if (aVar2 != null && aVar2.getView() == view) {
            if (!y(this.C) || (!this.I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int iMin = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.b, view.getBottom());
                int i3 = this.F0;
                if (i3 != 0 && (paint = this.y0) != null) {
                    paint.setColor(i3);
                    if (this.w0.getSpinnerStyle().c) {
                        iMin = view.getTop();
                    } else if (this.w0.getSpinnerStyle() == mb.b.d) {
                        iMin = view.getTop() + this.b;
                    }
                    canvas.drawRect(0.0f, iMin, getWidth(), view.getBottom(), this.y0);
                }
                if ((this.E && this.w0.getSpinnerStyle() == mb.b.f) || this.w0.getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), iMin, view.getRight(), view.getBottom());
                    boolean zDrawChild2 = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return zDrawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.j0.getNestedScrollAxes();
    }

    @Nullable
    public lb.c getRefreshFooter() {
        lb.a aVar = this.w0;
        if (aVar instanceof lb.c) {
            return (lb.c) aVar;
        }
        return null;
    }

    @Nullable
    public lb.d getRefreshHeader() {
        lb.a aVar = this.v0;
        if (aVar instanceof lb.d) {
            return (lb.d) aVar;
        }
        return null;
    }

    @NonNull
    public RefreshState getState() {
        return this.B0;
    }

    public ValueAnimator i(int i2, int i3, Interpolator interpolator, int i4) {
        if (this.b == i2) {
            return null;
        }
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.N0.cancel();
            this.N0 = null;
        }
        this.M0 = null;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.b, i2);
        this.N0 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(i4);
        this.N0.setInterpolator(interpolator);
        this.N0.addListener(new d());
        this.N0.addUpdateListener(new e());
        this.N0.setStartDelay(i3);
        this.N0.start();
        return this.N0;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.Q && (this.K || this.B || this.C);
    }

    public void j(float f2) {
        RefreshState refreshState;
        if (this.N0 == null) {
            if (f2 > 0.0f && ((refreshState = this.B0) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
                this.M0 = new j(f2, this.k0);
                return;
            }
            if (f2 < 0.0f && (this.B0 == RefreshState.Loading || ((this.H && this.T && this.U && y(this.C)) || (this.L && !this.T && y(this.C) && this.B0 != RefreshState.Refreshing)))) {
                this.M0 = new j(f2, -this.m0);
            } else if (this.b == 0 && this.J) {
                this.M0 = new j(f2, 0);
            }
        }
    }

    public boolean k() {
        return l(this.I0 ? 0 : 400, this.f, (this.q0 + this.s0) / 2.0f, false);
    }

    public boolean l(int i2, int i3, float f2, boolean z) {
        if (this.B0 != RefreshState.None || !y(this.B)) {
            return false;
        }
        i iVar = new i(f2, i3, z);
        setViceState(RefreshState.Refreshing);
        if (i2 > 0) {
            this.z0.postDelayed(iVar, i2);
            return true;
        }
        iVar.run();
        return true;
    }

    public boolean m() {
        return l(this.I0 ? 0 : 400, this.f, (this.q0 + this.s0) / 2.0f, true);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0225 */
    /* JADX WARN: Code duplicated, block: B:116:0x023e */
    /* JADX WARN: Code duplicated, block: B:118:0x0246 */
    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        int i4;
        int i5;
        int iMax;
        mb.a aVar;
        float f2;
        int i6;
        int i7;
        boolean z = isInEditMode() && this.I;
        int childCount = super.getChildCount();
        int i8 = 0;
        int measuredWidth = 0;
        int measuredHeight = 0;
        while (i8 < childCount) {
            View childAt = super.getChildAt(i8);
            if (childAt.getVisibility() == 8 || "GONE".equals(childAt.getTag(R.id.srl_tag))) {
                i4 = childCount;
            } else {
                lb.a aVar2 = this.v0;
                if (aVar2 == null || aVar2.getView() != childAt) {
                    i4 = childCount;
                } else {
                    View view = this.v0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : R0;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int iMax2 = this.k0;
                    mb.a aVar3 = this.l0;
                    i4 = childCount;
                    if (aVar3.a < mb.a.i.a) {
                        int i9 = layoutParams.height;
                        if (i9 > 0) {
                            int i10 = i9 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            mb.a aVar4 = mb.a.g;
                            if (aVar3.a(aVar4)) {
                                this.k0 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.l0 = aVar4;
                            }
                            iMax2 = i10;
                        } else if (i9 == -2 && (this.v0.getSpinnerStyle() != mb.b.h || !this.l0.b)) {
                            int iMax3 = Math.max((View.MeasureSpec.getSize(i3) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(iMax3, Integer.MIN_VALUE));
                            int measuredHeight2 = view.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != iMax3) {
                                    mb.a aVar5 = this.l0;
                                    mb.a aVar6 = mb.a.e;
                                    if (aVar5.a(aVar6)) {
                                        this.k0 = measuredHeight2 + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                        this.l0 = aVar6;
                                    }
                                }
                                iMax2 = -1;
                            }
                        }
                    }
                    if (this.v0.getSpinnerStyle() == mb.b.h) {
                        iMax2 = View.MeasureSpec.getSize(i3);
                        i7 = -1;
                        i6 = 0;
                    } else {
                        if (!this.v0.getSpinnerStyle().c || z) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            iMax2 = Math.max(0, y(this.B) ? this.b : 0);
                        }
                        i7 = -1;
                    }
                    if (iMax2 != i7) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((iMax2 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i6), 1073741824));
                    }
                    mb.a aVar7 = this.l0;
                    if (!aVar7.b) {
                        float f3 = this.q0;
                        if (f3 < 10.0f) {
                            f3 *= this.k0;
                        }
                        this.l0 = aVar7.b();
                        this.v0.k(this.A0, this.k0, (int) f3);
                    }
                    if (z && y(this.B)) {
                        measuredWidth += view.getMeasuredWidth();
                        measuredHeight += view.getMeasuredHeight();
                    }
                }
                lb.a aVar8 = this.w0;
                if (aVar8 == null || aVar8.getView() != childAt) {
                    i5 = 0;
                } else {
                    View view2 = this.w0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : R0;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int i11 = this.m0;
                    mb.a aVar9 = this.n0;
                    if (aVar9.a >= mb.a.i.a) {
                        iMax = i11;
                    } else {
                        int i12 = layoutParams2.height;
                        if (i12 > 0) {
                            i11 = marginLayoutParams2.bottomMargin + i12 + marginLayoutParams2.topMargin;
                            mb.a aVar10 = mb.a.g;
                            if (aVar9.a(aVar10)) {
                                this.m0 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.n0 = aVar10;
                            }
                        } else if (i12 == -2 && (this.w0.getSpinnerStyle() != mb.b.h || !this.n0.b)) {
                            int iMax4 = Math.max((View.MeasureSpec.getSize(i3) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(iMax4, Integer.MIN_VALUE));
                            int measuredHeight3 = view2.getMeasuredHeight();
                            if (measuredHeight3 > 0) {
                                if (measuredHeight3 != iMax4) {
                                    mb.a aVar11 = this.n0;
                                    mb.a aVar12 = mb.a.e;
                                    if (aVar11.a(aVar12)) {
                                        this.m0 = measuredHeight3 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                        this.n0 = aVar12;
                                    }
                                }
                                iMax = -1;
                            }
                        }
                        iMax = i11;
                    }
                    if (this.w0.getSpinnerStyle() == mb.b.h) {
                        iMax = View.MeasureSpec.getSize(i3);
                    } else {
                        if (this.w0.getSpinnerStyle().c && !z) {
                            i5 = 0;
                            iMax = Math.max(0, y(this.C) ? -this.b : 0);
                        }
                        if (iMax != -1) {
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((iMax - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i5), 1073741824));
                        }
                        aVar = this.n0;
                        if (!aVar.b) {
                            f2 = this.r0;
                            if (f2 < 10.0f) {
                                f2 *= this.m0;
                            }
                            this.n0 = aVar.b();
                            this.w0.k(this.A0, this.m0, (int) f2);
                        }
                        if (z && y(this.C)) {
                            measuredWidth += view2.getMeasuredWidth();
                            measuredHeight += view2.getMeasuredHeight();
                        }
                    }
                    i5 = 0;
                    if (iMax != -1) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((iMax - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i5), 1073741824));
                    }
                    aVar = this.n0;
                    if (!aVar.b) {
                        f2 = this.r0;
                        if (f2 < 10.0f) {
                            f2 *= this.m0;
                        }
                        this.n0 = aVar.b();
                        this.w0.k(this.A0, this.m0, (int) f2);
                    }
                    if (z) {
                        measuredWidth += view2.getMeasuredWidth();
                        measuredHeight += view2.getMeasuredHeight();
                    }
                }
                lb.b bVar = this.x0;
                if (bVar != null && bVar.getView() == childAt) {
                    View view3 = this.x0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : R0;
                    view3.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((!z || ((this.v0 == null || !y(this.B) || !z(this.F, this.v0)) ? i5 : 1) == 0) ? i5 : this.k0) + ((!z || ((this.w0 == null || !y(this.C) || !z(this.G, this.w0)) ? i5 : 1) == 0) ? i5 : this.m0), layoutParams3.height));
                    measuredWidth += view3.getMeasuredWidth() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin;
                    measuredHeight += view3.getMeasuredHeight() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin;
                }
            }
            i8++;
            childCount = i4;
        }
        super.setMeasuredDimension(View.resolveSize(Math.max(measuredWidth + getPaddingLeft() + getPaddingRight(), super.getSuggestedMinimumWidth()), i2), View.resolveSize(Math.max(measuredHeight + getPaddingTop() + getPaddingBottom(), super.getSuggestedMinimumHeight()), i3));
        this.j = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NonNull View view, float f2, float f3, boolean z) {
        return this.i0.dispatchNestedFling(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NonNull View view, float f2, float f3) {
        return (this.J0 && f3 > 0.0f) || R(-f3) || this.i0.dispatchNestedPreFling(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(@NonNull View view, int i2, int i3, @NonNull int[] iArr) {
        int i4 = this.f0;
        int i5 = 0;
        if (i3 * i4 > 0) {
            if (Math.abs(i3) > Math.abs(this.f0)) {
                int i6 = this.f0;
                this.f0 = 0;
                i5 = i6;
            } else {
                this.f0 -= i3;
                i5 = i3;
            }
            C(this.f0);
        } else if (i3 > 0 && this.J0) {
            int i7 = i4 - i3;
            this.f0 = i7;
            C(i7);
            i5 = i3;
        }
        this.i0.dispatchNestedPreScroll(i2, i3 - i5, iArr, null);
        iArr[1] = iArr[1] + i5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(@NonNull View view, int i2, int i3, int i4, int i5) {
        nb.i iVar;
        ViewParent parent;
        nb.i iVar2;
        boolean zDispatchNestedScroll = this.i0.dispatchNestedScroll(i2, i3, i4, i5, this.h0);
        int i6 = i5 + this.h0[1];
        if ((i6 < 0 && ((this.B || this.K) && (this.f0 != 0 || (iVar2 = this.e0) == null || iVar2.b(this.x0.getView())))) || (i6 > 0 && ((this.C || this.K) && (this.f0 != 0 || (iVar = this.e0) == null || iVar.a(this.x0.getView()))))) {
            RefreshState refreshState = this.C0;
            if (refreshState == RefreshState.None || refreshState.isOpening) {
                this.A0.g(i6 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!zDispatchNestedScroll && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i7 = this.f0 - i6;
            this.f0 = i7;
            C(i7);
        }
        if (!this.J0 || i3 >= 0) {
            return;
        }
        this.J0 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i2) {
        this.j0.onNestedScrollAccepted(view, view2, i2);
        this.i0.startNestedScroll(i2 & 2);
        this.f0 = this.b;
        this.g0 = true;
        x(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(@NonNull View view) {
        this.j0.onStopNestedScroll(view);
        this.g0 = false;
        this.f0 = 0;
        E();
        this.i0.stopNestedScroll();
    }

    public lb.f p(int i2, boolean z, boolean z2) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        h hVar = new h(i3, z2, z);
        if (i4 > 0) {
            this.z0.postDelayed(hVar, i4);
        } else {
            hVar.run();
        }
        return this;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (ViewCompat.isNestedScrollingEnabled(this.x0.h())) {
            this.p = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.Q = z;
        this.i0.setNestedScrollingEnabled(z);
    }

    public void setStateDirectLoading(boolean z) {
        RefreshState refreshState = this.B0;
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2) {
            this.D0 = System.currentTimeMillis();
            this.J0 = true;
            D(refreshState2);
            nb.e eVar = this.c0;
            if (eVar != null) {
                if (z) {
                    eVar.b(this);
                }
            } else if (this.f0d0 == null) {
                o(2000);
            }
            lb.a aVar = this.w0;
            if (aVar != null) {
                float f2 = this.r0;
                if (f2 < 10.0f) {
                    f2 *= this.m0;
                }
                aVar.o(this, this.m0, (int) f2);
            }
            nb.f fVar = this.f0d0;
            if (fVar == null || !(this.w0 instanceof lb.c)) {
                return;
            }
            if (z) {
                fVar.b(this);
            }
            float f3 = this.r0;
            if (f3 < 10.0f) {
                f3 *= this.m0;
            }
            this.f0d0.m((lb.c) this.w0, this.m0, (int) f3);
        }
    }

    public void setStateLoading(boolean z) {
        b bVar = new b(z);
        D(RefreshState.LoadReleased);
        ValueAnimator valueAnimatorB = this.A0.b(-this.m0);
        if (valueAnimatorB != null) {
            valueAnimatorB.addListener(bVar);
        }
        lb.a aVar = this.w0;
        if (aVar != null) {
            float f2 = this.r0;
            if (f2 < 10.0f) {
                f2 *= this.m0;
            }
            aVar.q(this, this.m0, (int) f2);
        }
        nb.f fVar = this.f0d0;
        if (fVar != null) {
            lb.a aVar2 = this.w0;
            if (aVar2 instanceof lb.c) {
                float f3 = this.r0;
                if (f3 < 10.0f) {
                    f3 *= this.m0;
                }
                fVar.l((lb.c) aVar2, this.m0, (int) f3);
            }
        }
        if (valueAnimatorB == null) {
            bVar.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z) {
        c cVar = new c(z);
        D(RefreshState.RefreshReleased);
        ValueAnimator valueAnimatorB = this.A0.b(this.k0);
        if (valueAnimatorB != null) {
            valueAnimatorB.addListener(cVar);
        }
        lb.a aVar = this.v0;
        if (aVar != null) {
            float f2 = this.q0;
            if (f2 < 10.0f) {
                f2 *= this.k0;
            }
            aVar.q(this, this.k0, (int) f2);
        }
        nb.f fVar = this.f0d0;
        if (fVar != null) {
            lb.a aVar2 = this.v0;
            if (aVar2 instanceof lb.d) {
                float f3 = this.q0;
                if (f3 < 10.0f) {
                    f3 *= this.k0;
                }
                fVar.i((lb.d) aVar2, this.k0, (int) f3);
            }
        }
        if (valueAnimatorB == null) {
            cVar.onAnimationEnd(null);
        }
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.B0;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            D(RefreshState.None);
        }
        if (this.C0 != refreshState) {
            this.C0 = refreshState;
        }
    }

    public lb.f t(int i2) {
        return u(i2, true, Boolean.FALSE);
    }

    public lb.f u(int i2, boolean z, Boolean bool) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        g gVar = new g(i3, bool, z);
        if (i4 > 0) {
            this.z0.postDelayed(gVar, i4);
        } else {
            gVar.run();
        }
        return this;
    }

    public boolean y(boolean z) {
        return z && !this.M;
    }

    public boolean z(boolean z, @Nullable lb.a aVar) {
        return z || this.M || aVar == null || aVar.getSpinnerStyle() == mb.b.f;
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        boolean z;
        boolean z2;
        boolean z3;
        mb.a aVar;
        mb.a aVar2;
        super(context, attributeSet);
        this.e = 300;
        this.f = 300;
        this.l = 0.5f;
        this.m = 'n';
        this.q = -1;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.B = true;
        this.C = false;
        this.D = true;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = false;
        this.I = true;
        this.J = true;
        this.K = false;
        this.L = true;
        this.M = false;
        this.N = true;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.h0 = new int[2];
        this.i0 = new NestedScrollingChildHelper(this);
        this.j0 = new NestedScrollingParentHelper(this);
        mb.a aVar3 = mb.a.c;
        this.l0 = aVar3;
        this.n0 = aVar3;
        this.q0 = 2.5f;
        this.r0 = 2.5f;
        this.s0 = 1.0f;
        this.t0 = 1.0f;
        this.u0 = 0.16666667f;
        this.A0 = new l();
        RefreshState refreshState = RefreshState.None;
        this.B0 = refreshState;
        this.C0 = refreshState;
        this.D0 = 0L;
        this.E0 = 0;
        this.F0 = 0;
        this.J0 = false;
        this.K0 = false;
        this.L0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.z0 = new Handler(Looper.getMainLooper());
        this.x = new Scroller(context);
        this.y = VelocityTracker.obtain();
        this.g = context.getResources().getDisplayMetrics().heightPixels;
        this.z = new pb.b(pb.b.b);
        this.a = viewConfiguration.getScaledTouchSlop();
        this.u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.v = viewConfiguration.getScaledMaximumFlingVelocity();
        this.m0 = pb.b.c(60.0f);
        this.k0 = pb.b.c(100.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout);
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        nb.d dVar = Q0;
        if (dVar != null) {
            dVar.a(context, this);
        }
        this.l = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlDragRate, this.l);
        this.q0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.q0);
        this.r0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.r0);
        this.s0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.s0);
        this.t0 = typedArrayObtainStyledAttributes.getFloat(R$styleable.SmartRefreshLayout_srlFooterTriggerRate, this.t0);
        this.B = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableRefresh, this.B);
        this.f = typedArrayObtainStyledAttributes.getInt(R$styleable.SmartRefreshLayout_srlReboundDuration, this.f);
        int i2 = R$styleable.SmartRefreshLayout_srlEnableLoadMore;
        this.C = typedArrayObtainStyledAttributes.getBoolean(i2, this.C);
        int i3 = R$styleable.SmartRefreshLayout_srlHeaderHeight;
        this.k0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i3, this.k0);
        int i4 = R$styleable.SmartRefreshLayout_srlFooterHeight;
        this.m0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i4, this.m0);
        this.o0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlHeaderInsetStart, this.o0);
        this.p0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.SmartRefreshLayout_srlFooterInsetStart, this.p0);
        this.R = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.R);
        this.S = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.S);
        int i5 = R$styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent;
        this.F = typedArrayObtainStyledAttributes.getBoolean(i5, this.F);
        int i6 = R$styleable.SmartRefreshLayout_srlEnableFooterTranslationContent;
        this.G = typedArrayObtainStyledAttributes.getBoolean(i6, this.G);
        this.I = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.I);
        this.L = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.L);
        this.J = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.J);
        this.M = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.M);
        this.N = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.N);
        this.O = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.O);
        this.P = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.P);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.H);
        this.H = z4;
        this.H = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, z4);
        this.D = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.D);
        this.E = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.E);
        this.K = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.K);
        this.q = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.q);
        this.r = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFixedFooterViewId, this.r);
        this.s = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.s);
        this.t = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.t);
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.Q);
        this.Q = z5;
        this.i0.setNestedScrollingEnabled(z5);
        if (!this.V && !typedArrayObtainStyledAttributes.hasValue(i2)) {
            z = false;
        } else {
            z = true;
        }
        this.V = z;
        if (!this.W && !typedArrayObtainStyledAttributes.hasValue(i5)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.W = z2;
        if (!this.a0 && !typedArrayObtainStyledAttributes.hasValue(i6)) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.a0 = z3;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            aVar = mb.a.i;
        } else {
            aVar = this.l0;
        }
        this.l0 = aVar;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            aVar2 = mb.a.i;
        } else {
            aVar2 = this.n0;
        }
        this.n0 = aVar2;
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.A = new int[]{color2, color};
            } else {
                this.A = new int[]{color2};
            }
        } else if (color != 0) {
            this.A = new int[]{0, color};
        }
        if (this.M && !this.V && !this.C) {
            this.C = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public lb.f b(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        lb.a aVar;
        nb.c cVar;
        super.onAttachedToWindow();
        boolean z = true;
        this.I0 = true;
        if (!isInEditMode()) {
            if (this.v0 == null && (cVar = P0) != null) {
                lb.d dVarA = cVar.a(getContext(), this);
                if (dVarA != null) {
                    P(dVarA);
                } else {
                    throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                }
            }
            if (this.w0 == null) {
                nb.b bVar = O0;
                if (bVar != null) {
                    lb.c cVarA = bVar.a(getContext(), this);
                    if (cVarA != null) {
                        N(cVarA);
                    } else {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                }
            } else {
                if (!this.C && this.V) {
                    z = false;
                }
                this.C = z;
            }
            if (this.x0 == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    lb.a aVar2 = this.v0;
                    if ((aVar2 == null || childAt != aVar2.getView()) && ((aVar = this.w0) == null || childAt != aVar.getView())) {
                        this.x0 = new qb.a(childAt);
                    }
                }
            }
            if (this.x0 == null) {
                int iC = pb.b.c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R.string.srl_content_empty);
                super.addView(textView, 0, new LayoutParams(-1, -1));
                qb.a aVar3 = new qb.a(textView);
                this.x0 = aVar3;
                aVar3.getView().setPadding(iC, iC, iC, iC);
            }
            View viewFindViewById = findViewById(this.q);
            View viewFindViewById2 = findViewById(this.r);
            this.x0.g(this.e0);
            this.x0.b(this.P);
            this.x0.e(this.A0, viewFindViewById, viewFindViewById2);
            if (this.b != 0) {
                D(RefreshState.None);
                lb.b bVar2 = this.x0;
                this.b = 0;
                bVar2.d(0, this.s, this.t);
            }
        }
        int[] iArr = this.A;
        if (iArr != null) {
            lb.a aVar4 = this.v0;
            if (aVar4 != null) {
                aVar4.setPrimaryColors(iArr);
            }
            lb.a aVar5 = this.w0;
            if (aVar5 != null) {
                aVar5.setPrimaryColors(this.A);
            }
        }
        lb.b bVar3 = this.x0;
        if (bVar3 != null) {
            super.bringChildToFront(bVar3.getView());
        }
        lb.a aVar6 = this.v0;
        if (aVar6 != null && aVar6.getSpinnerStyle().b) {
            super.bringChildToFront(this.v0.getView());
        }
        lb.a aVar7 = this.w0;
        if (aVar7 != null && aVar7.getSpinnerStyle().b) {
            super.bringChildToFront(this.w0.getView());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I0 = false;
        this.V = true;
        this.M0 = null;
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.N0.removeAllUpdateListeners();
            this.N0.setDuration(0L);
            this.N0.cancel();
            this.N0 = null;
        }
        lb.a aVar = this.v0;
        if (aVar != null && this.B0 == RefreshState.Refreshing) {
            aVar.c(this, false);
        }
        lb.a aVar2 = this.w0;
        if (aVar2 != null && this.B0 == RefreshState.Loading) {
            aVar2.c(this, false);
        }
        if (this.b != 0) {
            this.A0.f(0, true);
        }
        RefreshState refreshState = this.B0;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState != refreshState2) {
            D(refreshState2);
        }
        Handler handler = this.z0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.J0 = false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004d */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void onFinishInflate() {
        int i2;
        int i3;
        lb.d cVar;
        boolean z;
        lb.c bVar;
        super.onFinishInflate();
        int childCount = super.getChildCount();
        if (childCount <= 3) {
            int i4 = -1;
            int i5 = 0;
            char c2 = 0;
            while (true) {
                i2 = 2;
                if (i5 >= childCount) {
                    break;
                }
                View childAt = super.getChildAt(i5);
                if (pb.b.e(childAt) && (c2 < 2 || i5 == 1)) {
                    i4 = i5;
                    c2 = 2;
                } else if (!(childAt instanceof lb.a) && c2 < 1) {
                    if (i5 > 0) {
                        c2 = 1;
                    } else {
                        c2 = 0;
                    }
                    i4 = i5;
                }
                i5++;
            }
            if (i4 >= 0) {
                this.x0 = new qb.a(super.getChildAt(i4));
                if (i4 == 1) {
                    if (childCount != 3) {
                        i2 = -1;
                    }
                    i3 = 0;
                } else if (childCount == 2) {
                    i3 = -1;
                    i2 = 1;
                } else {
                    i3 = -1;
                    i2 = -1;
                }
            } else {
                i3 = -1;
                i2 = -1;
            }
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt2 = super.getChildAt(i6);
                if (i6 != i3 && (i6 == i2 || i3 != -1 || this.v0 != null || !(childAt2 instanceof lb.d))) {
                    if (i6 == i2 || (i2 == -1 && (childAt2 instanceof lb.c))) {
                        if (!this.C && this.V) {
                            z = false;
                        } else {
                            z = true;
                        }
                        this.C = z;
                        if (childAt2 instanceof lb.c) {
                            bVar = (lb.c) childAt2;
                        } else {
                            bVar = new qb.b(childAt2);
                        }
                        this.w0 = bVar;
                    }
                } else {
                    if (childAt2 instanceof lb.d) {
                        cVar = (lb.d) childAt2;
                    } else {
                        cVar = new qb.c(childAt2);
                    }
                    this.v0 = cVar;
                }
            }
            return;
        }
        throw new RuntimeException("最多只支持3个子View，Most only support three sub view");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iMax;
        int i6;
        int i7;
        boolean z2;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        boolean z3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = super.getChildAt(i8);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(R.id.srl_tag))) {
                lb.b bVar = this.x0;
                boolean z4 = true;
                if (bVar != null && bVar.getView() == childAt) {
                    if (isInEditMode() && this.I && y(this.B) && this.v0 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    View view = this.x0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams;
                    } else {
                        marginLayoutParams3 = R0;
                    }
                    int i9 = marginLayoutParams3.leftMargin + paddingLeft;
                    int i10 = marginLayoutParams3.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i9;
                    int measuredHeight = view.getMeasuredHeight() + i10;
                    if (z3 && z(this.F, this.v0)) {
                        int i11 = this.k0;
                        i10 += i11;
                        measuredHeight += i11;
                    }
                    view.layout(i9, i10, measuredWidth, measuredHeight);
                }
                lb.a aVar = this.v0;
                if (aVar != null && aVar.getView() == childAt) {
                    if (isInEditMode() && this.I && y(this.B)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    View view2 = this.v0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    } else {
                        marginLayoutParams2 = R0;
                    }
                    int i12 = marginLayoutParams2.leftMargin;
                    int i13 = marginLayoutParams2.topMargin + this.o0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i12;
                    int measuredHeight2 = view2.getMeasuredHeight() + i13;
                    if (!z2 && this.v0.getSpinnerStyle() == mb.b.d) {
                        int i14 = this.k0;
                        i13 -= i14;
                        measuredHeight2 -= i14;
                    }
                    view2.layout(i12, i13, measuredWidth2, measuredHeight2);
                }
                lb.a aVar2 = this.w0;
                if (aVar2 != null && aVar2.getView() == childAt) {
                    if (!isInEditMode() || !this.I || !y(this.C)) {
                        z4 = false;
                    }
                    View view3 = this.w0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    } else {
                        marginLayoutParams = R0;
                    }
                    mb.b spinnerStyle = this.w0.getSpinnerStyle();
                    int i15 = marginLayoutParams.leftMargin;
                    int measuredHeight3 = (marginLayoutParams.topMargin + getMeasuredHeight()) - this.p0;
                    if (this.T && this.U && this.H && this.x0 != null && this.w0.getSpinnerStyle() == mb.b.d && y(this.C)) {
                        View view4 = this.x0.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                            i7 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                        } else {
                            i7 = 0;
                        }
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + i7;
                    }
                    if (spinnerStyle == mb.b.h) {
                        measuredHeight3 = marginLayoutParams.topMargin - this.p0;
                    } else {
                        if (!z4 && spinnerStyle != mb.b.g && spinnerStyle != mb.b.f) {
                            if (spinnerStyle.c && this.b < 0) {
                                if (y(this.C)) {
                                    i6 = -this.b;
                                } else {
                                    i6 = 0;
                                }
                                iMax = Math.max(i6, 0);
                            }
                        } else {
                            iMax = this.m0;
                        }
                        measuredHeight3 -= iMax;
                    }
                    view3.layout(i15, measuredHeight3, view3.getMeasuredWidth() + i15, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i2) {
        boolean z;
        if (isEnabled() && isNestedScrollingEnabled() && (i2 & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (this.K || this.B || this.C)) {
            return true;
        }
        return false;
    }

    public lb.f q(boolean z) {
        int iMin;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.D0;
        if (z) {
            iMin = Math.min(Math.max(0, 300 - ((int) jCurrentTimeMillis)), 300) << 16;
        } else {
            iMin = 0;
        }
        return p(iMin, z, false);
    }

    public lb.f r() {
        return p(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.D0))), 300) << 16, true, true);
    }

    public lb.f w() {
        return u(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.D0))), 300) << 16, true, Boolean.TRUE);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int a;
        public mb.b b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            this.b = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SmartRefreshLayout_Layout);
            this.a = typedArrayObtainStyledAttributes.getColor(R$styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.a);
            int i = R$styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle;
            if (typedArrayObtainStyledAttributes.hasValue(i)) {
                this.b = mb.b.i[typedArrayObtainStyledAttributes.getInt(i, mb.b.d.a)];
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.a = 0;
            this.b = null;
        }
    }
}
