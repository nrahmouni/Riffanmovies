package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class J6 extends AbstractRunnableC0351Vt {
    public final /* synthetic */ C0018Is A00;
    public final /* synthetic */ boolean A01;

    public J6(C0018Is c0018Is, boolean z) {
        this.A00 = c0018Is;
        this.A01 = z;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0351Vt
    public final void A07() {
        Xm xmA0C = this.A00.A0c.A0C();
        if (xmA0C == null) {
            return;
        }
        xmA0C.setPageDetailsVisible((this.A01 || xmA0C.A0B()) ? false : true);
        xmA0C.setToolbarActionMode(this.A00.getCloseButtonStyle());
    }
}
