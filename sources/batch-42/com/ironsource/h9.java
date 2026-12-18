package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h9 implements of {
    private final String a;
    private final String b;
    private final boolean c;
    private final ip d;

    public h9() {
        this(null, null, false, null, 15, null);
    }

    public h9(String str, String str2, boolean z, ip ipVar) {
        wh.p.g(str, gu.a);
        wh.p.g(str2, "cacheFolder");
        wh.p.g(ipVar, "rootFolder");
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = ipVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ h9(String str, String str2, boolean z, ip ipVar, int i, wh.i iVar) {
        str = (i & 1) != 0 ? VersionInfo.MAVEN_GROUP : str;
        this(str, (i & 2) != 0 ? VersionInfo.MAVEN_GROUP : str2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? new ip(str) : ipVar);
    }

    @Override // com.ironsource.of
    public ip a() {
        return this.d;
    }

    @Override // com.ironsource.of
    public String b() {
        return this.b;
    }

    @Override // com.ironsource.of
    public String c() {
        return this.a;
    }

    @Override // com.ironsource.of
    public boolean d() {
        return this.c;
    }
}
