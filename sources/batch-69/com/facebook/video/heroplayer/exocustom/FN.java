package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.ce;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class FN implements ce {
    public final /* synthetic */ C00923r A00;

    public FN(C00923r c00923r) {
        this.A00 = c00923r;
    }

    public final void A9d() {
        if (this.A00.A03 instanceof C01305d) {
            ((C01305d) this.A00.A03).A1W();
            Ua.A02(UZ.A0e, null, ((G2) this.A00).A02.A25(), ((G2) this.A00).A04.A0A());
        }
    }

    public final void AJF() {
        if (this.A00.A03 instanceof C01305d) {
            ((C01305d) this.A00.A03).A1a(this.A00.A0M);
            Ua.A02(UZ.A0e, null, ((G2) this.A00).A02.A25(), ((G2) this.A00).A04.A0A());
        }
        this.A00.A0k();
    }

    public final void AJT() {
        this.A00.A0c();
        if (this.A00.A03 instanceof C01305d) {
            ((C01305d) this.A00.A03).getAdDetailsView().setVisibility(8);
        }
    }
}
