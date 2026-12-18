package com.ironsource;

import com.inmobi.commons.core.configs.RootConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class xg {
    private int a;
    private int b;
    private String c;

    public xg() {
        this.a = 0;
        this.b = 0;
        this.c = RootConfig.DEFAULT_URL;
    }

    public xg(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public int a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }

    public int c() {
        return this.a;
    }

    public boolean d() {
        return this.b > 0 && this.a > 0;
    }

    public boolean e() {
        return this.b == 0 && this.a == 0;
    }

    public String toString() {
        return this.c;
    }
}
