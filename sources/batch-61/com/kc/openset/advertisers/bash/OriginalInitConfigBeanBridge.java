package com.kc.openset.advertisers.bash;

import com.jiagu.sdk.OSETSDKProtected;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class OriginalInitConfigBeanBridge {
    private final String advertisers;
    private final String advertisersName;
    private final List<String> checkPackageList;
    private final String miniSupportVersion;
    private final boolean preInit;
    private final Class<? extends BaseConfig> sdkConfigClass;

    @com.qihoo.SdkProtected.OSETSDK.a
    public static final class Builder {
        private String advertisers;
        private String advertisersName;
        private List<String> checkPackageList;
        private String miniSupportVersion;
        private boolean preInit;
        private Class<? extends BaseConfig> sdkConfigClass;

        static {
            OSETSDKProtected.interface11(188);
        }

        public static native /* synthetic */ Class access$000(Builder builder);

        public static native /* synthetic */ String access$100(Builder builder);

        public static native /* synthetic */ String access$200(Builder builder);

        public static native /* synthetic */ List access$300(Builder builder);

        public static native /* synthetic */ String access$400(Builder builder);

        public static native /* synthetic */ boolean access$500(Builder builder);

        public native OriginalInitConfigBeanBridge build();

        public native Builder setAdvertisers(String str);

        public native Builder setAdvertisersName(String str);

        public native Builder setCheckPackageList(String... strArr);

        public native Builder setMiniSupportVersion(String str);

        public native Builder setPreInit(boolean z);

        public native Builder setSdkConfigClass(Class<? extends BaseConfig> cls);
    }

    static {
        OSETSDKProtected.interface11(190);
    }

    private OriginalInitConfigBeanBridge(Builder builder) {
        this.sdkConfigClass = Builder.access$000(builder);
        this.advertisers = Builder.access$100(builder);
        this.advertisersName = Builder.access$200(builder);
        this.checkPackageList = Builder.access$300(builder);
        this.miniSupportVersion = Builder.access$400(builder);
        this.preInit = Builder.access$500(builder);
    }

    public native String getAdvertisers();

    public native String getAdvertisersName();

    public native List<String> getCheckPackageList();

    public native String getMiniSupportVersion();

    public native Class<? extends BaseConfig> getSdkConfigClass();

    public native boolean isPreInit();

    public native String toString();
}
