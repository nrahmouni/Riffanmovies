package com.applovin.impl.mediation;

import android.text.TextUtils;
import com.applovin.impl.a3;
import com.applovin.impl.q2;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class g {
    private final com.applovin.impl.sdk.k b;
    private final com.applovin.impl.sdk.o c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f153a = Collections.synchronizedMap(new HashMap(16));
    private final Object d = new Object();
    private final Map e = new HashMap();
    private final Set f = new HashSet();
    private final Object g = new Object();
    private final Set h = new HashSet();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f154a;
        private final String b;
        private final MaxAdFormat c;
        private final JSONObject d;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f154a.equals(aVar.f154a) || !this.b.equals(aVar.b)) {
                return false;
            }
            MaxAdFormat maxAdFormat = this.c;
            MaxAdFormat maxAdFormat2 = aVar.c;
            return maxAdFormat == null ? maxAdFormat2 == null : maxAdFormat.equals(maxAdFormat2);
        }

        public JSONObject a() {
            return this.d;
        }

        public int hashCode() {
            int iHashCode = ((this.f154a.hashCode() * 31) + this.b.hashCode()) * 31;
            MaxAdFormat maxAdFormat = this.c;
            return iHashCode + (maxAdFormat != null ? maxAdFormat.hashCode() : 0);
        }

        public String toString() {
            return "DisabledAdapterInfo{className='" + this.f154a + "', operationTag='" + this.b + "', format=" + this.c + '}';
        }

        public a(String str, String str2, q2 q2Var, com.applovin.impl.sdk.k kVar) {
            this.f154a = str;
            this.b = str2;
            JSONObject jSONObject = new JSONObject();
            this.d = jSONObject;
            JsonUtils.putString(jSONObject, "class", str);
            JsonUtils.putString(jSONObject, "operation", str2);
            if (q2Var != null) {
                this.c = q2Var.getFormat();
                JsonUtils.putString(jSONObject, "format", q2Var.getFormat().getLabel());
            } else {
                this.c = null;
            }
        }
    }

    public Collection a() {
        ArrayList arrayList;
        synchronized (this.g) {
            arrayList = new ArrayList(this.h.size());
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                arrayList.add(((a) it.next()).a());
            }
        }
        return arrayList;
    }

    public Collection b() {
        Set setUnmodifiableSet;
        synchronized (this.d) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f);
        }
        return setUnmodifiableSet;
    }

    public Collection c() {
        Set setUnmodifiableSet;
        synchronized (this.d) {
            HashSet hashSet = new HashSet(this.e.size());
            Iterator it = this.e.values().iterator();
            while (it.hasNext()) {
                hashSet.add(((Class) it.next()).getName());
            }
            setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
        }
        return setUnmodifiableSet;
    }

    public g(com.applovin.impl.sdk.k kVar) {
        if (kVar != null) {
            this.b = kVar;
            this.c = kVar.O();
            return;
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    public h a(a3 a3Var) {
        return a(a3Var, false);
    }

    public h a(a3 a3Var, boolean z) {
        Class clsA;
        h hVar;
        if (a3Var != null) {
            String strC = a3Var.c();
            String strB = a3Var.b();
            if (TextUtils.isEmpty(strC)) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.c.b("MediationAdapterManager", "No adapter name provided for " + strB + ", not loading the adapter ");
                }
                return null;
            }
            if (TextUtils.isEmpty(strB)) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.c.b("MediationAdapterManager", "Unable to find default className for '" + strC + "'");
                }
                return null;
            }
            if (z && (hVar = (h) this.f153a.get(strB)) != null) {
                return hVar;
            }
            synchronized (this.d) {
                if (!this.f.contains(strB)) {
                    if (this.e.containsKey(strB)) {
                        clsA = (Class) this.e.get(strB);
                    } else {
                        clsA = a(strB);
                        if (clsA == null) {
                            if (com.applovin.impl.sdk.o.a()) {
                                this.c.k("MediationAdapterManager", "Adapter " + strC + " could not be loaded, class " + strB + " not found");
                            }
                            this.f.add(strB);
                            return null;
                        }
                    }
                    h hVarA = a(a3Var, clsA, z);
                    if (hVarA != null) {
                        if (com.applovin.impl.sdk.o.a()) {
                            this.c.a("MediationAdapterManager", "Loaded " + strC);
                        }
                        this.e.put(strB, clsA);
                        if (z) {
                            this.f153a.put(a3Var.b(), hVarA);
                        }
                        return hVarA;
                    }
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.b("MediationAdapterManager", "Failed to load " + strC);
                    }
                    this.f.add(strB);
                    return null;
                }
                if (com.applovin.impl.sdk.o.a()) {
                    this.c.a("MediationAdapterManager", "Not attempting to load " + strC + " due to prior errors");
                }
                return null;
            }
        }
        throw new IllegalArgumentException("No adapter spec specified");
    }

    public void a(String str, String str2, q2 q2Var) {
        synchronized (this.g) {
            this.b.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.b.O().b("MediationAdapterManager", "Adding " + str + " to list of disabled adapters.");
            }
            this.h.add(new a(str, str2, q2Var, this.b));
        }
    }

    private h a(a3 a3Var, Class cls, boolean z) {
        try {
            return new h(a3Var, (MediationAdapterBase) cls.getConstructor(AppLovinSdk.class).newInstance(this.b.y0()), z, this.b);
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("MediationAdapterManager", "Failed to load adapter: " + a3Var, th);
            return null;
        }
    }

    private Class a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (MaxAdapter.class.isAssignableFrom(cls)) {
                return cls.asSubclass(MaxAdapter.class);
            }
            com.applovin.impl.sdk.o.h("MediationAdapterManager", str + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
