package com.ironsource;

import android.util.Log;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ph {
    private static ph b;
    private hc a;

    private ph() {
    }

    private static ph a() {
        if (b == null) {
            b = new ph();
        }
        return b;
    }

    public static void a(bc bcVar, nh nhVar) {
        if (bcVar != null) {
            try {
                a().a = new hc(bcVar, nhVar);
            } catch (Exception e) {
                n9.d().a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public static void a(ir.a aVar) {
        a(aVar, new HashMap());
    }

    public static void a(ir.a aVar, Map<String, Object> map) {
        hc hcVar = a().a;
        if (hcVar == null) {
            Log.d("sdk5Events", "logEvent failed eventsTracker doesn't exist");
            return;
        }
        if (map != null) {
            map.put("eventid", Integer.valueOf(aVar.b));
        }
        hcVar.a(aVar.a, map);
    }
}
