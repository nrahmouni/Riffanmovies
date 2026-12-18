package com.fyber.inneractive.sdk.network;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public enum r0 {
    EVENT_TABLE("sdk_event_"),
    ERROR_TABLE("sdk_error_");

    private final String tableName;

    public final String a() {
        return this.tableName;
    }

    r0(String str) {
        this.tableName = str;
    }
}
