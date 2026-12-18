package com.kc.openset.ad.reward;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.OnVerifyResultListener;
import com.kc.openset.ad.BaseAdCache;
import com.kc.openset.ad.config.AdType;
import com.kc.openset.ad.config.AdapterType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class a extends BaseAdCache {
    private static volatile a a;

    static {
        OSETSDKProtected.interface11(180);
    }

    public static native a a();

    public native AdType getAdType();

    public native AdapterType getAdapterType();

    public native void verify(String str, OnVerifyResultListener onVerifyResultListener);
}
