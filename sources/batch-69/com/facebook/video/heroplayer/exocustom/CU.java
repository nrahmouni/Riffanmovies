package com.facebook.video.heroplayer.exocustom;

import android.animation.ValueAnimator;
import android.view.View;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.e1;
import com.facebook.ads.redexgen.X.e2;
import com.facebook.ads.redexgen.X.e9;
import com.facebook.ads.redexgen.X.eA;
import com.facebook.ads.redexgen.X.eB;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class CU implements e2 {
    public ValueAnimator A00;
    public e1 A01 = e1.A04;
    public final int A02;
    public final int A03;
    public final int A04;
    public final View A05;

    public CU(View view, int i, int i2, int i3) {
        this.A05 = view;
        this.A02 = i;
        this.A04 = i2;
        this.A03 = i3;
    }

    private ValueAnimator A00(View view, int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(this.A02);
        valueAnimatorOfInt.addUpdateListener(new eB(this, view));
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        if (this.A00 != null) {
            this.A00.removeAllListeners();
            this.A00 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08(boolean z) {
        if (z) {
            this.A01 = e1.A05;
            this.A00 = A00(this.A05, this.A03, this.A04);
            this.A00.addListener(new eA(this));
            this.A00.start();
            return;
        }
        this.A05.setTranslationY(this.A04);
        XP.A0F(this.A05);
        this.A01 = e1.A04;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(boolean z) {
        XP.A0J(this.A05);
        if (z) {
            this.A01 = e1.A03;
            this.A00 = A00(this.A05, this.A04, this.A03);
            this.A00.addListener(new e9(this));
            this.A00.start();
            return;
        }
        this.A05.setTranslationY(this.A03);
        this.A01 = e1.A02;
    }

    public final void A42(boolean z, boolean z2) {
        if (z2) {
            A08(z);
        } else {
            A09(z);
        }
    }

    public final e1 A93() {
        return this.A01;
    }

    public final void cancel() {
        if (this.A00 != null) {
            this.A00.cancel();
        }
    }
}
