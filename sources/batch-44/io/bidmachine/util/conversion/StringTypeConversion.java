package io.bidmachine.util.conversion;

import wh.p;

/* JADX INFO: compiled from: StringTypeConversion.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class StringTypeConversion extends BaseTypeConversion<String> {
    public String to(String str) {
        p.g(str, "value");
        return str;
    }

    public String to(Object obj) {
        p.g(obj, "value");
        return obj.toString();
    }
}
