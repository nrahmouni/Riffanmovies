package com.facebook.ads.redexgen.exocustom;

import android.animation.Animator;
import com.facebook.ads.redexgen.X.CU;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class eA implements Animator.AnimatorListener {
    public final /* synthetic */ CU A00;

    public eA(CU cu) {
        this.A00 = cu;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        CU.A07(this.A00, false);
        CU.A05(this.A00);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        CU.A03(this.A00, e1.A04);
        XP.A0F(CU.A02(this.A00));
        CU.A05(this.A00);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
