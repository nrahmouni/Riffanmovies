package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.6g;
import com.facebook.ads.redexgen.X.QT;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0220fz extends QT {
    public boolean A00 = false;
    public final /* synthetic */ AbstractC0219fy A01;

    public C0220fz(AbstractC0219fy abstractC0219fy) {
        this.A01 = abstractC0219fy;
    }

    public final void A0L(6g r2, int i) {
        super.A0L(r2, i);
        if (i == 0 && this.A00) {
            this.A00 = false;
            this.A01.A0F();
        }
    }

    public final void A0M(6g r2, int i, int i2) {
        if (i != 0 || i2 != 0) {
            this.A00 = true;
        }
    }
}
