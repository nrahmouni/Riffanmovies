package com.facebook.ads.redexgen.exocustom;

import android.animation.Animator;
import com.facebook.ads.redexgen.X.Co;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class e3 implements Animator.AnimatorListener {
    public final /* synthetic */ Co A00;

    public e3(Co co) {
        this.A00 = co;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Co.A05(this.A00, false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Co.A02(this.A00, null);
        Co.A04(this.A00, e1.A02);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
