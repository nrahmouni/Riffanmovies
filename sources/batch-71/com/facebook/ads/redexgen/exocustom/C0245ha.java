package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.AdError;
import com.facebook.ads.redexgen.X.NH;
import com.facebook.ads.redexgen.X.Re;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0245ha implements Re {
    public final /* synthetic */ NH A00;

    public C0245ha(NH nh) {
        this.A00 = nh;
    }

    public final void ACM() {
        NH.A02(this.A00).ACG();
    }

    public final void ACN() {
        NH.A02(this.A00).ACF(AdError.CACHE_ERROR);
    }
}
