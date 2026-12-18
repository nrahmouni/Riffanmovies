package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class OI implements ZY {
    public final /* synthetic */ OD A00;

    public OI(OD od) {
        this.A00 = od;
    }

    public final void AES(String str) {
        this.A00.A0C.setProgress(100);
        this.A00.A05 = false;
    }

    public final void AEU(String str) {
        this.A00.A05 = true;
        this.A00.A0B.setUrl(str);
    }

    public final void AEq(int i) {
        if (this.A00.A05) {
            this.A00.A0C.setProgress(i);
        }
    }

    public final void AEt(String str) {
        this.A00.A0B.setTitle(str);
    }

    public final void AEw() {
        this.A00.A0A.ACf(14);
    }
}
