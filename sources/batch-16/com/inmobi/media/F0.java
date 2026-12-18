package com.inmobi.media;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class F0 {
    public static final String a(String str, Map map) {
        if (map == null || str == null) {
            return str;
        }
        String strK = str;
        for (Object obj : map.keySet()) {
            strK = strK != null ? fi.y.K(strK, String.valueOf(obj), String.valueOf(map.get(obj)), false, 4, null) : null;
        }
        return strK;
    }
}
