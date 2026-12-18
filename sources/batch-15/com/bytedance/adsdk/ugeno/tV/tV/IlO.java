package com.bytedance.adsdk.ugeno.tV.tV;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public abstract class IlO {
    public String Bc;
    public Map<String, String> Cc;
    public String DmF;
    public com.bytedance.adsdk.ugeno.tV.vCE EO;
    public com.bytedance.adsdk.ugeno.tV.EV IlO;
    public com.bytedance.adsdk.ugeno.MY.EO MY;
    public Context NV;
    public String lEW;
    public com.bytedance.adsdk.ugeno.tV.vCE.IlO tV;
    public String vCE;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.tV.tV.IlO$IlO, reason: collision with other inner class name */
    public static class C0005IlO {
        public static IlO IlO(Context context, com.bytedance.adsdk.ugeno.MY.EO eo, JSONObject jSONObject, JSONObject jSONObject2) {
            com.bytedance.adsdk.ugeno.tV.vCE vceIlO;
            com.bytedance.adsdk.ugeno.tV.vCE.IlO IlO;
            if (eo == null || jSONObject == null || (vceIlO = com.bytedance.adsdk.ugeno.tV.vCE.IlO(jSONObject, jSONObject2)) == null || (IlO = vceIlO.IlO()) == null) {
                return null;
            }
            String strIlO = IlO.IlO();
            if (TextUtils.equals(strIlO, "custom")) {
                MY my = new MY(context);
                my.IlO(eo);
                my.IlO(vceIlO);
                my.IlO();
                return my;
            }
            com.bytedance.adsdk.ugeno.tV.Bc bcIlO = (TextUtils.isEmpty(strIlO) || TextUtils.equals(strIlO, "global")) ? com.bytedance.adsdk.ugeno.tV.NV.IlO(IlO.MY()) : com.bytedance.adsdk.ugeno.tV.NV.IlO(IlO.Cc());
            if (bcIlO == null) {
                return null;
            }
            IlO IlO2 = bcIlO.IlO(context);
            IlO2.IlO(eo);
            IlO2.IlO(vceIlO);
            IlO2.IlO();
            return IlO2;
        }
    }

    public void IlO() {
        this.tV = this.EO.IlO();
        com.bytedance.adsdk.ugeno.tV.vCE vce = this.EO;
        if (vce == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.tV.vCE.IlO IlO = vce.IlO();
        this.tV = IlO;
        if (IlO == null) {
            return;
        }
        this.Cc = IlO.EO();
        this.vCE = this.tV.MY();
        this.Bc = this.tV.IlO();
        this.lEW = this.tV.tV();
        this.DmF = this.tV.Cc();
    }

    public abstract boolean IlO(Object... objArr);

    public String EO() {
        return this.DmF;
    }

    public String MY() {
        return this.vCE;
    }

    public IlO(Context context) {
        this.NV = context;
    }

    public void IlO(com.bytedance.adsdk.ugeno.MY.EO eo) {
        this.MY = eo;
    }

    public void IlO(com.bytedance.adsdk.ugeno.tV.vCE vce) {
        this.EO = vce;
    }

    public void IlO(com.bytedance.adsdk.ugeno.tV.EV ev) {
        this.IlO = ev;
    }
}
