package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class d5 {
    private final u1 a;
    private final Map<String, Object> b;
    private final List<String> c;
    private final StringBuilder d;

    public d5(u1 u1Var) {
        wh.p.g(u1Var, "adUnitData");
        this.a = u1Var;
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = new StringBuilder();
    }

    private final void a(String str, int i, Map<String, ? extends Object> map) {
        this.b.put(str, map);
        StringBuilder sb = this.d;
        sb.append(i);
        sb.append(str);
        sb.append(",");
    }

    public final Map<String, Object> a() {
        return this.b;
    }

    public final void a(NetworkSettings networkSettings) {
        wh.p.g(networkSettings, "providerSettings");
        List<String> list = this.c;
        String providerInstanceName = networkSettings.getProviderInstanceName();
        wh.p.f(providerInstanceName, "providerSettings.providerInstanceName");
        list.add(providerInstanceName);
        StringBuilder sb = this.d;
        sb.append(networkSettings.getInstanceType(this.a.b().a()));
        sb.append(networkSettings.getProviderInstanceName());
        sb.append(",");
    }

    public final void a(NetworkSettings networkSettings, Map<String, ? extends Object> map) {
        wh.p.g(networkSettings, "providerSettings");
        wh.p.g(map, "biddingData");
        String providerInstanceName = networkSettings.getProviderInstanceName();
        wh.p.f(providerInstanceName, "providerSettings.providerInstanceName");
        a(providerInstanceName, networkSettings.getInstanceType(this.a.b().a()), map);
    }

    public final void a(z7 z7Var) {
        wh.p.g(z7Var, "biddingResponse");
        String strC = z7Var.c();
        wh.p.f(strC, "biddingResponse.instanceName");
        int iD = z7Var.d();
        Map mapA = z7Var.a();
        wh.p.f(mapA, "biddingResponse.biddingData");
        a(strC, iD, mapA);
    }

    public final List<String> b() {
        return this.c;
    }

    public final StringBuilder c() {
        return this.d;
    }

    public final boolean d() {
        return (this.b.isEmpty() ^ true) || (this.c.isEmpty() ^ true);
    }
}
