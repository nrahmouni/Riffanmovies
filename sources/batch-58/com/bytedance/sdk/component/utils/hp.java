package com.bytedance.sdk.component.utils;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class hp {
    public static boolean IlO(List<?> list) {
        return list == null || list.size() == 0;
    }

    public static boolean MY(List<?> list) {
        if (!IlO(list)) {
            return true;
        }
        return false;
    }
}
