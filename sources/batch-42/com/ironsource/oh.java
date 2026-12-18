package com.ironsource;

import android.util.Base64;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class oh implements zf {
    public String a(Map<String, Object> map) {
        try {
            return String.format("%s=%s", vi.a, Base64.encodeToString(IronSourceVideoBridge.jsonObjectInit().put("table", "supersonic.adunitanalytics.ad_unit_events").put(vi.a, new JSONObject(map)).toString().getBytes(), 2));
        } catch (JSONException e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
            return VersionInfo.MAVEN_GROUP;
        }
    }
}
