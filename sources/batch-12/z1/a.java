package z1;

import android.util.Log;
import androidx.annotation.RestrictTo;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.j0;
import com.facebook.internal.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import o1.t;
import org.json.JSONException;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: RestrictiveDataManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a {
    public static boolean b;
    public static final a a = new a();
    public static final String c = a.class.getCanonicalName();
    public static final List<C0035a> d = new ArrayList();
    public static final Set<String> e = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: z1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RestrictiveDataManager.kt */
    public static final class C0035a {
        public String a;
        public Map<String, String> b;

        public C0035a(String str, Map<String, String> map) {
            p.g(str, "eventName");
            p.g(map, "restrictiveParams");
            this.a = str;
            this.b = map;
        }

        public final String a() {
            return this.a;
        }

        public final Map<String, String> b() {
            return this.b;
        }

        public final void c(Map<String, String> map) {
            p.g(map, "<set-?>");
            this.b = map;
        }
    }

    public static final void a() {
        if (g2.a.d(a.class)) {
            return;
        }
        try {
            b = true;
            a.c();
        } catch (Throwable th) {
            g2.a.b(th, a.class);
        }
    }

    public static final String e(String str) {
        if (g2.a.d(a.class)) {
            return null;
        }
        try {
            p.g(str, "eventName");
            return (b && a.d(str)) ? "_removed_" : str;
        } catch (Throwable th) {
            g2.a.b(th, a.class);
            return null;
        }
    }

    public static final void f(Map<String, String> map, String str) {
        if (g2.a.d(a.class)) {
            return;
        }
        try {
            p.g(map, "parameters");
            p.g(str, "eventName");
            if (b) {
                HashMap map2 = new HashMap();
                for (String str2 : new ArrayList(map.keySet())) {
                    String strB = a.b(str, str2);
                    if (strB != null) {
                        map2.put(str2, strB);
                        map.remove(str2);
                    }
                }
                if (!map2.isEmpty()) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject.put((String) entry.getKey(), (String) entry.getValue());
                        }
                        map.put("_restrictedParams", jSONObject.toString());
                    } catch (JSONException unused) {
                    }
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, a.class);
        }
    }

    public final String b(String str, String str2) {
        try {
            if (g2.a.d(this)) {
                return null;
            }
            try {
                for (C0035a c0035a : new ArrayList(d)) {
                    if (c0035a != null && p.b(str, c0035a.a())) {
                        for (String str3 : c0035a.b().keySet()) {
                            if (p.b(str2, str3)) {
                                return c0035a.b().get(str3);
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                Log.w(c, "getMatchedRuleType failed", e2);
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final void c() {
        String strG;
        if (g2.a.d(this)) {
            return;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            boolean z = false;
            q qVarN = FetchedAppSettingsManager.n(t.m(), false);
            if (qVarN != null && (strG = qVarN.g()) != null) {
                if (strG.length() == 0) {
                    z = true;
                }
                if (!z) {
                    JSONObject jSONObject = new JSONObject(strG);
                    d.clear();
                    e.clear();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        if (jSONObject2 != null) {
                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                            p.f(next, "key");
                            C0035a c0035a = new C0035a(next, new HashMap());
                            if (jSONObjectOptJSONObject != null) {
                                c0035a.c(j0.o(jSONObjectOptJSONObject));
                                d.add(c0035a);
                            }
                            if (jSONObject2.has("process_event_name")) {
                                e.add(c0035a.a());
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final boolean d(String str) {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            return e.contains(str);
        } catch (Throwable th) {
            g2.a.b(th, this);
            return false;
        }
    }
}
