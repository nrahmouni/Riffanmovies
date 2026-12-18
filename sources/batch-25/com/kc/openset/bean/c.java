package com.kc.openset.bean;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.advertisers.bash.BaseConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class c {
    private final Class<? extends BaseConfig> a;
    private final String b;
    private final String c;
    private final String d;
    private final boolean e;
    private final List<String> f;

    @com.qihoo.SdkProtected.OSETSDK.a
    public static final class b {
        private Class<? extends BaseConfig> a;
        private String b;
        private String c;
        private String d;
        private boolean e;
        private List<String> f;

        static {
            OSETSDKProtected.interface11(241);
        }

        public static native /* synthetic */ Class a(b bVar);

        public static native /* synthetic */ String b(b bVar);

        public static native /* synthetic */ String c(b bVar);

        public static native /* synthetic */ List d(b bVar);

        public static native /* synthetic */ String e(b bVar);

        public static native /* synthetic */ boolean f(b bVar);

        public native b a(Class<? extends BaseConfig> cls);

        public native b a(String str);

        public native b a(boolean z);

        public native b a(String... strArr);

        public native c a();

        public native b b(String str);

        public native b c(String str);
    }

    static {
        OSETSDKProtected.interface11(242);
    }

    private c(b bVar) {
        this.a = b.a(bVar);
        this.b = b.b(bVar);
        this.c = b.c(bVar);
        this.f = b.d(bVar);
        this.d = b.e(bVar);
        this.e = b.f(bVar);
    }

    public native String a();

    public native String b();

    public native List<String> c();

    public native String d();

    public native Class<? extends BaseConfig> e();

    public native boolean f();

    public native String toString();
}
