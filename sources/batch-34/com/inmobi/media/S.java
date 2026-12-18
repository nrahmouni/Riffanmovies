package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.appset.AppSetIdInfo;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class S extends l9 {
    public String A;
    public String B;
    public String C;
    public Map D;
    public final Y y;
    public final r9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(String str, Kc kc, String str2, Y y, r9 r9Var, f5 f5Var, boolean z) {
        super("POST", str, kc, false, f5Var, "application/x-www-form-urlencoded", z);
        wh.p.g(y, "adPlacement");
        this.y = y;
        this.z = r9Var;
        this.A = "json";
        ((l9) this).m = Kb.b();
        HashMap map = ((l9) this).k;
        if (map != null) {
            map.putAll(N3.c());
            String str3 = c1.b;
            if (str3 != null) {
            }
            map.put("client-request-id", y.d());
            if (str2 != null) {
                map.put("u-appcache", str2);
            }
            map.put("sdk-flavor", "row");
        }
    }

    public static JSONObject a(String str) throws JSONException {
        wh.p.g(str, "adType");
        if (wh.p.b(str, "banner")) {
            return b5.c.a();
        }
        if (!wh.p.b("audio", str)) {
            return new JSONObject();
        }
        X4 x4 = X4.c;
        JSONObject jSONObject = new JSONObject();
        long j = ((Q1) x4).a / 1000;
        if (j != 0) {
            jSONObject.put("a-lastAudioPlayedTs", String.valueOf(j));
        }
        int i = ((Q1) x4).b;
        if (i > 0) {
            jSONObject.put("a-audioFreq", String.valueOf(i));
        }
        Context contextD = Kb.d();
        if (contextD != null) {
            ConcurrentHashMap concurrentHashMap = e6.b;
            e6 e6VarA = d6.a(contextD, "audio_pref_file");
            wh.p.g("user_mute_count", com.ironsource.a9.h.W);
            int i2 = e6VarA.a.getInt("user_mute_count", -1);
            if (i2 > 0) {
                jSONObject.put("a-umc", String.valueOf(i2));
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x026f */
    /* JADX WARN: Code duplicated, block: B:86:0x01dd */
    public final void f() {
        SignalsConfig signalsConfig;
        String str;
        SignalsConfig signalsConfig2;
        JSONObject ext;
        boolean z;
        String strValueOf;
        AppSetIdInfo appSetIdInfo;
        String packageName;
        AdConfig adConfig;
        String strE;
        SignalsConfig.PublisherConfig publisherConfig;
        Map map;
        super.f();
        HashMap map2 = ((l9) this).k;
        if (map2 != null) {
            Qc qcA = Pc.a();
            String str2 = qcA.a;
            if (str2 != null) {
            }
            map2.put("is-unifid-service-used", String.valueOf(qcA.b));
            map2.put("format", this.A);
            String str3 = this.B;
            if (str3 != null) {
            }
            map2.putAll(y6.a.b());
            HashMap map3 = new HashMap();
            String str4 = "DENIED";
            if (y6.c() && y6.e()) {
                str4 = "AUTHORISED";
            }
            Locale locale = Locale.ENGLISH;
            wh.p.f(locale, "ENGLISH");
            String lowerCase = str4.toLowerCase(locale);
            wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            map3.put("loc-consent-status", lowerCase);
            map2.putAll(map3);
            map2.putAll(f2.a());
            map2.putAll(f2.b());
            map2.putAll(f2.c());
            r9 r9Var = this.z;
            if (r9Var != null && (map = r9Var.a) != null) {
                map2.putAll(map);
            }
            LinkedHashMap linkedHashMap = K2.a;
            SharedPreferences sharedPreferences = null;
            Config configA = I2.a("signals", ((l9) this).m, null);
            if (configA instanceof SignalsConfig) {
                signalsConfig = (SignalsConfig) configA;
            } else {
                signalsConfig = null;
            }
            int i = 1;
            if (signalsConfig != null && (publisherConfig = signalsConfig.getPublisherConfig()) != null && publisherConfig.getEnableMCO()) {
                aa aaVar = aa.a;
                aaVar.getClass();
                JSONObject jSONObject = (JSONObject) aa.d.getValue(aaVar, aa.b[0]);
                if (jSONObject.length() > 0) {
                    String string = jSONObject.toString();
                    wh.p.f(string, "toString(...)");
                    map2.put(com.ironsource.a9.h.l0, string);
                }
            }
            HashMap map4 = new HashMap();
            map4.putAll(B2.a);
            map2.putAll(map4);
            String str5 = this.C;
            if (str5 != null) {
            }
            if (wh.p.b("others", this.y.j())) {
                str = "M10N_CONTEXT_OTHER";
            } else {
                str = "M10N_CONTEXT_ACTIVITY";
            }
            map2.put("m10n_context", str);
            Map<String, String> mapF = this.y.f();
            if (mapF != null) {
                for (Map.Entry<String, String> entry : mapF.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!map2.containsKey(key)) {
                        map2.put(key, value);
                    }
                }
            }
            Map map5 = this.D;
            if (map5 != null) {
                map2.putAll(map5);
            }
            if (this.y.g() != Long.MIN_VALUE) {
                map2.put("im-plid", String.valueOf(this.y.g()));
            }
            map2.put("int-origin", this.y.h());
            LinkedHashMap linkedHashMap2 = K2.a;
            Config configA2 = I2.a("signals", ((l9) this).m, null);
            if (configA2 instanceof SignalsConfig) {
                signalsConfig2 = (SignalsConfig) configA2;
            } else {
                signalsConfig2 = null;
            }
            if (signalsConfig2 != null) {
                ext = signalsConfig2.getExt();
            } else {
                ext = null;
            }
            if (ext != null && ext.length() > 0) {
                String string2 = ext.toString();
                wh.p.f(string2, "toString(...)");
                map2.put("im-ext", string2);
            }
            String str6 = fa.a;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            String str7 = fa.a;
            if (str7 != null) {
                linkedHashMap3.put("u-nip", str7);
            } else {
                linkedHashMap3 = null;
            }
            if (linkedHashMap3 != null) {
                map2.putAll(linkedHashMap3);
            }
            E3 e3 = E3.a;
            if (e3.y() && (strE = N3.e()) != null) {
                map2.put("d-device-gesture-margins", strE);
            }
            if (s3.a(Kb.d()) != null) {
                Config configA3 = I2.a("ads", ((l9) this).m, null);
                if (configA3 instanceof AdConfig) {
                    adConfig = (AdConfig) configA3;
                } else {
                    adConfig = null;
                }
                if (adConfig != null && adConfig.isCCTEnabled()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            map2.put("cct-enabled", String.valueOf(z));
            ih.h hVar = e0.c;
            if (!((CopyOnWriteArrayList) hVar.getValue()).isEmpty()) {
                String string3 = new JSONArray((Collection) hVar.getValue()).toString();
                wh.p.f(string3, "toString(...)");
                map2.put("u-r-crid", string3);
            }
            String str8 = this.B;
            if (str8 != null && a(str8).length() > 0) {
                String string4 = a(str8).toString();
                wh.p.f(string4, "toString(...)");
                map2.put("audioObject", string4);
            }
            map2.putAll(ca.a());
            if (Kb.d() != null) {
                Context contextD = Kb.d();
                StringBuilder sb = new StringBuilder();
                if (contextD != null) {
                    packageName = contextD.getPackageName();
                } else {
                    packageName = null;
                }
                sb.append(packageName);
                sb.append("_preferences");
                String string5 = sb.toString();
                if (contextD != null) {
                    sharedPreferences = contextD.getSharedPreferences(string5, 0);
                }
                if (sharedPreferences != null && sharedPreferences.contains("IABGPP_HDR_GppString")) {
                    strValueOf = String.valueOf(sharedPreferences.getString("IABGPP_HDR_GppString", RootConfig.DEFAULT_URL));
                } else {
                    strValueOf = RootConfig.DEFAULT_URL;
                }
            } else {
                strValueOf = RootConfig.DEFAULT_URL;
            }
            if (y2.a(strValueOf)) {
                map2.put("gpp", strValueOf);
            }
            Pair pairI = e3.i();
            wh.p.g(map2, "<this>");
            if (pairI != null) {
                map2.put(pairI.getFirst(), pairI.getSecond());
            }
            Pair pairK = e3.k();
            wh.p.g(map2, "<this>");
            if (pairK != null) {
                map2.put(pairK.getFirst(), pairK.getSecond());
            }
            Pair pairC = e3.c();
            wh.p.g(map2, "<this>");
            if (pairC != null) {
                map2.put(pairC.getFirst(), pairC.getSecond());
            }
            Pair pairF = e3.f();
            wh.p.g(map2, "<this>");
            if (pairF != null) {
                map2.put(pairF.getFirst(), pairF.getSecond());
            }
            Pair pairT = e3.t();
            wh.p.g(map2, "<this>");
            if (pairT != null) {
                map2.put(pairT.getFirst(), pairT.getSecond());
            }
            Pair pairD = e3.d();
            wh.p.g(map2, "<this>");
            if (pairD != null) {
                map2.put(pairD.getFirst(), pairD.getSecond());
            }
            Pair pairU = e3.u();
            wh.p.g(map2, "<this>");
            if (pairU != null) {
                map2.put(pairU.getFirst(), pairU.getSecond());
            }
            Pair pairG = e3.g();
            wh.p.g(map2, "<this>");
            if (pairG != null) {
                map2.put(pairG.getFirst(), pairG.getSecond());
            }
            Pair pairH = e3.h();
            wh.p.g(map2, "<this>");
            if (pairH != null) {
                map2.put(pairH.getFirst(), pairH.getSecond());
            }
            Pair pairB = e3.b();
            wh.p.g(map2, "<this>");
            if (pairB != null) {
                map2.put(pairB.getFirst(), pairB.getSecond());
            }
            Pair pairJ = e3.j();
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
                StringBuilder sb2 = new StringBuilder(RootConfig.DEFAULT_URL);
                Context contextD2 = Kb.d();
                if (contextD2 != null) {
                    ConcurrentHashMap concurrentHashMap = e6.b;
                    e6 e6VarA = d6.a(contextD2, "c_data_store");
                    wh.p.g("akv", com.ironsource.a9.h.W);
                    i = e6VarA.a.getInt("akv", 1);
                }
                sb2.append(i);
                map2.put("aKV", sb2.toString());
            }
            JSONObject jSONObjectB = Pb.a.b();
            if (jSONObjectB.length() > 0) {
                String string6 = jSONObjectB.toString();
                wh.p.f(string6, "toString(...)");
                map2.put("sData", string6);
            }
        }
    }
}
