package com.bytedance.adsdk.IlO.MY.MY.IlO;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class NV implements com.bytedance.adsdk.IlO.MY.MY.IlO {
    private com.bytedance.adsdk.IlO.MY.IlO.IlO EO;
    private com.bytedance.adsdk.IlO.MY.MY.IlO[] IlO;
    private String MY;

    public void IlO(com.bytedance.adsdk.IlO.MY.MY.IlO[] ilOArr) {
        this.IlO = ilOArr;
    }

    public Object IlO(Map<String, JSONObject> map) {
        com.bytedance.adsdk.IlO.MY.IlO.IlO ilO = new com.bytedance.adsdk.IlO.MY.IlO.IlO();
        this.EO = ilO;
        ilO.IlO(this.MY);
        Object[] objArr = new Object[this.IlO.length];
        int i = 0;
        while (true) {
            com.bytedance.adsdk.IlO.MY.MY.IlO[] ilOArr = this.IlO;
            if (i >= ilOArr.length) {
                this.EO.IlO(objArr);
                return com.bytedance.adsdk.IlO.DmF.IlO(this.MY).IlO(map.get("default_key"), objArr);
            }
            com.bytedance.adsdk.IlO.MY.MY.IlO ilO2 = ilOArr[i];
            if (ilO2 != null) {
                objArr[i] = ilO2.IlO(map);
            }
            i++;
        }
    }

    public String MY() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.MY);
        sb.append("(");
        com.bytedance.adsdk.IlO.MY.MY.IlO[] ilOArr = this.IlO;
        if (ilOArr != null && ilOArr.length > 0) {
            int i = 0;
            while (true) {
                com.bytedance.adsdk.IlO.MY.MY.IlO[] ilOArr2 = this.IlO;
                if (i >= ilOArr2.length) {
                    break;
                }
                sb.append(ilOArr2[i].MY());
                sb.append(",");
                i++;
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public NV(String str) {
        this.MY = str;
    }

    public com.bytedance.adsdk.IlO.MY.tV.Cc IlO() {
        return com.bytedance.adsdk.IlO.MY.tV.MY.IlO;
    }
}
