package com.ironsource;

import com.ironsource.sdk.IronSourceNetwork;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ao implements zn {
    public String a() {
        String version = IronSourceNetwork.getVersion();
        wh.p.f(version, "getVersion()");
        return version;
    }

    public void a(vj vjVar, bo boVar) {
        wh.p.g(vjVar, "adInstance");
        wh.p.g(boVar, "loadParams");
        IronSourceNetwork.loadAd(vjVar, boVar.a());
    }
}
