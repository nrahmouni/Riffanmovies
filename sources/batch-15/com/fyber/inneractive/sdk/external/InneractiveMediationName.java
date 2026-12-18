package com.fyber.inneractive.sdk.external;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public enum InneractiveMediationName {
    ADMOB("admob"),
    DFP("dfp"),
    FYBER("fyber"),
    OTHER("other");

    public final String key;

    public String getKey() {
        return this.key;
    }

    InneractiveMediationName(String str) {
        this.key = str;
    }
}
