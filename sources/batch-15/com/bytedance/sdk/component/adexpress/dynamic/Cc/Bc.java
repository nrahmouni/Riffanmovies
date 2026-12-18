package com.bytedance.sdk.component.adexpress.dynamic.Cc;

import com.bytedance.sdk.component.adexpress.MY.hp;
import com.safedk.android.internal.partials.PangleVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class Bc implements lEW {
    private com.bytedance.sdk.component.adexpress.dynamic.vCE.MY IlO;

    public void IlO(com.bytedance.sdk.component.adexpress.dynamic.vCE.MY my) {
        this.IlO = my;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MY(hp hpVar) {
        try {
            JSONObject jSONObjectEO = hpVar.EO();
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(jSONObjectEO.optString("template_Plugin"));
            JSONObject jSONObjectOptJSONObject = jSONObjectEO.optJSONObject("creative");
            com.bytedance.sdk.component.adexpress.dynamic.tV.lEW lewIlO = new vCE(jSONObjectJsonObjectInit, jSONObjectOptJSONObject, jSONObjectEO.optJSONObject("AdSize"), PangleVideoBridge.jsonObjectInit(jSONObjectEO.optString("diff_template_Plugin"))).IlO(hpVar.MY(), hpVar.NV(), jSONObjectOptJSONObject.optDouble("score_exact_i18n"), jSONObjectOptJSONObject.optString("comment_num_i18n"), hpVar);
            try {
                JSONObject jSONObjectJsonObjectInit2 = PangleVideoBridge.jsonObjectInit(jSONObjectOptJSONObject.optString("dynamic_creative"));
                lewIlO.IlO(jSONObjectJsonObjectInit2.optString("color"));
                lewIlO.IlO(jSONObjectJsonObjectInit2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.IlO.IlO(lewIlO);
        } catch (Exception unused2) {
        }
    }

    public void IlO(final hp hpVar) {
        if (hpVar.rp() == 1) {
            MY(hpVar);
        } else {
            com.bytedance.sdk.component.adexpress.tV.tV.IlO(new com.bytedance.sdk.component.lEW.lEW("dynamicparse") { // from class: com.bytedance.sdk.component.adexpress.dynamic.Cc.Bc.1
                @Override // java.lang.Runnable
                public void run() {
                    Bc.this.MY(hpVar);
                }
            }, 5);
        }
    }
}
