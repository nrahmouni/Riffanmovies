package com.facebook.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.GraphRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FetchedAppSettingsManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class FetchedAppSettingsManager {
    public static final FetchedAppSettingsManager a = new FetchedAppSettingsManager();
    public static final String b = FetchedAppSettingsManager.class.getSimpleName();
    public static final List<String> c = jh.s.k(new String[]{"supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting"});
    public static final Map<String, q> d = new ConcurrentHashMap();
    public static final AtomicReference<FetchAppSettingState> e = new AtomicReference<>(FetchAppSettingState.NOT_LOADED);
    public static final ConcurrentLinkedQueue<a> f = new ConcurrentLinkedQueue<>();
    public static boolean g;
    public static JSONArray h;

    /* JADX INFO: compiled from: FetchedAppSettingsManager.kt */
    public enum FetchAppSettingState {
        NOT_LOADED,
        LOADING,
        SUCCESS,
        ERROR;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static FetchAppSettingState[] valuesCustom() {
            FetchAppSettingState[] fetchAppSettingStateArrValuesCustom = values();
            return (FetchAppSettingState[]) Arrays.copyOf(fetchAppSettingStateArrValuesCustom, fetchAppSettingStateArrValuesCustom.length);
        }
    }

    /* JADX INFO: compiled from: FetchedAppSettingsManager.kt */
    public interface a {
        void a(q qVar);

        void onError();
    }

    public final synchronized void k() {
        FetchAppSettingState fetchAppSettingState = e.get();
        if (FetchAppSettingState.NOT_LOADED != fetchAppSettingState && FetchAppSettingState.LOADING != fetchAppSettingState) {
            q qVar = d.get(o1.t.m());
            Handler handler = new Handler(Looper.getMainLooper());
            if (FetchAppSettingState.ERROR == fetchAppSettingState) {
                while (true) {
                    ConcurrentLinkedQueue<a> concurrentLinkedQueue = f;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    } else {
                        handler.post(new s(concurrentLinkedQueue.poll()));
                    }
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue<a> concurrentLinkedQueue2 = f;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    } else {
                        handler.post(new t(concurrentLinkedQueue2.poll(), qVar));
                    }
                }
            }
        }
    }

    public static final void d(a aVar) {
        wh.p.g(aVar, "callback");
        f.add(aVar);
        g();
    }

    public static final q f(String str) {
        if (str != null) {
            return d.get(str);
        }
        return null;
    }

    public static final void h(Context context, String str, String str2) {
        JSONObject jSONObject;
        wh.p.g(context, "$context");
        wh.p.g(str, "$settingsKey");
        wh.p.g(str2, "$applicationId");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
        q qVarI = null;
        String string = sharedPreferences.getString(str, null);
        if (!j0.X(string)) {
            if (string == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e2) {
                j0.d0("FacebookSDK", e2);
                jSONObject = null;
            }
            if (jSONObject != null) {
                qVarI = a.i(str2, jSONObject);
            }
        }
        FetchedAppSettingsManager fetchedAppSettingsManager = a;
        JSONObject jSONObjectE = fetchedAppSettingsManager.e(str2);
        if (jSONObjectE != null) {
            fetchedAppSettingsManager.i(str2, jSONObjectE);
            sharedPreferences.edit().putString(str, jSONObjectE.toString()).apply();
        }
        if (qVarI != null) {
            String strH = qVarI.h();
            if (!g && strH != null && strH.length() > 0) {
                g = true;
                Log.w(b, strH);
            }
        }
        p.m(str2, true);
        w1.h.d();
        e.set(d.containsKey(str2) ? FetchAppSettingState.SUCCESS : FetchAppSettingState.ERROR);
        fetchedAppSettingsManager.k();
    }

    public static final q n(String str, boolean z) {
        wh.p.g(str, "applicationId");
        if (!z) {
            Map<String, q> map = d;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        FetchedAppSettingsManager fetchedAppSettingsManager = a;
        JSONObject jSONObjectE = fetchedAppSettingsManager.e(str);
        if (jSONObjectE == null) {
            return null;
        }
        q qVarI = fetchedAppSettingsManager.i(str, jSONObjectE);
        if (wh.p.b(str, o1.t.m())) {
            e.set(FetchAppSettingState.SUCCESS);
            fetchedAppSettingsManager.k();
        }
        return qVarI;
    }

    public final JSONObject e(String str) {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        GraphRequest graphRequestX = GraphRequest.n.x(null, "app", null);
        graphRequestX.D(true);
        graphRequestX.G(bundle);
        JSONObject jSONObjectD = graphRequestX.k().d();
        return jSONObjectD == null ? new JSONObject() : jSONObjectD;
    }

    public final q i(String str, JSONObject jSONObject) {
        wh.p.g(str, "applicationId");
        wh.p.g(jSONObject, "settingsJSON");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("android_sdk_error_categories");
        j.a aVar = j.g;
        j jVarA = aVar.a(jSONArrayOptJSONArray);
        if (jVarA == null) {
            jVarA = aVar.b();
        }
        j jVar = jVarA;
        int iOptInt = jSONObject.optInt("app_events_feature_bitmask", 0);
        boolean z = (iOptInt & 8) != 0;
        boolean z2 = (iOptInt & 16) != 0;
        boolean z3 = (iOptInt & 32) != 0;
        boolean z4 = (iOptInt & 256) != 0;
        boolean z5 = (iOptInt & 16384) != 0;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("auto_event_mapping_android");
        h = jSONArrayOptJSONArray2;
        if (jSONArrayOptJSONArray2 != null && x.b()) {
            s1.c cVar = s1.c.a;
            s1.c.c(jSONArrayOptJSONArray2 == null ? null : jSONArrayOptJSONArray2.toString());
        }
        boolean zOptBoolean = jSONObject.optBoolean("supports_implicit_sdk_logging", false);
        String strOptString = jSONObject.optString("gdpv4_nux_content", "");
        wh.p.f(strOptString, "settingsJSON.optString(APP_SETTING_NUX_CONTENT, \"\")");
        boolean zOptBoolean2 = jSONObject.optBoolean("gdpv4_nux_enabled", false);
        int iOptInt2 = jSONObject.optInt("app_events_session_timeout", w1.i.a());
        EnumSet<SmartLoginOption> enumSetA = SmartLoginOption.Companion.a(jSONObject.optLong("seamless_login"));
        Map<String, Map<String, q.b>> mapJ = j(jSONObject.optJSONObject("android_dialog_configs"));
        String strOptString2 = jSONObject.optString("smart_login_bookmark_icon_url");
        wh.p.f(strOptString2, "settingsJSON.optString(SMART_LOGIN_BOOKMARK_ICON_URL)");
        String strOptString3 = jSONObject.optString("smart_login_menu_icon_url");
        wh.p.f(strOptString3, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String strOptString4 = jSONObject.optString("sdk_update_message");
        wh.p.f(strOptString4, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        q qVar = new q(zOptBoolean, strOptString, zOptBoolean2, iOptInt2, enumSetA, mapJ, z, jVar, strOptString2, strOptString3, z2, z3, jSONArrayOptJSONArray2, strOptString4, z4, z5, jSONObject.optString("aam_rules"), jSONObject.optString("suggested_events_setting"), jSONObject.optString("restrictive_data_filter_params"));
        d.put(str, qVar);
        return qVar;
    }

    public final Map<String, Map<String, q.b>> j(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        HashMap map = new HashMap();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null) {
            int i = 0;
            int length = jSONArrayOptJSONArray.length();
            if (length > 0) {
                while (true) {
                    int i2 = i + 1;
                    q.b.a aVar = q.b.e;
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    wh.p.f(jSONObjectOptJSONObject, "dialogConfigData.optJSONObject(i)");
                    q.b bVarA = aVar.a(jSONObjectOptJSONObject);
                    if (bVarA != null) {
                        String strA = bVarA.a();
                        Map map2 = (Map) map.get(strA);
                        if (map2 == null) {
                            map2 = new HashMap();
                            map.put(strA, map2);
                        }
                        map2.put(bVarA.b(), bVarA);
                    }
                    if (i2 >= length) {
                        break;
                    }
                    i = i2;
                }
            }
        }
        return map;
    }

    public static final void g() {
        boolean z;
        Context contextL = o1.t.l();
        String strM = o1.t.m();
        if (j0.X(strM)) {
            e.set(FetchAppSettingState.ERROR);
            a.k();
            return;
        }
        if (d.containsKey(strM)) {
            e.set(FetchAppSettingState.SUCCESS);
            a.k();
            return;
        }
        AtomicReference<FetchAppSettingState> atomicReference = e;
        FetchAppSettingState fetchAppSettingState = FetchAppSettingState.NOT_LOADED;
        FetchAppSettingState fetchAppSettingState2 = FetchAppSettingState.LOADING;
        if (!androidx.lifecycle.e.a(atomicReference, fetchAppSettingState, fetchAppSettingState2) && !androidx.lifecycle.e.a(atomicReference, FetchAppSettingState.ERROR, fetchAppSettingState2)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            a.k();
            return;
        }
        wh.v vVar = wh.v.a;
        String str = String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{strM}, 1));
        wh.p.f(str, "java.lang.String.format(format, *args)");
        o1.t.t().execute(new r(contextL, str, strM));
    }

    public static final void l(a aVar) {
        aVar.onError();
    }

    public static final void m(a aVar, q qVar) {
        aVar.a(qVar);
    }
}
