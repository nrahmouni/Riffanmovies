package com.ironsource;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.p2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class p7<Listener extends p2> implements NetworkInitializationListener, vt.a, b2, AdapterAdListener, di.b {
    public k1 a;
    public Listener b;
    public BaseAdAdapter<?, AdapterAdListener> c;
    public c2 d;
    public h e;
    public Placement g;
    public a3 h;
    public JSONObject i;
    public String j;
    public AdData k;
    public Long l;
    public fb m;
    private final l5 o;
    private final xp p;
    private AtomicBoolean f = new AtomicBoolean(false);
    private vt n = new vt(TimeUnit.SECONDS.toMillis(s()));
    public final Object q = new Object();

    public class a extends lr {
        public a() {
        }

        @Override // com.ironsource.lr
        public void a() {
            p7.this.L();
        }
    }

    public class b extends lr {
        public b() {
        }

        @Override // com.ironsource.lr
        public void a() {
            p7.this.K();
        }
    }

    public class c extends lr {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;

        public c(int i, String str) {
            this.a = i;
            this.b = str;
        }

        @Override // com.ironsource.lr
        public void a() {
            p7.this.a(this.a, this.b);
        }
    }

    public class d extends lr {
        public d() {
        }

        @Override // com.ironsource.lr
        public void a() {
            p7.this.I();
        }
    }

    public class e extends lr {
        public final /* synthetic */ AdapterErrorType a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;

        public e(AdapterErrorType adapterErrorType, int i, String str) {
            this.a = adapterErrorType;
            this.b = i;
            this.c = str;
        }

        @Override // com.ironsource.lr
        public void a() {
            p7.this.a(this.a, this.b, this.c);
        }
    }

    public class f extends lr {
        public f() {
        }

        @Override // com.ironsource.lr
        public void a() {
            p7.this.J();
        }
    }

    public class g extends lr {
        public g() {
        }

        @Override // com.ironsource.lr
        public void a() {
            p7.this.H();
        }
    }

    public enum h {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        SHOWING,
        FAILED
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p7(xp xpVar, k1 k1Var, BaseAdAdapter<?, ?> baseAdAdapter, a3 a3Var, l5 l5Var, Listener listener) {
        this.a = k1Var;
        this.b = listener;
        this.d = new c2(k1Var.a(), c2.b.b, this);
        this.h = a3Var;
        this.i = a3Var.c();
        this.c = baseAdAdapter;
        this.o = l5Var;
        this.p = xpVar;
        a(h.NONE);
    }

    private boolean D() {
        return this.e == h.INIT_IN_PROGRESS;
    }

    private void F() {
        IronLog.INTERNAL.verbose(d());
        a(h.LOADING);
        a(false);
        try {
            this.n.a(this);
            G();
        } catch (Throwable th) {
            n9.d().a(th);
            String str = "unexpected error while calling adapter.loadAd() - " + th.getMessage() + " - state = " + this.e;
            IronLog.INTERNAL.error(a(str));
            c2 c2Var = this.d;
            if (c2Var != null) {
                c2Var.k.g(str);
            }
            onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.j.a(j());
        }
        this.b.f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        boolean zO;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        vt vtVar = this.n;
        if (vtVar != null) {
            vtVar.e();
        }
        synchronized (this.q) {
            h hVar = this.e;
            zO = false;
            if (hVar == h.LOADING) {
                long jA = fb.a(this.m);
                ironLog.verbose(a("Load duration = " + jA));
                if (this.d != null) {
                    if (v()) {
                        this.d.g.a(jA);
                    } else {
                        this.d.g.a(jA, false);
                    }
                }
                a(h.LOADED);
                zO = O();
            } else if (hVar != h.FAILED) {
                ironLog.error(a(String.format("unexpected load success for %s, state - %s", k(), this.e)));
                String str = String.format("unexpected load success, state - %s", this.e);
                if (this.d != null) {
                    if (v()) {
                        this.d.k.r(str);
                    } else {
                        this.d.k.o(str);
                    }
                }
            }
        }
        if (zO) {
            this.b.e(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        IronLog.INTERNAL.verbose(d());
        a(h.SHOWING);
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.j.g(j());
        }
        this.b.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        if (D()) {
            vt vtVar = this.n;
            if (vtVar != null) {
                vtVar.e();
            }
            a(h.READY_TO_LOAD);
            F();
            return;
        }
        if (this.e == h.FAILED) {
            return;
        }
        ironLog.error(a(String.format("unexpected init success for %s, state - %s", k(), this.e)));
        if (this.d != null) {
            this.d.k.m(String.format("unexpected init success, state - %s", this.e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        long jA = fb.a(this.m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load duration = " + jA + ", state = " + this.e + ", isBidder = " + w()));
        synchronized (this.q) {
            if (!z()) {
                ironLog.error(a(String.format("unexpected timeout for %s, state - %s, error - %s", k(), this.e, 1025)));
                if (this.d != null) {
                    this.d.k.t(String.format("unexpected timeout, state - %s, error - %s", this.e, 1025));
                }
            } else {
                a(h.FAILED);
                c2 c2Var = this.d;
                if (c2Var != null) {
                    c2Var.g.a(jA, 1025, false);
                    this.d.g.a(jA, 1025, "time out", false);
                }
                this.b.a(ErrorBuilder.buildLoadFailedError("time out"), this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i + ", " + str));
        if (D()) {
            vt vtVar = this.n;
            if (vtVar != null) {
                vtVar.e();
            }
            a(h.FAILED);
            a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i, str, fb.a(this.m));
            this.b.a(new IronSourceError(i, str), this);
            return;
        }
        if (this.e == h.FAILED) {
            return;
        }
        ironLog.error(a(String.format("unexpected init failed for %s, state - %s, error - %s, %s", k(), this.e, Integer.valueOf(i), str)));
        if (this.d != null) {
            this.d.k.l(String.format("unexpected init failed, state - %s, error - %s, %s", this.e, Integer.valueOf(i), str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdapterErrorType adapterErrorType, int i, String str) {
        long jA = fb.a(this.m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("Load duration = " + jA + ", error = " + i + ", " + str));
        vt vtVar = this.n;
        if (vtVar != null) {
            vtVar.e();
        }
        synchronized (this.q) {
            h hVar = this.e;
            if (hVar == h.LOADING) {
                a(adapterErrorType, i, str, jA);
                a(h.FAILED);
                this.b.a(new IronSourceError(i, str), this);
                return;
            }
            if (hVar == h.FAILED) {
                a(adapterErrorType, i, str, jA);
                return;
            }
            if (hVar == h.LOADED && adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED) {
                this.l = Long.valueOf(System.currentTimeMillis());
                ironLog.error(a(String.format("ad expired for %s, state = %s", this.h.f(), this.e)));
                c2 c2Var = this.d;
                if (c2Var != null) {
                    c2Var.k.a(String.format("ad expired, state = %s", this.e));
                }
                return;
            }
            ironLog.error(a(String.format("unexpected load failed for %s, state - %s, error - %s, %s", k(), this.e, Integer.valueOf(i), str)));
            String str2 = String.format("unexpected load failed, state - %s, error - %s, %s", this.e, Integer.valueOf(i), str);
            if (this.d != null) {
                if (v()) {
                    this.d.k.q(str2);
                } else if (this.a.a() != IronSource.AD_UNIT.REWARDED_VIDEO || this.e != h.SHOWING) {
                    this.d.k.n(str2);
                }
            }
        }
    }

    private void a(AdapterErrorType adapterErrorType, int i, String str, long j) {
        if (this.d != null) {
            if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
                if (v()) {
                    this.d.g.b(j, i);
                    return;
                } else {
                    this.d.g.a(j, i);
                    return;
                }
            }
            if (TextUtils.isEmpty(str)) {
                this.d.g.a(j, i, false);
            } else if (v()) {
                this.d.g.a(j, i, str);
            } else {
                this.d.g.a(j, i, str, false);
            }
        }
    }

    private boolean b(z1 z1Var) {
        return new ArrayList(Arrays.asList(z1.e, z1.g, z1.i, z1.j, z1.l, z1.f, z1.h, z1.k, z1.m, z1.X, z1.A, z1.B, z1.z, z1.v, z1.x, z1.n, z1.q, z1.w, z1.C)).contains(z1Var);
    }

    private int o() {
        return 1;
    }

    private int s() {
        l5 l5Var = this.o;
        if (l5Var == null) {
            return this.a.f();
        }
        Integer numF = l5Var.f();
        int iF = (numF == null || numF.intValue() <= 0) ? this.a.f() : numF.intValue();
        IronLog.INTERNAL.verbose(a("Load timeout for " + this.o.c() + " - " + iF + " seconds"));
        return iF;
    }

    public AtomicBoolean A() {
        return this.f;
    }

    public boolean B() {
        return y();
    }

    public boolean C() {
        return this.e == h.SHOWING;
    }

    public void E() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        l5 l5VarI = i();
        String strK = l5VarI.k();
        Map<String, Object> mapA = pk.a(l5VarI.a());
        mapA.put(com.ironsource.mediationsdk.d.w, this.a.a());
        b(strK);
        try {
            boolean z = false;
            if (v()) {
                this.d.g.a();
            } else {
                this.d.g.a(false);
            }
            this.l = null;
            this.m = new fb();
            this.k = a(strK, mapA);
            synchronized (this.q) {
                if (this.e != h.NONE) {
                    z = true;
                } else {
                    a(h.INIT_IN_PROGRESS);
                }
            }
            if (z) {
                String str = "loadAd - incorrect state while loading, state = " + this.e;
                ironLog.error(a(str));
                this.d.k.g(str);
                onInitFailed(y1.c(this.a.a()), str);
                return;
            }
            this.n.a(this);
            AdapterBaseInterface networkAdapter = this.c.getNetworkAdapter();
            if (networkAdapter != null) {
                networkAdapter.init(this.k, ContextProvider.getInstance().getApplicationContext(), this);
                return;
            }
            String str2 = "loadAd - network adapter not available " + k();
            ironLog.error(a(str2));
            onInitFailed(y1.c(this.a.a()), str2);
        } catch (Throwable th) {
            n9.d().a(th);
            String str3 = "loadAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(a(str3));
            c2 c2Var = this.d;
            if (c2Var != null) {
                c2Var.k.g(str3);
            }
            onInitFailed(y1.c(this.a.a()), str3);
        }
    }

    public void G() {
        Object obj = this.c;
        if (obj instanceof AdapterAdFullScreenInterface) {
            ((AdapterAdFullScreenInterface) obj).loadAd(this.k, ContextProvider.getInstance().getCurrentActiveActivity(), this);
        } else {
            IronLog.INTERNAL.error(a("adapter not instance of AdapterAdFullScreenInterface"));
        }
    }

    public void M() {
        synchronized (this) {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
            if (baseAdAdapter != null) {
                try {
                    baseAdAdapter.releaseMemory();
                    this.c = null;
                } catch (Exception e2) {
                    n9.d().a(e2);
                    String str = "Exception while calling adapter.releaseMemory() from " + this.h.f() + " - " + e2.getMessage() + " - state = " + this.e;
                    IronLog.INTERNAL.error(a(str));
                    c2 c2Var = this.d;
                    if (c2Var != null) {
                        c2Var.k.g(str);
                    }
                }
            }
            c2 c2Var2 = this.d;
            if (c2Var2 != null) {
                c2Var2.f();
                this.d = null;
            }
            vt vtVar = this.n;
            if (vtVar != null) {
                vtVar.d();
                this.n = null;
            }
        }
    }

    public void N() {
        IronLog.INTERNAL.verbose(d());
        c2 c2Var = this.d;
        if (c2Var != null) {
            c2Var.j.a();
        }
    }

    public boolean O() {
        return true;
    }

    public AdData a(String str, Map<String, Object> map) {
        return new AdData(str, q(), a(map));
    }

    public String a(String str) {
        String str2 = this.a.a().name() + " - " + k() + " - state = " + this.e;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str2 + " - " + str;
    }

    public Map<String, Object> a(z1 z1Var) {
        HashMap map = new HashMap();
        try {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.c;
            String networkSDKVersion = VersionInfo.MAVEN_GROUP;
            map.put("providerAdapterVersion", baseAdAdapter != null ? baseAdAdapter.getNetworkAdapter().getAdapterVersion() : VersionInfo.MAVEN_GROUP);
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter2 = this.c;
            if (baseAdAdapter2 != null) {
                networkSDKVersion = baseAdAdapter2.getNetworkAdapter().getNetworkSDKVersion();
            }
            map.put("providerSDKVersion", networkSDKVersion);
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(a("could not get adapter version for event data" + k()));
        }
        map.put(eo.b, this.h.i());
        map.put("provider", this.h.a());
        map.put("instanceType", Integer.valueOf(l()));
        map.put("programmatic", Integer.valueOf(o()));
        if (!TextUtils.isEmpty(this.j)) {
            map.put(p0.a, this.j);
        }
        map.put("sessionDepth", r());
        if (this.a.e() != null && this.a.e().length() > 0) {
            map.put(com.ironsource.mediationsdk.d.i, this.a.e());
        }
        if (!TextUtils.isEmpty(this.a.c())) {
            map.put(com.ironsource.mediationsdk.d.c, this.a.c());
        }
        if (b(z1Var)) {
            map.put("auctionTrials", Integer.valueOf(this.a.d()));
            if (!TextUtils.isEmpty(this.a.b())) {
                map.put("auctionFallback", this.a.b());
            }
        }
        if (!TextUtils.isEmpty(this.a.g().getCustomNetwork())) {
            map.put("customNetwork", this.a.g().getCustomNetwork());
        }
        return map;
    }

    public Map<String, Object> a(Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("userId", this.a.i());
        return map;
    }

    @Override // com.ironsource.vt.a
    public void a() {
        if (this.p.c()) {
            this.p.a(new a());
        } else {
            L();
        }
    }

    public void a(h hVar) {
        IronLog.INTERNAL.verbose(d());
        this.e = hVar;
    }

    public void a(boolean z) {
        this.f.set(z);
    }

    public int b() {
        return this.h.e();
    }

    public void b(String str) {
        this.j = com.ironsource.mediationsdk.d.b().c(str);
    }

    public String c() {
        return this.h.f();
    }

    public String d() {
        return a((String) null);
    }

    public Long e() {
        return this.l;
    }

    public AdInfo f() {
        return new AdInfo(this.o.a(j()), this.o.d());
    }

    public IronSource.AD_UNIT g() {
        return this.a.a();
    }

    public String h() {
        return this.a.c();
    }

    public l5 i() {
        return this.o;
    }

    public String j() {
        Placement placement = this.g;
        return placement == null ? VersionInfo.MAVEN_GROUP : placement.getPlacementName();
    }

    public String k() {
        return String.format("%s %s", c(), Integer.valueOf(hashCode()));
    }

    public int l() {
        return this.h.d();
    }

    public String m() {
        return this.h.h().isMultipleInstances() ? this.h.h().getProviderTypeForReflection() : this.h.f();
    }

    public String n() {
        return this.h.g();
    }

    public void onAdClicked() {
        if (this.p.c()) {
            this.p.a(new g());
        } else {
            H();
        }
    }

    public void onAdLoadFailed(AdapterErrorType adapterErrorType, int i, String str) {
        if (this.p.c()) {
            this.p.a(new e(adapterErrorType, i, str));
        } else {
            a(adapterErrorType, i, str);
        }
    }

    public void onAdLoadSuccess() {
        if (this.p.c()) {
            this.p.a(new d());
        } else {
            I();
        }
    }

    public void onAdOpened() {
        if (this.p.c()) {
            this.p.a(new f());
        } else {
            J();
        }
    }

    public void onInitFailed(int i, String str) {
        if (this.p.c()) {
            this.p.a(new c(i, str));
        } else {
            a(i, str);
        }
    }

    public void onInitSuccess() {
        if (this.p.c()) {
            this.p.a(new b());
        } else {
            K();
        }
    }

    public NetworkSettings p() {
        return this.a.g();
    }

    public Map<String, Object> q() {
        HashMap map = new HashMap();
        map.putAll(pk.a(this.i));
        return map;
    }

    public Integer r() {
        k1 k1Var = this.a;
        if (k1Var != null) {
            return Integer.valueOf(k1Var.h());
        }
        return null;
    }

    public h t() {
        return this.e;
    }

    public xp u() {
        return this.p;
    }

    public boolean v() {
        return false;
    }

    public boolean w() {
        return this.h.j();
    }

    public boolean x() {
        return this.e == h.FAILED;
    }

    public boolean y() {
        return this.e == h.LOADED;
    }

    public boolean z() {
        h hVar = this.e;
        return hVar == h.INIT_IN_PROGRESS || hVar == h.LOADING;
    }
}
