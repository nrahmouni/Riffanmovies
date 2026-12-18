package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class VL extends AbstractRunnableC0351Vt {
    public final /* synthetic */ VJ A00;

    public VL(VJ vj) {
        this.A00 = vj;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0351Vt
    public final void A07() throws Exception {
        VJ.A00(this.A00);
        if (this.A00.A01 > 0) {
            try {
                Thread.sleep(this.A00.A01);
            } catch (InterruptedException unused) {
            }
        }
        this.A00.A0B();
    }
}
