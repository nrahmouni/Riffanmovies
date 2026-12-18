package q0;

import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a {
    public static k0.a a(JSONObject jSONObject) {
        Exception e;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        String str = kf.b.ANONYMOUS_REGION_ID;
        boolean z = false;
        try {
            if (jSONObject.has(kf.b.TAG_DATA) && (jSONObjectOptJSONObject = jSONObject.optJSONObject(kf.b.TAG_DATA)) != null) {
                String strOptString = jSONObjectOptJSONObject.optString("igniteVersion", kf.b.ANONYMOUS_REGION_ID);
                try {
                    if (!jSONObjectOptJSONObject.has("features") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("features")) == null) {
                        str = strOptString;
                    } else {
                        for (int length = jSONArrayOptJSONArray.length() - 1; length >= 0; length--) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(length);
                            if (jSONObjectOptJSONObject2.has("type") && "GET_PROPERTY".equalsIgnoreCase(jSONObjectOptJSONObject2.optString("type", kf.b.ANONYMOUS_REGION_ID))) {
                                str = strOptString;
                                z = true;
                            }
                        }
                        str = strOptString;
                    }
                } catch (Exception e2) {
                    e = e2;
                    str = strOptString;
                    p0.b.b("IgniteVersionParser: exception on parse: %s", e.getMessage());
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return new k0.a(z, str);
    }
}
