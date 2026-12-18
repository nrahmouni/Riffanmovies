package com.bytedance.sdk.openadsdk.NV;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.oeT;
import com.bytedance.sdk.openadsdk.es.IlO.IlO.Bc;
import com.bytedance.sdk.openadsdk.es.IlO.IlO.vCE;
import com.bytedance.sdk.openadsdk.utils.zLG;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class IlO implements EO {
    private final Map<String, vCE> EO = new HashMap();
    private final oeT IlO;
    private final MY MY;

    public static IlO IlO(MY my, oeT oet) {
        return new IlO(my, oet);
    }

    public void IlO() {
        this.EO.clear();
    }

    private IlO(MY my, oeT oet) {
        this.MY = my;
        this.IlO = oet;
    }

    private oeT IlO(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        oeT oetLEW = oeT.lEW();
        oetLEW.Cc(jSONObject);
        if (!TextUtils.isEmpty(str)) {
            oetLEW.xF(str);
        }
        if (this.IlO == null) {
            return oetLEW;
        }
        String strIlO = oetLEW.VH() != null ? oetLEW.VH().IlO() : null;
        if (TextUtils.isEmpty(strIlO)) {
            return this.IlO;
        }
        com.bytedance.sdk.openadsdk.core.model.tV tVVarVH = this.IlO.VH();
        if (tVVarVH != null && strIlO.equals(tVVarVH.IlO())) {
            return this.IlO;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("lu", tVVarVH != null ? tVVarVH.IlO() : "null");
            jSONObject2.put("ju", strIlO);
        } catch (JSONException unused) {
        }
        oeT oet = this.IlO;
        com.bytedance.sdk.openadsdk.core.tV.IlO(oet, zLG.IlO(oet), -5, jSONObject2);
        if (tVVarVH != null && strIlO.contains("play.google.com/store") && !strIlO.contains("referrer")) {
            oetLEW.VH().IlO(tVVarVH.IlO());
        }
        return oetLEW;
    }

    public void IlO(Context context, JSONObject jSONObject, String str, int i, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        if (context == null || jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        IlO(context, IlO(jSONObjectOptJSONObject, str), jSONObjectOptJSONObject, i, z);
    }

    private void IlO(Context context, oeT oet, JSONObject jSONObject, int i, boolean z) {
        if (context == null || oet == null || oet.VH() == null || jSONObject == null || this.MY == null || this.EO.get(oet.VH().IlO()) != null) {
            return;
        }
        String strMY = zLG.MY(i);
        if (TextUtils.isEmpty(strMY)) {
            return;
        }
        this.EO.put(oet.VH().IlO(), IlO(context, oet, jSONObject, strMY, z));
    }

    public void IlO(Context context, JSONObject jSONObject, String str) {
        oeT oet;
        if (context == null || (oet = this.IlO) == null) {
            return;
        }
        Bc.IlO(context, oet, str).tV();
    }

    public void IlO(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        IlO(IlO(jSONObjectOptJSONObject, (String) null), jSONObjectOptJSONObject);
    }

    private void IlO(oeT oet, JSONObject jSONObject) {
        if (this.MY == null || oet == null || oet.VH() == null) {
            return;
        }
        String strIlO = oet.VH().IlO();
        if (this.EO.containsKey(strIlO)) {
            this.EO.remove(strIlO);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put("status", "unsubscribed");
                jSONObject2.put("appad", jSONObject);
                this.MY.IlO("app_ad_event", jSONObject2);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.oeT.EO("JsAppAdDownloadManager", e.getMessage());
            }
        }
    }

    private vCE IlO(@NonNull Context context, @NonNull oeT oet, @NonNull JSONObject jSONObject, @NonNull String str, boolean z) {
        vCE vceIlO = Bc.IlO(context, oet, str);
        vceIlO.IlO(true);
        return vceIlO;
    }
}
