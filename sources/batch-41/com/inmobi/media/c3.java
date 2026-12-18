package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.SignalsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c3 {
    public static final c3 a;
    public static LinkedList b;
    public static LinkedList c;
    public static SignalsConfig d;
    public static AdConfig e;
    public static byte[] f;
    public static String g;

    public static final void a() {
        AdConfig.ContextualDataConfig contextualData;
        AdConfig.ContextualDataConfig contextualData2;
        AdConfig.ContextualDataConfig contextualData3;
        wh.p.d("c3");
        long jCurrentTimeMillis = System.currentTimeMillis();
        AdConfig adConfig = e;
        int maxAdRecords = 0;
        long expiryTime = jCurrentTimeMillis - (((long) ((adConfig == null || (contextualData3 = adConfig.getContextualData()) == null) ? 0 : contextualData3.getExpiryTime())) * 1000);
        AdConfig adConfig2 = e;
        a(expiryTime, (adConfig2 == null || (contextualData2 = adConfig2.getContextualData()) == null) ? 0 : contextualData2.getMaxAdRecords());
        Object objClone = b.clone();
        wh.p.e(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        c = (LinkedList) objClone;
        AdConfig adConfig3 = e;
        if (adConfig3 != null && (contextualData = adConfig3.getContextualData()) != null) {
            maxAdRecords = contextualData.getMaxAdRecords();
        }
        wh.p.d("c3");
        Y2 y2 = (Y2) Db.d.getValue();
        y2.getClass();
        y2.a("id NOT IN (SELECT id FROM ( SELECT id FROM c_data WHERE timestamp > " + expiryTime + " ORDER BY timestamp DESC LIMIT " + maxAdRecords + ") foo);", null);
    }

    public final void e() {
        synchronized (this) {
            wh.p.d("c3");
            Y2 y2 = (Y2) Db.d.getValue();
            y2.getClass();
            try {
                v3.a(((R1) y2).a, null, null);
            } catch (Exception unused) {
            }
            LinkedList linkedList = new LinkedList();
            b = linkedList;
            Object objClone = linkedList.clone();
            wh.p.e(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
            c = (LinkedList) objClone;
            ih.s sVar = ih.s.a;
        }
    }

    static {
        List listH;
        AdConfig.ContextualDataConfig contextualData;
        c3 c3Var = new c3();
        a = c3Var;
        LinkedList linkedList = new LinkedList();
        b = linkedList;
        Object objClone = linkedList.clone();
        wh.p.e(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        c = (LinkedList) objClone;
        b3 b3Var = new b3();
        a3 a3Var = new a3();
        LinkedHashMap linkedHashMap = K2.a;
        Config configA = I2.a("signals", Kb.b(), b3Var);
        d = configA instanceof SignalsConfig ? (SignalsConfig) configA : null;
        Config configA2 = I2.a("ads", Kb.b(), a3Var);
        e = configA2 instanceof AdConfig ? (AdConfig) configA2 : null;
        SignalsConfig signalsConfig = d;
        f = a4.a(signalsConfig != null ? signalsConfig.getAK() : null);
        AdConfig adConfig = e;
        if (adConfig == null || (contextualData = adConfig.getContextualData()) == null || (listH = contextualData.getSkipFields()) == null) {
            listH = jh.s.h();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(d3.j);
        arrayList.removeAll(listH);
        g = jh.b0.f0(arrayList, ",", null, null, 0, null, null, 62, null);
        c3Var.b();
    }

    public static String c() {
        AdConfig.ContextualDataConfig contextualData;
        wh.p.d("c3");
        if (g.length() == 0) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        long jCurrentTimeMillis = System.currentTimeMillis();
        AdConfig adConfig = e;
        long expiryTime = jCurrentTimeMillis - (((long) ((adConfig == null || (contextualData = adConfig.getContextualData()) == null) ? 0 : contextualData.getExpiryTime())) * 1000);
        LinkedList linkedList = c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (((Z3) obj).b >= expiryTime) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put(fi.b0.e1(((Z3) it.next()).a).toString());
        }
        String string = jSONArray.toString();
        wh.p.f(string, "toString(...)");
        return string;
    }

    public static boolean d() {
        boolean z;
        int maxAdRecords;
        AdConfig.ContextualDataConfig contextualData;
        Context contextD = Kb.d();
        boolean z2 = true;
        if (contextD != null) {
            ConcurrentHashMap concurrentHashMap = e6.b;
            e6 e6VarA = d6.a(contextD, "c_data_store");
            wh.p.g("isEnabled", "key");
            z = e6VarA.a.getBoolean("isEnabled", true);
        } else {
            z = true;
        }
        if (!z) {
            wh.p.d("c3");
            return false;
        }
        AdConfig adConfig = e;
        if (adConfig != null && (contextualData = adConfig.getContextualData()) != null) {
            maxAdRecords = contextualData.getMaxAdRecords();
        } else {
            maxAdRecords = 1;
        }
        if (maxAdRecords <= 0) {
            z2 = false;
        }
        wh.p.d("c3");
        return z2;
    }

    public final void b() {
        int akv;
        Context contextD = Kb.d();
        if (contextD != null) {
            wh.p.d("c3");
            ConcurrentHashMap concurrentHashMap = e6.b;
            e6 e6VarA = d6.a(contextD, "c_data_store");
            Context contextD2 = Kb.d();
            int i = 1;
            if (contextD2 != null) {
                e6 e6VarA2 = d6.a(contextD2, "c_data_store");
                wh.p.g("akv", "key");
                i = e6VarA2.a.getInt("akv", 1);
            }
            SignalsConfig signalsConfig = d;
            if (signalsConfig == null || signalsConfig.getAKV() != i) {
                wh.p.d("c3");
                SignalsConfig signalsConfig2 = d;
                if (signalsConfig2 != null) {
                    akv = signalsConfig2.getAKV();
                } else {
                    akv = i;
                }
                e6.a(e6VarA, "akv", akv, false, 4, (Object) null);
                e();
            }
        }
    }

    public static void a(long j, int i) {
        wh.p.d("c3");
        for (int size = b.size(); size > i; size--) {
            b.remove();
        }
        wh.p.d("c3");
        Iterator it = b.iterator();
        wh.p.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            wh.p.f(next, "next(...)");
            if (((Z3) next).b >= j) {
                return;
            } else {
                it.remove();
            }
        }
    }
}
