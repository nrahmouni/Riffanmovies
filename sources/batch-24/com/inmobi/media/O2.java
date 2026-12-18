package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class O2 {
    public final Config a;
    public final J2 b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O2)) {
            return false;
        }
        O2 o2 = (O2) obj;
        return wh.p.b(this.a, o2.a) && wh.p.b(this.b, o2.b);
    }

    public O2(Config config, J2 j2) {
        wh.p.g(config, "config");
        this.a = config;
        this.b = j2;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        J2 j2 = this.b;
        return iHashCode + (j2 == null ? 0 : j2.hashCode());
    }

    public final String toString() {
        return "ConfigFetchInputs(config=" + this.a + ", listener=" + this.b + ')';
    }
}
