package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.f2;
import com.facebook.ads.redexgen.X.fC;
import com.facebook.ads.redexgen.X.fK;
import com.facebook.ads.redexgen.X.fP;
import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0277Bi implements fK {
    public final By A00;
    public final fP A01;

    public AbstractC0277Bi(By by, fP fPVar) {
        this.A00 = by;
        this.A01 = fPVar;
    }

    public void A45(Map<f2, fP> map, Map<SyncModifiableBundle, fC> map2) {
        map.put(this.A00, this.A01);
    }
}
