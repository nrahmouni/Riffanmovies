package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class K9 extends AbstractRunnableC0351Vt {
    public final /* synthetic */ aB A00;

    public K9(aB aBVar) {
        this.A00 = aBVar;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC0351Vt
    public final void A07() {
        if (this.A00.isPressed()) {
            this.A00.postDelayed(this, aB.A06(this.A00));
        } else {
            this.A00.setPressed(true);
            this.A00.postOnAnimationDelayed(aB.A07(this.A00), 250L);
        }
    }
}
