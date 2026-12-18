package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class IlO {
    private long Bc;
    private boolean Cc;
    private String EO;
    private int EV;
    private String IlO;
    private int MY;
    private String hp;
    private boolean lEW;
    private AXM rp;
    private C0013IlO tV;
    private List<oeT> vCE = new ArrayList();
    private JSONObject DmF = new JSONObject();
    private volatile boolean NV = false;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.IlO$IlO, reason: collision with other inner class name */
    public static class C0013IlO extends oeT.IlO {
        private int IlO;

        public void IlO(int i) {
            this.IlO = i;
        }

        public int IlO() {
            return this.IlO;
        }

        public JSONObject MY() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", vCE());
                jSONObject.put("md5", Bc());
                jSONObject.put("url", lEW());
                jSONObject.put("data", DmF());
                jSONObject.put("diff_data", NV());
                jSONObject.put("version", Cc());
                jSONObject.put("dynamic_creative", EV());
                jSONObject.put("count_down_time", IlO());
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        public static C0013IlO IlO(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0013IlO c0013IlO = new C0013IlO();
            c0013IlO.EO(jSONObject.optString("id"));
            c0013IlO.tV(jSONObject.optString("md5"));
            c0013IlO.Cc(jSONObject.optString("url"));
            c0013IlO.vCE(jSONObject.optString("data"));
            c0013IlO.Bc(jSONObject.optString("diff_data"));
            c0013IlO.MY(jSONObject.optString("version"));
            c0013IlO.lEW(jSONObject.optString("dynamic_creative"));
            c0013IlO.IlO(jSONObject.optInt("count_down_time"));
            if (IlO(c0013IlO)) {
                return c0013IlO;
            }
            return null;
        }

        private static boolean IlO(C0013IlO c0013IlO) {
            return (c0013IlO == null || TextUtils.isEmpty(c0013IlO.vCE()) || TextUtils.isEmpty(c0013IlO.lEW())) ? false : true;
        }
    }

    public int EO() {
        return this.MY;
    }

    public JSONObject IlO() {
        return this.DmF;
    }

    public String MY() {
        oeT oetVCE = vCE();
        return oetVCE != null ? oetVCE.JAC() : "";
    }

    public void rp() {
        this.NV = false;
    }

    public static IlO EO(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            IlO ilO = new IlO();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("choose_ui_data");
            if (jSONObjectOptJSONObject != null) {
                ilO.MY(jSONObjectOptJSONObject);
            }
            ilO.IlO(AXM.IlO(jSONObject.optJSONObject("loop_config")));
            ilO.MY(jSONObject.optInt("multi_ad_style", 0));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    oeT oetIlO = com.bytedance.sdk.openadsdk.core.MY.IlO(jSONArrayOptJSONArray.optJSONObject(i));
                    if (oetIlO != null) {
                        oetIlO.DmF(ilO.hp());
                        arrayList.add(oetIlO);
                    }
                }
                ilO.IlO(arrayList);
            }
            ilO.IlO(jSONObject.optBoolean("is_choose_ad_original", false));
            ilO.IlO(jSONObject.optString("request_id", ""));
            return ilO;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("AdInfo", "fromJson: ", th);
            return null;
        }
    }

    public boolean Cc() {
        List<oeT> list = this.vCE;
        return list != null && list.size() > 0;
    }

    public C0013IlO DmF() {
        return this.tV;
    }

    public boolean EV() {
        return this.NV;
    }

    public void IlO(JSONObject jSONObject) {
        this.DmF = jSONObject;
    }

    public AXM NV() {
        return this.rp;
    }

    @Nullable
    public JSONObject bWL() {
        try {
            JSONObject jSONObject = new JSONObject();
            C0013IlO c0013IlODmF = DmF();
            if (c0013IlODmF != null) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObjectMY = c0013IlODmF.MY();
                if (jSONObjectMY != null) {
                    jSONObject2.put("tpl_info", jSONObjectMY);
                    jSONObject.put("choose_ui_data", jSONObject2);
                }
            }
            AXM axmNV = NV();
            if (axmNV != null) {
                jSONObject.put("loop_config", axmNV.EV());
            }
            List<oeT> list = this.vCE;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < this.vCE.size(); i++) {
                    jSONArray.put(this.vCE.get(i).eDn());
                }
                jSONObject.put("creatives", jSONArray);
            }
            jSONObject.put("is_choose_ad_original", this.lEW);
            jSONObject.put("multi_ad_style", this.EV);
            jSONObject.put("request_id", this.IlO);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.oeT.IlO("AdInfo", "toJsonObj: ", th);
            return null;
        }
    }

    public String ea() {
        return this.hp;
    }

    public boolean hp() {
        return this.EV == 1;
    }

    public boolean lEW() {
        return this.lEW;
    }

    public List<oeT> tV() {
        return this.vCE;
    }

    public oeT vCE() {
        if (this.vCE.size() > 0) {
            return this.vCE.get(0);
        }
        return null;
    }

    public boolean Bc() {
        if (DmF() != null && tV() != null && tV().size() > 1) {
            this.Cc = true;
        } else {
            this.Cc = false;
            IlO((C0013IlO) null);
        }
        return this.Cc;
    }

    public void IlO(String str) {
        this.IlO = str;
    }

    public void MY(String str) {
        this.EO = str;
    }

    public void IlO(int i) {
        this.MY = i;
    }

    public void MY(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        IlO(C0013IlO.IlO(jSONObject.optJSONObject("tpl_info")));
    }

    public void IlO(oeT oet) {
        this.vCE.add(oet);
    }

    public void MY(int i) {
        this.EV = i;
    }

    public void IlO(List<oeT> list) {
        this.vCE = list;
    }

    public void IlO(long j) {
        this.Bc = j;
    }

    public static Map<String, oeT> IlO(IlO ilO) {
        if (ilO == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (oeT oet : ilO.tV()) {
            if (!TextUtils.isEmpty(oet.tU())) {
                map.put(oet.tU(), oet);
            }
        }
        if (map.size() != 0) {
            return map;
        }
        return null;
    }

    public void IlO(boolean z) {
        this.lEW = z;
    }

    public void IlO(C0013IlO c0013IlO) {
        this.tV = c0013IlO;
        if (c0013IlO == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.IlO.MY.MY.IlO(oeT.IlO.IlO(c0013IlO, ""));
    }

    public void EO(String str) {
        this.hp = str;
    }

    public void IlO(AXM axm) {
        this.rp = axm;
    }
}
