package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.internal.bridge.gms.AdvertisingId;
import com.facebook.ads.redexgen.X.SU;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class XV implements SU {
    public final /* synthetic */ AdvertisingId A00;
    public final /* synthetic */ XN A01;

    public XV(XN xn, AdvertisingId advertisingId) {
        this.A01 = xn;
        this.A00 = advertisingId;
    }

    public final boolean AAO() {
        return this.A00.isLimitAdTracking();
    }

    public final String getId() {
        return this.A00.getId();
    }
}
