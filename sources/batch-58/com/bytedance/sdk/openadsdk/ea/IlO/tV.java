package com.bytedance.sdk.openadsdk.ea.IlO;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.oeT;
import com.bytedance.sdk.component.utils.xF;
import com.bytedance.sdk.openadsdk.core.DmF;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.ea.IlO.tV;
import com.bytedance.sdk.openadsdk.utils.zLG;
import com.safedk.android.internal.partials.PangleVideoBridge;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class tV<T extends tV> implements EO {
    private String Bc;
    private String DmF;
    private String EO;
    private String EV;
    private String IlO;
    private String MY;
    private String NV;
    private String rp;
    private final String tV = "7.2.0.6";
    private long Cc = System.currentTimeMillis() / 1000;
    private int vCE = 0;
    private int lEW = 0;

    public static tV<tV> MY() {
        return new tV<>();
    }

    private T zPa() {
        return this;
    }

    public String Bc() {
        return TextUtils.isEmpty("7.2.0.6") ? "" : "7.2.0.6";
    }

    public String Cc() {
        return this.MY;
    }

    public String EO() {
        return this.IlO;
    }

    public JSONObject IlO() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ad_sdk_version", Bc());
            jSONObject.put("app_version", zLG.Bc());
            jSONObject.put("timestamp", lEW());
            jSONObject.put("conn_type", xF.MY(cl.IlO()));
            jSONObject.put("appid", TextUtils.isEmpty(DmF.MY().tV()) ? "" : DmF.MY().tV());
            jSONObject.put("device_info", ea());
            if (!TextUtils.isEmpty(EO())) {
                jSONObject.put("type", EO());
            }
            jSONObject.put("error_code", EV());
            if (!TextUtils.isEmpty(rp())) {
                jSONObject.put("error_msg", rp());
            }
            if (!TextUtils.isEmpty(Cc())) {
                jSONObject.put("rit", Cc());
            }
            if (!TextUtils.isEmpty(vCE())) {
                jSONObject.put("creative_id", vCE());
            }
            if (DmF() > 0) {
                jSONObject.put("adtype", DmF());
            }
            if (!TextUtils.isEmpty(NV())) {
                jSONObject.put("req_id", NV());
            }
            if (!TextUtils.isEmpty(hp())) {
                jSONObject.put("extra", hp());
            }
            String strTV = tV();
            JSONObject jSONObjectJsonObjectInit = null;
            if (TextUtils.isEmpty(strTV)) {
                jSONObjectJsonObjectInit = new JSONObject();
            } else {
                try {
                    jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(strTV);
                } catch (Exception unused) {
                }
            }
            if (jSONObjectJsonObjectInit != null) {
                jSONObjectJsonObjectInit.put("os_version_int", Build.VERSION.SDK_INT);
                jSONObject.put("event_extra", jSONObjectJsonObjectInit.toString());
            } else if (!TextUtils.isEmpty(strTV)) {
                jSONObject.put("event_extra", strTV);
            }
            if (!TextUtils.isEmpty(bWL())) {
                jSONObject.put("duration", bWL());
            }
        } catch (Throwable th) {
            oeT.EO("LogStatsBase", th.getMessage());
        }
        return jSONObject;
    }

    public long lEW() {
        return this.Cc;
    }

    public String tV() {
        return this.EV;
    }

    public String vCE() {
        return this.EO;
    }

    private JSONObject ea() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", 1);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("package_name", zLG.Cc());
            jSONObject.put("ua", zLG.EO());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public T Bc(String str) {
        this.NV = str;
        return (T) zPa();
    }

    public T Cc(String str) {
        this.Bc = str;
        return (T) zPa();
    }

    public int DmF() {
        return this.vCE;
    }

    public T EO(String str) {
        this.MY = str;
        return (T) zPa();
    }

    public int EV() {
        return this.lEW;
    }

    public T MY(String str) {
        this.EV = str;
        return (T) zPa();
    }

    public String NV() {
        return this.Bc;
    }

    public String bWL() {
        return this.rp;
    }

    public String hp() {
        return this.NV;
    }

    public T lEW(String str) {
        this.rp = str;
        return (T) zPa();
    }

    public String rp() {
        return this.DmF;
    }

    public T tV(String str) {
        this.EO = str;
        return (T) zPa();
    }

    public T vCE(String str) {
        this.DmF = str;
        return (T) zPa();
    }

    public T MY(int i) {
        this.lEW = i;
        return (T) zPa();
    }

    public T IlO(String str) {
        this.IlO = str;
        return (T) zPa();
    }

    public T IlO(int i) {
        this.vCE = i;
        return (T) zPa();
    }
}
