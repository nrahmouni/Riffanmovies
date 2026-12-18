package com.facebook.video.heroplayer.exocustom;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.e1;
import com.facebook.ads.redexgen.X.e2;
import com.facebook.ads.redexgen.X.e6;
import com.facebook.ads.redexgen.X.e7;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class CZ implements e2 {
    public ViewPropertyAnimator A00;
    public e1 A01 = e1.A04;
    public final int A02;
    public final View A03;
    public final boolean A04;

    public CZ(View view, int i, boolean z) {
        this.A02 = i;
        this.A03 = view;
        this.A04 = z;
    }

    private void A04(boolean z) {
        this.A01 = e1.A03;
        if (this.A04) {
            XP.A0J(this.A03);
        }
        if (!z) {
            this.A03.setAlpha(1.0f);
            this.A01 = e1.A02;
        } else {
            this.A00 = this.A03.animate().alpha(1.0f).setDuration(this.A02).setListener(new e6(this));
        }
    }

    private void A05(boolean z) {
        this.A01 = e1.A05;
        if (!z) {
            this.A03.setAlpha(0.0f);
            this.A01 = e1.A04;
        } else {
            this.A00 = this.A03.animate().alpha(0.0f).setDuration(this.A02).setListener(new e7(this));
        }
    }

    public final void A42(boolean z, boolean z2) {
        if (z2) {
            A05(z);
        } else {
            A04(z);
        }
    }

    public final e1 A93() {
        return this.A01;
    }

    public final void cancel() {
        this.A03.clearAnimation();
        if (this.A00 != null) {
            this.A00.cancel();
        }
    }
}
