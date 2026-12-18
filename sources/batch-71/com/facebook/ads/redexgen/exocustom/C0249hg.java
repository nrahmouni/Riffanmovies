package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.AdError;
import com.facebook.ads.redexgen.X.NG;
import com.facebook.ads.redexgen.X.NH;
import com.facebook.ads.redexgen.X.S7;
import com.facebook.ads.redexgen.X.U7;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0249hg implements S7 {
    public final /* synthetic */ AbstractC0263hy A00;
    public final /* synthetic */ NG A01;
    public final /* synthetic */ NH A02;
    public final /* synthetic */ dL A03;
    public final /* synthetic */ boolean A04;

    public C0249hg(NH nh, dL dLVar, boolean z, AbstractC0263hy abstractC0263hy, NG ng) {
        this.A02 = nh;
        this.A03 = dLVar;
        this.A04 = z;
        this.A00 = abstractC0263hy;
        this.A01 = ng;
    }

    private void A00(boolean z) {
        if (z) {
            if (U7.A1l(this.A03) && this.A04) {
                NH.A05(this.A02).add(AbstractC0113bu.A01(this.A03, this.A00, 1, new C0250hh(this)));
                return;
            } else {
                this.A01.ACG();
                return;
            }
        }
        this.A01.ACF(AdError.CACHE_ERROR);
    }

    public final void ACh() {
        A00(false);
    }

    public final void ACq() {
        A00(true);
    }
}
