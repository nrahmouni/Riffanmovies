package com.inmobi.media;

import com.inmobi.commons.core.configs.RootConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class S1 {
    public String a;
    public long b;
    public int c;
    public String d;

    public S1(String str, String str2) {
        wh.p.g(str, "eventType");
        this.a = str;
        this.d = str2;
        this.b = System.currentTimeMillis();
    }

    public final String a() {
        String str = this.d;
        return str == null ? RootConfig.DEFAULT_URL : str;
    }
}
