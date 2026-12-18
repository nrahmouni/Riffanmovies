package com.inmobi.media;

import android.animation.ValueAnimator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class r8 implements ValueAnimator.AnimatorUpdateListener {
    public final WeakReference a;

    public r8(t8 t8Var) {
        wh.p.g(t8Var, "view");
        this.a = new WeakReference(t8Var);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        wh.p.g(valueAnimator, "animation");
        t8 t8Var = (t8) this.a.get();
        if (t8Var == null) {
            return;
        }
        int visibility = t8Var.getVisibility();
        if (visibility == 4 || visibility == 8) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            wh.p.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            if (((Float) animatedValue).floatValue() >= 1.0d) {
                t8Var.a();
                return;
            }
            return;
        }
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        wh.p.e(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        t8Var.l = 360 * ((Float) animatedValue2).floatValue();
        t8Var.invalidate();
    }
}
