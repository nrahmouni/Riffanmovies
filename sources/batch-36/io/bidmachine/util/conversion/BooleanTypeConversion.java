package io.bidmachine.util.conversion;

import wh.p;

/* JADX INFO: compiled from: BooleanTypeConversion.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class BooleanTypeConversion extends BaseTypeConversion<Boolean> {
    /* JADX INFO: renamed from: to, reason: from bridge method before code generation */
    public Boolean m256to(Object obj) {
        p.g(obj, "value");
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            return m257to((String) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: to, reason: from bridge method before code generation */
    public Boolean m257to(String str) {
        p.g(str, "value");
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }
}
