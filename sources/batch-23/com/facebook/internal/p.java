package com.facebook.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.facebook.GraphRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FetchedAppGateKeepersManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class p {
    public static final p a = new p();
    public static final String b = wh.s.b(p.class).f();
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final ConcurrentLinkedQueue<a> d = new ConcurrentLinkedQueue<>();
    public static final Map<String, JSONObject> e = new ConcurrentHashMap();
    public static Long f;
    public static c2.b g;

    /* JADX INFO: compiled from: FetchedAppGateKeepersManager.kt */
    public interface a {
        void onCompleted();
    }

    public final boolean f(Long l) {
        return l != null && System.currentTimeMillis() - l.longValue() < 3600000;
    }

    public final void g() {
        h(null);
    }

    public static final boolean d(String str, String str2, boolean z) {
        Boolean bool;
        wh.p.g(str, "name");
        Map<String, Boolean> mapE = a.e(str2);
        return (mapE.containsKey(str) && (bool = mapE.get(str)) != null) ? bool.booleanValue() : z;
    }

    public static final synchronized void h(a aVar) {
        try {
            if (aVar != null) {
                d.add(aVar);
            }
            final String strM = o1.t.m();
            p pVar = a;
            if (pVar.f(f) && e.containsKey(strM)) {
                pVar.k();
                return;
            }
            final Context contextL = o1.t.l();
            wh.v vVar = wh.v.a;
            final String str = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{strM}, 1));
            wh.p.f(str, "java.lang.String.format(format, *args)");
            if (contextL == null) {
                return;
            }
            JSONObject jSONObject = null;
            String string = contextL.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(str, null);
            if (!j0.X(string)) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException e2) {
                    j0.d0("FacebookSDK", e2);
                }
                if (jSONObject != null) {
                    j(strM, jSONObject);
                }
            }
            Executor executorT = o1.t.t();
            if (executorT == null) {
                return;
            }
            if (c.compareAndSet(false, true)) {
                executorT.execute(new Runnable() { // from class: com.facebook.internal.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        p.i(strM, contextL, str);
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static final void i(String str, Context context, String str2) {
        wh.p.g(str, "$applicationId");
        wh.p.g(context, "$context");
        wh.p.g(str2, "$gateKeepersKey");
        p pVar = a;
        JSONObject jSONObjectC = pVar.c(str);
        if (jSONObjectC.length() != 0) {
            j(str, jSONObjectC);
            context.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str2, jSONObjectC.toString()).apply();
            f = Long.valueOf(System.currentTimeMillis());
        }
        pVar.k();
        c.set(false);
    }

    @VisibleForTesting(otherwise = 2)
    public static final synchronized JSONObject j(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        wh.p.g(str, "applicationId");
        jSONObject2 = e.get(str);
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        int i = 0;
        JSONObject jSONObjectOptJSONObject = null;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) != null) {
            jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
        }
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("gatekeepers");
        if (jSONArrayOptJSONArray2 == null) {
            jSONArrayOptJSONArray2 = new JSONArray();
        }
        int length = jSONArrayOptJSONArray2.length();
        if (length > 0) {
            while (true) {
                int i2 = i + 1;
                try {
                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i);
                    jSONObject2.put(jSONObject3.getString("key"), jSONObject3.getBoolean("value"));
                } catch (JSONException e2) {
                    j0.d0("FacebookSDK", e2);
                }
                if (i2 >= length) {
                    break;
                }
                i = i2;
            }
        }
        e.put(str, jSONObject2);
        return jSONObject2;
    }

    public static final JSONObject m(String str, boolean z) {
        wh.p.g(str, "applicationId");
        if (!z) {
            Map<String, JSONObject> map = e;
            if (map.containsKey(str)) {
                JSONObject jSONObject = map.get(str);
                return jSONObject == null ? new JSONObject() : jSONObject;
            }
        }
        JSONObject jSONObjectC = a.c(str);
        Context contextL = o1.t.l();
        wh.v vVar = wh.v.a;
        String str2 = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{str}, 1));
        wh.p.f(str2, "java.lang.String.format(format, *args)");
        contextL.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(str2, jSONObjectC.toString()).apply();
        return j(str, jSONObjectC);
    }

    public final JSONObject c(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("platform", "android");
        bundle.putString("sdk_version", o1.t.B());
        bundle.putString("fields", "gatekeepers");
        GraphRequest.c cVar = GraphRequest.n;
        wh.v vVar = wh.v.a;
        String str2 = String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1));
        wh.p.f(str2, "java.lang.String.format(format, *args)");
        GraphRequest graphRequestX = cVar.x(null, str2, null);
        graphRequestX.G(bundle);
        JSONObject jSONObjectD = graphRequestX.k().d();
        return jSONObjectD == null ? new JSONObject() : jSONObjectD;
    }

    public final void k() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue<a> concurrentLinkedQueue = d;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            final a aVarPoll = concurrentLinkedQueue.poll();
            if (aVarPoll != null) {
                handler.post(new Runnable() { // from class: com.facebook.internal.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        p.l(aVarPoll);
                    }
                });
            }
        }
    }

    public static final void l(a aVar) {
        aVar.onCompleted();
    }

    public final Map<String, Boolean> e(String str) {
        List<c2.a> listA;
        g();
        if (str != null) {
            Map<String, JSONObject> map = e;
            if (map.containsKey(str)) {
                c2.b bVar = g;
                if (bVar == null) {
                    listA = null;
                } else {
                    listA = bVar.a(str);
                }
                if (listA != null) {
                    HashMap map2 = new HashMap();
                    for (c2.a aVar : listA) {
                        map2.put(aVar.a(), Boolean.valueOf(aVar.b()));
                    }
                    return map2;
                }
                HashMap map3 = new HashMap();
                JSONObject jSONObject = map.get(str);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    wh.p.f(next, "key");
                    map3.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
                }
                c2.b bVar2 = g;
                if (bVar2 == null) {
                    bVar2 = new c2.b();
                }
                ArrayList arrayList = new ArrayList(map3.size());
                for (Map.Entry entry : map3.entrySet()) {
                    arrayList.add(new c2.a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                bVar2.b(str, arrayList);
                g = bVar2;
                return map3;
            }
        }
        return new HashMap();
    }
}
