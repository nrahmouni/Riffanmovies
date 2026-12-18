package com.bytedance.sdk.openadsdk.core.EV;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class MY extends EO {
    private long EV;
    private long NV;

    public MY(int i, int i2, long j, long j2, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.IlO ilO, com.bytedance.sdk.openadsdk.core.EV.EO.IlO.MY my, String str, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list, List<com.bytedance.sdk.openadsdk.core.EV.MY.EO> list2, String str2) {
        super(i, i2, ilO, my, str, list, list2, str2);
        this.NV = j;
        this.EV = j2;
        ((EO) this).DmF = "icon_click";
    }

    public JSONObject IlO() throws JSONException {
        JSONObject jSONObjectIlO = super.IlO();
        if (jSONObjectIlO != null) {
            jSONObjectIlO.put("offset", this.NV);
            jSONObjectIlO.put("duration", this.EV);
        }
        return jSONObjectIlO;
    }

    public static MY IlO(JSONObject jSONObject) {
        EO eoMY = EO.MY(jSONObject);
        if (eoMY == null) {
            return null;
        }
        return new MY(eoMY.IlO, eoMY.MY, jSONObject.optLong("offset", -1L), jSONObject.optLong("duration", -1L), eoMY.EO, eoMY.tV, eoMY.Cc, eoMY.vCE, eoMY.Bc, eoMY.lEW);
    }
}
