package com.facebook.ads.redexgen.exocustom;

import android.view.animation.Animation;
import com.facebook.ads.redexgen.X.6H;
import com.facebook.ads.redexgen.X.OD;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class AnimationAnimationListenerC0007Xs implements Animation.AnimationListener {
    public final /* synthetic */ 6H A00;

    public AnimationAnimationListenerC0007Xs(6H r1) {
        this.A00 = r1;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        ((OD) this.A00).A07.finish(16);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
