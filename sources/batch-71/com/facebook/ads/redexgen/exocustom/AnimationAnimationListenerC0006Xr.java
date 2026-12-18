package com.facebook.ads.redexgen.exocustom;

import android.view.animation.Animation;
import com.facebook.ads.redexgen.X.6H;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class AnimationAnimationListenerC0006Xr implements Animation.AnimationListener {
    public final /* synthetic */ 6H A00;

    public AnimationAnimationListenerC0006Xr(6H r1) {
        this.A00 = r1;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        6H.A0A(this.A00);
        if (6H.A00(this.A00) > 0) {
            6H.A03(this.A00).postDelayed(6H.A04(this.A00), 6H.A00(this.A00));
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
