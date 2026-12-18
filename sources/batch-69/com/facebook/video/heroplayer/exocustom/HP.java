package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Wc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class HP implements Wc {
    public final /* synthetic */ C01144n A00;

    public HP(C01144n c01144n) {
        this.A00 = c01144n;
    }

    public final void ACp() {
        this.A00.A0M.ACy(this.A00.A0C);
        this.A00.A0M.ACZ();
    }

    public final void AEn(float f) {
        int i;
        float totalForce = (this.A00.A0C - f) + (this.A00.A0a ? 0 : this.A00.A0P.getDuration());
        if (this.A00.A0a) {
            i = this.A00.A0C;
        } else {
            i = this.A00.A0B;
        }
        float seenTime = i;
        this.A00.A0M.AJs(totalForce / seenTime);
    }
}
