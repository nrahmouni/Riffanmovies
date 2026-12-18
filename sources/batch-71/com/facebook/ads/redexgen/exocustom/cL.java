package com.facebook.ads.redexgen.exocustom;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.facebook.ads.redexgen.X.4K;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class cL extends AnimatorListenerAdapter {
    public static String[] A02 = {"XPcb7u", "1EqmHb2eknRLZguZZ09OTS3RJ6PZDacc", "q716qXT4J9ut1OK6cu8TQ8z", "ll75T4DF", "819G9oTFaahwgvqYm0vS8", "2zY5AuZMZiedj3zrg1jXmGR85zyyFWFf", "4jbusEaCntQ", "MMYtKoyK6XiZYZ9RjQwnamveqLTwrKqj"};
    public final /* synthetic */ 4K A00;
    public final /* synthetic */ boolean A01;

    public cL(4K r1, boolean z) {
        this.A00 = r1;
        this.A01 = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        4K.A0j(this.A00, 4K.A0v(this.A00), true);
        if (this.A01) {
            return;
        }
        4K r3 = this.A00;
        if (A02[1].charAt(10) == 't') {
            throw new RuntimeException();
        }
        A02[4] = "";
        if (4K.A0C(r3) != null) {
            4K.A0C(this.A00).destroy();
        }
    }
}
