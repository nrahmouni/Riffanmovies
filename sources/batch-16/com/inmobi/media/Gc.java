package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.android.gms.appset.AppSetIdInfo;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Gc extends l9 {
    public final String A;
    public String B;
    public Map C;
    public final RootConfig y;
    public final AdConfig z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gc(Kc kc, g5 g5Var, RootConfig rootConfig, AdConfig adConfig) {
        super("POST", null, kc, false, g5Var, "application/x-www-form-urlencoded", 64);
        wh.p.g(kc, "uidMap");
        wh.p.g(rootConfig, "rootConfig");
        wh.p.g(adConfig, "adConfig");
        this.y = rootConfig;
        this.z = adConfig;
        this.A = Gc.class.getSimpleName();
        ((l9) this).m = Kb.b();
        ((l9) this).t = true;
        ((l9) this).u = true;
        ((l9) this).o = Kb.o();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020a */
    /* JADX WARN: Code duplicated, block: B:104:0x020f */
    /* JADX WARN: Code duplicated, block: B:106:0x0226 */
    /* JADX WARN: Code duplicated, block: B:109:0x0238 */
    /* JADX WARN: Code duplicated, block: B:111:0x0243 */
    /* JADX WARN: Code duplicated, block: B:112:0x0245 */
    /* JADX WARN: Code duplicated, block: B:114:0x0258 */
    /* JADX WARN: Code duplicated, block: B:116:0x0270 */
    /* JADX WARN: Code duplicated, block: B:119:0x0285 */
    /* JADX WARN: Code duplicated, block: B:122:0x02a8 */
    /* JADX WARN: Code duplicated, block: B:125:0x02c1 */
    /* JADX WARN: Code duplicated, block: B:128:0x02d5 */
    /* JADX WARN: Code duplicated, block: B:131:0x02e9 */
    /* JADX WARN: Code duplicated, block: B:134:0x02fd */
    /* JADX WARN: Code duplicated, block: B:137:0x0311 */
    /* JADX WARN: Code duplicated, block: B:140:0x0325 */
    /* JADX WARN: Code duplicated, block: B:143:0x0339 */
    /* JADX WARN: Code duplicated, block: B:146:0x034d */
    /* JADX WARN: Code duplicated, block: B:149:0x0361 */
    /* JADX WARN: Code duplicated, block: B:152:0x0375 */
    /* JADX WARN: Code duplicated, block: B:155:0x0389 */
    /* JADX WARN: Code duplicated, block: B:164:0x03d2 */
    /* JADX WARN: Code duplicated, block: B:166:0x03ed */
    /* JADX WARN: Code duplicated, block: B:167:0x0401 */
    /* JADX WARN: Code duplicated, block: B:171:0x041a */
    /* JADX WARN: Code duplicated, block: B:173:0x041d */
    /* JADX WARN: Code duplicated, block: B:176:0x0106 */
    /* JADX WARN: Code duplicated, block: B:178:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:181:? */
    /* JADX WARN: Code duplicated, block: B:27:0x0080 */
    /* JADX WARN: Code duplicated, block: B:30:0x0090 */
    /* JADX WARN: Code duplicated, block: B:33:0x00cf */
    /* JADX WARN: Code duplicated, block: B:36:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:39:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:44:0x0120 */
    /* JADX WARN: Code duplicated, block: B:45:0x0123 */
    /* JADX WARN: Code duplicated, block: B:47:0x0126 */
    /* JADX WARN: Code duplicated, block: B:48:0x012b */
    /* JADX WARN: Code duplicated, block: B:54:0x0137 */
    /* JADX WARN: Code duplicated, block: B:56:0x013a */
    /* JADX WARN: Code duplicated, block: B:59:0x014e */
    /* JADX WARN: Code duplicated, block: B:60:0x0154 */
    /* JADX WARN: Code duplicated, block: B:62:0x0157 */
    /* JADX WARN: Code duplicated, block: B:73:0x0182 */
    /* JADX WARN: Code duplicated, block: B:76:0x019b */
    /* JADX WARN: Code duplicated, block: B:78:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:79:0x01ab */
    /* JADX WARN: Code duplicated, block: B:82:0x01ba */
    /* JADX WARN: Code duplicated, block: B:83:0x01bf */
    /* JADX WARN: Code duplicated, block: B:88:0x01d3 */
    /* JADX WARN: Code duplicated, block: B:91:0x01da */
    /* JADX WARN: Code duplicated, block: B:94:0x01f7 */
    public final void f() {
        boolean zBooleanValue;
        String str;
        String str2;
        String str3;
        Map map;
        Config configA;
        SignalsConfig signalsConfig;
        JSONObject ext;
        boolean z;
        LinkedHashMap linkedHashMap;
        String str4;
        boolean z2;
        String strValueOf;
        Config configA2;
        boolean z3;
        Context contextD;
        Map mapH;
        ih.h hVar;
        JSONObject jSONObjectA;
        Pair pairI;
        Pair pairK;
        Pair pairC;
        Pair pairF;
        Pair pairT;
        Pair pairD;
        Pair pairU;
        Pair pairG;
        Pair pairH;
        Pair pairB;
        Pair pairJ;
        JSONObject jSONObjectB;
        Context contextD2;
        int i;
        AppSetIdInfo appSetIdInfo;
        t9 t9Var;
        f5 f5Var;
        r9 r9Var;
        JSONObject jSONObject;
        SignalsConfig.PublisherConfig publisherConfig;
        Context contextD3;
        String packageName;
        String string;
        SharedPreferences sharedPreferences;
        String strE;
        super.f();
        HashMap map2 = ((l9) this).k;
        if (map2 != null) {
            Boolean bool = ca.b;
            boolean z4 = false;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Context contextD4 = Kb.d();
                if (contextD4 != null) {
                    ConcurrentHashMap concurrentHashMap = e6.b;
                    e6 e6VarA = d6.a(contextD4, "user_info_store");
                    wh.p.g("user_age_restricted", "key");
                    ca.b = Boolean.valueOf(e6VarA.a.getBoolean("user_age_restricted", false));
                }
                Boolean bool2 = ca.b;
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
            }
            SignalsConfig signalsConfig2 = null;
            if (zBooleanValue) {
                wh.p.f(this.A, "TAG");
            } else {
                if (!jh.b0.L(this.y.getIpAddrTPSupport(), Lb.d())) {
                    wh.p.f(this.A, "TAG");
                    Objects.toString(this.y.getIpAddrTPSupport());
                    Lb.d();
                } else {
                    wh.p.d(n5.c);
                    str = n5.b;
                    if (str == null || str.length() == 0) {
                        wh.p.f(this.A, "TAG");
                    }
                }
                if (str != null) {
                }
                Qc qcA = Pc.a();
                str2 = qcA.a;
                if (str2 != null) {
                }
                map2.put("is-unifid-service-used", String.valueOf(qcA.b));
                map2.putAll(y6.a.b());
                map2.putAll(G4.a());
                map2.put("d-media-volume", String.valueOf(E3.a.a(Kb.d(), ((l9) this).o)));
                a(map2);
                str3 = this.B;
                if (str3 != null) {
                }
                HashMap map3 = new HashMap();
                map3.putAll(B2.a);
                map2.putAll(map3);
                map = this.C;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (!map2.containsKey(entry.getKey())) {
                            map2.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
                LinkedHashMap linkedHashMap2 = K2.a;
                configA = I2.a("signals", ((l9) this).m, null);
                if (configA instanceof SignalsConfig) {
                    signalsConfig = (SignalsConfig) configA;
                } else {
                    signalsConfig = null;
                }
                if (signalsConfig != null) {
                    ext = signalsConfig.getExt();
                } else {
                    ext = null;
                }
                if (ext == null && ext.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    map2.put("im-ext", String.valueOf(ext));
                }
                String str5 = fa.a;
                linkedHashMap = new LinkedHashMap();
                str4 = fa.a;
                if (str4 != null) {
                    linkedHashMap.put("u-nip", str4);
                } else {
                    linkedHashMap = null;
                }
                if (linkedHashMap != null) {
                    map2.putAll(linkedHashMap);
                }
                if (Build.VERSION.SDK_INT >= 29 && (strE = N3.e()) != null) {
                }
                if (!this.z.isCCTEnabled() && s3.a(Kb.d()) != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                map2.put("cct-enabled", String.valueOf(z2));
                map2.putAll(ca.a());
                if (Kb.d() != null) {
                    strValueOf = "";
                } else {
                    contextD3 = Kb.d();
                    StringBuilder sb = new StringBuilder();
                    if (contextD3 != null) {
                        packageName = contextD3.getPackageName();
                    } else {
                        packageName = null;
                    }
                    sb.append(packageName);
                    sb.append("_preferences");
                    string = sb.toString();
                    if (contextD3 != null) {
                        sharedPreferences = contextD3.getSharedPreferences(string, 0);
                    } else {
                        sharedPreferences = null;
                    }
                    if (sharedPreferences != null || !sharedPreferences.contains("IABGPP_HDR_GppString")) {
                        strValueOf = "";
                    } else {
                        strValueOf = String.valueOf(sharedPreferences.getString("IABGPP_HDR_GppString", ""));
                    }
                }
                if (y2.a(strValueOf)) {
                    map2.put("gpp", strValueOf);
                }
                map2.putAll(N3.c());
                map2.putAll(f2.a());
                configA2 = I2.a("signals", ((l9) this).m, null);
                if (configA2 instanceof SignalsConfig) {
                    signalsConfig2 = (SignalsConfig) configA2;
                }
                if (signalsConfig2 == null && (publisherConfig = signalsConfig2.getPublisherConfig()) != null && publisherConfig.getEnableAB()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    aa aaVar = aa.a;
                    aaVar.getClass();
                    jSONObject = (JSONObject) aa.d.getValue(aaVar, aa.b[0]);
                    if (jSONObject.length() > 0) {
                        String string2 = jSONObject.toString();
                        wh.p.f(string2, "toString(...)");
                        map2.put("extData", string2);
                    }
                }
                contextD = Kb.d();
                if (contextD != null) {
                    f5Var = ((l9) this).e;
                    t9Var = new t9(contextD, f5Var);
                    if (!t9Var.d) {
                        if (f5Var != null) {
                            ((g5) f5Var).a("NovatiqDataHandler", "Novatiq disabled. skip");
                        }
                        r9Var = new r9(kotlin.collections.a.h());
                    } else {
                        r9Var = new r9(kotlin.collections.a.j(new Pair[]{ih.i.a("n-h-id", t9Var.c)}));
                    }
                    mapH = r9Var.a;
                } else {
                    mapH = kotlin.collections.a.h();
                }
                map2.putAll(mapH);
                hVar = e0.c;
                if (!((CopyOnWriteArrayList) hVar.getValue()).isEmpty()) {
                    String string3 = new JSONArray((Collection) hVar.getValue()).toString();
                    wh.p.f(string3, "toString(...)");
                    map2.put("u-r-crid", string3);
                }
                jSONObjectA = b5.c.a();
                if (jSONObjectA.length() > 0) {
                    String string4 = jSONObjectA.toString();
                    wh.p.f(string4, "toString(...)");
                    map2.put("audioObject", string4);
                }
                E3 e3 = E3.a;
                pairI = e3.i();
                wh.p.g(map2, "<this>");
                if (pairI != null) {
                    map2.put(pairI.getFirst(), pairI.getSecond());
                }
                pairK = e3.k();
                wh.p.g(map2, "<this>");
                if (pairK != null) {
                    map2.put(pairK.getFirst(), pairK.getSecond());
                }
                pairC = e3.c();
                wh.p.g(map2, "<this>");
                if (pairC != null) {
                    map2.put(pairC.getFirst(), pairC.getSecond());
                }
                pairF = e3.f();
                wh.p.g(map2, "<this>");
                if (pairF != null) {
                    map2.put(pairF.getFirst(), pairF.getSecond());
                }
                pairT = e3.t();
                wh.p.g(map2, "<this>");
                if (pairT != null) {
                    map2.put(pairT.getFirst(), pairT.getSecond());
                }
                pairD = e3.d();
                wh.p.g(map2, "<this>");
                if (pairD != null) {
                    map2.put(pairD.getFirst(), pairD.getSecond());
                }
                pairU = e3.u();
                wh.p.g(map2, "<this>");
                if (pairU != null) {
                    map2.put(pairU.getFirst(), pairU.getSecond());
                }
                pairG = e3.g();
                wh.p.g(map2, "<this>");
                if (pairG != null) {
                    map2.put(pairG.getFirst(), pairG.getSecond());
                }
                pairH = e3.h();
                wh.p.g(map2, "<this>");
                if (pairH != null) {
                    map2.put(pairH.getFirst(), pairH.getSecond());
                }
                pairB = e3.b();
                wh.p.g(map2, "<this>");
                if (pairB != null) {
                    map2.put(pairB.getFirst(), pairB.getSecond());
                }
                pairJ = e3.j();
                wh.p.g(map2, "<this>");
                if (pairJ != null) {
                    map2.put(pairJ.getFirst(), pairJ.getSecond());
                }
                AppSetIdInfo appSetIdInfo2 = e1.a;
                wh.p.g(map2, "mutableMap");
                if (e1.a() && (appSetIdInfo = e1.a) != null) {
                    String id = appSetIdInfo.getId();
                    wh.p.f(id, "getId(...)");
                    map2.put("d-app-set-id", id);
                }
                if (c3.d()) {
                    map2.put("ik", c3.g);
                    map2.put("c_data", c3.c());
                    StringBuilder sb2 = new StringBuilder("");
                    contextD2 = Kb.d();
                    if (contextD2 != null) {
                        ConcurrentHashMap concurrentHashMap2 = e6.b;
                        e6 e6VarA2 = d6.a(contextD2, "c_data_store");
                        wh.p.g("akv", "key");
                        i = e6VarA2.a.getInt("akv", 1);
                    } else {
                        i = 1;
                    }
                    sb2.append(i);
                    map2.put("aKV", sb2.toString());
                }
                jSONObjectB = Pb.a.b();
                if (jSONObjectB.length() > 0) {
                    z4 = true;
                }
                if (z4) {
                    String string5 = jSONObjectB.toString();
                    wh.p.f(string5, "toString(...)");
                    map2.put("sData", string5);
                }
            }
            str = null;
            if (str != null) {
            }
            Qc qcA2 = Pc.a();
            str2 = qcA2.a;
            if (str2 != null) {
            }
            map2.put("is-unifid-service-used", String.valueOf(qcA2.b));
            map2.putAll(y6.a.b());
            map2.putAll(G4.a());
            map2.put("d-media-volume", String.valueOf(E3.a.a(Kb.d(), ((l9) this).o)));
            a(map2);
            str3 = this.B;
            if (str3 != null) {
            }
            HashMap map4 = new HashMap();
            map4.putAll(B2.a);
            map2.putAll(map4);
            map = this.C;
            if (map != null) {
                while (r1.hasNext()) {
                    if (!map2.containsKey(entry.getKey())) {
                        map2.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            LinkedHashMap linkedHashMap3 = K2.a;
            configA = I2.a("signals", ((l9) this).m, null);
            if (configA instanceof SignalsConfig) {
                signalsConfig = (SignalsConfig) configA;
            } else {
                signalsConfig = null;
            }
            if (signalsConfig != null) {
                ext = signalsConfig.getExt();
            } else {
                ext = null;
            }
            if (ext == null) {
                z = false;
            } else {
                z = false;
            }
            if (z) {
                map2.put("im-ext", String.valueOf(ext));
            }
            String str6 = fa.a;
            linkedHashMap = new LinkedHashMap();
            str4 = fa.a;
            if (str4 != null) {
                linkedHashMap.put("u-nip", str4);
            } else {
                linkedHashMap = null;
            }
            if (linkedHashMap != null) {
                map2.putAll(linkedHashMap);
            }
            if (Build.VERSION.SDK_INT >= 29) {
            }
            if (!this.z.isCCTEnabled()) {
                z2 = false;
            } else {
                z2 = false;
            }
            map2.put("cct-enabled", String.valueOf(z2));
            map2.putAll(ca.a());
            if (Kb.d() != null) {
                strValueOf = "";
            } else {
                contextD3 = Kb.d();
                StringBuilder sb3 = new StringBuilder();
                if (contextD3 != null) {
                    packageName = contextD3.getPackageName();
                } else {
                    packageName = null;
                }
                sb3.append(packageName);
                sb3.append("_preferences");
                string = sb3.toString();
                if (contextD3 != null) {
                    sharedPreferences = contextD3.getSharedPreferences(string, 0);
                } else {
                    sharedPreferences = null;
                }
                if (sharedPreferences != null) {
                    strValueOf = "";
                } else {
                    strValueOf = "";
                }
            }
            if (y2.a(strValueOf)) {
                map2.put("gpp", strValueOf);
            }
            map2.putAll(N3.c());
            map2.putAll(f2.a());
            configA2 = I2.a("signals", ((l9) this).m, null);
            if (configA2 instanceof SignalsConfig) {
                signalsConfig2 = (SignalsConfig) configA2;
            }
            if (signalsConfig2 == null) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (z3) {
                aa aaVar2 = aa.a;
                aaVar2.getClass();
                jSONObject = (JSONObject) aa.d.getValue(aaVar2, aa.b[0]);
                if (jSONObject.length() > 0) {
                    String string6 = jSONObject.toString();
                    wh.p.f(string6, "toString(...)");
                    map2.put("extData", string6);
                }
            }
            contextD = Kb.d();
            if (contextD != null) {
                f5Var = ((l9) this).e;
                t9Var = new t9(contextD, f5Var);
                if (!t9Var.d) {
                    if (f5Var != null) {
                        ((g5) f5Var).a("NovatiqDataHandler", "Novatiq disabled. skip");
                    }
                    r9Var = new r9(kotlin.collections.a.h());
                } else {
                    r9Var = new r9(kotlin.collections.a.j(new Pair[]{ih.i.a("n-h-id", t9Var.c)}));
                }
                mapH = r9Var.a;
            } else {
                mapH = kotlin.collections.a.h();
            }
            map2.putAll(mapH);
            hVar = e0.c;
            if (!((CopyOnWriteArrayList) hVar.getValue()).isEmpty()) {
                String string7 = new JSONArray((Collection) hVar.getValue()).toString();
                wh.p.f(string7, "toString(...)");
                map2.put("u-r-crid", string7);
            }
            jSONObjectA = b5.c.a();
            if (jSONObjectA.length() > 0) {
                String string8 = jSONObjectA.toString();
                wh.p.f(string8, "toString(...)");
                map2.put("audioObject", string8);
            }
            E3 e4 = E3.a;
            pairI = e4.i();
            wh.p.g(map2, "<this>");
            if (pairI != null) {
                map2.put(pairI.getFirst(), pairI.getSecond());
            }
            pairK = e4.k();
            wh.p.g(map2, "<this>");
            if (pairK != null) {
                map2.put(pairK.getFirst(), pairK.getSecond());
            }
            pairC = e4.c();
            wh.p.g(map2, "<this>");
            if (pairC != null) {
                map2.put(pairC.getFirst(), pairC.getSecond());
            }
            pairF = e4.f();
            wh.p.g(map2, "<this>");
            if (pairF != null) {
                map2.put(pairF.getFirst(), pairF.getSecond());
            }
            pairT = e4.t();
            wh.p.g(map2, "<this>");
            if (pairT != null) {
                map2.put(pairT.getFirst(), pairT.getSecond());
            }
            pairD = e4.d();
            wh.p.g(map2, "<this>");
            if (pairD != null) {
                map2.put(pairD.getFirst(), pairD.getSecond());
            }
            pairU = e4.u();
            wh.p.g(map2, "<this>");
            if (pairU != null) {
                map2.put(pairU.getFirst(), pairU.getSecond());
            }
            pairG = e4.g();
            wh.p.g(map2, "<this>");
            if (pairG != null) {
                map2.put(pairG.getFirst(), pairG.getSecond());
            }
            pairH = e4.h();
            wh.p.g(map2, "<this>");
            if (pairH != null) {
                map2.put(pairH.getFirst(), pairH.getSecond());
            }
            pairB = e4.b();
            wh.p.g(map2, "<this>");
            if (pairB != null) {
                map2.put(pairB.getFirst(), pairB.getSecond());
            }
            pairJ = e4.j();
            wh.p.g(map2, "<this>");
            if (pairJ != null) {
                map2.put(pairJ.getFirst(), pairJ.getSecond());
            }
            AppSetIdInfo appSetIdInfo3 = e1.a;
            wh.p.g(map2, "mutableMap");
            if (e1.a()) {
                String id2 = appSetIdInfo.getId();
                wh.p.f(id2, "getId(...)");
                map2.put("d-app-set-id", id2);
            }
            if (c3.d()) {
                map2.put("ik", c3.g);
                map2.put("c_data", c3.c());
                StringBuilder sb4 = new StringBuilder("");
                contextD2 = Kb.d();
                if (contextD2 != null) {
                    ConcurrentHashMap concurrentHashMap3 = e6.b;
                    e6 e6VarA3 = d6.a(contextD2, "c_data_store");
                    wh.p.g("akv", "key");
                    i = e6VarA3.a.getInt("akv", 1);
                } else {
                    i = 1;
                }
                sb4.append(i);
                map2.put("aKV", sb4.toString());
            }
            jSONObjectB = Pb.a.b();
            if (jSONObjectB.length() > 0) {
                z4 = true;
            }
            if (z4) {
                String string9 = jSONObjectB.toString();
                wh.p.f(string9, "toString(...)");
                map2.put("sData", string9);
            }
        }
    }
}
