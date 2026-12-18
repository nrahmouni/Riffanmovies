package com.facebook.video.heroplayer.exocustom;

import android.text.TextUtils;
import com.facebook.ads.redexgen.X.N3;
import com.facebook.ads.redexgen.X.NI;
import com.facebook.ads.redexgen.X.Nw;
import com.facebook.ads.redexgen.X.X0;
import com.facebook.ads.redexgen.X.Zp;
import com.facebook.ads.redexgen.X.eW;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class F3 extends eW {
    public final /* synthetic */ C00913q A00;

    public F3(C00913q c00913q) {
        this.A00 = c00913q;
    }

    public final void A03() {
        if (!this.A00.A0E.A07()) {
            this.A00.setImpressionRecordingFlag(this.A00.A0E);
            if (!TextUtils.isEmpty(this.A00.A0A)) {
                ((NI) this.A00).A0C.AB5(this.A00.A0A, new Zp().A03(this.A00.A09).A02(this.A00.A0E).A04(((NI) this.A00).A0A.A0u()).A05());
                N3.A07(((NI) this.A00).A0A.A21(), this.A00.A0D);
                this.A00.A0D.A0F().A3D();
                Nw.A02(this.A00.A03.A0t(), X0.A00(((NI) this.A00).A0A.A0v()));
            }
        }
    }
}
