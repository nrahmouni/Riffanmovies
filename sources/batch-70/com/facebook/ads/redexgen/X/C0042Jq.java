package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0042Jq implements InterfaceC0360Wc {
    public final /* synthetic */ 5d A00;

    public C0042Jq(5d r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0360Wc
    public final void ACp() {
        5d.A0H(this.A00, false);
        if (5d.A00(this.A00) != null) {
            5d.A00(this.A00).setToolbarActionMode(this.A00.getCloseButtonStyle());
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0360Wc
    public final void AEn(float f) {
        if (5d.A00(this.A00) != null) {
            5d.A00(this.A00).setProgressImmediate(100.0f * (1.0f - (f / this.A00.getAdInfo().A0K().A00())));
        }
    }
}
