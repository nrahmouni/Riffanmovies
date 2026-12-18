package com.bytedance.adsdk.IlO;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class MY implements com.bytedance.adsdk.ugeno.EO.IlO {

    public static class IlO implements com.bytedance.adsdk.ugeno.EO.IlO.InterfaceC0003IlO {
        private com.bytedance.adsdk.IlO.MY.IlO IlO;
        private String MY;

        public static IlO IlO(String str) {
            return new IlO(str);
        }

        @Override // com.bytedance.adsdk.ugeno.EO.IlO.InterfaceC0003IlO
        public Object IlO(JSONObject jSONObject) {
            com.bytedance.adsdk.IlO.MY.IlO ilO = this.IlO;
            if (ilO == null) {
                return this.MY;
            }
            Object objIlO = ilO.IlO(jSONObject);
            if (objIlO instanceof String) {
                return objIlO;
            }
            return objIlO instanceof com.bytedance.adsdk.IlO.MY.IlO.IlO ? String.valueOf(DmF.IlO((com.bytedance.adsdk.IlO.MY.IlO.IlO) objIlO)) : String.valueOf(objIlO);
        }

        private IlO(String str) {
            this.MY = str;
            this.IlO = com.bytedance.adsdk.IlO.MY.IlO.IlO(str);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.EO.IlO
    public com.bytedance.adsdk.ugeno.EO.IlO.InterfaceC0003IlO IlO(String str) {
        return IlO.IlO(str);
    }
}
