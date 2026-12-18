package com.mgs.carparking.netbean;

import java.io.Serializable;

/* JADX INFO: compiled from: ApiconfEntry.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ApiconfEntry implements Serializable {
    private String api;
    private int is_open;

    public final String getApi() {
        return this.api;
    }

    public final int is_open() {
        return this.is_open;
    }

    public final void setApi(String str) {
        this.api = str;
    }

    public final void set_open(int i) {
        this.is_open = i;
    }
}
