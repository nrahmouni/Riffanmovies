package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import com.ironsource.qs;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class W2 {
    public static final /* synthetic */ int e = 0;
    public final m9 a;
    public final TreeMap b;
    public final LinkedHashMap c;
    public final N2 d;

    public W2(Q2 q2, m9 m9Var) {
        wh.p.g(q2, "networkRequest");
        wh.p.g(m9Var, "mNetworkResponse");
        this.a = m9Var;
        TreeMap treeMap = new TreeMap(q2.y);
        this.b = treeMap;
        this.c = new LinkedHashMap();
        i9 i9Var = m9Var.c;
        ih.s sVar = null;
        if (i9Var != null) {
            for (Map.Entry entry : treeMap.entrySet()) {
                Object value = entry.getValue();
                wh.p.f(value, "<get-value>(...)");
                S2 s2 = new S2(null, (Config) value);
                s2.c = new N2((byte) 0, "Network error in fetching config.");
                LinkedHashMap linkedHashMap = this.c;
                Object key = entry.getKey();
                wh.p.f(key, "<get-key>(...)");
                linkedHashMap.put(key, s2);
            }
            this.d = new N2((byte) 0, i9Var.b);
            wh.p.f("W2", "TAG");
            Pair pairA = R2.a(this.b);
            Map mapM = kotlin.collections.a.m(new Pair[]{ih.i.a("errorCode", Integer.valueOf(i9Var.a.a)), ih.i.a(qs.g2, (List) pairA.component1()), ih.i.a("lts", (List) pairA.component2()), ih.i.a("networkType", E3.q())});
            ic icVar = ic.a;
            ic.b("InvalidConfig", mapM, mc.a);
            sVar = ih.s.a;
        }
        if (sVar == null) {
            try {
                JSONObject jSONObject = new JSONObject(this.a.a());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    Config config = (Config) this.b.get(next);
                    if (config != null) {
                        wh.p.d(config);
                        S2 s3 = new S2(jSONObject2, config);
                        LinkedHashMap linkedHashMap2 = this.c;
                        wh.p.d(next);
                        linkedHashMap2.put(next, s3);
                    }
                }
                Pair pairA2 = R2.a(this.b);
                Map mapM2 = kotlin.collections.a.m(new Pair[]{ih.i.a(qs.g2, (List) pairA2.component1()), ih.i.a("lts", (List) pairA2.component2())});
                ic icVar2 = ic.a;
                ic.b("ConfigFetched", mapM2, mc.a);
            } catch (JSONException e2) {
                String localizedMessage = e2.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Exception while parsing config";
                } else {
                    wh.p.d(localizedMessage);
                }
                this.d = new N2((byte) 2, localizedMessage);
                Pair pairA3 = R2.a(this.b);
                Map mapM3 = kotlin.collections.a.m(new Pair[]{ih.i.a("errorCode", (short) 1), ih.i.a(qs.g2, (List) pairA3.component1()), ih.i.a("lts", (List) pairA3.component2()), ih.i.a("networkType", E3.q())});
                ic icVar3 = ic.a;
                ic.b("InvalidConfig", mapM3, mc.a);
            }
        }
    }

    public final boolean a() {
        c4 c4Var;
        i9 i9Var = this.a.c;
        if ((i9Var != null ? i9Var.a : null) != c4.i) {
            if (i9Var == null || (c4Var = i9Var.a) == null) {
                c4Var = c4.e;
            }
            int i = c4Var.a;
            if (500 > i || i >= 600) {
                return false;
            }
        }
        return true;
    }
}
