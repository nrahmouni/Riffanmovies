package com.bytedance.sdk.openadsdk.xF;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public enum tV {
    TYPE_2G("2g"),
    TYPE_3G("3g"),
    TYPE_4G("4g"),
    TYPE_5G("5g"),
    TYPE_WIFI("wifi"),
    TYPE_MOBILE("mobile"),
    TYPE_UNKNOWN("unknown");

    private String lEW;

    @Override // java.lang.Enum
    public String toString() {
        return this.lEW;
    }

    tV(String str) {
        this.lEW = str;
    }
}
