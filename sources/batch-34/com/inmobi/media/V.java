package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class V {
    public final S0 a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final byte e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v = (V) obj;
        return wh.p.b(this.a, v.a) && wh.p.b(this.b, v.b) && wh.p.b(this.c, v.c) && wh.p.b(this.d, v.d) && this.e == v.e;
    }

    public V(S0 s0, String str, Boolean bool, String str2, byte b) {
        wh.p.g(s0, "adUnitTelemetry");
        this.a = s0;
        this.b = str;
        this.c = bool;
        this.d = str2;
        this.e = b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.d;
        return Byte.hashCode(this.e) + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "AdNotReadyMetadata(adUnitTelemetry=" + this.a + ", creativeType=" + this.b + ", isRewarded=" + this.c + ", markupType=" + this.d + ", adState=" + ((int) this.e) + ')';
    }
}
