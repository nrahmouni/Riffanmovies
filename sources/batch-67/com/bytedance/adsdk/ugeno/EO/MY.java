package com.bytedance.adsdk.ugeno.EO;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Cc;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class MY {
    public static String IlO(String str, JSONObject jSONObject) {
        IlO ilOEO;
        IlO.IlO IlO;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                if (!str.startsWith("${") || !str.endsWith("}") || (ilOEO = Cc.IlO().EO()) == null || (IlO = ilOEO.IlO(str.substring(2, str.length() - 1))) == null) {
                    return str;
                }
                return (String) IlO.IlO(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return str;
    }
}
