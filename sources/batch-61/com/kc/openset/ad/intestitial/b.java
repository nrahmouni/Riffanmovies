package com.kc.openset.ad.intestitial;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.BaseAdCache;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.config.AdapterType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b extends BaseAdCache {
    private static volatile b a;

    static {
        OSETSDKProtected.interface11(163);
    }

    public static native b a();

    @Override // com.kc.openset.ad.BaseAdCache
    public native AdType getAdType();

    @Override // com.kc.openset.ad.BaseAdCache
    public native AdapterType getAdapterType();
}
