package com.facebook.ads.redexgen.exocustom;

import android.animation.ValueAnimator;
import com.facebook.ads.redexgen.X.4Z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class cD implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ 4Z A00;

    public cD(4Z r1) {
        this.A00 = r1;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num = (Integer) valueAnimator.getAnimatedValue();
        4Z.A0J(this.A00).getLayoutParams().height = num.intValue();
        4Z.A0J(this.A00).requestLayout();
    }
}
