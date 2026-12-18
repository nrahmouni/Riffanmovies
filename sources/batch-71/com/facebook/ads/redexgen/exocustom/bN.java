package com.facebook.ads.redexgen.exocustom;

import android.animation.ValueAnimator;
import com.facebook.ads.redexgen.X.Is;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class bN implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ Is A00;

    public bN(Is is) {
        this.A00 = is;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Is.A06(this.A00).getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        Is.A06(this.A00).requestLayout();
    }
}
