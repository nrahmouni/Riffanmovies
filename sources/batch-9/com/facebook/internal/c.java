package com.facebook.internal;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BundleJSONConverter.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c {
    public static final c a = new c();
    public static final Map<Class<?>, h> b;

    /* JADX INFO: compiled from: BundleJSONConverter.kt */
    public static final class a implements h {
        @Override // com.facebook.internal.c.h
        public void a(Bundle bundle, String str, Object obj) throws JSONException {
            wh.p.g(bundle, "bundle");
            wh.p.g(str, "key");
            wh.p.g(obj, "value");
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
        }
    }

    /* JADX INFO: compiled from: BundleJSONConverter.kt */
    public static final class b implements h {
        @Override // com.facebook.internal.c.h
        public void a(Bundle bundle, String str, Object obj) throws JSONException {
            wh.p.g(bundle, "bundle");
            wh.p.g(str, "key");
            wh.p.g(obj, "value");
            bundle.putInt(str, ((Integer) obj).intValue());
        }
    }

    /* JADX INFO: renamed from: com.facebook.internal.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BundleJSONConverter.kt */
    public static final class C0000c implements h {
        @Override // com.facebook.internal.c.h
        public void a(Bundle bundle, String str, Object obj) throws JSONException {
            wh.p.g(bundle, "bundle");
            wh.p.g(str, "key");
            wh.p.g(obj, "value");
            bundle.putLong(str, ((Long) obj).longValue());
        }
    }

    /* JADX INFO: compiled from: BundleJSONConverter.kt */
    public static final class d implements h {
        @Override // com.facebook.internal.c.h
        public void a(Bundle bundle, String str, Object obj) throws JSONException {
            wh.p.g(bundle, "bundle");
            wh.p.g(str, "key");
            wh.p.g(obj, "value");
            bundle.putDouble(str, ((Double) obj).doubleValue());
        }
    }

    /* JADX INFO: compiled from: BundleJSONConverter.kt */
    public static final class e implements h {
        @Override // com.facebook.internal.c.h
        public void a(Bundle bundle, String str, Object obj) throws JSONException {
            wh.p.g(bundle, "bundle");
            wh.p.g(str, "key");
            wh.p.g(obj, "value");
            bundle.putString(str, (String) obj);
        }
    }

    /* JADX INFO: compiled from: BundleJSONConverter.kt */
    public static final class f implements h {
        @Override // com.facebook.internal.c.h
        public void a(Bundle bundle, String str, Object obj) throws JSONException {
            wh.p.g(bundle, "bundle");
            wh.p.g(str, "key");
            wh.p.g(obj, "value");
            throw new IllegalArgumentException("Unexpected type from JSON");
        }
    }

    /* JADX INFO: compiled from: BundleJSONConverter.kt */
    public static final class g implements h {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.facebook.internal.c.h
        public void a(Bundle bundle, String str, Object obj) throws JSONException {
            wh.p.g(bundle, "bundle");
            wh.p.g(str, "key");
            wh.p.g(obj, "value");
            JSONArray jSONArray = (JSONArray) obj;
            ArrayList arrayList = new ArrayList();
            if (jSONArray.length() == 0) {
                bundle.putStringArrayList(str, arrayList);
                return;
            }
            int i = 0;
            int length = jSONArray.length();
            if (length > 0) {
                while (true) {
                    int i2 = i + 1;
                    Object obj2 = jSONArray.get(i);
                    if (!(obj2 instanceof String)) {
                        throw new IllegalArgumentException(wh.p.p("Unexpected type in an array: ", obj2.getClass()));
                    }
                    arrayList.add(obj2);
                    if (i2 >= length) {
                        break;
                    } else {
                        i = i2;
                    }
                }
            }
            bundle.putStringArrayList(str, arrayList);
        }
    }

    /* JADX INFO: compiled from: BundleJSONConverter.kt */
    public interface h {
        void a(Bundle bundle, String str, Object obj) throws JSONException;
    }

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(Boolean.class, new a());
        map.put(Integer.class, new b());
        map.put(Long.class, new C0000c());
        map.put(Double.class, new d());
        map.put(String.class, new e());
        map.put(String[].class, new f());
        map.put(JSONArray.class, new g());
    }

    public static final Bundle a(JSONObject jSONObject) throws JSONException {
        wh.p.g(jSONObject, "jsonObject");
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj != JSONObject.NULL) {
                if (obj instanceof JSONObject) {
                    bundle.putBundle(next, a((JSONObject) obj));
                } else {
                    h hVar = b.get(obj.getClass());
                    if (hVar == null) {
                        throw new IllegalArgumentException(wh.p.p("Unsupported type: ", obj.getClass()));
                    }
                    wh.p.f(next, "key");
                    wh.p.f(obj, "value");
                    hVar.a(bundle, next, obj);
                }
            }
        }
        return bundle;
    }
}
