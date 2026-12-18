package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Vt;
import com.facebook.ads.redexgen.X.Wc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class G6 implements Wc {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Vt A01;
    public final /* synthetic */ G2 A02;
    public final /* synthetic */ C0315Cw A03;

    public G6(G2 g2, int i, C0315Cw c0315Cw, Vt vt) {
        this.A02 = g2;
        this.A00 = i;
        this.A03 = c0315Cw;
        this.A01 = vt;
    }

    public final void ACp() {
        this.A01.run();
    }

    public final void AEn(float f) {
        this.A02.A08.setProgress(100.0f * (1.0f - (f / this.A00)));
        if (this.A03 != null) {
            C0315Cw c0315Cw = this.A03;
            float percentage = this.A00;
            c0315Cw.A07((int) ((percentage - f) * 1000.0f));
        }
    }
}
