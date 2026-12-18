package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class lEW {
    private String IlO;
    private List<String> MY;

    public String IlO() {
        return this.IlO;
    }

    private static final HashMap<String, Object> IlO(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> map = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                map.put(jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString("value"));
            }
            return map;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    public List<String> MY() {
        return this.MY;
    }

    public lEW(String str) {
        HashMap<String, Object> mapIlO;
        this.IlO = "";
        this.MY = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            mapIlO = new HashMap<>();
        } else {
            mapIlO = IlO(str);
        }
        try {
            this.IlO = (String) mapIlO.get("auto_test_param");
            JSONArray jSONArray = new JSONArray((String) mapIlO.get("auto_test_hosts"));
            this.MY = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.MY.add(jSONArray.optString(i));
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.oeT.EO("AutoTestModel", e.getMessage());
        }
    }
}
