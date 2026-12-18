package io.bidmachine.util.network;

/* JADX INFO: compiled from: Method.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public enum Method {
    Get("GET"),
    Post("POST");

    private final String networkName;

    public final String getNetworkName() {
        return this.networkName;
    }

    Method(String str) {
        this.networkName = str;
    }
}
