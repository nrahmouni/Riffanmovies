package com.unity3d.services.analytics;

import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.WebViewEventCategory;
import io.bidmachine.ProtoExtConstants;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class UnityAnalytics {
    public static JSONArray eventQueue = new JSONArray();

    public enum AnalyticsEventType {
        POSTEVENT
    }

    private static JSONObject createAdComplete(String str, String str2, Boolean bool) {
        HashMap map = new HashMap();
        map.put("rewarded", bool);
        map.put(ProtoExtConstants.NETWORK, str);
        map.put("placement_id", str2);
        HashMap map2 = new HashMap();
        map2.put("custom_params", map);
        map2.put("ts", Long.valueOf(new Date().getTime()));
        map2.put("name", "ad_complete");
        HashMap map3 = new HashMap();
        map3.put("type", "analytics.custom.v1");
        map3.put("msg", map2);
        return new JSONObject(map3);
    }

    private static JSONObject createIapTransaction(String str, Float f2, String str2, Boolean bool, String str3) {
        HashMap map = new HashMap();
        map.put("ts", Long.valueOf(new Date().getTime()));
        map.put("productid", str);
        map.put("amount", f2);
        map.put("currency", str2);
        map.put("promo", bool);
        map.put("receipt", str3);
        HashMap map2 = new HashMap();
        map2.put("type", "analytics.transaction.v1");
        map2.put("msg", map);
        return new JSONObject(map2);
    }

    private static JSONObject createItemAcquired(String str, Float f2, String str2, Float f3, String str3, String str4, String str5, AcquisitionType acquisitionType) {
        HashMap map = new HashMap();
        map.put("currency_type", acquisitionType.toString());
        map.put("transaction_context", str);
        map.put("amount", f2);
        map.put("item_id", str2);
        map.put("balance", f3);
        map.put("item_type", str3);
        map.put("level", str4);
        map.put("transaction_id", str5);
        HashMap map2 = new HashMap();
        map2.put("custom_params", map);
        map2.put("ts", 1533594423477L);
        map2.put("name", "item_acquired");
        HashMap map3 = new HashMap();
        map3.put("type", "analytics.custom.v1");
        map3.put("msg", map2);
        return new JSONObject(map3);
    }

    private static JSONObject createItemSpent(String str, Float f2, String str2, Float f3, String str3, String str4, String str5, AcquisitionType acquisitionType) {
        HashMap map = new HashMap();
        map.put("currency_type", acquisitionType.toString());
        map.put("transaction_context", str);
        map.put("amount", f2);
        map.put("item_id", str2);
        map.put("balance", f3);
        map.put("item_type", str3);
        map.put("level", str4);
        map.put("transaction_id", str5);
        HashMap map2 = new HashMap();
        map2.put("custom_params", map);
        map2.put("ts", Long.valueOf(new Date().getTime()));
        map2.put("name", "item_spent");
        HashMap map3 = new HashMap();
        map3.put("type", "analytics.custom.v1");
        map3.put("msg", map2);
        return new JSONObject(map3);
    }

    private static JSONObject createLevelFail(String str) {
        HashMap map = new HashMap();
        map.put("level_index", str);
        HashMap map2 = new HashMap();
        map2.put("custom_params", map);
        map2.put("ts", Long.valueOf(new Date().getTime()));
        map2.put("name", "level_fail");
        HashMap map3 = new HashMap();
        map3.put("type", "analytics.custom.v1");
        map3.put("msg", map2);
        return new JSONObject(map3);
    }

    private static JSONObject createLevelUp(String str) {
        HashMap map = new HashMap();
        map.put("new_level_index", str);
        HashMap map2 = new HashMap();
        map2.put("custom_params", map);
        map2.put("ts", Long.valueOf(new Date().getTime()));
        map2.put("name", "level_up");
        HashMap map3 = new HashMap();
        map3.put("type", "analytics.custom.v1");
        map3.put("msg", map2);
        return new JSONObject(map3);
    }

    private static synchronized void postEvent(JSONObject jSONObject) {
        if (eventQueue.length() < 200) {
            eventQueue.put(jSONObject);
        }
        WebViewApp currentApp = WebViewApp.getCurrentApp();
        if (currentApp != null && Boolean.valueOf(currentApp.sendEvent(WebViewEventCategory.ANALYTICS, AnalyticsEventType.POSTEVENT, new Object[]{eventQueue.toString()})).booleanValue()) {
            eventQueue = new JSONArray();
        }
    }

    public static void onAdComplete(String str, String str2, Boolean bool) {
        postEvent(createAdComplete(str, str2, bool));
    }

    public static void onEvent(JSONObject jSONObject) {
        postEvent(jSONObject);
    }

    public static void onIapTransaction(String str, Float f2, String str2, Boolean bool, String str3) {
        postEvent(createIapTransaction(str, f2, str2, bool, str3));
    }

    public static void onItemAcquired(String str, Float f2, String str2, Float f3, String str3, String str4, String str5, AcquisitionType acquisitionType) {
        postEvent(createItemAcquired(str, f2, str2, f3, str3, str4, str5, acquisitionType));
    }

    public static void onItemSpent(String str, Float f2, String str2, Float f3, String str3, String str4, String str5, AcquisitionType acquisitionType) {
        postEvent(createItemSpent(str, f2, str2, f3, str3, str4, str5, acquisitionType));
    }

    public static void onLevelFail(String str) {
        postEvent(createLevelFail(str));
    }

    public static void onLevelUp(String str) {
        postEvent(createLevelUp(str));
    }
}
