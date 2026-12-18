package com.ironsource;

import com.ironsource.sdk.utils.SDKUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class kg {
    public final String a() {
        String str = lo.f;
        wh.p.f(str, "OMID_LIB_VERSION");
        return str;
    }

    public final String b() {
        return "7";
    }

    public final String c() {
        String sDKVersion = SDKUtils.getSDKVersion();
        wh.p.f(sDKVersion, "getSDKVersion()");
        return sDKVersion;
    }
}
