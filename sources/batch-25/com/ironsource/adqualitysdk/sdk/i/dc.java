package com.ironsource.adqualitysdk.sdk.i;

import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class dc extends cz {
    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static String m650(List<Object> list) {
        return kd.ﻐ((String) cz.m633(list, 0, String.class));
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static String m651(List<Object> list) {
        String str = (String) cz.m633(list, 0, String.class);
        boolean zBooleanValue = list.size() > 2 ? ((Boolean) cz.m633(list, 2, Boolean.class)).booleanValue() : true;
        return list.get(1) instanceof String ? kd.ﾇ(str, (String) cz.m633(list, 1, String.class), zBooleanValue) : kd.ﾇ(str, new JSONArray((Collection) cz.m633(list, 1, List.class)), zBooleanValue);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static boolean m652(List<Object> list) {
        return kd.ｋ((String) cz.m633(list, 0, String.class));
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static List<String> m653(List<Object> list) {
        String str = (String) cz.m633(list, 0, String.class);
        return list.get(1) instanceof String ? kd.ﻛ(str, (String) cz.m633(list, 1, String.class)) : kd.ﾇ(str, new JSONArray((Collection) cz.m633(list, 1, List.class)));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static List<String> m654(List<Object> list) {
        return hr.ﻛ().ﾒ().ﾇ(cz.m633(list, 0, Object.class), (List) cz.m633(list, 1, List.class), ((Integer) cz.m633(list, 2, Integer.class)).intValue());
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static int m655(List<Object> list) {
        return kd.ﾇ((String) cz.m633(list, 0, String.class), (String) cz.m633(list, 1, String.class));
    }
}
