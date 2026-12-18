package com.facebook.ads.redexgen.exocustom;

import android.animation.Animator;
import com.facebook.ads.redexgen.X.CY;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class e8 implements Animator.AnimatorListener {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ CY A02;

    public e8(CY cy, int i, int i2) {
        this.A02 = cy;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        CY.A08(this.A02, this.A00, this.A01, false);
        if (CY.A01(this.A02) != null) {
            CY.A01(this.A02).removeAllListeners();
            CY.A02(this.A02, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        e1 e1Var;
        CY cy = this.A02;
        if (this.A01 == CY.A00(this.A02)) {
            e1Var = e1.A02;
        } else {
            e1Var = e1.A04;
        }
        CY.A03(cy, e1Var);
        if (CY.A01(this.A02) != null) {
            CY.A01(this.A02).removeAllListeners();
            CY.A02(this.A02, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
