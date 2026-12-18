package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0177Oy implements X5 {
    public int A00;
    public final X5 A01;
    public final X5 A02;

    public C0177Oy(X5 x5, int i, X5 x6) {
        this.A01 = x5;
        this.A00 = i;
        this.A02 = x6;
    }

    @Override // com.facebook.ads.redexgen.X.X5
    public final void AGO(String str) {
        if (this.A00 > 0) {
            this.A01.AGO(str);
            this.A01.flush();
            this.A00--;
            return;
        }
        this.A02.AGO(str);
    }

    @Override // com.facebook.ads.redexgen.X.X5
    public final void flush() {
        this.A02.flush();
    }
}
