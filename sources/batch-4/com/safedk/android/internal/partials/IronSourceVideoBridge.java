package com.safedk.android.internal.partials;

import android.text.TextUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.f;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.j;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: IronSourceSourceFile */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class IronSourceVideoBridge {
    public static JSONObject jsonObjectInit() {
        Logger.d("IronSourceVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/IronSourceVideoBridge;->jsonObjectInit()Lorg/json/JSONObject;");
        return new JSONObject();
    }

    public static JSONObject jsonObjectInit(String message) throws JSONException {
        Logger.d("IronSourceVideo|SafeDK: Partial-Video> Lcom/safedk/android/internal/partials/IronSourceVideoBridge;->jsonObjectInit(Ljava/lang/String;)Lorg/json/JSONObject;");
        try {
            if (message.startsWith("{\"adMarkup\"")) {
                int iHashCode = message.hashCode();
                if (f.a(iHashCode)) {
                    CreativeInfoManager.a(message, iHashCode);
                }
                return new JSONObject(message);
            }
            if (message.startsWith("{\"creatives\"") || message.startsWith("{\"interaction_type\"")) {
                k.b("VideoBridge", "message is: " + message);
                CreativeInfoManager.a("com.supersonicads", j.b, message, null);
            } else if (message.contains("{\"app_log_url\"")) {
                k.b("VideoBridge", "message is: " + message);
                SafeDK safeDK = SafeDK.getInstance();
                boolean z = false;
                if (message.contains("\"tag\":\"fullscreen_interstitial_ad\"") || message.contains("\"tag\":\"rewarded_video\"")) {
                    if (message.contains("\"label\":\"feed_over\"") || message.contains("\"label\":\"skip\"") || (message.contains("\"label\":\"endcard_page_info\"") && message.contains("\"track_name\\\":\\\"endcard_pageview\\\""))) {
                        CreativeInfoManager.onVideoCompleted("com.supersonicads", null);
                        z = true;
                    }
                } else if (message.contains("\"tag\":\"landingpage_direct\",\"label\":\"load_finish\"") || (message.contains("\"tag\":\"landingpage_direct\"") && message.contains("\"event\":\"progress_load_finish\""))) {
                    CreativeInfoManager.onVideoCompleted("com.supersonicads", null);
                    if (safeDK != null && safeDK.y() != null) {
                        safeDK.y().g("com.bytedance.sdk", "landingpage_direct");
                    }
                    z = true;
                }
                if (z && safeDK != null && safeDK.y() != null) {
                    safeDK.y().l("com.bytedance.sdk");
                }
            } else if (k.v(message)) {
                JSONObject jSONObject = new JSONObject(message);
                String strOptString = jSONObject.optString("track_name");
                if (!TextUtils.isEmpty(strOptString) && strOptString.equals("endcard_pageview")) {
                    Logger.d("VideoBridge", "json object init - found endcard for sdk: ");
                    CreativeInfoManager.f("com.supersonicads");
                } else if (!TextUtils.isEmpty(jSONObject.optString("video_url")) && !TextUtils.isEmpty(jSONObject.optString("total_duration"))) {
                    Logger.d("VideoBridge", "json object init - video ended for sdk: ");
                    CreativeInfoManager.onVideoCompleted("com.supersonicads", null);
                }
            }
            return new JSONObject(message);
        } catch (Throwable th) {
        }
    }
}
