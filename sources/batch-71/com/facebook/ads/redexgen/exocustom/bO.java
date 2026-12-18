package com.facebook.ads.redexgen.exocustom;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.facebook.ads.redexgen.X.Is;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class bO extends AnimatorListenerAdapter {
    public final /* synthetic */ Is A00;
    public final /* synthetic */ boolean A01;

    public bO(Is is, boolean z) {
        this.A00 = is;
        this.A01 = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        Is.A0i(this.A00, Is.A0y(this.A00), true);
        if (!this.A01 && Is.A0E(this.A00) != null) {
            Is.A0E(this.A00).destroy();
        }
    }
}
