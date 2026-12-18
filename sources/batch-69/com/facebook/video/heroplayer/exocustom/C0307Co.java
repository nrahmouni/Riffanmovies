package com.facebook.video.heroplayer.exocustom;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.e1;
import com.facebook.ads.redexgen.X.e2;
import com.facebook.ads.redexgen.X.e3;
import com.facebook.ads.redexgen.X.e4;
import com.facebook.ads.redexgen.X.e5;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Co, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0307Co implements e2 {
    public int A00;
    public ValueAnimator A01;
    public e1 A02 = e1.A04;
    public final int A03;
    public final int A04;
    public final View A05;

    public C0307Co(View view, int i, int i2, int i3) {
        this.A05 = view;
        this.A03 = i;
        this.A00 = i2;
        this.A04 = i3;
    }

    private ValueAnimator A00(int i, int i2, View view) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(this.A03);
        valueAnimatorOfInt.addUpdateListener(new e5(this, view));
        return valueAnimatorOfInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(boolean z) {
        if (z) {
            this.A02 = e1.A05;
            this.A01 = A00(this.A00, this.A04, this.A05);
            this.A01.addListener(new e4(this));
            this.A01.start();
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.A05.getLayoutParams();
        layoutParams.height = this.A04;
        this.A05.setLayoutParams(layoutParams);
        XP.A0F(this.A05);
        this.A02 = e1.A04;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A08(boolean z) {
        XP.A0J(this.A05);
        if (z) {
            this.A02 = e1.A03;
            this.A01 = A00(this.A04, this.A00, this.A05);
            this.A01.addListener(new e3(this));
            this.A01.start();
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.A05.getLayoutParams();
        layoutParams.height = this.A00;
        this.A05.setLayoutParams(layoutParams);
        this.A02 = e1.A02;
    }

    public final void A42(boolean z, boolean z2) {
        if (z2) {
            A07(z);
        } else {
            A08(z);
        }
    }

    public final e1 A93() {
        return this.A02;
    }

    public final void cancel() {
        if (this.A01 != null) {
            this.A01.cancel();
        }
    }
}
