package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.redexgen.X.6r;
import com.facebook.ads.redexgen.X.7B;
import com.facebook.ads.redexgen.X.NU;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.Vt;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class hJ extends Vt {
    public final /* synthetic */ 7B A00;
    public final /* synthetic */ NU A01;
    public final /* synthetic */ 6r A02;

    public hJ(6r r1, NU nu, 7B r3) {
        this.A02 = r1;
        this.A01 = nu;
        this.A00 = r3;
    }

    public final void A07() {
        this.A02.A0T(this.A01);
        this.A02.A0Q(this.A00);
        this.A02.A00 = null;
        AdErrorType adErrorType = AdErrorType.RV_AD_TIMEOUT;
        this.A02.A0B.A0F().A5Y(adErrorType.getErrorCode(), adErrorType.getDefaultErrorMessage());
        this.A02.A07.A0G(new V1(adErrorType, ""));
    }
}
