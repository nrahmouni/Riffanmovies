package com.fyber.inneractive.sdk.config.global;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.global.features.s;
import com.fyber.inneractive.sdk.config.global.features.w;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class r {
    public String a = "";
    public final HashMap b;
    public JSONArray c;

    public static r a() {
        int i = com.fyber.inneractive.sdk.config.k.a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.featuresConfig");
        boolean z = false;
        if (!TextUtils.isEmpty(property)) {
            try {
                IAConfigManager.O.z.a = l.a(new JSONObject(property));
                z = true;
            } catch (Exception unused) {
                IAlog.a("failed parsing local features json", new Object[0]);
            }
        }
        r rVar = new r();
        if (z) {
            IAConfigManager iAConfigManager = IAConfigManager.O;
            iAConfigManager.M.a(true, "");
            iAConfigManager.E.a(iAConfigManager.M);
        }
        return rVar;
    }

    public final JSONArray b() {
        JSONArray jSONArray = this.c;
        if (jSONArray == null || jSONArray.length() == 0) {
            JSONArray jSONArrayA = g.a(this.b, false);
            this.c = jSONArrayA;
            IAlog.a("%s: active experiments json set = %s", new Object[]{"SupportedFeaturesProvider", jSONArrayA});
        }
        return this.c;
    }

    public r() {
        HashMap map = new HashMap();
        map.put(w.class, new w());
        map.put(com.fyber.inneractive.sdk.config.global.features.d.class, new com.fyber.inneractive.sdk.config.global.features.d());
        map.put(com.fyber.inneractive.sdk.config.global.features.m.class, new com.fyber.inneractive.sdk.config.global.features.m());
        map.put(com.fyber.inneractive.sdk.config.global.features.f.class, new com.fyber.inneractive.sdk.config.global.features.f());
        map.put(com.fyber.inneractive.sdk.config.global.features.l.class, new com.fyber.inneractive.sdk.config.global.features.l());
        map.put(com.fyber.inneractive.sdk.config.global.features.e.class, new com.fyber.inneractive.sdk.config.global.features.e());
        map.put(s.class, new s());
        map.put(com.fyber.inneractive.sdk.config.global.features.i.class, new com.fyber.inneractive.sdk.config.global.features.i());
        map.put(com.fyber.inneractive.sdk.config.global.features.j.class, new com.fyber.inneractive.sdk.config.global.features.j());
        map.put(com.fyber.inneractive.sdk.config.global.features.r.class, new com.fyber.inneractive.sdk.config.global.features.r());
        map.put(com.fyber.inneractive.sdk.config.global.features.o.class, new com.fyber.inneractive.sdk.config.global.features.o());
        map.put(com.fyber.inneractive.sdk.config.global.features.c.class, new com.fyber.inneractive.sdk.config.global.features.c());
        map.put(com.fyber.inneractive.sdk.config.global.features.n.class, new com.fyber.inneractive.sdk.config.global.features.n());
        map.put(com.fyber.inneractive.sdk.config.global.features.b.class, new com.fyber.inneractive.sdk.config.global.features.b());
        map.put(com.fyber.inneractive.sdk.config.global.features.g.class, new com.fyber.inneractive.sdk.config.global.features.g());
        map.put(com.fyber.inneractive.sdk.config.global.features.k.class, new com.fyber.inneractive.sdk.config.global.features.k());
        this.b = map;
        this.c = null;
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put((Class) entry.getKey(), ((com.fyber.inneractive.sdk.config.global.features.h) entry.getValue()).c());
        }
        this.b = map2;
        IAlog.a("%s: created. Supported features: %s", new Object[]{"SupportedFeaturesProvider", map2});
    }

    public final void a(e eVar) {
        for (com.fyber.inneractive.sdk.config.global.features.h hVar : this.b.values()) {
            hVar.getClass();
            ArrayList arrayList = new ArrayList(hVar.c.values());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                b bVar = (b) arrayList.get(size);
                ArrayList<d> arrayList2 = bVar.d;
                if (arrayList2 != null) {
                    for (d dVar : arrayList2) {
                        if (dVar.a(eVar)) {
                            hVar.c.remove(bVar.a);
                            hVar.d.remove(bVar.a);
                            this.c = null;
                            IAlog.a("%s: Experiment %s filtered! after response %s", new Object[]{"SupportedFeaturesProvider", bVar.a, dVar});
                            break;
                        }
                    }
                }
            }
        }
    }

    public final com.fyber.inneractive.sdk.config.global.features.h a(Class cls) {
        if (this.b.containsKey(cls)) {
            com.fyber.inneractive.sdk.config.global.features.h hVar = (com.fyber.inneractive.sdk.config.global.features.h) this.b.get(cls);
            if (cls.isInstance(hVar)) {
                return hVar;
            }
        }
        try {
            return (com.fyber.inneractive.sdk.config.global.features.h) cls.getConstructor(null).newInstance(null);
        } catch (Exception e) {
            IAlog.a("Couldn't create a feature for %s", e, new Object[]{cls.getName()});
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0142 */
    /* JADX WARN: Code duplicated, block: B:41:0x00fe */
    /* JADX WARN: Code duplicated, block: B:44:0x010a */
    public final void a(boolean z, String str) {
        int i;
        int i2;
        Iterator it;
        n nVar;
        int i3;
        char c;
        k kVar;
        this.a = str;
        a aVar = IAConfigManager.O.z;
        aVar.b = this;
        for (com.fyber.inneractive.sdk.config.global.features.h hVar : this.b.values()) {
            boolean z2 = hVar instanceof com.fyber.inneractive.sdk.config.global.features.p;
            if ((z2 && z) || (!z2 && !z)) {
                l lVar = aVar.a;
                if (hVar != null && lVar != null) {
                    q qVar = (q) lVar.a.get(hVar.b);
                    int i4 = 2;
                    int i5 = 1;
                    if (qVar != null) {
                        hVar.a = qVar.a;
                        IAlog.a("%s: Feature before variant merge: %s", new Object[]{"a", hVar});
                        HashMap map = qVar.c;
                        Iterator it2 = map.keySet().iterator();
                        while (it2.hasNext()) {
                            b bVar = (b) map.get((String) it2.next());
                            if (bVar != null) {
                                int iNextInt = new Random().nextInt(100) + i5;
                                if (bVar.b < iNextInt) {
                                    String str2 = bVar.a;
                                    Integer numValueOf = Integer.valueOf(iNextInt);
                                    Integer numValueOf2 = Integer.valueOf(bVar.b);
                                    Object[] objArr = new Object[4];
                                    objArr[0] = "a";
                                    objArr[i5] = str2;
                                    objArr[i4] = numValueOf;
                                    objArr[3] = numValueOf2;
                                    IAlog.a("%s: Experiment '%s' filtered! rand: %d, with perc: %d", objArr);
                                    i = i5;
                                    i2 = i;
                                } else {
                                    ArrayList arrayList = bVar.d;
                                    if (arrayList != null) {
                                        Iterator it3 = arrayList.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                d dVar = (d) it3.next();
                                                try {
                                                    Long lValueOf = Long.valueOf(IAConfigManager.O.d);
                                                    e eVar = new e();
                                                    eVar.b = lValueOf;
                                                    eVar.c = com.fyber.inneractive.sdk.serverapi.b.a(aVar.b.a);
                                                    if (dVar.a(eVar)) {
                                                        try {
                                                            IAlog.a("%s: Experiment '%s' filtered! with %s", new Object[]{"a", bVar.a, dVar});
                                                        } catch (NumberFormatException unused) {
                                                            i3 = 1;
                                                            Object[] objArr2 = new Object[i3];
                                                            objArr2[0] = "a";
                                                            IAlog.a("%s: invalid publisherId", objArr2);
                                                            i5 = 1;
                                                        }
                                                    }
                                                } catch (NumberFormatException unused2) {
                                                    i3 = i5;
                                                }
                                                Object[] objArr3 = new Object[i3];
                                                objArr3[0] = "a";
                                                IAlog.a("%s: invalid publisherId", objArr3);
                                                i5 = 1;
                                            } else {
                                                if (hVar instanceof w) {
                                                    it = bVar.c.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            k kVar2 = (k) it.next();
                                                            nVar = kVar2.a;
                                                            if (nVar == null && nVar.b() != null && kVar2.a.b().containsKey("use_fmp_cache_mechanism")) {
                                                                v vVar = (v) IAConfigManager.O.J.get(com.fyber.inneractive.sdk.util.w.Video);
                                                                if (!(vVar != null ? vVar.a() : false)) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                i = 1;
                                                IAlog.a("%s: Experiment '%s' NOT filtered! rand: %d, with perc: %d", new Object[]{"a", bVar.a, Integer.valueOf(iNextInt), Integer.valueOf(bVar.b)});
                                                i2 = 0;
                                            }
                                            i = 1;
                                            i2 = 1;
                                        }
                                    } else {
                                        if (hVar instanceof w) {
                                            it = bVar.c.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    k kVar3 = (k) it.next();
                                                    nVar = kVar3.a;
                                                    if (nVar == null) {
                                                    }
                                                }
                                            }
                                        }
                                        i = 1;
                                        IAlog.a("%s: Experiment '%s' NOT filtered! rand: %d, with perc: %d", new Object[]{"a", bVar.a, Integer.valueOf(iNextInt), Integer.valueOf(bVar.b)});
                                        i2 = 0;
                                    }
                                }
                                if (i2 == 0) {
                                    ArrayList arrayList2 = bVar.c;
                                    int iNextInt2 = new Random().nextInt(100) + i;
                                    String str3 = bVar.a;
                                    Integer numValueOf3 = Integer.valueOf(iNextInt2);
                                    Object[] objArr4 = new Object[3];
                                    objArr4[0] = "a";
                                    objArr4[i] = str3;
                                    int i6 = 2;
                                    objArr4[2] = numValueOf3;
                                    IAlog.a("%s: selectVariant for experiment '%s' generated random number: %d", objArr4);
                                    Iterator it4 = arrayList2.iterator();
                                    int i7 = 0;
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            c = 1;
                                            kVar = null;
                                            break;
                                        }
                                        kVar = (k) it4.next();
                                        i7 += kVar.c;
                                        Object[] objArr5 = new Object[i6];
                                        objArr5[0] = "a";
                                        c = 1;
                                        objArr5[1] = kVar;
                                        IAlog.a("%s: selectVariant variant found: %s", objArr5);
                                        if (i7 >= iNextInt2) {
                                            break;
                                        }
                                        String str4 = kVar.b;
                                        Object[] objArr6 = new Object[i6];
                                        objArr6[0] = "a";
                                        objArr6[1] = str4;
                                        IAlog.a("%s: selectVariant variant '%s' percentage outside selected range", objArr6);
                                        i6 = 2;
                                    }
                                    if (kVar != null) {
                                        String str5 = bVar.a;
                                        Object[] objArr7 = new Object[3];
                                        objArr7[0] = "a";
                                        objArr7[c] = str5;
                                        objArr7[2] = kVar;
                                        IAlog.a("%s: experiment '%s' variant selected! %s", objArr7);
                                    } else {
                                        String str6 = bVar.a;
                                        Object[] objArr8 = new Object[2];
                                        objArr8[0] = "a";
                                        objArr8[c] = str6;
                                        IAlog.a("%s: experiment '%s' no variant was selected! using control group", objArr8);
                                    }
                                    hVar.c.put(bVar.a, bVar);
                                    if (kVar != null) {
                                        hVar.d.put(bVar.a, kVar);
                                    }
                                    i4 = 2;
                                    i5 = 1;
                                } else {
                                    i5 = i;
                                    i4 = 2;
                                }
                            }
                        }
                    }
                    Object[] objArr9 = new Object[i4];
                    objArr9[0] = "a";
                    objArr9[1] = hVar;
                    IAlog.a("%s: Feature after variant merge: %s", objArr9);
                }
            }
        }
    }
}
