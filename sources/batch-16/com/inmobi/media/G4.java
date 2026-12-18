package com.inmobi.media;

import java.util.Calendar;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class G4 {
    public static HashMap a() {
        String str;
        HashMap map = new HashMap();
        try {
            map.put("mk-version", Lb.a());
            Boolean boolC = Jc.a.c();
            if (boolC != null) {
                map.put("u-id-adt", boolC.booleanValue() ? "1" : "0");
            }
            map.put("ts", String.valueOf(Calendar.getInstance().getTimeInMillis()));
            Calendar calendar = Calendar.getInstance();
            map.put("tz", String.valueOf(calendar.get(16) + calendar.get(15)));
            Pb.a.getClass();
            HashMap map2 = new HashMap();
            if (Pb.e && (str = Pb.d) != null) {
                map2.put("u-s-id", str);
            }
            map.putAll(map2);
        } catch (Exception unused) {
            wh.p.f("G4", "TAG");
        }
        return map;
    }
}
