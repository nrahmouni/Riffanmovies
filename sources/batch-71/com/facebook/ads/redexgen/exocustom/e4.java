package com.facebook.ads.redexgen.exocustom;

import android.animation.Animator;
import com.facebook.ads.redexgen.X.Co;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class e4 implements Animator.AnimatorListener {
    public final /* synthetic */ Co A00;

    public e4(Co co) {
        this.A00 = co;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        Co.A06(this.A00, false);
        if (Co.A01(this.A00) != null) {
            Co.A01(this.A00).removeAllListeners();
            Co.A02(this.A00, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Co.A04(this.A00, e1.A04);
        XP.A0F(Co.A03(this.A00));
        if (Co.A01(this.A00) != null) {
            Co.A01(this.A00).removeAllListeners();
            Co.A02(this.A00, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
