package com.kc.openset.advertisers.bash;

import com.jiagu.sdk.OSETSDKProtected;
import com.kc.openset.ad.base.bridge.AdBridge;
import com.kc.openset.ad.base.bridge.BaseAdBridge;
import com.kc.openset.ad.config.AdapterType;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class OriginalLoadConfigBeanBridge {
    private final AdapterType adapterType;
    private final String advertisers;
    private final Class<? extends BaseAdBridge> sdkAdapterClass;

    @com.qihoo.SdkProtected.OSETSDK.a
    public static final class Builder {
        private AdapterType adapterType;
        private String advertisers;
        private Class<? extends BaseAdBridge> sdkAdapterClass;

        static {
            OSETSDKProtected.interface11(191);
        }

        public static native /* synthetic */ Class access$000(Builder builder);

        public static native /* synthetic */ String access$100(Builder builder);

        public static native /* synthetic */ AdapterType access$200(Builder builder);

        public native OriginalLoadConfigBeanBridge build();

        public native Builder setAdapterType(AdapterType adapterType);

        public native Builder setAdvertisers(String str);

        public native Builder setSdkAdapterClass(Class<? extends BaseAdBridge> cls);
    }

    static {
        OSETSDKProtected.interface11(193);
    }

    private OriginalLoadConfigBeanBridge(Builder builder) {
        this.sdkAdapterClass = Builder.access$000(builder);
        this.advertisers = Builder.access$100(builder);
        this.adapterType = Builder.access$200(builder);
    }

    public native AdapterType getAdapterType();

    public native String getAdvertisers();

    public native Class<? extends AdBridge> getSdkAdapterClass();
}
