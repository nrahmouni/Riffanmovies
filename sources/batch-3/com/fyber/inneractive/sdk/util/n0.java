package com.fyber.inneractive.sdk.util;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class n0 {
    public static String a(String str) {
        com.fyber.inneractive.sdk.config.L l;
        UnitDisplayType unitDisplayType;
        UnitDisplayType unitDisplayType2;
        IAConfigManager iAConfigManager = IAConfigManager.O;
        HashMap map = iAConfigManager.a;
        com.fyber.inneractive.sdk.config.Q q = (map == null || !map.containsKey(str)) ? null : (com.fyber.inneractive.sdk.config.Q) iAConfigManager.a.get(str);
        UnitDisplayType unitDisplayType3 = UnitDisplayType.BANNER;
        if (q == null) {
            return unitDisplayType3.name().toLowerCase(Locale.US);
        }
        for (int i = 0; i < q.a.size(); i++) {
            com.fyber.inneractive.sdk.config.S s = (com.fyber.inneractive.sdk.config.S) q.a.get(i);
            if (s != null && ((l = s.c) != null || s.f != null)) {
                if (l == null || (unitDisplayType2 = l.b) == null || unitDisplayType2.isDeprecated() || UnitDisplayType.DEFAULT == unitDisplayType2) {
                    com.fyber.inneractive.sdk.config.U u = s.f;
                    if (u != null && (unitDisplayType = u.j) != null && !unitDisplayType.isDeprecated() && UnitDisplayType.DEFAULT != unitDisplayType) {
                        unitDisplayType3 = s.f.j;
                    }
                } else {
                    unitDisplayType3 = s.c.b;
                }
                if (UnitDisplayType.MRECT == unitDisplayType3) {
                    unitDisplayType3 = UnitDisplayType.BANNER;
                }
                if (UnitDisplayType.REWARDED == unitDisplayType3 || UnitDisplayType.INTERSTITIAL == unitDisplayType3 || UnitDisplayType.BANNER == unitDisplayType3) {
                    return unitDisplayType3.name().toLowerCase(Locale.US);
                }
            }
        }
        return UnitDisplayType.BANNER.name().toLowerCase(Locale.US);
    }
}
