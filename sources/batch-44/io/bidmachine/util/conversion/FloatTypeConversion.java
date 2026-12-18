package io.bidmachine.util.conversion;

import wh.p;

/* JADX INFO: compiled from: FloatTypeConversion.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class FloatTypeConversion extends BaseTypeConversion<Float> {
    /* JADX INFO: renamed from: to, reason: from bridge method before code generation */
    public Float m144to(Object obj) {
        p.g(obj, "value");
        if (obj instanceof Integer) {
            return Float.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return Float.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            return (Float) TypeConversion.toOrDefault$default(this, (String) obj, null, 2, null);
        }
        return m145to(obj.toString());
    }

    /* JADX INFO: renamed from: to, reason: from bridge method before code generation */
    public Float m145to(String str) {
        p.g(str, "value");
        try {
            return Float.valueOf(Float.parseFloat(str));
        } catch (Throwable unused) {
            return null;
        }
    }
}
