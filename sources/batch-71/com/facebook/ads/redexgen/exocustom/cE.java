package com.facebook.ads.redexgen.exocustom;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.facebook.ads.redexgen.X.4Z;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class cE extends AnimatorListenerAdapter {
    public final /* synthetic */ 4Z A00;
    public final /* synthetic */ boolean A01;

    public cE(4Z r1, boolean z) {
        this.A00 = r1;
        this.A01 = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        4Z.A0H(this.A00).setTranslationY(0.0f);
        4Z.A0a(this.A00);
        if (!this.A01 && 4Z.A0G(this.A00) != null) {
            4Z.A0G(this.A00).destroy();
        }
    }
}
