package com.applovin.impl;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b4 {
    private final String a;
    private Map b;

    public static b4 a(String str) {
        return a(str, null);
    }

    public static b4 a(String str, Map map) {
        return new b4(str, map);
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return "PendingReward{result='" + this.a + "'params='" + this.b + "'}";
    }

    private b4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public Map a() {
        return this.b;
    }
}
