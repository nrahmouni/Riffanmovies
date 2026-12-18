package com.facebook.ads.redexgen.exocustom;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.facebook.ads.redexgen.X.2y;
import com.facebook.ads.redexgen.X.D4;
import com.facebook.ads.redexgen.X.D5;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0158dp extends AnimatorListenerAdapter {
    public final /* synthetic */ 2y A00;

    public C0158dp(2y r1) {
        this.A00 = r1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        D4.A00(this.A00.A00).postDelayed(new D5(this), 2000L);
    }
}
