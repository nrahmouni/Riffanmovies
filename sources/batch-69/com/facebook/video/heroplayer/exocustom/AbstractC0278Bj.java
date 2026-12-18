package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.f2;
import com.facebook.ads.redexgen.X.fC;
import com.facebook.ads.redexgen.X.fK;
import com.facebook.ads.redexgen.X.fP;
import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0278Bj implements fK {
    public final fC A00;
    public final AbstractC00501z A01;

    public AbstractC0278Bj(AbstractC00501z abstractC00501z, fC fCVar) {
        this.A01 = abstractC00501z;
        this.A00 = fCVar;
    }

    public void A45(Map<f2, fP> map, Map<SyncModifiableBundle, fC> map2) {
        map2.put(null, this.A00);
    }
}
