package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class LQ implements ZZ {
    public final /* synthetic */ ZO A00;

    public LQ(ZO zo) {
        this.A00 = zo;
    }

    public final void ACa(boolean z) {
        ZO.A0B(this.A00, z);
        if (ZO.A0E(this.A00) && ZO.A02(this.A00) != null) {
            ZO.A02(this.A00).setEnabled(z);
            ZO.A02(this.A00).setAlpha(z ? 1.0f : 0.3f);
        }
    }

    public final void ADJ(boolean z) {
        ZO.A0B(this.A00, z);
        if (ZO.A0E(this.A00) && ZO.A03(this.A00) != null) {
            ZO.A03(this.A00).setEnabled(z);
            ZO.A03(this.A00).setAlpha(z ? 1.0f : 0.3f);
        }
    }
}
