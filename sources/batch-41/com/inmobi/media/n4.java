package com.inmobi.media;

import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class n4 {
    public final float a;
    public final o4 b;
    public final ArrayList c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n4)) {
            return false;
        }
        n4 n4Var = (n4) obj;
        return Float.compare(this.a, n4Var.a) == 0 && wh.p.b(this.b, n4Var.b) && wh.p.b(this.c, n4Var.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        o4 o4Var = this.b;
        int iHashCode2 = (iHashCode + (o4Var == null ? 0 : o4Var.hashCode())) * 31;
        ArrayList arrayList = this.c;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return "ExposureMetrics(exposedPercentage=" + this.a + ", visibleRectangle=" + this.b + ", occlusionRectangles=" + this.c + ')';
    }

    public n4(float f, o4 o4Var, ArrayList arrayList) {
        this.a = f;
        this.b = o4Var;
        this.c = arrayList;
    }
}
