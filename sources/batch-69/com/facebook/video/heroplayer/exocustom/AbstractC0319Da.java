package com.facebook.video.heroplayer.exocustom;

import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.dc;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0319Da extends RelativeLayout implements dc {
    public E1 A00;

    public AbstractC0319Da(dL dLVar) {
        super(dLVar);
    }

    public AbstractC0319Da(dL dLVar, AttributeSet attributeSet, int i) {
        super(dLVar, attributeSet, i);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(params);
    }

    public void A07() {
    }

    public void A08() {
    }

    public final void AAm(E1 e1) {
        this.A00 = e1;
        A07();
    }

    public final void AJk(E1 e1) {
        A08();
        this.A00 = null;
    }

    public E1 getVideoView() {
        return this.A00;
    }
}
