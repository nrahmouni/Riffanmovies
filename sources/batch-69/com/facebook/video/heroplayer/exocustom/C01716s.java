package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Or;
import com.facebook.ads.redexgen.X.Xg;
import com.facebook.ads.redexgen.X.hK;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01716s extends Or<hK> {
    public C01716s(hK hKVar) {
        super(hKVar);
    }

    public final void A07() {
        hK hKVar = (hK) A08();
        if (hKVar == null) {
            return;
        }
        if (Xg.A02(hK.A01(hKVar))) {
            hKVar.A07();
        } else {
            hK.A00(hKVar).postDelayed(hK.A02(hKVar), 5000L);
        }
    }
}
