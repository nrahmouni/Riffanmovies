package com.kc.openset.bean;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.advertisers.bash.BaseConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class InitConfigBean {
    private final BaseConfig a;
    private final String b;
    private final String c;
    private final String d;
    private final List<String> e;
    private final boolean f;
    private final boolean g;
    private InitStatus h;
    private String i;
    private String j;
    private volatile boolean k;

    @com.qihoo.SdkProtected.OSETSDK.a
    public enum InitStatus {
        INIT_STATUS_NORMAL,
        INIT_STATUS_INITIALIZING,
        INIT_STATUS_INIT_SUCCESS,
        INIT_STATUS_INIT_FAIL
    }

    @com.qihoo.SdkProtected.OSETSDK.a
    public static final class b {
        private BaseConfig a;
        private String b;
        private String c;
        private String d;
        private boolean e;
        private boolean f;
        private List<String> g;

        static {
            OSETSDKProtected.interface11(226);
        }

        public static native /* synthetic */ BaseConfig a(b bVar);

        public static native /* synthetic */ String b(b bVar);

        public static native /* synthetic */ String c(b bVar);

        public static native /* synthetic */ String d(b bVar);

        public static native /* synthetic */ boolean e(b bVar);

        public static native /* synthetic */ boolean f(b bVar);

        public static native /* synthetic */ List g(b bVar);

        public native b a(BaseConfig baseConfig);

        public native b a(String str);

        public native b a(List<String> list);

        public native b a(boolean z);

        public native InitConfigBean a();

        public native b b(String str);

        public native b b(boolean z);

        public native b c(String str);
    }

    static {
        OSETSDKProtected.interface11(227);
    }

    private InitConfigBean(b bVar) {
        this.h = InitStatus.INIT_STATUS_NORMAL;
        this.a = b.a(bVar);
        this.b = b.b(bVar);
        this.c = b.c(bVar);
        this.d = b.d(bVar);
        this.f = b.e(bVar);
        this.g = b.f(bVar);
        this.e = b.g(bVar);
    }

    public native String a();

    public native void a(InitStatus initStatus);

    public native void a(String str);

    public native void a(boolean z);

    public native String b();

    public native void b(String str);

    public native String c();

    public native List<String> d();

    public native InitStatus e();

    public native BaseConfig f();

    public native String g();

    public native String h();

    public native boolean i();

    public native boolean j();

    public native boolean k();

    public native String toString();
}
