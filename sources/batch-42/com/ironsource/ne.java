package com.ironsource;

import android.content.Context;
import com.ironsource.environment.ContextProvider;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class ne {
    private static final String a = "adunit_data";

    public void a(Context context) {
        ke.b().c(context);
    }

    public void a(String str, je.a aVar) {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strName = aVar.name();
            ke keVarB = ke.b();
            JSONObject jSONObjectOptJSONObject2 = keVarB.b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(a);
            if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(strName)) == null || jSONObjectOptJSONObject.remove(str) == null) {
                return;
            }
            keVarB.b(a, jSONObjectOptJSONObject2.put(strName, jSONObjectOptJSONObject));
        } catch (JSONException e) {
            n9.d().a(e);
        }
    }

    public void a(String str, Object obj) {
        ke.b().b(str, obj);
    }

    public void a(String str, Object obj, je.a aVar) {
        try {
            String strName = aVar.name();
            ke keVarB = ke.b();
            JSONObject jSONObjectOptJSONObject = keVarB.b(ContextProvider.getInstance().getApplicationContext()).optJSONObject(a);
            if (jSONObjectOptJSONObject == null) {
                keVarB.b(a, IronSourceVideoBridge.jsonObjectInit().put(strName, IronSourceVideoBridge.jsonObjectInit().put(str, obj)));
                return;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(strName);
            if (jSONObjectOptJSONObject2 == null) {
                keVarB.b(a, jSONObjectOptJSONObject.put(strName, IronSourceVideoBridge.jsonObjectInit().put(str, obj)));
            } else {
                keVarB.b(a, jSONObjectOptJSONObject.put(strName, jSONObjectOptJSONObject2.put(str, obj)));
            }
        } catch (JSONException e) {
            n9.d().a(e);
        }
    }

    public void a(String str, JSONArray jSONArray) {
        ke.b().a(str, jSONArray);
    }

    public void a(String str, JSONObject jSONObject) {
        ke.b().a(str, jSONObject);
    }

    public void a(Map<String, Object> map) {
        ke.b().a(map);
    }
}
