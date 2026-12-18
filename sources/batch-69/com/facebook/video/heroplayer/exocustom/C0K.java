package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.cn;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.eX;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0K, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0K extends C00070h {
    public C01455s A00;
    public List<cn> A01;

    public C0K(dL dLVar) {
        super(dLVar);
        this.A00 = new C01455s(this, 1, null, null, null);
    }

    public final void A20(eX eXVar) {
        if (this.A00 != null) {
            this.A00.A0c(eXVar);
        }
    }

    public C01455s getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList arrayList) {
        this.A01 = arrayList;
        this.A00.A0d(this.A01);
    }
}
