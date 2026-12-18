package q0;

import android.text.TextUtils;
import com.digitalturbine.ignite.authenticator.events.d;
import h0.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class b {
    public static c a(String str) {
        if (TextUtils.isEmpty(str)) {
            p0.b.b("%s : empty one dt", "OneDTParser");
            return new c(kf.b.ANONYMOUS_REGION_ID, -1L);
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(kf.b.TAG_DATA);
            if (jSONObjectOptJSONObject != null && "onedtid".equalsIgnoreCase(jSONObjectOptJSONObject.optString("propertyName", kf.b.ANONYMOUS_REGION_ID))) {
                return new c(jSONObjectOptJSONObject.optString("propertyValue", kf.b.ANONYMOUS_REGION_ID), jSONObjectOptJSONObject.optLong("refreshTime", -1L));
            }
        } catch (Exception e) {
            l0.b.a(d.ONE_DT_PARSE_ERROR, e);
            p0.b.b("%s : failed parse one dt", "OneDTParser");
        }
        return new c(kf.b.ANONYMOUS_REGION_ID, -1L);
    }
}
