package u1;

import android.content.SharedPreferences;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import fi.b0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import o1.t;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: compiled from: InAppPurchaseLoggerManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class j {
    public static SharedPreferences b;
    public static final j a = new j();
    public static final Set<String> c = new CopyOnWriteArraySet();
    public static final Map<String, Long> d = new ConcurrentHashMap();

    public static final boolean d() {
        if (g2.a.d(j.class)) {
            return false;
        }
        try {
            a.g();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = b;
            if (sharedPreferences == null) {
                p.y("sharedPreferences");
                throw null;
            }
            long j = sharedPreferences.getLong("LAST_QUERY_PURCHASE_HISTORY_TIME", 0L);
            if (j != 0 && jCurrentTimeMillis - j < 86400) {
                return false;
            }
            SharedPreferences sharedPreferences2 = b;
            if (sharedPreferences2 != null) {
                sharedPreferences2.edit().putLong("LAST_QUERY_PURCHASE_HISTORY_TIME", jCurrentTimeMillis).apply();
                return true;
            }
            p.y("sharedPreferences");
            throw null;
        } catch (Throwable th2) {
            g2.a.b(th2, j.class);
            return false;
        }
    }

    public static final void e(Map<String, JSONObject> map, Map<String, ? extends JSONObject> map2) {
        if (g2.a.d(j.class)) {
            return;
        }
        try {
            p.g(map, "purchaseDetailsMap");
            p.g(map2, "skuDetailsMap");
            j jVar = a;
            jVar.g();
            jVar.f(jVar.c(jVar.a(map), map2));
        } catch (Throwable th2) {
            g2.a.b(th2, j.class);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final Map<String, JSONObject> a(Map<String, JSONObject> map) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            p.g(map, "purchaseDetailsMap");
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            for (Map.Entry entry : kotlin.collections.a.x(map).entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                try {
                    if (jSONObject.has("purchaseToken")) {
                        String string = jSONObject.getString("purchaseToken");
                        if (d.containsKey(string)) {
                            map.remove(str);
                        } else {
                            Set<String> set = c;
                            StringBuilder sb = new StringBuilder();
                            sb.append((Object) string);
                            sb.append(';');
                            sb.append(jCurrentTimeMillis);
                            set.add(sb.toString());
                        }
                    }
                } catch (Exception unused) {
                }
            }
            SharedPreferences sharedPreferences = b;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putStringSet("PURCHASE_DETAILS_SET", c).apply();
                return new HashMap(map);
            }
            p.y("sharedPreferences");
            throw null;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final void b() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = b;
            if (sharedPreferences == null) {
                p.y("sharedPreferences");
                throw null;
            }
            long j = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
            if (j == 0) {
                SharedPreferences sharedPreferences2 = b;
                if (sharedPreferences2 != null) {
                    sharedPreferences2.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                    return;
                } else {
                    p.y("sharedPreferences");
                    throw null;
                }
            }
            if (jCurrentTimeMillis - j > 604800) {
                for (Map.Entry entry : kotlin.collections.a.x(d).entrySet()) {
                    String str = (String) entry.getKey();
                    long jLongValue = ((Number) entry.getValue()).longValue();
                    if (jCurrentTimeMillis - jLongValue > 86400) {
                        c.remove(str + ';' + jLongValue);
                        d.remove(str);
                    }
                }
                SharedPreferences sharedPreferences3 = b;
                if (sharedPreferences3 == null) {
                    p.y("sharedPreferences");
                    throw null;
                }
                sharedPreferences3.edit().putStringSet("PURCHASE_DETAILS_SET", c).putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public final Map<String, String> c(Map<String, ? extends JSONObject> map, Map<String, ? extends JSONObject> map2) {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            p.g(map, "purchaseDetailsMap");
            p.g(map2, "skuDetailsMap");
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends JSONObject> entry : map.entrySet()) {
                String key = entry.getKey();
                JSONObject value = entry.getValue();
                JSONObject jSONObject = map2.get(key);
                if (value != null && value.has("purchaseTime")) {
                    try {
                        if (jCurrentTimeMillis - (value.getLong("purchaseTime") / 1000) <= 86400 && jSONObject != null) {
                            String string = value.toString();
                            p.f(string, "purchaseDetail.toString()");
                            String string2 = jSONObject.toString();
                            p.f(string2, "skuDetail.toString()");
                            linkedHashMap.put(string, string2);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return null;
        }
    }

    public final void f(Map<String, String> map) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null) {
                    w1.h.f(key, value, false);
                }
            }
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }

    public final void g() {
        if (g2.a.d(this)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = t.l().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
            SharedPreferences sharedPreferences2 = t.l().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
            if (sharedPreferences.contains("LAST_CLEARED_TIME")) {
                sharedPreferences.edit().clear().apply();
                sharedPreferences2.edit().clear().apply();
            }
            SharedPreferences sharedPreferences3 = t.l().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
            p.f(sharedPreferences3, "getApplicationContext().getSharedPreferences(PRODUCT_DETAILS_STORE, Context.MODE_PRIVATE)");
            b = sharedPreferences3;
            Set<String> set = c;
            if (sharedPreferences3 != null) {
                Set<String> stringSet = sharedPreferences3.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
                if (stringSet == null) {
                    stringSet = new HashSet<>();
                }
                set.addAll(stringSet);
                Iterator<String> it = set.iterator();
                while (it.hasNext()) {
                    List listK0 = b0.K0(it.next(), new String[]{";"}, false, 2, 2, null);
                    d.put((String) listK0.get(0), Long.valueOf(Long.parseLong((String) listK0.get(1))));
                }
                b();
                return;
            }
            p.y("sharedPreferences");
            throw null;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
        }
    }
}
