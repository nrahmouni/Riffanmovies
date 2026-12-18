package io.bidmachine.util.conversion;

import wh.p;

/* JADX INFO: compiled from: IntTypeConversion.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class IntTypeConversion extends BaseTypeConversion<Integer> {
    /* JADX INFO: renamed from: to, reason: from bridge method before code generation */
    public Integer m258to(Object obj) {
        p.g(obj, "value");
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            return (Integer) TypeConversion.toOrDefault$default(this, (String) obj, null, 2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: to, reason: from bridge method before code generation */
    public Integer m259to(String str) {
        p.g(str, "value");
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (Throwable unused) {
            return null;
        }
    }
}
