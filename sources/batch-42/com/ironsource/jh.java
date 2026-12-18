package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class jh {
    public static final int c = 1001;
    private String a;
    private int b;

    public jh(int i, String str) {
        this.b = i;
        this.a = str == null ? VersionInfo.MAVEN_GROUP : str;
    }

    public int a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        return "error - code:" + this.b + ", message:" + this.a;
    }
}
