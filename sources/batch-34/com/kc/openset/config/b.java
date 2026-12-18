package com.kc.openset.config;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.config.AdapterType;
import com.kc.openset.bean.InitConfigBean;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b {
    private static final List<InitConfigBean> a;
    private static final List<com.kc.openset.bean.b> b;

    static {
        OSETSDKProtected.interface11(277);
        a = new ArrayList();
        b = new ArrayList();
    }

    public static native InitConfigBean a(String str);

    public static native com.kc.openset.bean.b a(String str, AdapterType adapterType);

    public static native List<InitConfigBean> a();

    private static native void b();

    private static native void c();
}
