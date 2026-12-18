package com.inmobi.media;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class G0 {
    /* JADX WARN: Code duplicated, block: B:18:0x003f */
    public static HashMap a(String str, String str2, boolean z, JSONObject jSONObject, byte b) {
        wh.p.g(str, "creativeTypeString");
        wh.p.g(str2, "customRefData");
        HashMap map = new HashMap();
        int iHashCode = str.hashCode();
        String str3 = "nonvideo";
        if (iHashCode != 93166550) {
            if (iHashCode != 112202875) {
                if (iHashCode != 1425678798 || !str.equals("nonvideo")) {
                    str3 = "unknown";
                }
            } else if (str.equals("video")) {
                str3 = "video";
            } else {
                str3 = "unknown";
            }
        } else if (str.equals("audio")) {
            str3 = "audio";
        } else {
            str3 = "unknown";
        }
        map.put("creativeType", str3);
        map.put("customReferenceData", str2);
        map.put("impressionType", Byte.valueOf(b));
        HashMap map2 = new HashMap();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next);
                wh.p.d(next);
                wh.p.d(strOptString);
                map2.put(next, strOptString);
            }
        }
        map.put("macros", map2);
        map.put("isolateVerificationScripts", Boolean.valueOf(z));
        return map;
    }
}
