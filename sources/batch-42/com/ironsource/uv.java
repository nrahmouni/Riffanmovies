package com.ironsource;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class uv implements uc {
    private final ip a;
    private final String b;

    public uv(ip ipVar, String str) {
        wh.p.g(ipVar, "folderRootUrl");
        wh.p.g(str, "version");
        this.a = ipVar;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    @Override // com.ironsource.uc
    public String value() {
        return this.a.a() + "/versions/" + this.b + "/mobileController.html";
    }
}
