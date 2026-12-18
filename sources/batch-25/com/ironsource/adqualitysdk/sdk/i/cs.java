package com.ironsource.adqualitysdk.sdk.i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class cs extends cz {
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static Field m607(List<Object> list) {
        if (!(list.get(0) instanceof Class)) {
            Object objM633 = cz.m633(list, 0, Object.class);
            return hr.ﻛ().ｋ().ﻐ(objM633.getClass(), (Class) cz.m633(list, 1, Class.class));
        }
        Class cls = (Class) cz.m633(list, 0, Class.class);
        if (list.get(1) instanceof Class) {
            return hr.ﻛ().ｋ().ﻐ(cls, (Class) cz.m633(list, 1, Class.class));
        }
        return hr.ﻛ().ｋ().ｋ(cls, (hp) cz.m633(list, 1, hp.class));
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static List<Field> m608(List<Object> list) {
        if (!(list.get(0) instanceof Class)) {
            Object objM633 = cz.m633(list, 0, Object.class);
            boolean zBooleanValue = list.size() > 1 ? ((Boolean) cz.m633(list, 1, Boolean.class)).booleanValue() : false;
            hr.ﻛ().ｋ();
            Field[] fieldArr = ho.ﾒ(objM633.getClass(), zBooleanValue, -1, null);
            if (fieldArr != null) {
                return Arrays.asList(fieldArr);
            }
        } else if (list.size() > 1) {
            return hr.ﻛ().ｋ().ﾇ((Class) cz.m633(list, 0, Class.class), (hp) cz.m633(list, 1, hp.class));
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Field m609(List<Object> list) {
        return hr.ﻛ().ｋ().ｋ((Class) cz.m633(list, 0, Class.class), (hp) cz.m633(list, 1, hp.class));
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static Field m610(List<Object> list) {
        return hr.ﻛ().ｋ().ﾇ((Class) cz.m633(list, 0, Class.class), (String) cz.m633(list, 1, String.class));
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static hp.e m606() {
        hr.ﻛ().ｋ();
        return ho.ｋ();
    }
}
