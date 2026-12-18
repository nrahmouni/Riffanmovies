package com.kc.openset.ad;

import com.jiagu.sdk.OSETSDKProtected;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@com.qihoo.SdkProtected.OSETSDK.a
public class NativeViewConfig {
    private final int advertiserTextViewId;
    private final int bodyTextViewId;
    private final int callToActionButtonId;
    private final int iconImageViewId;
    private final int layout;
    private final int mediaContentViewGroupId;
    private final int optionsContentViewGroupId;
    private final int startRatingContentViewGroupId;
    private final int titleTextViewId;

    @com.qihoo.SdkProtected.OSETSDK.a
    public static class Builder {
        private int advertiserTextViewId;
        private int bodyTextViewId;
        private int callToActionButtonId;
        private int iconImageViewId;
        private final int layout;
        private int mediaContentViewGroupId;
        private int optionsContentViewGroupId;
        private int startRatingContentViewGroupId;
        private int titleTextViewId;

        static {
            OSETSDKProtected.interface11(35);
        }

        public Builder(int i) {
            this.layout = i;
        }

        public static native /* synthetic */ int access$000(Builder builder);

        public static native /* synthetic */ int access$100(Builder builder);

        public static native /* synthetic */ int access$200(Builder builder);

        public static native /* synthetic */ int access$300(Builder builder);

        public static native /* synthetic */ int access$400(Builder builder);

        public static native /* synthetic */ int access$500(Builder builder);

        public static native /* synthetic */ int access$600(Builder builder);

        public static native /* synthetic */ int access$700(Builder builder);

        public static native /* synthetic */ int access$800(Builder builder);

        public native NativeViewConfig build();

        public native Builder setAdvertiserTextViewId(int i);

        public native Builder setBodyTextViewId(int i);

        public native Builder setCallToActionButtonId(int i);

        public native Builder setIconImageViewId(int i);

        public native Builder setMediaContentViewGroupId(int i);

        public native Builder setOptionsContentViewGroupId(int i);

        public native Builder setStarRatingContentViewGroupId(int i);

        public native Builder setTitleTextViewId(int i);
    }

    static {
        OSETSDKProtected.interface11(37);
    }

    private NativeViewConfig(Builder builder) {
        this.layout = Builder.access$000(builder);
        this.titleTextViewId = Builder.access$100(builder);
        this.bodyTextViewId = Builder.access$200(builder);
        this.startRatingContentViewGroupId = Builder.access$300(builder);
        this.advertiserTextViewId = Builder.access$400(builder);
        this.iconImageViewId = Builder.access$500(builder);
        this.mediaContentViewGroupId = Builder.access$600(builder);
        this.optionsContentViewGroupId = Builder.access$700(builder);
        this.callToActionButtonId = Builder.access$800(builder);
    }

    public native int getAdvertiserTextViewId();

    public native int getBodyTextViewId();

    public native int getCallToActionButtonId();

    public native int getIconImageViewId();

    public native int getLayout();

    public native int getMediaContentViewGroupId();

    public native int getOptionsContentViewGroupId();

    public native int getStartRatingContentViewGroupId();

    public native int getTitleTextViewId();
}
