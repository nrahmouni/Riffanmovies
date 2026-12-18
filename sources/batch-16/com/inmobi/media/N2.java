package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class N2 {
    public final byte a;
    public final String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N2)) {
            return false;
        }
        N2 n2 = (N2) obj;
        return this.a == n2.a && wh.p.b(this.b, n2.b);
    }

    public final int hashCode() {
        int iHashCode = Byte.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ConfigError(errorCode=" + ((int) this.a) + ", errorMessage=" + this.b + ')';
    }

    public N2(byte b, String str) {
        this.a = b;
        this.b = str;
    }
}
