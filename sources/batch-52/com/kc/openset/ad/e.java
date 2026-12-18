package com.kc.openset.ad;

import com.jiagu.sdk.OSETSDKProtected;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class e implements Interceptor {
    static {
        OSETSDKProtected.interface11(151);
    }

    @Override // okhttp3.Interceptor
    public native Response intercept(Interceptor.Chain chain) throws IOException;
}
