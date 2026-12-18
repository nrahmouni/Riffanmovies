package com.facebook.video.heroplayer.exocustom;

import android.view.animation.Animation;
import com.facebook.ads.redexgen.X.XO;
import com.facebook.ads.redexgen.X.XP;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0389Fs extends XO {
    public final /* synthetic */ C0388Fr A00;

    public C0389Fs(C0388Fr c0388Fr) {
        this.A00 = c0388Fr;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        XP.A0F(this.A00.A01);
        this.A00.A00.ADh();
    }
}
