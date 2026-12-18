package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o4 {
    private final u2 a;
    private final u1 b;
    private final Map<String, g0> c;
    private final d5 d;
    private final List<v7> e;
    private final boolean f;

    public static final class a extends lr {
        public final /* synthetic */ y7 a;
        public final /* synthetic */ o4 b;
        public final /* synthetic */ y7.b c;

        public a(y7 y7Var, o4 o4Var, y7.b bVar) {
            this.a = y7Var;
            this.b = o4Var;
            this.c = bVar;
        }

        @Override // com.ironsource.lr
        public void a() {
            this.a.a(this.b.e(), this.c, this.b.b.f(), TimeUnit.MILLISECONDS);
        }
    }

    public static final class b implements w7 {
        public b() {
        }

        @Override // com.ironsource.w7
        public void a(NetworkSettings networkSettings) {
            AdapterBaseInterface adapterBaseInterfaceA = null;
            if (o4.this.h()) {
                BaseAdAdapter baseAdAdapterB = o4.this.b(networkSettings != null ? networkSettings.getProviderName() : null);
                if (baseAdAdapterB != null) {
                    adapterBaseInterfaceA = baseAdAdapterB.getNetworkAdapter();
                }
            } else {
                adapterBaseInterfaceA = o4.this.a(networkSettings);
            }
            if (adapterBaseInterfaceA != null) {
                o4.this.a.e().g().a(o4.this.a(networkSettings, adapterBaseInterfaceA));
            }
        }

        @Override // com.ironsource.w7
        public void a(String str) {
            o4.this.a.e().h().g(str);
        }
    }

    public static final class c implements y7.b {
        public final /* synthetic */ d b;

        public c(d dVar) {
            this.b = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(o4 o4Var, long j, List list, List list2, d dVar) {
            wh.p.g(o4Var, "this$0");
            wh.p.g(list, "$biddingDataList");
            wh.p.g(list2, "$reachedTimeout");
            wh.p.g(dVar, "$biddingDataListener");
            o4Var.a(j, list, list2, dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void a(o4 o4Var, String str, d dVar) {
            wh.p.g(o4Var, "this$0");
            wh.p.g(str, "$error");
            wh.p.g(dVar, "$biddingDataListener");
            o4Var.a.e().g().a(str);
            dVar.a(o4Var, str);
        }

        @Override // com.ironsource.y7.b
        public void a(final List<? extends z7> list, final long j, final List<String> list2) {
            wh.p.g(list, "biddingDataList");
            wh.p.g(list2, "reachedTimeout");
            u2 u2Var = o4.this.a;
            final o4 o4Var = o4.this;
            final d dVar = this.b;
            u2Var.a(new Runnable() { // from class: com.ironsource.q00
                @Override // java.lang.Runnable
                public final void run() {
                    o4.c.a(o4Var, j, list, list2, dVar);
                }
            });
        }

        @Override // com.ironsource.y7.b
        public void onFailure(String str) {
            wh.p.g(str, "error");
            o4.this.a.a(new p00(o4.this, str, this.b));
        }
    }

    public interface d {
        void a(o4 o4Var);

        void a(o4 o4Var, String str);
    }

    public o4(u2 u2Var, u1 u1Var) {
        StringBuilder sb;
        String providerName;
        wh.p.g(u2Var, "adTools");
        wh.p.g(u1Var, "adUnitData");
        this.a = u2Var;
        this.b = u1Var;
        this.c = a();
        this.d = new d5(u1Var);
        this.e = new ArrayList();
        this.f = u1Var.e().q();
        b bVarB = b();
        ju juVarG = u1Var.b().g();
        for (NetworkSettings networkSettings : u1Var.m()) {
            if (juVarG == null || juVarG.a(networkSettings, this.b.b().a())) {
                AdData adDataA = this.b.a(networkSettings);
                if (networkSettings.isBidder(this.b.b().a())) {
                    Object objB = this.f ? b(networkSettings.getProviderName()) : a(networkSettings);
                    if (objB instanceof x7) {
                        this.e.add(new v7(networkSettings.getInstanceType(this.b.b().a()), networkSettings.getProviderInstanceName(), adDataA, (x7) objB, bVarB, networkSettings));
                    } else {
                        if (objB == null) {
                            sb = new StringBuilder();
                            sb.append("prepareAuctionCandidates - could not load network adapter ");
                            providerName = networkSettings.getProviderName();
                        } else {
                            sb = new StringBuilder();
                            sb.append("network adapter ");
                            sb.append(networkSettings.getProviderName());
                            providerName = " does not implementing BiddingDataInterface";
                        }
                        sb.append(providerName);
                        this.a.e().h().g(sb.toString());
                    }
                } else {
                    this.d.a(networkSettings);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AdapterBaseInterface a(NetworkSettings networkSettings) {
        return com.ironsource.mediationsdk.c.b().b(networkSettings, this.b.b().a(), this.b.b().b());
    }

    private final Map<String, g0> a() {
        List<NetworkSettings> listM = this.b.m();
        LinkedHashMap linkedHashMap = new LinkedHashMap(ci.i.b(jh.k0.e(jh.t.r(listM, 10)), 16));
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            g0 g0Var = new g0(this.a, this.b, (NetworkSettings) it.next());
            Pair pairA = ih.i.a(g0Var.c(), g0Var);
            linkedHashMap.put(pairA.getFirst(), pairA.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        HashMap map = new HashMap();
        try {
            map.put("provider", networkSettings != null ? networkSettings.getProviderDefaultInstance() : null);
            map.put("providerAdapterVersion", adapterBaseInterface != null ? adapterBaseInterface.getAdapterVersion() : null);
            map.put("providerSDKVersion", adapterBaseInterface != null ? adapterBaseInterface.getNetworkSDKVersion() : null);
            map.put(eo.b, networkSettings != null ? networkSettings.getSubProviderId() : null);
            map.put("programmatic", 1);
            map.put("instanceType", networkSettings != null ? Integer.valueOf(networkSettings.getInstanceType(this.b.b().a())) : null);
        } catch (Exception e) {
            n9.d().a(e);
            IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            StringBuilder sb = new StringBuilder();
            sb.append("getProviderEventData ");
            sb.append(networkSettings != null ? networkSettings.getProviderDefaultInstance() : null);
            logger.logException(ironSourceTag, sb.toString(), e);
        }
        return map;
    }

    private final Map<String, Object> a(String str) {
        AdapterBaseInterface adapterBaseInterfaceA;
        NetworkSettings networkSettingsA = this.b.a(str);
        if (this.f) {
            BaseAdAdapter<?, ?> baseAdAdapterB = b(str);
            adapterBaseInterfaceA = baseAdAdapterB != null ? baseAdAdapterB.getNetworkAdapter() : null;
        } else {
            adapterBaseInterfaceA = a(networkSettingsA);
        }
        return a(networkSettingsA, adapterBaseInterfaceA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(long j, List<? extends z7> list, List<String> list2, d dVar) {
        this.a.e().g().a(j);
        for (z7 z7Var : list) {
            String strC = z7Var.c();
            wh.p.f(strC, "biddingResponse.instanceName");
            Map<String, Object> mapA = a(strC);
            if (z7Var.a() != null) {
                this.d.a(z7Var);
                this.a.e().g().a(mapA, z7Var.e());
            } else {
                this.a.e().g().a(mapA, z7Var.e(), z7Var.b());
            }
        }
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            this.a.e().g().b(a(it.next()), j);
        }
        dVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseAdAdapter<?, ?> b(String str) {
        g0 g0Var = this.c.get(str);
        if (g0Var != null) {
            return g0Var.b();
        }
        return null;
    }

    private final b b() {
        return new b();
    }

    private final y7.b b(d dVar) {
        return new c(dVar);
    }

    public final void a(d dVar) {
        wh.p.g(dVar, "biddingDataListener");
        y7 y7Var = new y7();
        y7.b bVarB = b(dVar);
        this.a.e().g().a();
        this.a.c(new a(y7Var, this, bVarB));
    }

    public final Map<String, g0> c() {
        return this.c;
    }

    public final d5 d() {
        return this.d;
    }

    public final List<v7> e() {
        return this.e;
    }

    public final boolean f() {
        return !this.e.isEmpty();
    }

    public final boolean g() {
        return this.d.d();
    }

    public final boolean h() {
        return this.f;
    }
}
