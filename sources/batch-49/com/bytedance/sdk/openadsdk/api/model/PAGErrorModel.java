package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class PAGErrorModel {
    private final int IlO;
    private final String MY;

    public int getErrorCode() {
        return this.IlO;
    }

    public String getErrorMessage() {
        return this.MY;
    }

    public PAGErrorModel(int i, String str) {
        this.IlO = i;
        this.MY = str;
    }
}
