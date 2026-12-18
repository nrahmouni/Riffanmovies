package com.bytedance.adsdk.ugeno.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class tV {
    private static Map<String, MY> IlO = new HashMap();

    public static void IlO(List<MY> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (MY my : list) {
            if (my != null) {
                IlO.put(my.IlO(), my);
            }
        }
    }

    public static MY IlO(String str) {
        return IlO.get(str);
    }
}
