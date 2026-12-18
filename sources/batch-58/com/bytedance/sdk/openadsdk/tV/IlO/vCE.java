package com.bytedance.sdk.openadsdk.tV.IlO;

import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.safedk.android.internal.partials.PangleVideoBridge;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class vCE {
    public static AtomicInteger IlO = new AtomicInteger(0);
    public static AtomicInteger MY = new AtomicInteger(0);
    public static AtomicInteger EO = new AtomicInteger(0);
    public static AtomicInteger tV = new AtomicInteger(0);
    public static AtomicInteger Cc = new AtomicInteger(0);
    public static AtomicInteger vCE = new AtomicInteger(0);
    public static AtomicInteger Bc = new AtomicInteger(0);
    public static AtomicInteger lEW = new AtomicInteger(0);
    public static AtomicInteger DmF = new AtomicInteger(0);

    public static void IlO() {
        try {
            long jIlO = com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("tt_sdk_event_get_ad", "get_ad_event_time_key", 0L);
            if (jIlO > 0 && System.currentTimeMillis() - jIlO >= 86400000) {
                MY();
                com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (jIlO <= 0 || jIlO > System.currentTimeMillis()) {
                com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
            }
            JSONObject jSONObjectJsonObjectInit = PangleVideoBridge.jsonObjectInit(com.bytedance.sdk.openadsdk.multipro.tV.IlO.MY("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            int iOptInt = jSONObjectJsonObjectInit.optInt("load_get_ad_version", 0);
            if (iOptInt >= 5702 && (iOptInt < 5800 || iOptInt >= 5802)) {
                IlO.addAndGet(jSONObjectJsonObjectInit.optInt("load_times"));
                MY.addAndGet(jSONObjectJsonObjectInit.optInt("load_success"));
                EO.addAndGet(jSONObjectJsonObjectInit.optInt("load_fail"));
                tV.addAndGet(jSONObjectJsonObjectInit.optInt("load_success_and_parse_success"));
                Cc.addAndGet(jSONObjectJsonObjectInit.optInt("load_success_and_parse_fail"));
                vCE.addAndGet(jSONObjectJsonObjectInit.optInt("load_success_and_no_ad"));
                Bc.addAndGet(jSONObjectJsonObjectInit.optInt("load_fail_by_no_net"));
                lEW.addAndGet(jSONObjectJsonObjectInit.optInt("load_fail_by_io"));
                DmF.addAndGet(jSONObjectJsonObjectInit.optInt("load_fail_in_background"));
                return;
            }
            com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static void MY() {
        try {
            com.bytedance.sdk.openadsdk.ea.EO.IlO().IlO("pangle_sdk_get_ad_track", com.bytedance.sdk.openadsdk.multipro.tV.IlO.MY("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static JSONObject tV() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_times", IlO.get());
            jSONObject.put("load_success", MY.get());
            jSONObject.put("load_fail", EO.get());
            jSONObject.put("load_fail_in_background", DmF.get());
            jSONObject.put("load_success_and_parse_success", tV.get());
            jSONObject.put("load_success_and_parse_fail", Cc.get());
            jSONObject.put("load_success_and_no_ad", vCE.get());
            jSONObject.put("load_fail_by_no_net", Bc.get());
            jSONObject.put("load_fail_by_io", lEW.get());
            jSONObject.put("load_get_ad_version", 7206);
            return jSONObject;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public static void Cc() {
        try {
            if (!DeviceUtils.MY()) {
                DmF.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void EO() {
        try {
            com.bytedance.sdk.openadsdk.multipro.tV.IlO.IlO("tt_sdk_event_get_ad", "get_ad_event_key", tV().toString());
        } catch (Throwable unused) {
        }
    }

    public static void IlO(int i, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("msg", str);
            com.bytedance.sdk.openadsdk.ea.EO.IlO().IlO("pangle_sdk_client_load_error", jSONObject);
        } catch (Throwable unused) {
        }
    }
}
