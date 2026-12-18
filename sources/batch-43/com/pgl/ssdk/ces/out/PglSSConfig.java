package com.pgl.ssdk.ces.out;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class PglSSConfig {
    public static final int COLLECT_MODE_DEFAULT = 0;
    public static final int COLLECT_MODE_ML_MINIMIZE = 1;
    public static final String CUSTOMINFO_KEY_ALLOWED_FIELDS = "fields_allowed";
    public static final String CUSTOMINFO_KEY_CHECKCLAZZ = "check_clz";
    public static final String CUSTOMINFO_KEY_IPV6 = "key_ipv6";
    public static final String CUSTOMINFO_KEY_SEC_CONFIG_STR = "sec_config";
    public static final String CUSTOMINFO_KEY_TARGET_IDC = "target-idc";
    public static final String CUSTOMINFO_KEY_TRANSFER_HOST = "key_transfer_host";
    public static final int OVREGION_TYPE_SG = 2;
    public static final int OVREGION_TYPE_UNKNOWN = -1;
    public static final int OVREGION_TYPE_VA = 1;
    private String a;
    private final int b;
    private final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f87d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, Object> f88e;
    private PglSSCallBack f;

    public static class Builder {
        private String a;
        private int b = -1;
        private int c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f89d;

        public PglSSConfig build() {
            if (TextUtils.isEmpty(this.a)) {
                return null;
            }
            return new PglSSConfig(this.a, this.b, this.c, this.f89d);
        }

        public Builder setAdsdkVersion(String str) {
            this.f89d = str;
            return this;
        }

        public Builder setAppId(String str) {
            this.a = str;
            return this;
        }

        public Builder setCollectMode(int i) {
            this.c = i;
            return this;
        }

        public Builder setOVRegionType(int i) {
            this.b = i;
            return this;
        }
    }

    private PglSSConfig(String str, int i, int i2, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.f87d = str2;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getAdSdkVersion() {
        return this.f87d;
    }

    public String getAppId() {
        return this.a;
    }

    public PglSSCallBack getCallBack() {
        return this.f;
    }

    public int getCollectMode() {
        return this.c;
    }

    public Map<String, Object> getCustomInfo() {
        return this.f88e;
    }

    public int getOVRegionType() {
        return this.b;
    }

    public void setCallBack(PglSSCallBack pglSSCallBack) {
        this.f = pglSSCallBack;
    }

    public void setCustomInfo(Map<String, Object> map) {
        this.f88e = map;
    }
}
