package com.ironsource;

import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l0 {
    public static final l0 a = new l0();
    private static final HashMap<String, Long> b = new HashMap<>();

    private l0() {
    }

    public final HashMap<String, Long> a() {
        return b;
    }

    public final boolean a(String str) {
        wh.p.g(str, l5.p);
        HashMap<String, Long> map = b;
        if (map.get(str) == null) {
            return false;
        }
        map.remove(str);
        return true;
    }

    public final boolean a(String str, long j) {
        wh.p.g(str, l5.p);
        if (!(str.length() == 0)) {
            HashMap<String, Long> map = b;
            if (!map.containsKey(str)) {
                map.put(str, Long.valueOf(j));
                return true;
            }
        }
        return false;
    }

    public final long b(String str) {
        wh.p.g(str, l5.p);
        Long l = b.get(str);
        if (l != null) {
            return System.currentTimeMillis() - l.longValue();
        }
        return -1L;
    }

    public final long c(String str) {
        wh.p.g(str, l5.p);
        Long l = b.get(str);
        if (l != null) {
            return l.longValue();
        }
        return -1L;
    }
}
