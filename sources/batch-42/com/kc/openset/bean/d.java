package com.kc.openset.bean;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.bridge.AdBridge;
import com.kc.openset.ad.config.AdapterType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class d {
    private final Class<? extends AdBridge> a;
    private final String b;
    private final AdapterType c;

    @com.qihoo.SdkProtected.OSETSDK.a
    public static final class b {
        private Class<? extends AdBridge> a;
        private String b;
        private AdapterType c;

        static {
            OSETSDKProtected.interface11(244);
        }

        public static native /* synthetic */ Class a(b bVar);

        public static native /* synthetic */ String b(b bVar);

        public static native /* synthetic */ AdapterType c(b bVar);

        public native b a(AdapterType adapterType);

        public native b a(Class<? extends AdBridge> cls);

        public native b a(String str);

        public native d a();
    }

    static {
        OSETSDKProtected.interface11(245);
    }

    private d(b bVar) {
        this.a = b.a(bVar);
        this.b = b.b(bVar);
        this.c = b.c(bVar);
    }

    public native AdapterType a();

    public native String b();

    public native Class<? extends AdBridge> c();
}
