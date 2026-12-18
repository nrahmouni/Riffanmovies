package com.facebook.video.heroplayer.exocustom;

import android.animation.AnimatorListenerAdapter;
import android.os.Handler;
import android.view.View;
import com.facebook.ads.redexgen.X.Tf;
import com.facebook.ads.redexgen.X.dc;
import com.facebook.ads.redexgen.X.dq;
import com.facebook.ads.redexgen.X.dr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class D4 implements dc {
    public View A00;
    public E1 A01;
    public dr A02;
    public boolean A03;
    public final Handler A04;
    public final DX A05;
    public final DR A06;
    public final DP A07;
    public final DG A08;
    public final boolean A09;
    public final boolean A0A;

    public D4(View view, dr drVar, boolean z) {
        this(view, drVar, z, false);
    }

    public D4(View view, dr drVar, boolean z, boolean z2) {
        this.A06 = new DR() { // from class: com.facebook.ads.redexgen.X.3B
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
            public final void A03(C3Y c3y) {
                this.A00.A06(1, 0);
            }
        };
        this.A07 = new DP() { // from class: com.facebook.ads.redexgen.X.32
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
            public final void A03(DQ dq) {
                if (!this.A00.A03) {
                    return;
                }
                if (this.A00.A02 == dr.A02 || this.A00.A09) {
                    this.A00.A02 = null;
                    this.A00.A05();
                } else {
                    this.A00.A06(0, 8);
                }
            }
        };
        this.A05 = new DX() { // from class: com.facebook.ads.redexgen.X.30
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
            public final void A03(C00783d c00783d) {
                if (this.A00.A02 == dr.A03) {
                    return;
                }
                this.A00.A00.setAlpha(1.0f);
                this.A00.A00.setVisibility(0);
            }
        };
        this.A08 = new C00732y(this);
        this.A03 = true;
        this.A04 = new Handler();
        this.A09 = z;
        this.A0A = z2;
        A08(view, drVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        this.A00.animate().alpha(0.0f).setDuration(500L).setListener(new dq(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A06(int i, int i2) {
        this.A04.removeCallbacksAndMessages(null);
        this.A00.clearAnimation();
        this.A00.setAlpha(i);
        this.A00.setVisibility(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A07(AnimatorListenerAdapter animatorListenerAdapter) {
        this.A00.setVisibility(0);
        this.A00.animate().alpha(1.0f).setDuration(500L).setListener(animatorListenerAdapter);
    }

    private final void A08(View view, dr drVar) {
        this.A02 = drVar;
        this.A00 = view;
        this.A00.clearAnimation();
        if (drVar == dr.A03) {
            this.A00.setAlpha(0.0f);
            this.A00.setVisibility(8);
        } else {
            this.A00.setAlpha(1.0f);
            this.A00.setVisibility(0);
        }
    }

    public final void AAm(E1 e1) {
        this.A01 = e1;
        e1.getEventBus().A03(new Tf[]{this.A06, this.A07, this.A08, this.A05});
    }

    public final void AJk(E1 e1) {
        A06(1, 0);
        e1.getEventBus().A04(new Tf[]{this.A05, this.A08, this.A07, this.A06});
        this.A01 = null;
    }
}
