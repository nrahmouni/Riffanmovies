package com.kc.openset.bean;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.bridge.AdBridge;
import com.kc.openset.ad.config.AdapterType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class b {
    private final Class<? extends AdBridge> a;
    private final String b;
    private final AdapterType c;

    /* JADX INFO: renamed from: com.kc.openset.bean.b$b, reason: collision with other inner class name */
    @com.qihoo.SdkProtected.OSETSDK.a
    public static final class C0012b {
        private Class<? extends AdBridge> a;
        private String b;
        private AdapterType c;

        static {
            OSETSDKProtected.interface11(238);
        }

        public static native /* synthetic */ Class a(C0012b c0012b);

        public static native /* synthetic */ String b(C0012b c0012b);

        public static native /* synthetic */ AdapterType c(C0012b c0012b);

        public native C0012b a(AdapterType adapterType);

        public native C0012b a(Class<? extends AdBridge> cls);

        public native C0012b a(String str);

        public native b a();
    }

    static {
        OSETSDKProtected.interface11(239);
    }

    private b(C0012b c0012b) {
        this.a = C0012b.a(c0012b);
        this.b = C0012b.b(c0012b);
        this.c = C0012b.c(c0012b);
    }

    public native AdapterType a();

    public native String b();

    public native Class<? extends AdBridge> c();
}
