package q1;

import android.content.SharedPreferences;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests;
import com.facebook.appevents.cloudbridge.SettingsAPIFields;
import com.facebook.internal.a0;
import com.facebook.internal.j0;
import fi.b0;
import ih.d;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import o1.t;
import o1.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: AppEventsCAPIManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b {
    public static final b a = new b();
    public static final String b = b.class.getCanonicalName();
    public static boolean c;

    public static final void b() {
        try {
            GraphRequest graphRequest = new GraphRequest(null, p.p(t.m(), "/cloudbridge_settings"), null, HttpMethod.GET, new GraphRequest.b() { // from class: q1.a
                public final void a(z zVar) {
                    b.c(zVar);
                }
            }, null, 32, null);
            a0.a aVar = a0.e;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String str = b;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            aVar.c(loggingBehavior, str, " \n\nCreating Graph Request: \n=============\n%s\n\n ", new Object[]{graphRequest});
            graphRequest.l();
        } catch (JSONException e) {
            a0.a aVar2 = a0.e;
            LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
            String str2 = b;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            aVar2.c(loggingBehavior2, str2, " \n\nGraph Request Exception: \n=============\n%s\n\n ", new Object[]{d.b(e)});
        }
    }

    public static final void c(z zVar) {
        p.g(zVar, "response");
        a.d(zVar);
    }

    public static final Map<String, Object> e() {
        if (g2.a.d(b.class)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = t.l().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
            if (sharedPreferences == null) {
                return null;
            }
            SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
            String string = sharedPreferences.getString(settingsAPIFields.getRawValue(), null);
            SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
            String string2 = sharedPreferences.getString(settingsAPIFields2.getRawValue(), null);
            SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
            String string3 = sharedPreferences.getString(settingsAPIFields3.getRawValue(), null);
            if (!(string == null || b0.k0(string))) {
                if (!(string2 == null || b0.k0(string2))) {
                    if (!(string3 == null || b0.k0(string3))) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put(settingsAPIFields2.getRawValue(), string2);
                        linkedHashMap.put(settingsAPIFields.getRawValue(), string);
                        linkedHashMap.put(settingsAPIFields3.getRawValue(), string3);
                        a0.e.c(LoggingBehavior.APP_EVENTS, b.toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", new Object[]{string, string2, string3});
                        return linkedHashMap;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, b.class);
            return null;
        }
    }

    public final void d(z zVar) {
        p.g(zVar, "response");
        boolean zBooleanValue = false;
        if (zVar.b() != null) {
            a0.a aVar = a0.e;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String str = b;
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            aVar.c(loggingBehavior, str, " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", new Object[]{zVar.b().toString(), String.valueOf(zVar.b().e())});
            Map<String, Object> mapE = e();
            if (mapE != null) {
                URL url = new URL(String.valueOf(mapE.get(SettingsAPIFields.URL.getRawValue())));
                AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests = AppEventsConversionsAPITransformerWebRequests.a;
                AppEventsConversionsAPITransformerWebRequests.d(String.valueOf(mapE.get(SettingsAPIFields.DATASETID.getRawValue())), url.getProtocol() + "://" + ((Object) url.getHost()), String.valueOf(mapE.get(SettingsAPIFields.ACCESSKEY.getRawValue())));
                c = true;
                return;
            }
            return;
        }
        a0.a aVar2 = a0.e;
        LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
        String str2 = b;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        aVar2.c(loggingBehavior2, str2, " \n\nGraph Response Received: \n================\n%s\n\n ", new Object[]{zVar});
        JSONObject jSONObjectC = zVar.c();
        try {
            j0 j0Var = j0.a;
            Object obj = jSONObjectC == null ? null : jSONObjectC.get("data");
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
            }
            Map<String, ? extends Object> mapN = j0.n(new JSONObject((String) jh.b0.X(j0.m((JSONArray) obj))));
            String str3 = (String) mapN.get(SettingsAPIFields.URL.getRawValue());
            String str4 = (String) mapN.get(SettingsAPIFields.DATASETID.getRawValue());
            String str5 = (String) mapN.get(SettingsAPIFields.ACCESSKEY.getRawValue());
            if (str3 == null || str4 == null || str5 == null) {
                p.f(str2, "TAG");
                aVar2.b(loggingBehavior2, str2, "CloudBridge Settings API response doesn't have valid data");
                return;
            }
            try {
                AppEventsConversionsAPITransformerWebRequests.d(str4, str3, str5);
                g(mapN);
                SettingsAPIFields settingsAPIFields = SettingsAPIFields.ENABLED;
                if (mapN.get(settingsAPIFields.getRawValue()) != null) {
                    Object obj2 = mapN.get(settingsAPIFields.getRawValue());
                    if (obj2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    zBooleanValue = ((Boolean) obj2).booleanValue();
                }
                c = zBooleanValue;
            } catch (MalformedURLException e) {
                a0.a aVar3 = a0.e;
                LoggingBehavior loggingBehavior3 = LoggingBehavior.APP_EVENTS;
                String str6 = b;
                p.f(str6, "TAG");
                aVar3.c(loggingBehavior3, str6, "CloudBridge Settings API response doesn't have valid url\n %s ", new Object[]{d.b(e)});
            }
        } catch (NullPointerException e2) {
            a0.a aVar4 = a0.e;
            LoggingBehavior loggingBehavior4 = LoggingBehavior.APP_EVENTS;
            String str7 = b;
            p.f(str7, "TAG");
            aVar4.c(loggingBehavior4, str7, "CloudBridge Settings API response is not a valid json: \n%s ", new Object[]{d.b(e2)});
        } catch (JSONException e3) {
            a0.a aVar5 = a0.e;
            LoggingBehavior loggingBehavior5 = LoggingBehavior.APP_EVENTS;
            String str8 = b;
            p.f(str8, "TAG");
            aVar5.c(loggingBehavior5, str8, "CloudBridge Settings API response is not a valid json: \n%s ", new Object[]{d.b(e3)});
        }
    }

    public final boolean f() {
        return c;
    }

    public final void g(Map<String, ? extends Object> map) {
        SharedPreferences sharedPreferences = t.l().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        if (map == null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.apply();
            return;
        }
        SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
        Object obj = map.get(settingsAPIFields.getRawValue());
        SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
        Object obj2 = map.get(settingsAPIFields2.getRawValue());
        SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
        Object obj3 = map.get(settingsAPIFields3.getRawValue());
        if (obj != null && obj2 != null && obj3 != null) {
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.putString(settingsAPIFields.getRawValue(), obj.toString());
            editorEdit2.putString(settingsAPIFields2.getRawValue(), obj2.toString());
            editorEdit2.putString(settingsAPIFields3.getRawValue(), obj3.toString());
            editorEdit2.apply();
            a0.e.c(LoggingBehavior.APP_EVENTS, b.toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", new Object[]{obj, obj2, obj3});
        }
    }
}
