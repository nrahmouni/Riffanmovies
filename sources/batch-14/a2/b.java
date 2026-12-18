package a2;

import android.content.SharedPreferences;
import android.view.View;
import com.facebook.internal.j0;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import o1.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: PredictionHistoryManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static SharedPreferences f3c;
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<String, String> f2b = new LinkedHashMap();
    public static final AtomicBoolean d = new AtomicBoolean(false);

    public static final void a(String str, String str2) {
        if (g2.a.d(b.class)) {
            return;
        }
        try {
            p.g(str, "pathID");
            p.g(str2, "predictedEvent");
            if (!d.get()) {
                a.c();
            }
            Map<String, String> map = f2b;
            map.put(str, str2);
            SharedPreferences sharedPreferences = f3c;
            if (sharedPreferences == null) {
                p.y("shardPreferences");
                throw null;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            j0 j0Var = j0.a;
            editorEdit.putString("SUGGESTED_EVENTS_HISTORY", j0.g0(kotlin.collections.a.x(map))).apply();
        } catch (Throwable th) {
            g2.a.b(th, b.class);
        }
    }

    public static final String b(View view, String str) {
        if (g2.a.d(b.class)) {
            return null;
        }
        try {
            p.g(view, "view");
            p.g(str, "text");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("text", str);
                JSONArray jSONArray = new JSONArray();
                while (view != null) {
                    jSONArray.put(view.getClass().getSimpleName());
                    view = s1.d.j(view);
                }
                jSONObject.put("classname", jSONArray);
            } catch (JSONException unused) {
            }
            j0 j0Var = j0.a;
            return j0.A0(jSONObject.toString());
        } catch (Throwable th) {
            g2.a.b(th, b.class);
            return null;
        }
    }

    public static final String d(String str) {
        if (g2.a.d(b.class)) {
            return null;
        }
        try {
            p.g(str, "pathID");
            Map<String, String> map = f2b;
            if (map.containsKey(str)) {
                return map.get(str);
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, b.class);
            return null;
        }
    }

    public final void c() {
        String str = "";
        if (g2.a.d(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = d;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences sharedPreferences = t.l().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
            p.f(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(CLICKED_PATH_STORE, Context.MODE_PRIVATE)");
            f3c = sharedPreferences;
            Map<String, String> map = f2b;
            j0 j0Var = j0.a;
            SharedPreferences sharedPreferences2 = f3c;
            if (sharedPreferences2 == null) {
                p.y("shardPreferences");
                throw null;
            }
            String string = sharedPreferences2.getString("SUGGESTED_EVENTS_HISTORY", "");
            if (string != null) {
                str = string;
            }
            map.putAll(j0.c0(str));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
