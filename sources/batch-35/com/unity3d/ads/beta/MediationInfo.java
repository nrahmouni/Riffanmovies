package com.unity3d.ads.beta;

import wh.p;

/* JADX INFO: compiled from: MediationInfo.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class MediationInfo {
    private final String adapterVersion;
    private final String name;
    private final String version;

    public MediationInfo(String str, String str2, String str3) {
        p.g(str, "name");
        p.g(str2, "version");
        p.g(str3, "adapterVersion");
        this.name = str;
        this.version = str2;
        this.adapterVersion = str3;
    }

    public final String getAdapterVersion() {
        return this.adapterVersion;
    }

    public final String getName() {
        return this.name;
    }

    public final String getVersion() {
        return this.version;
    }
}
