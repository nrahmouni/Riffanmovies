package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class jo extends gw {
    private final u2 e;
    private final u1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo(u2 u2Var, u1 u1Var) {
        super(u2Var, u1Var);
        wh.p.g(u2Var, "tools");
        wh.p.g(u1Var, "adUnitData");
        this.e = u2Var;
        this.f = u1Var;
    }

    private final void a(hw hwVar, i5 i5Var, c0 c0Var) {
        IronLog.INTERNAL.verbose(m1.a(this.e, null, null, 3, null));
        hwVar.a(a(d(), c(), i5Var, c0Var));
    }

    private final i5 b() {
        return new i5(VersionInfo.MAVEN_GROUP, IronSourceVideoBridge.jsonObjectInit(), null, 0, VersionInfo.MAVEN_GROUP);
    }

    private final Map<String, g0> c() {
        ju juVarG = this.f.b().g();
        List<NetworkSettings> listM = this.f.m();
        ArrayList<NetworkSettings> arrayList = new ArrayList();
        for (Object obj : listM) {
            NetworkSettings networkSettings = (NetworkSettings) obj;
            if ((juVarG == null || juVarG.a(networkSettings, this.f.b().a())) && !networkSettings.isBidder(this.f.b().a())) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ci.i.b(jh.k0.e(jh.t.r(arrayList, 10)), 16));
        for (NetworkSettings networkSettings2 : arrayList) {
            Pair pairA = ih.i.a(networkSettings2.getProviderInstanceName(), new g0(this.e, this.f, networkSettings2));
            linkedHashMap.put(pairA.getFirst(), pairA.getSecond());
        }
        return linkedHashMap;
    }

    private final List<l5> d() {
        ju juVarG = this.f.b().g();
        List<NetworkSettings> listM = this.f.m();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            NetworkSettings networkSettings = (NetworkSettings) obj;
            if ((juVarG == null || juVarG.a(networkSettings, this.f.b().a())) && !networkSettings.isBidder(this.f.b().a())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jh.t.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new l5(((NetworkSettings) it.next()).getProviderInstanceName()));
        }
        return arrayList2;
    }

    @Override // com.ironsource.gw
    public void a(c0 c0Var, hw hwVar) {
        wh.p.g(c0Var, "adInstanceFactory");
        wh.p.g(hwVar, "waterfallFetcherListener");
        IronLog.INTERNAL.verbose(m1.a(this.e, "auction disabled", null, 2, null));
        a(hwVar, b(), c0Var);
    }

    public final void a(hw hwVar, int i, String str, String str2, c0 c0Var) {
        wh.p.g(hwVar, "waterfallFetcherListener");
        wh.p.g(str, "auctionFallback");
        wh.p.g(str2, com.ironsource.mediationsdk.d.c);
        wh.p.g(c0Var, "adInstanceFactory");
        a(hwVar, new i5(str2, IronSourceVideoBridge.jsonObjectInit(), null, i, str), c0Var);
    }
}
