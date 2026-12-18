package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.cl;
import com.ironsource.cr;
import com.ironsource.dl;
import com.ironsource.dr;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.er;
import com.ironsource.fg;
import com.ironsource.gr;
import com.ironsource.hg;
import com.ironsource.ho;
import com.ironsource.hq;
import com.ironsource.hr;
import com.ironsource.kc;
import com.ironsource.l5;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.n5;
import com.ironsource.n9;
import com.ironsource.q4;
import com.ironsource.qm;
import com.ironsource.sk;
import com.ironsource.v7;
import com.ironsource.vs;
import com.ironsource.wb;
import com.ironsource.y0;
import com.ironsource.y7;
import com.ironsource.z7;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
class q extends m implements cl, hr, q4, hg, ho, com.ironsource.o {
    private e A;
    private long B;
    private Boolean C;
    private final Object D;
    private kc E;
    private final long F;
    private final fg.a G;
    private final fg H;
    private dl e;
    private ConcurrentHashMap<String, l5> f;
    private ConcurrentHashMap<String, h.a> g;
    private l5 h;
    private h i;
    private com.ironsource.mediationsdk.e j;
    private JSONObject k;
    private gr l;
    private boolean m;
    private boolean n;
    private long o;
    private String p;
    private int q;
    private NetworkStateReceiver r;
    private boolean s;
    private final ConcurrentHashMap<String, r> t;
    private vs u;
    private int v;
    private String w;
    private int x;
    private boolean y;
    private boolean z;

    public class a implements Runnable {
        public final /* synthetic */ NetworkSettings a;
        public final /* synthetic */ cr b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        public a(NetworkSettings networkSettings, cr crVar, String str, String str2) {
            this.a = networkSettings;
            this.b = crVar;
            this.c = str;
            this.d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            q.this.a(this.a, this.b, this.c, this.d);
        }
    }

    public class b extends TimerTask {
        public b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            q.this.j();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            q.this.d("makeAuction()");
            q.this.o = new Date().getTime();
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            q.this.b(map, arrayList, sb, arrayList2);
            q.this.a(map, arrayList, sb, arrayList2);
        }
    }

    public class d implements y7.b {
        public final /* synthetic */ Map a;
        public final /* synthetic */ StringBuilder b;
        public final /* synthetic */ List c;

        public d(Map map, StringBuilder sb, List list) {
            this.a = map;
            this.b = sb;
            this.c = list;
        }

        @Override // com.ironsource.y7.b
        public void a(List<z7> list, long j, List<String> list2) {
            q.this.c(1321, sk.a(new Object[][]{new Object[]{"duration", Long.valueOf(j)}}));
            for (z7 z7Var : list) {
                r rVar = (r) q.this.t.get(z7Var.c());
                if (z7Var.a() != null) {
                    this.a.put(z7Var.c(), z7Var.a());
                    StringBuilder sb = this.b;
                    sb.append(z7Var.d());
                    sb.append(z7Var.c());
                    sb.append(",");
                    if (rVar != null) {
                        rVar.a(1021, new Object[][]{new Object[]{"duration", Long.valueOf(z7Var.e())}});
                    }
                } else if (rVar != null) {
                    rVar.a(1022, new Object[][]{new Object[]{"duration", Long.valueOf(z7Var.e())}, new Object[]{com.ironsource.sdk.controller.f.b.f, z7Var.b()}});
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                r rVar2 = (r) q.this.t.get(it.next());
                if (rVar2 != null) {
                    rVar2.a(1023, new Object[][]{new Object[]{"duration", Long.valueOf(j)}});
                }
            }
            q.this.a((Map<String, Object>) this.a, (List<String>) this.c, this.b.toString());
        }

        @Override // com.ironsource.y7.b
        public void onFailure(String str) {
            q.this.c(1322, sk.a(new Object[][]{new Object[]{com.ironsource.sdk.controller.f.b.f, str}}));
            q.this.a((Map<String, Object>) this.a, (List<String>) this.c, this.b.toString());
        }
    }

    public enum e {
        RV_STATE_INITIATING,
        RV_STATE_AUCTION_IN_PROGRESS,
        RV_STATE_NOT_LOADED,
        RV_STATE_LOADING_SMASHES,
        RV_STATE_READY_TO_SHOW
    }

    public q(List<NetworkSettings> list, cr crVar, String str, String str2, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        super(hashSet, ironSourceSegment);
        this.p = VersionInfo.MAVEN_GROUP;
        this.s = false;
        this.v = 1;
        this.D = new Object();
        this.G = qm.M().m();
        this.H = qm.S().B();
        long time = new Date().getTime();
        c(81312, sk.a(new Object[][]{new Object[]{"ext1", "LWS_RV"}}));
        a(e.RV_STATE_INITIATING);
        this.C = null;
        this.x = crVar.g();
        this.y = crVar.j();
        this.w = VersionInfo.MAVEN_GROUP;
        this.k = null;
        n5 n5VarK = crVar.k();
        this.z = false;
        this.e = new dl(crVar.k().f(), crVar.k().i());
        this.f = new ConcurrentHashMap<>();
        this.g = new ConcurrentHashMap<>();
        this.B = new Date().getTime();
        this.m = n5VarK.g() > 0;
        this.n = n5VarK.n();
        if (this.m) {
            this.j = new com.ironsource.mediationsdk.e(IronSource.AD_UNIT.REWARDED_VIDEO, n5VarK, this);
        }
        this.l = new gr(n5VarK, this);
        ConcurrentHashMap<String, r> concurrentHashMap = new ConcurrentHashMap<>();
        this.t = concurrentHashMap;
        a(list, crVar, str, str2);
        this.i = new h(list, n5VarK.c());
        vs vsVar = new vs();
        this.u = vsVar;
        vsVar.a(new ArrayList(concurrentHashMap.values()));
        this.E = new kc(crVar.c(), this);
        this.F = crVar.l();
        c(81313, sk.a(new Object[][]{new Object[]{"duration", Long.valueOf(new Date().getTime() - time)}}));
        a(n5VarK.k());
    }

    private String a(l5 l5Var) {
        String string;
        r rVar = this.t.get(l5Var.c());
        if (rVar != null) {
            string = Integer.toString(rVar.g());
        } else {
            string = TextUtils.isEmpty(l5Var.k()) ? "1" : MBridgeConstans.API_REUQEST_CATEGORY_APP;
        }
        return string + l5Var.c();
    }

    private void a(int i) {
        a(i, (Map<String, Object>) null, true, true);
    }

    private void a(int i, Map<String, Object> map) {
        a(i, map, false, true);
    }

    private void a(int i, Map<String, Object> map, boolean z, boolean z2) {
        HashMap map2 = new HashMap();
        map2.put("provider", "Mediation");
        map2.put("programmatic", 2);
        if (z2 && !TextUtils.isEmpty(this.e.d())) {
            map2.put(com.ironsource.mediationsdk.d.c, this.e.d());
        }
        JSONObject jSONObject = this.k;
        if (jSONObject != null && jSONObject.length() > 0) {
            map2.put(com.ironsource.mediationsdk.d.i, this.k);
        }
        if (z && !TextUtils.isEmpty(this.w)) {
            map2.put("placement", this.w);
        }
        if (c(i)) {
            er.i().a(map2, this.q, this.p);
        }
        map2.put("sessionDepth", Integer.valueOf(this.v));
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    map2.putAll(map);
                }
            } catch (Exception e2) {
                n9.d().a(e2);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: RV sendMediationEvent " + Log.getStackTraceString(e2), 3);
            }
        }
        er.i().a(new wb(i, new JSONObject(map2)));
    }

    private void a(long j) {
        Map<String, Object> mapA;
        if (this.u.a()) {
            d("all smashes are capped");
            mapA = sk.a(new Object[][]{new Object[]{"errorCode", 80001}, new Object[]{com.ironsource.sdk.controller.f.b.f, "all smashes are capped"}});
        } else {
            a(IronSource.AD_UNIT.REWARDED_VIDEO);
            if (this.m) {
                if (!this.g.isEmpty()) {
                    this.i.a(this.g);
                    this.g.clear();
                }
                new Timer().schedule(new b(), j);
                return;
            }
            d("auction fallback flow starting");
            k();
            if (!this.e.c().isEmpty()) {
                b(y0.a.b);
                i();
                return;
            } else {
                d("loadSmashes -  waterfall is empty");
                mapA = sk.a(new Object[][]{new Object[]{"errorCode", 80004}, new Object[]{com.ironsource.sdk.controller.f.b.f, "waterfall is empty"}});
            }
        }
        a(81001, mapA);
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(NetworkSettings networkSettings, cr crVar, String str, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(String.format("Start initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
        AbstractAdapter abstractAdapterA = com.ironsource.mediationsdk.c.b().a(networkSettings, networkSettings.getRewardedVideoSettings(), false);
        if (abstractAdapterA != null) {
            r rVar = new r(str, str2, networkSettings, this, crVar.h(), abstractAdapterA, this.v);
            this.t.put(rVar.c(), rVar);
        }
        ironLog.verbose(String.format("Done initializing provider %s on thread %s", networkSettings.getProviderInstanceName(), Thread.currentThread().getName()));
    }

    private void a(e eVar) {
        d("current state=" + this.A + ", new state=" + eVar);
        this.A = eVar;
    }

    private void a(r rVar, String str) {
        String str2 = rVar.c() + " : " + str;
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK, "LWSProgRvManager: " + str2, 0);
    }

    private void a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 3);
    }

    private void a(List<NetworkSettings> list, cr crVar, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<NetworkSettings> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new a(it.next(), crVar, str, str2));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(crVar.f(), crVar.o(), arrayList);
    }

    private void a(List<l5> list, String str, JSONObject jSONObject) {
        this.f.clear();
        this.g.clear();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        StringBuilder sb = new StringBuilder();
        for (l5 l5Var : list) {
            sb.append(a(l5Var) + ",");
            r rVar = this.t.get(l5Var.c());
            if (rVar != null) {
                AbstractAdapter abstractAdapterA = com.ironsource.mediationsdk.c.b().a(((y) rVar).b.h());
                if (abstractAdapterA != null) {
                    r rVar2 = new r(rVar, this, abstractAdapterA, this.v, str, jSONObject, this.q, this.p);
                    rVar2.a(true);
                    copyOnWriteArrayList.add(rVar2);
                    this.f.put(rVar2.c(), l5Var);
                    this.g.put(l5Var.c(), h.a.a);
                }
            } else {
                d("updateWaterfall() - could not find matching smash for auction response item " + l5Var.c());
            }
        }
        this.e.a(copyOnWriteArrayList, str);
        if (this.e.a()) {
            a(81318, sk.a(new Object[][]{new Object[]{com.ironsource.sdk.controller.f.b.f, "waterfalls hold too many with size=" + this.e.e()}}));
        }
        d("updateWaterfall() - next waterfall is " + sb.toString());
        if (sb.length() == 0) {
            d("Updated waterfall is empty");
        }
        a(1311, sk.a(new Object[][]{new Object[]{"ext1", sb.toString()}}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, String str) {
        if (map.keySet().size() == 0 && list.size() == 0) {
            c(dr.c.e, sk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(dr.a.d)}, new Object[]{"duration", 0}}));
            d("makeAuction() failed - No candidates available for auctioning");
            h();
            return;
        }
        d("makeAuction() - request waterfall is: " + str);
        b(y0.a.b);
        b(1300);
        c(1310, sk.a(new Object[][]{new Object[]{"ext1", str.toString()}}));
        this.j.a(ContextProvider.getInstance().getApplicationContext(), map, list, this.i, this.v, ((m) this).c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb, List<v7> list2) {
        if (list2.isEmpty()) {
            a(map, list, sb.toString());
            return;
        }
        y7 y7Var = new y7();
        d dVar = new d(map, sb, list);
        b(1320);
        y7Var.a(list2, dVar, this.F, TimeUnit.MILLISECONDS);
    }

    private void a(boolean z, Map<String, Object> map) {
        synchronized (this.D) {
            Boolean bool = this.C;
            if (bool == null || bool.booleanValue() != z) {
                this.C = Boolean.valueOf(z);
                long time = new Date().getTime() - this.B;
                this.B = new Date().getTime();
                if (map == null) {
                    map = new HashMap<>();
                }
                map.put("duration", Long.valueOf(time));
                a(z ? 1111 : 1112, map);
                hq hqVarA = hq.a();
                dl dlVar = this.e;
                hqVarA.a(z, dlVar.a(dlVar.d()));
            }
        }
    }

    private void b(int i) {
        a(i, (Map<String, Object>) null, false, false);
    }

    private void b(int i, Map<String, Object> map) {
        a(i, map, true, true);
    }

    private void b(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, str, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Map<String, Object> map, List<String> list, StringBuilder sb, List<v7> list2) {
        for (r rVar : this.t.values()) {
            if (!this.u.b(rVar) && this.e.b(rVar)) {
                if (rVar.p()) {
                    list2.add(new v7(rVar.g(), rVar.c(), null, rVar, null, null));
                } else {
                    list.add(rVar.c());
                    sb.append(rVar.g() + rVar.c() + ",");
                }
            }
        }
    }

    private void b(boolean z) {
        a(z, (Map<String, Object>) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i, Map<String, Object> map) {
        a(i, map, false, false);
    }

    private void c(r rVar, Placement placement) {
        d("showVideo()");
        this.u.a(rVar);
        if (this.u.b(rVar)) {
            rVar.B();
            IronSourceUtils.sendAutomationLog(rVar.c() + " rewarded video is now session capped");
        }
        fg.a aVar = this.G;
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        String placementName = placement.getPlacementName();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        aVar.a(applicationContext, placementName, ad_unit);
        if (this.H.b(ContextProvider.getInstance().getApplicationContext(), placement, ad_unit)) {
            a(1400);
        }
        this.E.a();
        rVar.a(placement);
    }

    private void c(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: " + str, 3);
    }

    private boolean c(int i) {
        return i == 1003 || i == 1302 || i == 1301 || i == 1303;
    }

    private boolean c(boolean z) {
        Boolean bool = this.C;
        if (bool == null) {
            return false;
        }
        return (z && !bool.booleanValue() && d()) || (!z && this.C.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager: " + str, 0);
    }

    private List<l5> g() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (r rVar : this.t.values()) {
            if (!rVar.p() && !this.u.b(rVar) && this.e.b(rVar)) {
                copyOnWriteArrayList.add(new l5(rVar.c()));
            }
        }
        return copyOnWriteArrayList;
    }

    private void g(r rVar) {
        String strK = this.f.get(rVar.c()).k();
        JSONObject jSONObjectA = this.f.get(rVar.c()).a();
        rVar.c(strK);
        rVar.a(strK, jSONObjectA);
    }

    private void h() {
        a(e.RV_STATE_NOT_LOADED);
        if (!this.z) {
            b(false);
        }
        this.l.a();
    }

    private void i() {
        if (this.e.c().isEmpty()) {
            d("loadSmashes -  waterfall is empty");
            a(81001, sk.a(new Object[][]{new Object[]{"errorCode", 80004}, new Object[]{com.ironsource.sdk.controller.f.b.f, "waterfall is empty"}}));
            h();
            return;
        }
        a(e.RV_STATE_LOADING_SMASHES);
        int i = 0;
        for (int i2 = 0; i2 < this.e.c().size() && i < this.x; i2++) {
            r rVar = (r) this.e.c().get(i2);
            if (rVar.h()) {
                if (this.y && rVar.p()) {
                    if (i != 0) {
                        String str = "Advanced Loading: Won't start loading bidder " + rVar.c() + " as a non bidder is being loaded";
                        d(str);
                        IronSourceUtils.sendAutomationLog(str);
                        return;
                    }
                    String str2 = "Advanced Loading: Starting to load bidder " + rVar.c() + ". No other instances will be loaded at the same time.";
                    d(str2);
                    IronSourceUtils.sendAutomationLog(str2);
                    g(rVar);
                    return;
                }
                g(rVar);
                i++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        synchronized (this.D) {
            e eVar = this.A;
            e eVar2 = e.RV_STATE_AUCTION_IN_PROGRESS;
            if (eVar != eVar2) {
                a(eVar2);
                AsyncTask.execute(new c());
            }
        }
    }

    private void k() {
        a(g(), "fallback_" + System.currentTimeMillis(), this.k);
    }

    public void a() {
        a(e.RV_STATE_NOT_LOADED);
        a(false, sk.a(new Object[][]{new Object[]{"errorCode", 1057}, new Object[]{com.ironsource.sdk.controller.f.b.f, "loaded ads are expired"}}));
        a(0L);
    }

    @Override // com.ironsource.q4
    public void a(int i, String str, int i2, String str2, long j) {
        String str3 = "Auction failed (error " + i + " - " + str + ")";
        d(str3);
        IronSourceUtils.sendAutomationLog("RV: " + str3);
        this.q = i2;
        this.p = str2;
        this.k = null;
        if (this.n) {
            d("Moving to fallback waterfall");
            k();
        }
        a(dr.c.e, TextUtils.isEmpty(str) ? sk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(i)}, new Object[]{"duration", Long.valueOf(j)}}) : sk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(i)}, new Object[]{com.ironsource.sdk.controller.f.b.f, str}, new Object[]{"duration", Long.valueOf(j)}}));
        i();
    }

    @Override // com.ironsource.hg
    public void a(Activity activity, Placement placement) {
        synchronized (this.D) {
            try {
                if (placement == null) {
                    a("showRewardedVideo error: empty default placement");
                    IronSourceError ironSourceError = new IronSourceError(1021, "showRewardedVideo error: empty default placement");
                    hq hqVarA = hq.a();
                    dl dlVar = this.e;
                    hqVarA.a(ironSourceError, dlVar.a(dlVar.d()));
                    a(1113, sk.a(new Object[][]{new Object[]{"errorCode", 1021}, new Object[]{com.ironsource.sdk.controller.f.b.f, "showRewardedVideo error: empty default placement"}}), false, true);
                    return;
                }
                this.w = placement.getPlacementName();
                b("showRewardedVideo(" + placement + ")");
                r rVar = null;
                b(1100, activity != null ? sk.a(new Object[][]{new Object[]{"ext1", "init_context_flow"}}) : null);
                if (this.z) {
                    a("showRewardedVideo error: can't show ad while an ad is already showing");
                    IronSourceError ironSourceError2 = new IronSourceError(1022, "showRewardedVideo error: can't show ad while an ad is already showing");
                    hq hqVarA2 = hq.a();
                    dl dlVar2 = this.e;
                    hqVarA2.a(ironSourceError2, dlVar2.a(dlVar2.d()));
                    b(1113, sk.a(new Object[][]{new Object[]{"errorCode", 1022}, new Object[]{com.ironsource.sdk.controller.f.b.f, "showRewardedVideo error: can't show ad while an ad is already showing"}}));
                    return;
                }
                if (this.A != e.RV_STATE_READY_TO_SHOW) {
                    a("showRewardedVideo error: show called while no ads are available");
                    IronSourceError ironSourceError3 = new IronSourceError(1023, "showRewardedVideo error: show called while no ads are available");
                    hq hqVarA3 = hq.a();
                    dl dlVar3 = this.e;
                    hqVarA3.a(ironSourceError3, dlVar3.a(dlVar3.d()));
                    b(1113, sk.a(new Object[][]{new Object[]{"errorCode", 1023}, new Object[]{com.ironsource.sdk.controller.f.b.f, "showRewardedVideo error: show called while no ads are available"}}));
                    return;
                }
                if (this.H.b(ContextProvider.getInstance().getApplicationContext(), placement, IronSource.AD_UNIT.REWARDED_VIDEO)) {
                    String str = "showRewardedVideo error: placement " + this.w + " is capped";
                    a(str);
                    IronSourceError ironSourceError4 = new IronSourceError(524, str);
                    hq hqVarA4 = hq.a();
                    dl dlVar4 = this.e;
                    hqVarA4.a(ironSourceError4, dlVar4.a(dlVar4.d()));
                    b(1113, sk.a(new Object[][]{new Object[]{"errorCode", 524}, new Object[]{com.ironsource.sdk.controller.f.b.f, str}}));
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer();
                for (r rVar2 : this.e.c()) {
                    if (rVar2.A()) {
                        this.z = true;
                        rVar2.b(true);
                        a(e.RV_STATE_NOT_LOADED);
                        rVar = rVar2;
                        break;
                    }
                    if (rVar2.e() != null) {
                        stringBuffer.append(rVar2.c() + ":" + rVar2.e() + ",");
                    }
                    rVar2.b(false);
                }
                if (rVar != null) {
                    c(rVar, placement);
                    return;
                }
                d("showRewardedVideo(): No ads to show");
                hq hqVarA5 = hq.a();
                IronSourceError ironSourceErrorBuildNoAdsToShowError = ErrorBuilder.buildNoAdsToShowError("Rewarded Video");
                dl dlVar5 = this.e;
                hqVarA5.a(ironSourceErrorBuildNoAdsToShowError, dlVar5.a(dlVar5.d()));
                HashMap map = new HashMap();
                map.put("errorCode", 509);
                map.put(com.ironsource.sdk.controller.f.b.f, "showRewardedVideo(): No ads to show");
                if (stringBuffer.length() != 0) {
                    map.put("ext1", stringBuffer.toString());
                }
                b(1113, map);
                this.l.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(IronSourceError ironSourceError, r rVar) {
        l5 l5Var;
        if (this.m && (l5Var = this.f.get(rVar.c())) != null) {
            dl dlVar = this.e;
            dlVar.a(dlVar.d(), l5Var.a(this.w), l5Var.d());
        }
        a(rVar, "onRewardedVideoAdShowFailed error=" + ironSourceError.getErrorMessage());
        this.z = false;
        b(1113, sk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(ironSourceError.getErrorCode())}, new Object[]{com.ironsource.sdk.controller.f.b.f, ironSourceError.getErrorMessage()}}));
        hq.a().a(ironSourceError, this.e.a(rVar.u()));
        this.g.put(rVar.c(), h.a.d);
        if (this.A != e.RV_STATE_READY_TO_SHOW) {
            b(false);
        }
        this.l.b();
    }

    public void a(r rVar) {
        a(rVar, "onRewardedVideoAdStarted");
        hq.a().c();
    }

    public void a(r rVar, Placement placement) {
        a(rVar, "onRewardedVideoAdRewarded");
        hq.a().b(placement, this.e.a(rVar.u()));
    }

    @Override // com.ironsource.q4
    public void a(List<l5> list, String str, l5 l5Var, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2) {
        d("makeAuction(): success");
        this.h = l5Var;
        this.q = i;
        this.k = jSONObject;
        this.p = VersionInfo.MAVEN_GROUP;
        if (!TextUtils.isEmpty(str2)) {
            a(88002, sk.a(new Object[][]{new Object[]{"errorCode", Integer.valueOf(i2)}, new Object[]{com.ironsource.sdk.controller.f.b.f, str2}}));
        }
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        a(jSONObject2, ad_unit);
        if (((m) this).b.a(ad_unit)) {
            a(1303, sk.a(new Object[][]{new Object[]{com.ironsource.mediationsdk.d.c, str}}));
            h();
        } else {
            a(list, str, this.k);
            a(1302, sk.a(new Object[][]{new Object[]{"duration", Long.valueOf(j)}}));
            i();
        }
    }

    @Override // com.ironsource.ho
    public void a(boolean z) {
        if (this.s) {
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "Network Availability Changed To: " + z, 0);
            if (c(z)) {
                b(z);
            }
        }
    }

    @Override // com.ironsource.hr
    public void b() {
        d("onLoadTriggered: RV load was triggered in " + this.A + " state");
        a(0L);
    }

    public void b(r rVar) {
        a(rVar, "onRewardedVideoAdClosed, mediation state: " + this.A.name());
        hq.a().b(this.e.a(rVar.u()));
        this.z = false;
        boolean z = this.A == e.RV_STATE_READY_TO_SHOW;
        StringBuilder sb = new StringBuilder();
        if (z) {
            for (r rVar2 : this.e.c()) {
                if (rVar2.y()) {
                    sb.append(rVar2.c() + ";");
                }
            }
        }
        Object[][] objArr = new Object[1][];
        Object[] objArr2 = new Object[2];
        objArr2[0] = "ext1";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("otherRVAvailable = ");
        sb2.append(sb.length() > 0 ? "true|" + ((Object) sb) : com.ironsource.mediationsdk.metadata.a.h);
        objArr2[1] = sb2.toString();
        objArr[0] = objArr2;
        rVar.b(dr.a.g, objArr);
        if (rVar.equals(this.e.f())) {
            this.e.a(null);
            if (this.A != e.RV_STATE_READY_TO_SHOW) {
                b(false);
            }
        }
    }

    public void b(r rVar, Placement placement) {
        a(rVar, "onRewardedVideoAdClicked");
        hq.a().a(placement, this.e.a(rVar.u()));
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00d1 */
    /* JADX WARN: Code duplicated, block: B:87:0x0058 */
    public void c(r rVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        synchronized (this.D) {
            a(rVar, "onLoadError mState=" + this.A);
            if (rVar.u() == this.e.d() && this.A != e.RV_STATE_AUCTION_IN_PROGRESS) {
                this.g.put(rVar.c(), h.a.b);
                e eVar = this.A;
                if (eVar == e.RV_STATE_LOADING_SMASHES || eVar == e.RV_STATE_READY_TO_SHOW) {
                    boolean z = false;
                    boolean z2 = false;
                    for (r rVar2 : this.e.c()) {
                        if (rVar2.h()) {
                            if (this.y && rVar2.p()) {
                                if (z || z2) {
                                    String str = "Advanced Loading: Won't start loading bidder " + rVar2.c() + " as " + (z ? "a non bidder is being loaded" : "a non bidder was already loaded successfully");
                                    d(str);
                                    IronSourceUtils.sendAutomationLog(str);
                                    break;
                                }
                                String str2 = "Advanced Loading: Starting to load bidder " + rVar2.c() + ". No other instances will be loaded at the same time.";
                                d(str2);
                                IronSourceUtils.sendAutomationLog(str2);
                                if (this.f.get(rVar2.c()) != null) {
                                    copyOnWriteArrayList.add(rVar2);
                                    if (this.y) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                                continue;
                            } else if (this.f.get(rVar2.c()) != null) {
                                copyOnWriteArrayList.add(rVar2);
                                if (this.y || !rVar.p() || rVar2.p() || copyOnWriteArrayList.size() >= this.x) {
                                    break;
                                } else {
                                    z = true;
                                }
                            } else {
                                continue;
                            }
                        } else if (rVar2.z()) {
                            z = true;
                        } else if (rVar2.A()) {
                            z2 = true;
                        }
                    }
                    if (copyOnWriteArrayList.size() == 0 && !z2 && !z) {
                        d("onLoadError(): No other available smashes");
                        if (!this.z) {
                            b(false);
                        }
                        a(81001, sk.a(new Object[][]{new Object[]{"errorCode", 509}, new Object[]{com.ironsource.sdk.controller.f.b.f, "Mediation No fill"}}));
                        a(e.RV_STATE_NOT_LOADED);
                        this.l.a();
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        g((r) it.next());
                    }
                    return;
                }
                return;
            }
            d("onLoadError was invoked with auctionId:" + rVar.u() + " and the current id is " + this.e.d());
            StringBuilder sb = new StringBuilder();
            sb.append("loadError wrong auction ID ");
            sb.append(this.A);
            rVar.a(81315, new Object[][]{new Object[]{"errorCode", 4}, new Object[]{com.ironsource.sdk.controller.f.b.f, sb.toString()}});
        }
    }

    public void d(r rVar) {
        this.e.a(rVar);
        this.v++;
        a(rVar, "onRewardedVideoAdOpened");
        if (this.m) {
            l5 l5Var = this.f.get(rVar.c());
            if (l5Var != null) {
                dl dlVar = this.e;
                dlVar.a(dlVar.d(), l5Var.a(this.w), l5Var.d());
                this.j.a(l5Var, rVar.g(), this.h, this.w);
                this.g.put(rVar.c(), h.a.e);
                a(l5Var, this.w);
            } else {
                String strC = rVar.c();
                c("onRewardedVideoAdOpened showing instance " + strC + " missing from waterfall");
                StringBuilder sb = new StringBuilder();
                sb.append("Showing missing ");
                sb.append(this.A);
                a(81317, sk.a(new Object[][]{new Object[]{"errorCode", 1011}, new Object[]{com.ironsource.sdk.controller.f.b.f, sb.toString()}, new Object[]{"ext1", strC}}));
            }
        }
        hq.a().c(this.e.a(rVar.u()));
        b(false);
        this.l.c();
    }

    @Override // com.ironsource.hg
    public boolean d() {
        if ((!this.s || IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) && this.A == e.RV_STATE_READY_TO_SHOW && !this.z) {
            Iterator it = this.e.c().iterator();
            while (it.hasNext()) {
                if (((r) it.next()).A()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void e(r rVar) {
        synchronized (this.D) {
            a(rVar, "onLoadSuccess mState=" + this.A);
            if (rVar.u() == this.e.d() && this.A != e.RV_STATE_AUCTION_IN_PROGRESS) {
                this.g.put(rVar.c(), h.a.c);
                e eVar = this.A;
                e eVar2 = e.RV_STATE_LOADING_SMASHES;
                if (eVar == eVar2) {
                    a(e.RV_STATE_READY_TO_SHOW);
                    a(1003, sk.a(new Object[][]{new Object[]{"duration", Long.valueOf(new Date().getTime() - this.o)}}));
                    this.E.a(0L);
                    if (this.m) {
                        l5 l5Var = this.f.get(rVar.c());
                        if (l5Var != null) {
                            dl dlVar = this.e;
                            dlVar.a(dlVar.d(), l5Var.a(VersionInfo.MAVEN_GROUP), l5Var.d());
                            this.j.a(l5Var, rVar.g(), this.h);
                            this.j.a(this.e.c(), this.f, rVar.g(), this.h, l5Var);
                        } else {
                            String strC = rVar.c();
                            c("onLoadSuccess winner instance " + strC + " missing from waterfall. auctionId: " + rVar.u() + " and the current id is " + this.e.d());
                            Object[] objArr = {"errorCode", Integer.valueOf(dr.a.i)};
                            StringBuilder sb = new StringBuilder();
                            sb.append("Loaded missing ");
                            sb.append(eVar2);
                            a(81317, sk.a(new Object[][]{objArr, new Object[]{com.ironsource.sdk.controller.f.b.f, sb.toString()}, new Object[]{"ext1", strC}}));
                        }
                    }
                    b(true);
                }
                return;
            }
            d("onLoadSuccess was invoked with auctionId: " + rVar.u() + " and the current id is " + this.e.d());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onLoadSuccess wrong auction ID ");
            sb2.append(this.A);
            rVar.a(81315, new Object[][]{new Object[]{"errorCode", 2}, new Object[]{com.ironsource.sdk.controller.f.b.f, sb2.toString()}});
        }
    }

    public void f(r rVar) {
        a(rVar, "onRewardedVideoAdEnded");
        hq.a().b();
    }

    @Override // com.ironsource.hg
    public void shouldTrackNetworkState(Context context, boolean z) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "LWSProgRvManager Should Track Network State: " + z, 0);
        try {
            this.s = z;
            if (z) {
                if (this.r == null) {
                    this.r = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.r, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.r != null) {
                context.getApplicationContext().unregisterReceiver(this.r);
            }
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error("Got an error from receiver with message: " + e2.getMessage());
        }
    }
}
