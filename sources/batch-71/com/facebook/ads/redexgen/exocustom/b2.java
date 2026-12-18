package com.facebook.ads.redexgen.exocustom;

import android.animation.ValueAnimator;
import com.facebook.ads.redexgen.X.JU;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class b2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ JU A00;

    public b2(JU ju) {
        this.A00 = ju;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num = (Integer) valueAnimator.getAnimatedValue();
        JU.A07(this.A00).getLayoutParams().height = num.intValue();
        JU.A07(this.A00).requestLayout();
    }
}
