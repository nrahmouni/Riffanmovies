package com.ironsource;

import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.p7;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class m7<Smash extends p7<?>, Listener extends AdapterAdListener> implements p2, q4, b2, jm, ho, o, kw, w7, xp {
    private AdInfo A;
    private tk B;
    public final ei C;
    public final ei.a D;
    public final fg E;
    private final fg.a F;
    private boolean G;
    private ju H;
    private AtomicBoolean I;
    private ck J;
    public jw<Smash> a;
    public ConcurrentHashMap<String, com.ironsource.mediationsdk.h.a> b;
    public com.ironsource.mediationsdk.e c;
    public com.ironsource.mediationsdk.h d;
    public int e;
    public String f;
    public JSONObject g;
    public l5 h;
    public Placement i;
    public boolean j;
    private NetworkStateReceiver k;
    public vs l;
    public fb m;
    public fb n;
    public t0 o;
    public f p;
    public o2 q;
    public kc r;
    public c2 s;
    public j2 t;
    public r u;
    public IronSourceSegment v;
    public UUID w;
    public final Object x;
    private long y;
    private Boolean z;

    public class a extends lr {
        public a() {
        }

        @Override // com.ironsource.lr
        public void a() {
            m7.this.B();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ NetworkSettings a;

        public b(NetworkSettings networkSettings) {
            this.a = networkSettings;
        }

        @Override // java.lang.Runnable
        public void run() {
            m7.this.c(this.a);
        }
    }

    public class c extends TimerTask {
        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m7.this.D();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m7.this.g = IronSourceVideoBridge.jsonObjectInit();
            m7.this.s.i.a((Double) null);
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            m7.this.b(map, arrayList, sb, arrayList2);
            m7.this.a(map, arrayList, sb, arrayList2);
        }
    }

    public class e implements y7.b {
        public final /* synthetic */ Map a;
        public final /* synthetic */ StringBuilder b;
        public final /* synthetic */ List c;

        public e(Map map, StringBuilder sb, List list) {
            this.a = map;
            this.b = sb;
            this.c = list;
        }

        @Override // com.ironsource.y7.b
        public void a(List<z7> list, long j, List<String> list2) {
            m7.this.s.h.a(j);
            for (z7 z7Var : list) {
                NetworkSettings networkSettingsA = m7.this.o.a(z7Var.c());
                Map<String, Object> mapB = m7.this.b(networkSettingsA, com.ironsource.mediationsdk.c.b().b(networkSettingsA, m7.this.o.b(), m7.this.k()));
                if (z7Var.a() != null) {
                    this.a.put(z7Var.c(), z7Var.a());
                    StringBuilder sb = this.b;
                    sb.append(z7Var.d());
                    sb.append(z7Var.c());
                    sb.append(",");
                    m7.this.s.h.a(mapB, z7Var.e());
                } else {
                    m7.this.s.h.a(mapB, z7Var.e(), z7Var.b());
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                NetworkSettings networkSettingsA2 = m7.this.o.a(it.next());
                m7.this.s.h.b(m7.this.b(networkSettingsA2, com.ironsource.mediationsdk.c.b().b(networkSettingsA2, m7.this.o.b(), m7.this.k())), j);
            }
            m7.this.a((Map<String, Object>) this.a, (List<String>) this.c, this.b.toString());
        }

        @Override // com.ironsource.y7.b
        public void onFailure(String str) {
            m7.this.s.h.a(str);
            m7.this.a((Map<String, Object>) this.a, (List<String>) this.c, this.b.toString());
        }
    }

    public enum f {
        NONE,
        READY_TO_LOAD,
        AUCTION,
        LOADING,
        READY_TO_SHOW,
        SHOWING
    }

    public m7(bg bgVar, ag agVar, t0 t0Var, tk tkVar, IronSourceSegment ironSourceSegment) {
        this.f = VersionInfo.MAVEN_GROUP;
        this.j = false;
        this.x = new Object();
        this.y = 0L;
        this.I = new AtomicBoolean(false);
        this.w = UUID.randomUUID();
        this.C = bgVar.k();
        this.D = agVar.e();
        this.E = bgVar.B();
        this.F = agVar.m();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("adUnit = " + t0Var.b() + ", loading mode = " + t0Var.h().a());
        StringBuilder sb = new StringBuilder();
        sb.append(t0Var.b());
        sb.append(" initiated object per waterfall mode");
        IronSourceUtils.sendAutomationLog(sb.toString());
        fb fbVar = new fb();
        this.J = a(t0Var);
        this.v = ironSourceSegment;
        this.o = t0Var;
        this.s = new c2(t0Var.b(), c2.b.a, this);
        this.t = g();
        this.q = h();
        a(f.NONE);
        this.B = tkVar;
        this.a = new jw<>(this.o.d().f(), this.o.d().i(), this);
        this.s.f.a(o(), this.o.h().a().toString());
        this.b = new ConcurrentHashMap<>();
        this.i = null;
        G();
        this.g = IronSourceVideoBridge.jsonObjectInit();
        if (this.o.q()) {
            this.c = new com.ironsource.mediationsdk.e(new com.ironsource.mediationsdk.f(this.o.d(), IronSourceUtils.getSessionId()));
        }
        this.d = new com.ironsource.mediationsdk.h(this.o.j(), this.o.d().c());
        s();
        r();
        this.m = new fb();
        a(f.READY_TO_LOAD);
        this.r = new kc(t0Var.a(), this);
        this.u = new r();
        this.s.f.a(fb.a(fbVar));
        if (this.o.h().e()) {
            ironLog.verbose("first automatic load");
            A();
        }
    }

    public m7(t0 t0Var, tk tkVar, IronSourceSegment ironSourceSegment) {
        this(qm.S(), qm.M(), t0Var, tkVar, ironSourceSegment);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        f fVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        synchronized (this.x) {
            if (this.o.h().e() && this.l.a()) {
                ironLog.verbose(b("all smashes are capped"));
                a(y1.a(this.o.b()), "all smashes are capped", false);
                return;
            }
            if (!t() && this.p == f.SHOWING) {
                IronLog.API.error(b("load cannot be invoked while showing an ad"));
                a(new IronSourceError(y1.d(this.o.b()), "load cannot be invoked while showing an ad"));
                return;
            }
            if (this.o.h().a() != m2.a.e && this.o.h().a() != m2.a.c && (((fVar = this.p) != f.READY_TO_LOAD && fVar != f.READY_TO_SHOW) || com.ironsource.mediationsdk.n.a().b(this.o.b()))) {
                IronLog.API.error(b("load is already in progress"));
                return;
            }
            this.g = IronSourceVideoBridge.jsonObjectInit();
            F();
            if (v()) {
                this.s.g.a();
            } else {
                this.s.g.a(q());
            }
            this.n = new fb();
            if (this.o.q()) {
                if (!this.b.isEmpty()) {
                    this.d.a(this.b);
                    this.b.clear();
                }
                K();
            } else {
                a(f.LOADING);
            }
            if (this.o.q()) {
                return;
            }
            ironLog.verbose(b("auction disabled"));
            L();
            C();
        }
    }

    private void C() {
        pw<Smash> pwVarE = E();
        if (pwVarE.c()) {
            a(509, "Mediation No fill", false);
        }
        Iterator<Smash> it = pwVarE.a().iterator();
        while (it.hasNext()) {
            it.next().E();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        IronLog.INTERNAL.verbose(i());
        AsyncTask.execute(new d());
    }

    private pw<Smash> E() {
        IronLog.INTERNAL.verbose();
        return new ow(this.o).d(this.a.b());
    }

    private void F() {
        this.u.a(this.o.b(), false);
    }

    private void K() {
        IronLog.INTERNAL.verbose(i());
        synchronized (this.x) {
            f fVar = this.p;
            f fVar2 = f.AUCTION;
            if (fVar == fVar2) {
                return;
            }
            a(fVar2);
            this.I.set(false);
            long jK = this.o.d().k() - fb.a(this.m);
            if (jK > 0) {
                new Timer().schedule(new c(), jK);
            } else {
                D();
            }
        }
    }

    private void L() {
        IronLog.INTERNAL.verbose(i());
        a(j(), m());
    }

    private ck a(t0 t0Var) {
        if (t0Var.l()) {
            return IronSourceThreadManager.INSTANCE.getSharedManagersThread();
        }
        return null;
    }

    private Smash a(l5 l5Var, String str) {
        NetworkSettings networkSettingsA = this.o.a(l5Var.c());
        if (networkSettingsA != null) {
            com.ironsource.mediationsdk.c.b().b(networkSettingsA, this.o.b(), k());
            BaseAdAdapter<?, Listener> baseAdAdapterA = a(networkSettingsA, this.o.b());
            if (baseAdAdapterA != null) {
                Smash smash = (Smash) a(networkSettingsA, baseAdAdapterA, this.C.a(this.o.b()), str, l5Var);
                this.b.put(l5Var.c(), com.ironsource.mediationsdk.h.a.a);
                return smash;
            }
            IronLog.INTERNAL.error(b("addSmashToWaterfall - could not load ad adapter for " + networkSettingsA.getProviderInstanceName()));
        } else {
            String str2 = "could not find matching provider settings for auction response item - item = " + l5Var.c() + " state = " + this.p;
            IronLog.INTERNAL.error(b(str2));
            this.s.k.h(str2);
        }
        return null;
    }

    private String a(List<l5> list, String str) {
        IronLog.INTERNAL.verbose(b("waterfall.size() = " + list.size()));
        this.b.clear();
        StringBuilder sb = new StringBuilder();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (int i = 0; i < list.size(); i++) {
            l5 l5Var = list.get(i);
            p7 p7VarA = a(l5Var, str);
            if (p7VarA != null) {
                copyOnWriteArrayList.add(p7VarA);
                sb.append(a(l5Var, p7VarA.l()));
            }
            if (i != list.size() - 1) {
                sb.append(",");
            }
        }
        this.a.a(this.o.h().a(), (CopyOnWriteArrayList<Smash>) copyOnWriteArrayList, str);
        IronLog.INTERNAL.verbose(b("updateWaterfall() - next waterfall is " + ((Object) sb)));
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b("auction waterfallString = " + str));
        boolean z = false;
        if (map.size() == 0 && list.size() == 0) {
            ironLog.verbose(b("auction failed - no candidates"));
            this.s.i.a(dr.a.d, "No candidates available for auctioning");
            a(y1.e(this.o.b()), "no available ad to load", false);
            return;
        }
        this.s.i.b(str);
        if (this.c == null) {
            ironLog.error(b("mAuctionHandler is null"));
            return;
        }
        int iA = this.C.a(this.o.b());
        com.ironsource.mediationsdk.i iVar = new com.ironsource.mediationsdk.i(this.o.b());
        iVar.b(IronSourceUtils.isEncryptedResponse());
        iVar.a(map);
        iVar.a(list);
        iVar.a(this.d);
        iVar.a(iA);
        iVar.a(this.v);
        iVar.d(this.G);
        ju juVar = this.H;
        if (juVar != null && juVar.b()) {
            z = true;
        }
        iVar.e(z);
        a(ContextProvider.getInstance().getApplicationContext(), iVar, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb, List<v7> list2) {
        if (list2.isEmpty()) {
            a(map, list, sb.toString());
            return;
        }
        y7 y7Var = new y7();
        e eVar = new e(map, sb, list);
        this.s.h.a();
        y7Var.a(list2, eVar, this.o.e(), TimeUnit.MILLISECONDS);
    }

    private void a(JSONObject jSONObject) {
        this.u.a(this.o.b(), jSONObject != null ? jSONObject.optBoolean(com.ironsource.mediationsdk.d.f, false) : false);
        b(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        HashMap map = new HashMap();
        try {
            map.put("provider", networkSettings.getProviderDefaultInstance());
            map.put("providerAdapterVersion", adapterBaseInterface.getAdapterVersion());
            map.put("providerSDKVersion", adapterBaseInterface.getNetworkSDKVersion());
            map.put(eo.b, networkSettings.getSubProviderId());
            map.put("instanceType", Integer.valueOf(networkSettings.getInstanceType(this.o.b())));
            map.put("programmatic", Integer.valueOf(p()));
        } catch (Exception e2) {
            n9.d().a(e2);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "getProviderEventData " + networkSettings.getProviderDefaultInstance(), e2);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Map<String, Object> map, List<String> list, StringBuilder sb, List<v7> list2) {
        StringBuilder sb2;
        String providerName;
        for (NetworkSettings networkSettings : this.o.j()) {
            ju juVar = this.H;
            if (juVar == null || juVar.a(networkSettings, this.o.b())) {
                if (!this.l.b(new us(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.o.b()))) && d(networkSettings)) {
                    AdData adDataA = a(networkSettings, (String) null);
                    if (networkSettings.isBidder(this.o.b())) {
                        AdapterBaseInterface adapterBaseInterfaceB = com.ironsource.mediationsdk.c.b().b(networkSettings, this.o.b(), k());
                        if (adapterBaseInterfaceB instanceof x7) {
                            list2.add(new v7(networkSettings.getInstanceType(this.o.b()), networkSettings.getProviderInstanceName(), adDataA, (x7) adapterBaseInterfaceB, this, networkSettings));
                        } else {
                            if (adapterBaseInterfaceB == null) {
                                sb2 = new StringBuilder();
                                sb2.append("prepareAuctionCandidates - could not load network adapter ");
                                providerName = networkSettings.getProviderName();
                            } else {
                                sb2 = new StringBuilder();
                                sb2.append("network adapter ");
                                sb2.append(networkSettings.getProviderName());
                                providerName = " does not implementing BiddingDataInterface";
                            }
                            sb2.append(providerName);
                            this.s.k.g(sb2.toString());
                        }
                    } else {
                        list.add(networkSettings.getProviderInstanceName());
                        sb.append(networkSettings.getInstanceType(this.o.b()));
                        sb.append(networkSettings.getProviderInstanceName());
                        sb.append(",");
                    }
                }
            }
        }
    }

    private void b(JSONObject jSONObject) {
        int i;
        try {
            if (jSONObject == null) {
                this.o.b(false);
                IronLog.INTERNAL.verbose(b("loading configuration from auction response is null, using the following: " + this.o.r()));
                return;
            }
            try {
                if (jSONObject.has(com.ironsource.mediationsdk.d.x) && (i = jSONObject.getInt(com.ironsource.mediationsdk.d.x)) > 0) {
                    this.o.a(i);
                }
                if (jSONObject.has(com.ironsource.mediationsdk.d.y)) {
                    this.o.a(jSONObject.getBoolean(com.ironsource.mediationsdk.d.y));
                }
                this.o.b(jSONObject.optBoolean(com.ironsource.mediationsdk.d.z, false));
                IronLog.INTERNAL.verbose(b(this.o.r()));
            } catch (JSONException e2) {
                n9.d().a(e2);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("failed to update loading configuration for" + this.o.b() + " Error: " + e2.getMessage());
                ironLog.verbose(b(this.o.r()));
            }
        } catch (Throwable th) {
            IronLog.INTERNAL.verbose(b(this.o.r()));
            throw th;
        }
    }

    private boolean b(z1 z1Var) {
        return !new ArrayList(Arrays.asList(z1.a, z1.e, z1.M, z1.Q, z1.O, z1.F, z1.G, z1.H, z1.I, z1.J, z1.K, z1.L)).contains(z1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(NetworkSettings networkSettings) {
        IronLog.INTERNAL.verbose(b(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName())));
        AdData adDataA = a(networkSettings, this.o.o());
        AdapterBaseInterface adapterBaseInterfaceB = com.ironsource.mediationsdk.c.b().b(networkSettings, this.o.b(), k());
        if (adapterBaseInterfaceB != null) {
            try {
                adapterBaseInterfaceB.init(adDataA, ContextProvider.getInstance().getApplicationContext(), null);
            } catch (Exception e2) {
                n9.d().a(e2);
                this.s.k.g("initProvider - exception while calling networkAdapter.init with " + networkSettings.getProviderName() + " - " + e2);
            }
        }
        IronLog.INTERNAL.verbose(b(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName())));
    }

    private boolean c(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (this.a.a(adapterBaseInterface, this.o.b(), networkSettings.getProviderInstanceName())) {
            return false;
        }
        return networkSettings.shouldEarlyInit() || networkSettings.isIronSource() || networkSettings.isBidder(this.o.b());
    }

    private boolean c(z1 z1Var) {
        return new ArrayList(Arrays.asList(z1.g, z1.i, z1.j, z1.P, z1.N, z1.O, z1.V, z1.v, z1.n, z1.q, z1.w, z1.k, z1.h, z1.z)).contains(z1Var);
    }

    private boolean c(boolean z) {
        Boolean bool = this.z;
        if (bool == null) {
            return false;
        }
        return (z && !bool.booleanValue() && u()) || (!z && this.z.booleanValue());
    }

    private boolean d(NetworkSettings networkSettings) {
        AdapterBaseInterface adapterBaseInterfaceB = com.ironsource.mediationsdk.c.b().b(networkSettings, this.o.b(), k());
        if (adapterBaseInterfaceB instanceof AdapterSettingsInterface) {
            return this.a.a(this.o.h().a(), networkSettings.getProviderInstanceName(), networkSettings.getProviderTypeForReflection(), a(networkSettings, adapterBaseInterfaceB), adapterBaseInterfaceB, this.o.b());
        }
        return false;
    }

    private List<l5> j() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (NetworkSettings networkSettings : this.o.j()) {
            if (!networkSettings.isBidder(this.o.b()) && d(networkSettings)) {
                us usVar = new us(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.o.b()));
                if (!this.l.b(usVar)) {
                    copyOnWriteArrayList.add(new l5(usVar.c()));
                }
            }
        }
        return copyOnWriteArrayList;
    }

    private int p() {
        return 1;
    }

    private void r() {
        IronLog.INTERNAL.verbose(i());
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.o.j()) {
            if (c(networkSettings, com.ironsource.mediationsdk.c.b().b(networkSettings, this.o.b(), k()))) {
                arrayList.add(new b(networkSettings));
            }
        }
        IronSourceThreadManager.INSTANCE.executeTasks(this.o.k(), this.o.p(), arrayList);
    }

    private void s() {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.o.j()) {
            arrayList.add(new us(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.o.b())));
        }
        vs vsVar = new vs();
        this.l = vsVar;
        vsVar.a(arrayList);
    }

    public void A() {
        if (c()) {
            a(new a());
        } else {
            B();
        }
    }

    public void G() {
        com.ironsource.mediationsdk.n.a().a(this.o.b(), this.o.f());
    }

    public boolean H() {
        return true;
    }

    public boolean I() {
        return true;
    }

    public void J() {
        Iterator it = this.o.j().iterator();
        while (it.hasNext()) {
            com.ironsource.mediationsdk.c.b().b((NetworkSettings) it.next(), this.o.b(), k());
        }
    }

    public LoadWhileShowSupportState a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return LoadWhileShowSupportState.NONE;
    }

    public BaseAdAdapter<?, Listener> a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit) {
        BaseAdAdapter<?, Listener> baseAdAdapterA = com.ironsource.mediationsdk.c.b().a(networkSettings, ad_unit, k());
        if (baseAdAdapterA != null) {
            return baseAdAdapterA;
        }
        return null;
    }

    public AdData a(NetworkSettings networkSettings, String str) {
        return AdData.createAdDataForNetworkAdapter(b(networkSettings), this.o.b(), str);
    }

    public abstract Smash a(NetworkSettings networkSettings, BaseAdAdapter<?, Listener> baseAdAdapter, int i, String str, l5 l5Var);

    public String a(l5 l5Var, int i) {
        return String.format("%s%s", Integer.valueOf(i), l5Var.c());
    }

    public Map<String, Object> a(z1 z1Var) {
        HashMap map = new HashMap();
        map.put("provider", "Mediation");
        map.put("programmatic", 1);
        JSONObject jSONObject = this.g;
        if (jSONObject != null && jSONObject.length() > 0) {
            map.put(com.ironsource.mediationsdk.d.i, this.g);
        }
        map.put("sessionDepth", Integer.valueOf(this.C.a(this.o.b())));
        if (c(z1Var)) {
            map.put("auctionTrials", Integer.valueOf(this.e));
            if (!TextUtils.isEmpty(this.f)) {
                map.put("auctionFallback", this.f);
            }
        }
        if (b(z1Var) && !TextUtils.isEmpty(this.a.c())) {
            map.put(com.ironsource.mediationsdk.d.c, this.a.c());
        }
        return map;
    }

    public void a() {
        if (this.o.h().e()) {
            a(f.READY_TO_LOAD);
            b(true);
            A();
        }
    }

    @Override // com.ironsource.kw
    public void a(int i) {
        this.s.k.u("waterfalls hold too many with size = " + i);
    }

    @Override // com.ironsource.q4
    public void a(int i, String str, int i2, String str2, long j) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        if (!y()) {
            String str3 = "unexpected auction fail - error = " + i + ", " + str + " state = " + this.p;
            ironLog.error(b(str3));
            this.s.k.i(str3);
            return;
        }
        String str4 = "Auction failed (error " + i + " - " + str + ")";
        ironLog.verbose(b(str4));
        IronSourceUtils.sendAutomationLog(l() + ": " + str4);
        this.e = i2;
        this.f = str2;
        this.g = IronSourceVideoBridge.jsonObjectInit();
        if (this.o.d().n()) {
            ironLog.verbose(b("Moving to fallback waterfall"));
            L();
        }
        this.s.i.a(j, i, str);
        a(f.LOADING);
        C();
    }

    public void a(int i, String str, boolean z) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        a(f.READY_TO_LOAD);
        ironLog.verbose(b("errorCode = " + i + ", errorReason = " + str));
        if (this.o.h().f()) {
            if (!z) {
                this.s.g.a(fb.a(this.n), i, str, q());
            }
            a(new IronSourceError(i, str));
        } else {
            if (!z) {
                this.s.k.b(i, str);
            }
            b(false);
        }
        this.q.e();
    }

    public void a(Context context, com.ironsource.mediationsdk.i iVar, q4 q4Var) {
        com.ironsource.mediationsdk.e eVar = this.c;
        if (eVar != null) {
            eVar.a(context, iVar, q4Var);
        } else {
            IronLog.INTERNAL.error(b("mAuctionHandler is null"));
        }
    }

    public void a(Context context, boolean z) {
        IronLog.INTERNAL.verbose(b("track = " + z));
        try {
            this.j = z;
            if (z) {
                if (this.k == null) {
                    this.k = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.k, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.k != null) {
                context.getApplicationContext().unregisterReceiver(this.k);
            }
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error("Got an error from receiver with message: " + e2.getMessage());
        }
    }

    public void a(j2 j2Var) {
        this.t = j2Var;
    }

    public void a(ju juVar) {
        this.H = juVar;
        this.G = juVar != null;
        this.z = null;
    }

    public void a(f fVar) {
        synchronized (this.x) {
            IronLog.INTERNAL.verbose("set current state to = " + fVar);
            this.p = fVar;
        }
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.v = ironSourceSegment;
    }

    public void a(IronSourceError ironSourceError) {
        com.ironsource.mediationsdk.n.a().b(this.o.b(), ironSourceError);
    }

    @Override // com.ironsource.p2
    public void a(IronSourceError ironSourceError, p7<?> p7Var) {
        pw<Smash> pwVarE;
        p7 p7VarC;
        synchronized (this.x) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose(b(p7Var.k() + " - error = " + ironSourceError));
            if (p7Var.h().equals(this.a.c()) && this.p != f.AUCTION) {
                this.b.put(p7Var.c(), com.ironsource.mediationsdk.h.a.b);
                if (z() || x()) {
                    pwVarE = E();
                    if (pwVarE.c()) {
                        a(509, "Mediation No fill", false);
                        return;
                    }
                } else {
                    pwVarE = null;
                }
                if (pwVarE == null) {
                    return;
                }
                if (this.o.m()) {
                    synchronized (this.x) {
                        if (pwVarE.b() && w() && (p7VarC = new ow(this.o).c(this.a.b())) != null) {
                            i(p7VarC);
                        }
                    }
                }
                Iterator<Smash> it = pwVarE.a().iterator();
                while (it.hasNext()) {
                    it.next().E();
                }
                return;
            }
            ironLog.error(b("onAdLoadFailed was invoked from " + p7Var.c() + " with state =" + this.p + " auctionId: " + p7Var.h() + " and the current id is " + this.a.c()));
            kv kvVar = this.s.k;
            StringBuilder sb = new StringBuilder();
            sb.append("onAdLoadFailed was invoked with state =");
            sb.append(this.p);
            kvVar.n(sb.toString());
        }
    }

    @Override // com.ironsource.w7
    public void a(NetworkSettings networkSettings) {
        AdapterBaseInterface adapterBaseInterfaceB = com.ironsource.mediationsdk.c.b().b(networkSettings, this.o.b(), k());
        if (adapterBaseInterfaceB != null) {
            this.s.h.a(b(networkSettings, adapterBaseInterfaceB));
        }
    }

    public void a(p7<?> p7Var, AdInfo adInfo) {
        this.t.c(adInfo);
    }

    public void a(Runnable runnable) {
        ck ckVar = this.J;
        if (ckVar != null) {
            ckVar.a(runnable);
        }
    }

    @Override // com.ironsource.w7
    public void a(String str) {
        this.s.k.g(str);
    }

    @Override // com.ironsource.q4
    public void a(List<l5> list, String str, l5 l5Var, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        if (!y()) {
            ironLog.error(b("unexpected auction success for auctionId - " + str + " state = " + this.p));
            kv kvVar = this.s.k;
            StringBuilder sb = new StringBuilder();
            sb.append("unexpected auction success, state = ");
            sb.append(this.p);
            kvVar.j(sb.toString());
            return;
        }
        this.f = VersionInfo.MAVEN_GROUP;
        this.e = i;
        this.h = l5Var;
        this.g = jSONObject;
        if (!TextUtils.isEmpty(str2)) {
            this.s.k.a(i2, str2);
        }
        a(jSONObject2);
        if (this.u.a(this.o.b())) {
            this.s.i.a(str);
            a(525, "Ad unit is capped", true);
            return;
        }
        String strA = a(list, str);
        this.s.i.a(j, this.o.r() + ";wtf=" + list.size());
        this.s.i.c(strA);
        a(f.LOADING);
        C();
    }

    @Override // com.ironsource.ho
    public void a(boolean z) {
        if (!this.j || this.o.h().f()) {
            return;
        }
        IronLog.INTERNAL.verbose("network availability changed to - " + z);
        if (c(z)) {
            a(z, false, (p7<?>) null);
        }
    }

    public void a(boolean z, boolean z2, p7<?> p7Var) {
        synchronized (this.x) {
            Boolean bool = this.z;
            if (bool == null || bool.booleanValue() != z) {
                this.z = Boolean.valueOf(z);
                long time = 0;
                if (this.y != 0) {
                    time = new Date().getTime() - this.y;
                }
                this.y = new Date().getTime();
                this.s.g.a(z, time, z2);
                AdInfo adInfoF = p7Var != null ? p7Var.f() : this.A;
                this.A = adInfoF;
                j2 j2Var = this.t;
                if (!z) {
                    adInfoF = null;
                }
                j2Var.a(z, adInfoF);
            }
        }
    }

    public boolean a(f fVar, f fVar2) {
        boolean z;
        synchronized (this.x) {
            if (this.p == fVar) {
                IronLog.INTERNAL.verbose("expected state = " + fVar + ", state to set = " + fVar2);
                z = true;
                this.p = fVar2;
            } else {
                IronLog.INTERNAL.verbose("wrong state, current state = " + this.p + ", expected state = " + fVar);
                z = false;
            }
        }
        return z;
    }

    public String b(String str) {
        String str2 = this.o.b().name() + " state:" + this.p;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str2 + " - " + str;
    }

    public abstract JSONObject b(NetworkSettings networkSettings);

    @Override // com.ironsource.jm
    public void b() {
        IronLog.INTERNAL.verbose(i());
        A();
    }

    public void b(l5 l5Var, String str) {
        if (l5Var == null) {
            IronLog.INTERNAL.error(b("reportImpressionDataToPublisher - no auctionResponseItem or listener"));
            c2 c2Var = this.s;
            if (c2Var != null) {
                c2Var.k.g("reportImpressionDataToPublisher - no auctionResponseItem or listener");
                return;
            }
            return;
        }
        ImpressionData impressionDataA = l5Var.a(str);
        if (impressionDataA != null) {
            for (ImpressionDataListener impressionDataListener : new HashSet(this.B.a())) {
                IronLog.CALLBACK.info(b("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + impressionDataA));
                impressionDataListener.onImpressionSuccess(impressionDataA);
            }
        }
    }

    @Override // com.ironsource.p2
    public void b(p7<?> p7Var) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b(p7Var.k()));
        this.s.j.g(n());
        this.a.a(p7Var);
        this.a.b(p7Var);
        this.l.a(p7Var);
        if (this.l.b(p7Var)) {
            ironLog.verbose(b(p7Var.c() + " was session capped"));
            p7Var.N();
            IronSourceUtils.sendAutomationLog(p7Var.c() + " was session capped");
        }
        this.F.a(ContextProvider.getInstance().getApplicationContext(), n(), this.o.b());
        if (this.E.b(ContextProvider.getInstance().getApplicationContext(), this.i, this.o.b())) {
            ironLog.verbose(b("placement " + n() + " is capped"));
            this.s.j.b(n(), null);
        }
        this.D.b(this.o.b());
        if (this.o.q()) {
            l5 l5VarI = p7Var.i();
            this.c.a(l5VarI, p7Var.l(), this.h, n());
            this.b.put(p7Var.c(), com.ironsource.mediationsdk.h.a.e);
            if (H()) {
                b(l5VarI, n());
            }
        }
        g(p7Var);
        if (this.o.h().e()) {
            b(false);
        }
        this.q.h();
    }

    public void b(boolean z) {
        a(false, z, (p7<?>) null);
    }

    public boolean c() {
        ck ckVar = this.J;
        if (ckVar == null || ckVar == Thread.currentThread()) {
            return false;
        }
        return this.o.l();
    }

    @Override // com.ironsource.p2
    public void e(p7<?> p7Var) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b(p7Var.k()));
        if (!p7Var.h().equals(this.a.c())) {
            ironLog.error(b("invoked from " + p7Var.c() + " with state = " + this.p + " auctionId: " + p7Var.h() + " and the current id is " + this.a.c()));
            kv kvVar = this.s.k;
            StringBuilder sb = new StringBuilder();
            sb.append("onAdLoadSuccess invoked with state = ");
            sb.append(this.p);
            kvVar.o(sb.toString());
            return;
        }
        if (this.o.m()) {
            List listB = this.a.b();
            ow owVar = new ow(this.o);
            boolean zA = owVar.a(p7Var, listB);
            synchronized (this.x) {
                if (zA && w()) {
                    i(p7Var);
                } else if (owVar.a(listB)) {
                    i(owVar.c(listB));
                }
            }
        }
        this.b.put(p7Var.c(), com.ironsource.mediationsdk.h.a.c);
        if (a(f.LOADING, f.READY_TO_SHOW)) {
            long jA = fb.a(this.n);
            if (v()) {
                this.s.g.a(jA);
            } else {
                this.s.g.a(jA, q());
            }
            if (this.o.h().e()) {
                this.r.a(0L);
            }
            if (!this.o.m()) {
                i(p7Var);
            }
            h(p7Var);
        }
    }

    @Override // com.ironsource.p2
    public void f(p7<?> p7Var) {
        IronLog.INTERNAL.verbose(b(p7Var.k()));
        this.s.j.a(n());
        this.t.a(this.i, p7Var.f());
    }

    public abstract j2 g();

    public void g(p7<?> p7Var) {
        this.t.d(p7Var.f());
    }

    public o2 h() {
        return new o2(this.o.h(), this);
    }

    public void h(p7<?> p7Var) {
        if (this.o.h().f()) {
            a(p7Var, p7Var.f());
        } else {
            a(true, false, p7Var);
        }
    }

    public String i() {
        return b((String) null);
    }

    public void i(p7<?> p7Var) {
        if (this.o.q() && this.I.compareAndSet(false, true)) {
            l5 l5VarI = p7Var.i();
            this.c.a(l5VarI, p7Var.l(), this.h);
            ArrayList arrayList = new ArrayList();
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (Smash smash : this.a.b()) {
                arrayList.add(smash.c());
                concurrentHashMap.put(smash.c(), smash.i());
            }
            this.c.a(arrayList, concurrentHashMap, p7Var.l(), this.h, l5VarI);
        }
    }

    public UUID k() {
        return this.w;
    }

    public abstract String l();

    public String m() {
        return "fallback_" + System.currentTimeMillis();
    }

    public String n() {
        Placement placement = this.i;
        return placement == null ? VersionInfo.MAVEN_GROUP : placement.getPlacementName();
    }

    public abstract String o();

    public boolean q() {
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u() {
        return false;
    }

    public abstract boolean v();

    public boolean w() {
        boolean z;
        synchronized (this.x) {
            f fVar = this.p;
            z = fVar == f.LOADING || fVar == f.READY_TO_SHOW;
        }
        return z;
    }

    public boolean x() {
        boolean z;
        synchronized (this.x) {
            z = this.p == f.READY_TO_SHOW;
        }
        return z;
    }

    public boolean y() {
        boolean z;
        synchronized (this.x) {
            z = this.p == f.AUCTION;
        }
        return z;
    }

    public boolean z() {
        boolean z;
        synchronized (this.x) {
            z = this.p == f.LOADING;
        }
        return z;
    }
}
