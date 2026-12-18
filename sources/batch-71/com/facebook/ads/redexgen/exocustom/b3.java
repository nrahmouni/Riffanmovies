package com.facebook.ads.redexgen.exocustom;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.facebook.ads.redexgen.X.JU;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class b3 extends AnimatorListenerAdapter {
    public final /* synthetic */ JU A00;
    public final /* synthetic */ boolean A01;

    public b3(JU ju, boolean z) {
        this.A00 = ju;
        this.A01 = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        JU.A0G(this.A00).setTranslationY(0.0f);
        JU.A0b(this.A00);
        if (!this.A01 && JU.A0E(this.A00) != null) {
            JU.A0E(this.A00).destroy();
        }
        if (JU.A0H(this.A00) != null) {
            if (!JU.A0A(this.A00).A1a()) {
                JU.A0H(this.A00).setVisibility(this.A01 ? 8 : 0);
            } else {
                JU.A0H(this.A00).setVisibility(8);
            }
        }
    }
}
