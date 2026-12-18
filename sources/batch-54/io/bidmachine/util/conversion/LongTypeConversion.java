package io.bidmachine.util.conversion;

import wh.p;

/* JADX INFO: compiled from: LongTypeConversion.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class LongTypeConversion extends BaseTypeConversion<Long> {
    /* JADX INFO: renamed from: to, reason: from bridge method before code generation */
    public Long m140to(Object obj) {
        p.g(obj, "value");
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            return (Long) TypeConversion.toOrDefault$default((TypeConversion) this, (String) obj, (Object) null, 2, (Object) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: to, reason: from bridge method before code generation */
    public Long m141to(String str) {
        p.g(str, "value");
        try {
            return Long.valueOf(Long.parseLong(str));
        } catch (Throwable unused) {
            return null;
        }
    }
}
