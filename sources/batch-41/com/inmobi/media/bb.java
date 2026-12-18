package com.inmobi.media;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class bb {
    public final Y a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final boolean g;
    public final int h;
    public final R0 i;
    public final eb j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb)) {
            return false;
        }
        bb bbVar = (bb) obj;
        return wh.p.b(this.a, bbVar.a) && wh.p.b(this.b, bbVar.b) && wh.p.b(this.c, bbVar.c) && this.d == bbVar.d && wh.p.b(this.e, bbVar.e) && wh.p.b(this.f, bbVar.f) && this.g == bbVar.g && this.h == bbVar.h && wh.p.b(this.i, bbVar.i) && wh.p.b(this.j, bbVar.j);
    }

    public bb(Y y, String str, String str2, int i, String str3, String str4, boolean z, int i2, R0 r0, eb ebVar) {
        wh.p.g(y, "placement");
        wh.p.g(str, "markupType");
        wh.p.g(str2, "telemetryMetadataBlob");
        wh.p.g(str3, "creativeType");
        wh.p.g(str4, "creativeId");
        wh.p.g(r0, "adUnitTelemetryData");
        wh.p.g(ebVar, "renderViewTelemetryData");
        this.a = y;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = z;
        this.h = i2;
        this.i = r0;
        this.j = ebVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + ((Integer.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        boolean z = this.g;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return Integer.hashCode(this.j.a) + ((this.i.hashCode() + ((Integer.hashCode(this.h) + ((iHashCode + r0) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RenderViewMetaData(placement=" + this.a + ", markupType=" + this.b + ", telemetryMetadataBlob=" + this.c + ", internetAvailabilityAdRetryCount=" + this.d + ", creativeType=" + this.e + ", creativeId=" + this.f + ", isRewarded=" + this.g + ", adIndex=" + this.h + ", adUnitTelemetryData=" + this.i + ", renderViewTelemetryData=" + this.j + ')';
    }
}
