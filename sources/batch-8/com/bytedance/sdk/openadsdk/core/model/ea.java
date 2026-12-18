package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ea {
    private IlO IlO;

    public static boolean IlO(oeT oet) {
        ea eaVarFv;
        IlO ilO;
        return (oet == null || (eaVarFv = oet.Fv()) == null || (ilO = eaVarFv.IlO) == null || !ilO.IlO()) ? false : true;
    }

    public static IlO MY(oeT oet) {
        ea eaVarFv;
        if (oet == null || (eaVarFv = oet.Fv()) == null) {
            return null;
        }
        return eaVarFv.IlO;
    }

    public static class IlO {
        public C0014IlO IlO;
        public C0014IlO MY;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.ea$IlO$IlO, reason: collision with other inner class name */
        public static class C0014IlO {
            public String IlO;

            public boolean IlO() {
                return !TextUtils.isEmpty(this.IlO);
            }

            public C0014IlO(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                this.IlO = jSONObject.optString("entry");
            }
        }

        public boolean IlO() {
            C0014IlO c0014IlO = this.MY;
            if (c0014IlO != null && c0014IlO.IlO()) {
                return true;
            }
            C0014IlO c0014IlO2 = this.IlO;
            return c0014IlO2 != null && c0014IlO2.IlO();
        }

        public IlO(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            if (jSONObject.has("vertical")) {
                this.IlO = new C0014IlO(jSONObject.optJSONObject("vertical"));
            }
            if (jSONObject.has("horizontal")) {
                this.MY = new C0014IlO(jSONObject.optJSONObject("horizontal"));
            }
        }

        public String IlO(boolean z) {
            if (z) {
                C0014IlO c0014IlO = this.IlO;
                return c0014IlO != null ? c0014IlO.IlO : "";
            }
            C0014IlO c0014IlO2 = this.MY;
            return c0014IlO2 != null ? c0014IlO2.IlO : "";
        }
    }

    public ea(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_playable")) != null) {
            this.IlO = new IlO(jSONObjectOptJSONObject.optJSONObject("components"));
        }
    }
}
