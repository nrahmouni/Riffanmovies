package com.kc.openset.ad.interstital_horizontal;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.BaseAdCache;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.config.AdapterType;
import com.kc.openset.ad.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b extends BaseAdCache {
    private static volatile b a;

    static {
        OSETSDKProtected.interface11(159);
    }

    public static native b a();

    public native void bindOtherData(f fVar);

    public native AdType getAdType();

    public native AdapterType getAdapterType();
}
