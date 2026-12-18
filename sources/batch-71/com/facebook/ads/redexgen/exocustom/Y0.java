package com.facebook.ads.redexgen.exocustom;

import android.os.Handler;
import android.view.animation.Animation;
import com.facebook.ads.redexgen.X.NI;
import com.facebook.ads.redexgen.X.NL;
import com.facebook.ads.redexgen.X.R0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class Y0 implements Animation.AnimationListener {
    public final /* synthetic */ R0 A00;
    public final /* synthetic */ NI A01;
    public final /* synthetic */ NI A02;

    public Y0(NI ni, NI ni2, R0 r0) {
        this.A01 = ni;
        this.A02 = ni2;
        this.A00 = r0;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        NI.A0T(this.A01, false);
        XP.A0F(this.A02);
        new Handler().postDelayed(new NL(this), 200L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
