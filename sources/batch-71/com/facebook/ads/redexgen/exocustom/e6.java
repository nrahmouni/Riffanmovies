package com.facebook.ads.redexgen.exocustom;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.facebook.ads.redexgen.X.CZ;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class e6 extends AnimatorListenerAdapter {
    public static String[] A01 = {"TrZNDxp7XgPrLwMeMcKKV4LE6uuIfYVU", "ULEyXJCc47teQ6YZ0eXPV0V7C", "At5pbwNHr2LiheLI", "DEC0Eom9qK7OI0oKL1WQ5oYEbz9lc5Gt", "Go2f3K9Z", "jmF0Wp1VVfzp13IVqL", "AKLTgtcpjio1lTTBDL2vrOjYxOjCOJfp", "yZ5UHZcmQhcxGg9JLD5yPnSTYa225zYb"};
    public final /* synthetic */ CZ A00;

    public e6(CZ cz) {
        this.A00 = cz;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        if (CZ.A06(this.A00)) {
            XP.A0F(CZ.A00(this.A00));
        }
        CZ cz = this.A00;
        if (A01[5].length() == 4) {
            throw new RuntimeException();
        }
        A01[2] = "6jsFEd17ts6f8PQH6w";
        CZ.A00(cz).setAlpha(0.0f);
        CZ.A03(this.A00, e1.A04);
        if (CZ.A01(this.A00) != null) {
            CZ.A01(this.A00).setListener(null);
            CZ.A02(this.A00, null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        CZ.A03(this.A00, e1.A02);
        if (CZ.A01(this.A00) != null) {
            CZ.A01(this.A00).setListener(null);
            CZ.A02(this.A00, null);
        }
    }
}
