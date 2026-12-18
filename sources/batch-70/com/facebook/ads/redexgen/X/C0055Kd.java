package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0055Kd extends AbstractRunnableC0351Vt {
    public final /* synthetic */ Zm A00;

    public C0055Kd(Zm zm) {
        this.A00 = zm;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0351Vt
    public final void A07() {
        Zm.A05(this.A00);
        if (Zm.A06(this.A00)) {
            Zm.A00(this.A00).postDelayed(Zm.A01(this.A00), 250L);
        }
    }
}
