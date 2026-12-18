package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ov, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0174Ov implements X5 {
    public int A00;
    public final X5 A01;

    public C0174Ov(X5 x5, int i) {
        this.A01 = x5;
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.X.X5
    public final void AGO(String str) {
        if (this.A00 > 0) {
            this.A01.AGO(str);
            this.A00--;
        }
    }

    @Override // com.facebook.ads.redexgen.X.X5
    public final void flush() {
        this.A01.flush();
    }
}
