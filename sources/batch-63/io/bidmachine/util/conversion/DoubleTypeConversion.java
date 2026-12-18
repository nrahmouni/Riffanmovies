package io.bidmachine.util.conversion;

import wh.p;

/* JADX INFO: compiled from: DoubleTypeConversion.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class DoubleTypeConversion extends BaseTypeConversion<Double> {
    /* JADX INFO: renamed from: to, reason: from bridge method before code generation */
    public Double m2to(Object obj) {
        p.g(obj, "value");
        if (obj instanceof Integer) {
            return Double.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return Double.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            return (Double) TypeConversion.toOrDefault$default(this, (String) obj, null, 2, null);
        }
        return m3to(obj.toString());
    }

    /* JADX INFO: renamed from: to, reason: from bridge method before code generation */
    public Double m3to(String str) {
        p.g(str, "value");
        try {
            return Double.valueOf(Double.parseDouble(str));
        } catch (Throwable unused) {
            return null;
        }
    }
}
