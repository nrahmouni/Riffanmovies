package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.redexgen.X.6y;
import com.facebook.ads.redexgen.X.NU;
import com.facebook.ads.redexgen.X.V1;
import com.facebook.ads.redexgen.X.Vt;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class hP extends Vt {
    public final /* synthetic */ iS A00;
    public final /* synthetic */ NU A01;
    public final /* synthetic */ 6y A02;

    public hP(6y r1, NU nu, iS iSVar) {
        this.A02 = r1;
        this.A01 = nu;
        this.A00 = iSVar;
    }

    public final void A07() {
        this.A02.A0T(this.A01);
        this.A02.A0Q(this.A00);
        this.A02.A00 = null;
        V1 v1A00 = V1.A00(AdErrorType.INTERSTITIAL_AD_TIMEOUT);
        this.A02.A0B.A0F().A5Y(v1A00.A03().getErrorCode(), v1A00.A04());
        this.A02.A07.A0G(v1A00);
    }
}
