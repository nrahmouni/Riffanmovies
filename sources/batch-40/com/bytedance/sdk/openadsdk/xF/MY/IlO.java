package com.bytedance.sdk.openadsdk.xF.MY;

import android.text.TextUtils;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class IlO {
    private List<C0003IlO> EO;
    private String IlO;
    private List<C0003IlO> MY;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.xF.MY.IlO$IlO, reason: collision with other inner class name */
    public static class C0003IlO {
        private int EO;
        private String IlO;
        private String MY;

        public static C0003IlO IlO(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0003IlO c0003IlO = new C0003IlO();
            c0003IlO.IlO = jSONObject.optString("url");
            c0003IlO.MY = jSONObject.optString("md5");
            c0003IlO.EO = jSONObject.optInt("type");
            return c0003IlO;
        }

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0003IlO)) {
                return super.equals(obj);
            }
            String str2 = this.IlO;
            if (str2 != null) {
                C0003IlO c0003IlO = (C0003IlO) obj;
                if (str2.equals(c0003IlO.IlO) && (str = this.MY) != null && str.equals(c0003IlO.MY)) {
                    return true;
                }
            }
            return false;
        }

        public String IlO() {
            return this.IlO;
        }
    }

    public void IlO(String str) {
        this.IlO = str;
    }

    public void MY(List<C0003IlO> list) {
        this.EO = list;
    }

    public List<C0003IlO> EO() {
        return this.EO;
    }

    public void IlO(List<C0003IlO> list) {
        this.MY = list;
    }

    public List<C0003IlO> MY() {
        return this.MY;
    }

    public static IlO MY(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(str);
            IlO ilO = new IlO();
            ilO.IlO(jSONObjectJsonObjectInit.optString("version"));
            JSONArray jSONArrayOptJSONArray = jSONObjectJsonObjectInit.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    C0003IlO c0003IlOIlO = C0003IlO.IlO(jSONArrayOptJSONArray.optJSONObject(i));
                    if (c0003IlOIlO != null) {
                        if (c0003IlOIlO.EO != 1) {
                            if (c0003IlOIlO.EO == 2 && arrayList2.size() < 10) {
                                arrayList2.add(c0003IlOIlO);
                            }
                        } else {
                            arrayList.add(c0003IlOIlO);
                        }
                    }
                }
            }
            ilO.IlO(arrayList);
            ilO.MY(arrayList2);
            return ilO;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String IlO() {
        return this.IlO;
    }
}
