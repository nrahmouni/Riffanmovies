package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.impl.a2;
import com.applovin.impl.a3;
import com.applovin.impl.g1;
import com.applovin.impl.g3;
import com.applovin.impl.g4;
import com.applovin.impl.n4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w5;
import com.applovin.impl.y1;
import com.applovin.impl.y4;
import com.applovin.mediation.adapter.MaxAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f152a;
    private final com.applovin.impl.sdk.o b;
    private final AtomicBoolean c = new AtomicBoolean();
    private final Set d = new HashSet();
    private final Object e = new Object();
    private final JSONArray f = new JSONArray();
    private final LinkedHashMap g = new LinkedHashMap();
    private final Object h = new Object();
    private final Map i = new HashMap();
    private final Map j = new HashMap();
    private final Object k = new Object();
    private List l;

    public void a(Activity activity) {
        if (this.c.compareAndSet(false, true)) {
            String str = (String) this.f152a.a(n4.E);
            if (StringUtils.isValidString(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    List<a3> listA = a(JsonUtils.getJSONArray(jSONObject, this.f152a.s0().c() ? "test_mode_auto_init_adapters" : "auto_init_adapters", new JSONArray()), jSONObject);
                    this.l = listA;
                    for (a3 a3Var : listA) {
                        this.i.put(a3Var.b(), a3Var);
                    }
                    long j = StringUtils.parseLong(this.f152a.n0().getExtraParameters().get("adapter_initialization_delay_ms"), -1L);
                    y4 y4Var = new y4(listA, activity, this.f152a);
                    if (j > 0) {
                        this.f152a.q0().a(y4Var, r5.b.c, j);
                    } else {
                        this.f152a.q0().a(y4Var);
                    }
                } catch (JSONException e) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.b.a("MediationAdapterInitializationManager", "Failed to parse auto-init adapters JSON", e);
                    }
                    g1.a(e);
                }
            }
        }
    }

    public JSONArray b() {
        JSONArray jSONArrayShallowCopy;
        synchronized (this.h) {
            jSONArrayShallowCopy = JsonUtils.shallowCopy(this.f);
        }
        return jSONArrayShallowCopy;
    }

    public boolean c() {
        return this.c.get();
    }

    private void c(a3 a3Var) {
        String strB = a3Var.b();
        synchronized (this.e) {
            if (this.d.contains(strB)) {
                return;
            }
            this.d.add(strB);
            this.f152a.P().d(y1.N, a2.a(a3Var));
        }
    }

    public f(com.applovin.impl.sdk.k kVar) {
        this.f152a = kVar;
        this.b = kVar.O();
    }

    public boolean b(a3 a3Var) {
        boolean zContainsKey;
        synchronized (this.h) {
            zContainsKey = this.g.containsKey(a3Var.b());
        }
        return zContainsKey;
    }

    public g4 a(a3 a3Var, Activity activity) {
        a3 a3VarA = a(a3Var);
        if (a3VarA == null) {
            return g4.a("AdapterInitialization:" + a3Var.c(), MaxAdapter.InitializationStatus.DOES_NOT_APPLY);
        }
        String strB = a3Var.b();
        synchronized (this.k) {
            g4 g4Var = (g4) this.j.get(strB);
            if (g4Var != null && (!g4Var.d() || !a3VarA.q())) {
                return g4Var;
            }
            final g4 g4Var2 = new g4("AdapterInitialization:" + a3Var.c());
            this.j.put(strB, g4Var2);
            h hVarA = this.f152a.T().a(a3VarA);
            if (hVarA == null) {
                g4Var2.a("Adapter implementation not found");
                return g4Var2;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.b.d("MediationAdapterInitializationManager", "Initializing adapter " + a3VarA);
            }
            c(a3VarA);
            hVarA.a(MaxAdapterParametersImpl.a(a3VarA), activity, new MaxAdapter.OnCompletionListener() { // from class: com.applovin.impl.mediation.v
                public final void onCompletion(MaxAdapter.InitializationStatus initializationStatus, String str) {
                    f.a(g4Var2, initializationStatus, str);
                }
            });
            w5.a(a3VarA.m(), g4Var2, "The adapter (" + a3Var.c() + ") timed out initializing", "MediationAdapterInitializationManager", this.f152a);
            return g4Var2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(g4 g4Var, MaxAdapter.InitializationStatus initializationStatus, String str) {
        if (initializationStatus != null && initializationStatus != MaxAdapter.InitializationStatus.INITIALIZING) {
            if (initializationStatus == MaxAdapter.InitializationStatus.INITIALIZED_FAILURE) {
                g4Var.a(str);
                return;
            } else {
                g4Var.b(initializationStatus);
                return;
            }
        }
        g1.a("Adapters should never report a null or INITIALIZING status.", new Object[0]);
        g4Var.a("Adapter reported INITIALIZING");
    }

    private a3 a(a3 a3Var) {
        List<a3> list;
        if (((Boolean) this.f152a.a(g3.O7)).booleanValue()) {
            a3 a3Var2 = (a3) this.i.get(a3Var.b());
            return a3Var2 != null ? a3Var2 : a3Var;
        }
        if (!this.f152a.s0().c() || (list = this.l) == null) {
            return a3Var;
        }
        for (a3 a3Var3 : list) {
            if (a3Var3.b().equals(a3Var.b())) {
                return a3Var3;
            }
        }
        return null;
    }

    public Integer a(String str) {
        Integer num;
        synchronized (this.h) {
            num = (Integer) this.g.get(str);
        }
        return num;
    }

    public Set a() {
        HashSet hashSet;
        synchronized (this.h) {
            hashSet = new HashSet(this.g.keySet());
        }
        return hashSet;
    }

    public void a(a3 a3Var, long j, MaxAdapter.InitializationStatus initializationStatus, String str) {
        boolean z;
        if (initializationStatus == null || initializationStatus == MaxAdapter.InitializationStatus.INITIALIZING) {
            return;
        }
        synchronized (this.h) {
            z = !b(a3Var);
            if (z) {
                this.g.put(a3Var.b(), Integer.valueOf(initializationStatus.getCode()));
                JSONObject jSONObject = new JSONObject();
                JsonUtils.putString(jSONObject, "class", a3Var.b());
                JsonUtils.putString(jSONObject, "init_status", String.valueOf(initializationStatus.getCode()));
                JsonUtils.putLong(jSONObject, "init_time_ms", j);
                JsonUtils.putString(jSONObject, "error_message", JSONObject.quote(str));
                this.f.put(jSONObject);
            }
        }
        if (z) {
            this.f152a.a(a3Var);
            this.f152a.X().processAdapterInitializationPostback(a3Var, j, initializationStatus, str);
            this.f152a.u().a(initializationStatus, a3Var.b());
        }
    }

    private List a(JSONArray jSONArray, JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(new a3(Collections.EMPTY_MAP, JsonUtils.getJSONObject(jSONArray, i, null), jSONObject, this.f152a));
        }
        return arrayList;
    }

    public void a(MaxAdapter.InitializationStatus initializationStatus) {
        synchronized (this.h) {
            this.g.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", Integer.valueOf(initializationStatus.getCode()));
        }
        this.f152a.u().a(initializationStatus, "com.applovin.mediation.adapters.AppLovinMediationAdapter");
    }
}
