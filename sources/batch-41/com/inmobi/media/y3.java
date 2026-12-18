package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class y3 {
    public static final HashMap a = new HashMap();

    public static Config a(String str, String str2) {
        wh.p.g(str2, "type");
        String strB = b(str, str2);
        HashMap map = a;
        Object objA = map.get(strB);
        if (objA == null) {
            Config.Companion.getClass();
            objA = C2.a(str2, str);
            map.put(strB, objA);
        }
        return (Config) objA;
    }

    public static String b(String str, String str2) {
        wh.p.g(str2, "type");
        return str + '-' + str2;
    }
}
