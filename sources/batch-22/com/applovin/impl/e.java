package com.applovin.impl;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class e {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f44b;
    private final Map c;
    private final boolean d;

    public e(String str, String str2) {
        this(str, str2, null, false);
    }

    public e(String str, String str2, Map map, boolean z) {
        this.a = str;
        this.f44b = str2;
        this.c = map;
        this.d = z;
    }

    public String a() {
        return this.f44b;
    }

    public Map b() {
        return this.c;
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        return "AdEventPostback{url='" + this.a + "', backupUrl='" + this.f44b + "', headers='" + this.c + "', shouldFireInWebView='" + this.d + "'}";
    }
}
