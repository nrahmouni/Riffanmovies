package com.bytedance.sdk.openadsdk.core.NV.Cc;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.core.es;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.utils.zLG;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class Cc {
    private final String IlO = "UGenV3OpenLinks";
    private final String MY = "landingStyle";
    private final String EO = "url";
    private final String tV = "fallbackUrl";

    public void IlO(Context context, boolean z, oeT oet, String str, Map<String, String> map, com.bytedance.sdk.openadsdk.core.widget.Cc cc) {
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            if (IlO(Integer.parseInt(map.get("landingStyle")), map.get("url"), map.get("fallbackUrl"))) {
                es.IlO(context, z, IlO(map), oet, str, zLG.IlO(str), null, cc);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.EO("UGenV3OpenLinks", th.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:? */
    private boolean IlO(int i, String str, String str2) {
        if (i == 1) {
            if (xF.IlO(str)) {
                return true;
            }
        } else if (i == 2) {
            if ((!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) && xF.IlO(str2)) {
                return true;
            }
        } else {
            if (i != 3) {
                return true;
            }
            if (xF.IlO(str)) {
                return true;
            }
        }
        return false;
    }

    private JSONObject IlO(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }
}
