package com.opensource.svgaplayer;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import fi.y;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URL;
import java.util.Map;
import kotlin.TypeCastException;
import wh.i;
import wh.p;
import ya.e;

/* JADX INFO: compiled from: SVGAImageView.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class SVGAImageView extends ImageView {
    public final String a;
    public boolean b;
    public int c;
    public boolean d;
    public boolean e;
    public FillMode f;
    public ya.b g;
    public ValueAnimator h;
    public ya.c i;
    public boolean j;
    public boolean k;
    public final a l;
    public final b m;
    public int n;
    public int o;

    /* JADX INFO: compiled from: SVGAImageView.kt */
    public enum FillMode {
        Backward,
        Forward
    }

    /* JADX INFO: compiled from: SVGAImageView.kt */
    public static final class a implements Animator.AnimatorListener {
        public final WeakReference<SVGAImageView> a;

        public a(SVGAImageView sVGAImageView) {
            p.h(sVGAImageView, "view");
            this.a = new WeakReference<>(sVGAImageView);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            SVGAImageView sVGAImageView = this.a.get();
            if (sVGAImageView != null) {
                sVGAImageView.b = false;
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SVGAImageView sVGAImageView = this.a.get();
            if (sVGAImageView != null) {
                sVGAImageView.l(animator);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            ya.b callback;
            SVGAImageView sVGAImageView = this.a.get();
            if (sVGAImageView == null || (callback = sVGAImageView.getCallback()) == null) {
                return;
            }
            callback.b();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            SVGAImageView sVGAImageView = this.a.get();
            if (sVGAImageView != null) {
                sVGAImageView.b = true;
            }
        }
    }

    /* JADX INFO: compiled from: SVGAImageView.kt */
    public static final class b implements ValueAnimator.AnimatorUpdateListener {
        public final WeakReference<SVGAImageView> a;

        public b(SVGAImageView sVGAImageView) {
            p.h(sVGAImageView, "view");
            this.a = new WeakReference<>(sVGAImageView);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SVGAImageView sVGAImageView = this.a.get();
            if (sVGAImageView != null) {
                sVGAImageView.m(valueAnimator);
            }
        }
    }

    /* JADX INFO: compiled from: SVGAImageView.kt */
    public static final class c implements SVGAParser.c {
        public final /* synthetic */ WeakReference a;

        public void onError() {
        }

        public c(WeakReference weakReference) {
            this.a = weakReference;
        }

        public void a(SVGAVideoEntity sVGAVideoEntity) {
            p.h(sVGAVideoEntity, "videoItem");
            SVGAImageView sVGAImageView = (SVGAImageView) this.a.get();
            if (sVGAImageView != null) {
                sVGAImageView.t(sVGAVideoEntity);
            }
        }
    }

    /* JADX INFO: compiled from: SVGAImageView.kt */
    public static final class d implements Runnable {
        public final /* synthetic */ SVGAVideoEntity b;

        public d(SVGAVideoEntity sVGAVideoEntity) {
            this.b = sVGAVideoEntity;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.w(SVGAImageView.this.j);
            SVGAImageView.this.setVideoItem(this.b);
            ya.d sVGADrawable = SVGAImageView.this.getSVGADrawable();
            if (sVGADrawable != null) {
                ImageView.ScaleType scaleType = SVGAImageView.this.getScaleType();
                p.c(scaleType, "scaleType");
                sVGADrawable.g(scaleType);
            }
            if (SVGAImageView.this.k) {
                SVGAImageView.this.r();
            }
        }
    }

    public SVGAImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ SVGAImageView(Context context, AttributeSet attributeSet, int i, int i2, i iVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void l(Animator animator) {
        this.b = false;
        u();
        ya.d sVGADrawable = getSVGADrawable();
        if (!this.d && sVGADrawable != null) {
            FillMode fillMode = this.f;
            if (fillMode == FillMode.Backward) {
                sVGADrawable.f(this.n);
            } else if (fillMode == FillMode.Forward) {
                sVGADrawable.f(this.o);
            }
        }
        if (this.d) {
            if (animator == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.animation.ValueAnimator");
            }
            if (((ValueAnimator) animator).getRepeatCount() <= 0) {
                h();
            }
        }
        ya.b bVar = this.g;
        if (bVar != null) {
            bVar.onFinished();
        }
    }

    public final void r() {
        s(null, false);
    }

    public final void s(cb.b bVar, boolean z) {
        v(false);
        o(bVar, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SVGAImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        p.h(context, "context");
        this.a = "SVGAImageView";
        this.d = true;
        this.e = true;
        this.f = FillMode.Forward;
        this.j = true;
        this.k = true;
        this.l = new a(this);
        this.m = new b(this);
        if (attributeSet != null) {
            k(attributeSet);
        }
    }

    public final ya.b getCallback() {
        return this.g;
    }

    public final boolean getClearsAfterDetached() {
        return this.e;
    }

    public final boolean getClearsAfterStop() {
        return this.d;
    }

    public final FillMode getFillMode() {
        return this.f;
    }

    public final int getLoops() {
        return this.c;
    }

    public final SVGAParser.c i(WeakReference<SVGAImageView> weakReference) {
        return new c(weakReference);
    }

    public final double j() {
        try {
            Class<?> cls = Class.forName("android.animation.ValueAnimator");
            Field declaredField = cls.getDeclaredField("sDurationScale");
            if (declaredField == null) {
                return 1.0d;
            }
            declaredField.setAccessible(true);
            double d2 = declaredField.getFloat(cls);
            if (d2 == 0.0d) {
                try {
                    declaredField.setFloat(cls, 1.0f);
                    db.c.a.d(this.a, "The animation duration scale has been reset to 1.0x, because you closed it on developer options.");
                    return 1.0d;
                } catch (Exception unused) {
                }
            }
            return d2;
        } catch (Exception unused2) {
            return 1.0d;
        }
    }

    public final void n(String str) {
        WeakReference<SVGAImageView> weakReference = new WeakReference<>(this);
        SVGAParser sVGAParser = new SVGAParser(getContext());
        if (y.O(str, "http://", false, 2, null) || y.O(str, "https://", false, 2, null)) {
            sVGAParser.r(new URL(str), i(weakReference));
        } else {
            sVGAParser.n(str, i(weakReference));
        }
    }

    public final void o(cb.b bVar, boolean z) {
        db.c.a.d(this.a, "================ start animation ================");
        ya.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            q();
            this.n = Math.max(0, 0);
            SVGAVideoEntity sVGAVideoEntityD = sVGADrawable.d();
            int iMin = Math.min(sVGAVideoEntityD.m() - 1, (Integer.MAX_VALUE + 0) - 1);
            this.o = iMin;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.n, iMin);
            p.c(valueAnimatorOfInt, "animator");
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            valueAnimatorOfInt.setDuration((long) (((double) (((this.o - this.n) + 1) * (1000 / sVGAVideoEntityD.l()))) / j()));
            int i = this.c;
            valueAnimatorOfInt.setRepeatCount(i <= 0 ? 99999 : i - 1);
            valueAnimatorOfInt.addUpdateListener(this.m);
            valueAnimatorOfInt.addListener(this.l);
            if (z) {
                valueAnimatorOfInt.reverse();
            } else {
                valueAnimatorOfInt.start();
            }
            this.h = valueAnimatorOfInt;
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ya.c cVar;
        if (motionEvent == null || motionEvent.getAction() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        ya.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable == null) {
            return false;
        }
        for (Map.Entry entry : sVGADrawable.c().j().entrySet()) {
            String str = (String) entry.getKey();
            int[] iArr = (int[]) entry.getValue();
            if (motionEvent.getX() >= iArr[0] && motionEvent.getX() <= iArr[2] && motionEvent.getY() >= iArr[1] && motionEvent.getY() <= iArr[3] && (cVar = this.i) != null) {
                cVar.onClick(str);
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(SVGAVideoEntity sVGAVideoEntity, e eVar) {
        if (sVGAVideoEntity == null) {
            setImageDrawable(null);
            return;
        }
        if (eVar == null) {
            eVar = new e();
        }
        ya.d dVar = new ya.d(sVGAVideoEntity, eVar);
        dVar.e(this.d);
        setImageDrawable(dVar);
    }

    public final void setCallback(ya.b bVar) {
        this.g = bVar;
    }

    public final void setClearsAfterDetached(boolean z) {
        this.e = z;
    }

    public final void setClearsAfterStop(boolean z) {
        this.d = z;
    }

    public final void setFillMode(FillMode fillMode) {
        p.h(fillMode, "<set-?>");
        this.f = fillMode;
    }

    public final void setLoops(int i) {
        this.c = i;
    }

    public final void setOnAnimKeyClickListener(ya.c cVar) {
        p.h(cVar, "clickListener");
        this.i = cVar;
    }

    public final void setVideoItem(SVGAVideoEntity sVGAVideoEntity) {
        p(sVGAVideoEntity, new e());
    }

    public final void t(SVGAVideoEntity sVGAVideoEntity) {
        post(new d(sVGAVideoEntity));
    }

    public final void u() {
        v(this.d);
    }

    public final void v(boolean z) {
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.h;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
        }
        ValueAnimator valueAnimator3 = this.h;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        ya.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.e(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ya.d getSVGADrawable() {
        Drawable drawable = getDrawable();
        if (!(drawable instanceof ya.d)) {
            drawable = null;
        }
        return (ya.d) drawable;
    }

    public final void h() {
        ya.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.e(true);
        }
        ya.d sVGADrawable2 = getSVGADrawable();
        if (sVGADrawable2 != null) {
            sVGADrawable2.a();
        }
        setImageDrawable(null);
    }

    public final void k(AttributeSet attributeSet) {
        Context context = getContext();
        p.c(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.SVGAImageView, 0, 0);
        this.c = typedArrayObtainStyledAttributes.getInt(R.styleable.SVGAImageView_loopCount, 0);
        this.d = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SVGAImageView_clearsAfterStop, true);
        this.j = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SVGAImageView_antiAlias, true);
        this.k = typedArrayObtainStyledAttributes.getBoolean(R.styleable.SVGAImageView_autoPlay, true);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.SVGAImageView_fillMode);
        if (string != null) {
            if (p.b(string, "0")) {
                this.f = FillMode.Backward;
            } else if (p.b(string, "1")) {
                this.f = FillMode.Forward;
            }
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.SVGAImageView_source);
        if (string2 != null) {
            n(string2);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void m(ValueAnimator valueAnimator) {
        Object animatedValue;
        ya.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            if (valueAnimator != null) {
                animatedValue = valueAnimator.getAnimatedValue();
            } else {
                animatedValue = null;
            }
            if (animatedValue != null) {
                sVGADrawable.f(((Integer) animatedValue).intValue());
                double dB = ((double) (sVGADrawable.b() + 1)) / ((double) sVGADrawable.d().m());
                ya.b bVar = this.g;
                if (bVar != null) {
                    bVar.a(sVGADrawable.b(), dB);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v(true);
        if (this.e) {
            h();
        }
    }

    public final void q() {
        ya.d sVGADrawable = getSVGADrawable();
        if (sVGADrawable != null) {
            sVGADrawable.e(false);
            ImageView.ScaleType scaleType = getScaleType();
            p.c(scaleType, "scaleType");
            sVGADrawable.g(scaleType);
        }
    }
}
