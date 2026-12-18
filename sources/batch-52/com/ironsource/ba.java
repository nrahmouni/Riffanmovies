package com.ironsource;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface ba {
    static /* synthetic */ String a(ba baVar, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getString");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return baVar.getString(str, str2);
    }

    void a(String str);

    void a(String str, String str2);

    Map<String, ?> allData();

    String getString(String str, String str2);
}
