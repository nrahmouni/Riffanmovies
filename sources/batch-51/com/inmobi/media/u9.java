package com.inmobi.media;

import com.inmobi.commons.core.configs.SignalsConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class u9 {
    public final String a;
    public final String b;
    public final SignalsConfig.NovatiqConfig c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u9)) {
            return false;
        }
        u9 u9Var = (u9) obj;
        return wh.p.b(this.a, u9Var.a) && wh.p.b("i6i", "i6i") && wh.p.b(this.b, u9Var.b) && wh.p.b("inmobi", "inmobi") && wh.p.b(this.c, u9Var.c);
    }

    public u9(String str, String str2, SignalsConfig.NovatiqConfig novatiqConfig) {
        wh.p.g(str, "hyperId");
        wh.p.g("i6i", "sspId");
        wh.p.g(str2, "spHost");
        wh.p.g("inmobi", "pubId");
        wh.p.g(novatiqConfig, "novatiqConfig");
        this.a = str;
        this.b = str2;
        this.c = novatiqConfig;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((((this.b.hashCode() + (((this.a.hashCode() * 31) + 102684) * 31)) * 31) - 1183962098) * 31);
    }

    public final String toString() {
        return "NovatiqData(hyperId=" + this.a + ", sspId=i6i, spHost=" + this.b + ", pubId=inmobi, novatiqConfig=" + this.c + ')';
    }
}
