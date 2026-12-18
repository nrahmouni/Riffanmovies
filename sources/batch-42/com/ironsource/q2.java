package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q2 extends com.ironsource.mediationsdk.h {
    private final Map<String, j0> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(List<? extends NetworkSettings> list, int i) {
        super(list, i);
        wh.p.g(list, "providers");
        LinkedHashMap linkedHashMap = new LinkedHashMap(ci.i.b(jh.k0.e(jh.t.r(list, 10)), 16));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pairA = ih.i.a(((NetworkSettings) it.next()).getProviderName(), new j0(i));
            linkedHashMap.put(pairA.getFirst(), pairA.getSecond());
        }
        this.e = linkedHashMap;
    }

    private final void a(Map<String, h0> map) {
        for (Map.Entry<String, j0> entry : this.e.entrySet()) {
            entry.getValue().a(map.get(entry.getKey()));
        }
    }

    public String a(String str) {
        String strD;
        wh.p.g(str, "instanceName");
        j0 j0Var = this.e.get(str);
        return (j0Var == null || (strD = j0Var.d()) == null) ? VersionInfo.MAVEN_GROUP : strD;
    }

    public final void a(iw iwVar) {
        wh.p.g(iwVar, "waterfallInstances");
        List<z> listB = iwVar.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap(ci.i.b(jh.k0.e(jh.t.r(listB, 10)), 16));
        for (z zVar : listB) {
            Pair pairA = ih.i.a(zVar.o(), zVar.r());
            linkedHashMap.put(pairA.getFirst(), pairA.getSecond());
        }
        a(linkedHashMap);
    }
}
