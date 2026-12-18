package com.facebook.ads.redexgen.exocustom;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.facebook.ads.redexgen.X.D4;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0159dq extends AnimatorListenerAdapter {
    public final /* synthetic */ D4 A00;

    public C0159dq(D4 d4) {
        this.A00 = d4;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        D4.A01(this.A00).setVisibility(8);
    }
}
