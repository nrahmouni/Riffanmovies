package com.facebook.video.heroplayer.exocustom;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import com.facebook.ads.redexgen.X.Vt;
import com.facebook.ads.redexgen.X.cW;
import com.facebook.ads.redexgen.X.cX;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0388Fr extends Vt {
    public final /* synthetic */ cW A00;
    public final /* synthetic */ cX A01;

    public C0388Fr(cX cXVar, cW cWVar) {
        this.A01 = cXVar;
        this.A00 = cWVar;
    }

    public final void A07() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setInterpolator(new AccelerateInterpolator());
        alphaAnimation.setAnimationListener(new C0389Fs(this));
        this.A01.startAnimation(alphaAnimation);
    }
}
