package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.bi;
import com.ironsource.c8;
import com.ironsource.cm;
import com.ironsource.cr;
import com.ironsource.dk;
import com.ironsource.en;
import com.ironsource.environment.ContextProvider;
import com.ironsource.er;
import com.ironsource.es;
import com.ironsource.eu;
import com.ironsource.f4;
import com.ironsource.f6;
import com.ironsource.ff;
import com.ironsource.fg;
import com.ironsource.fs;
import com.ironsource.fu;
import com.ironsource.g1;
import com.ironsource.g7;
import com.ironsource.gn;
import com.ironsource.he;
import com.ironsource.hg;
import com.ironsource.hq;
import com.ironsource.hv;
import com.ironsource.i1;
import com.ironsource.i4;
import com.ironsource.ib;
import com.ironsource.ik;
import com.ironsource.io;
import com.ironsource.iv;
import com.ironsource.jb;
import com.ironsource.jg;
import com.ironsource.ju;
import com.ironsource.lc;
import com.ironsource.lj;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.events.ISErrorListener;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.InitializationListener;
import com.ironsource.mediationsdk.sdk.IronSourceInterface;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.ServerURL;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mp;
import com.ironsource.n9;
import com.ironsource.np;
import com.ironsource.oe;
import com.ironsource.pa;
import com.ironsource.q8;
import com.ironsource.qa;
import com.ironsource.qg;
import com.ironsource.qj;
import com.ironsource.qm;
import com.ironsource.qo;
import com.ironsource.qs;
import com.ironsource.r8;
import com.ironsource.rf;
import com.ironsource.rm;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sj;
import com.ironsource.sp;
import com.ironsource.t6;
import com.ironsource.tk;
import com.ironsource.ua;
import com.ironsource.ui;
import com.ironsource.vm;
import com.ironsource.vr;
import com.ironsource.wb;
import com.ironsource.wg;
import com.ironsource.wi;
import com.ironsource.xt;
import com.ironsource.y8;
import com.ironsource.zq;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class p implements IronSourceInterface, qo, pa, pa.b, pa.c, pa.a {
    private static boolean s0;
    private Set<IronSource.AD_UNIT> A;
    private boolean B;
    private IronSourceSegment C;
    private final String D;
    private int E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private Boolean M;
    private IronSourceBannerLayout N;
    private String O;
    private Boolean P;
    private hg Q;
    private w R;
    private lj S;
    private zq T;
    private f6 U;
    private InitializationListener V;
    private io W;
    private AtomicBoolean X;
    private boolean Y;
    private boolean Z;
    private final String a;
    private boolean a0;
    private final String b;
    private boolean b0;
    private final rf c;
    private boolean c0;
    private final rf.a d;
    private int d0;
    private final fg e;
    private final ConcurrentHashMap<String, com.ironsource.mediationsdk.demandOnly.h.d> e0;
    private final ff f;
    private final ConcurrentHashMap<String, com.ironsource.mediationsdk.demandOnly.h.b> f0;
    private final bi.a g;
    private final ConcurrentHashMap<String, com.ironsource.mediationsdk.demandOnly.h.d> g0;
    private IronSourceLoggerManager h;
    private com.ironsource.mediationsdk.demandOnly.f h0;
    private cm i;
    private com.ironsource.mediationsdk.demandOnly.k i0;
    private com.ironsource.mediationsdk.logger.b j;
    private com.ironsource.mediationsdk.demandOnly.c j0;
    private AtomicBoolean k;
    private lc k0;
    private final Object l;
    private dk l0;
    private qs m;
    private oe m0;
    private String n;
    private boolean n0;
    private String o;
    private AdQualityBridge o0;
    private String p;
    public ISErrorListener p0;
    private String q;
    public qg<ISDemandOnlyInterstitialListener> q0;
    private Map<String, String> r;
    public qg<ISDemandOnlyRewardedVideoListener> r0;
    private String s;
    private AtomicBoolean t;
    private boolean u;
    private List<IronSource.AD_UNIT> v;
    private String w;
    private Context x;
    private Boolean y;
    private Set<IronSource.AD_UNIT> z;

    public class a implements ISErrorListener {
        public a() {
        }

        @Override // com.ironsource.mediationsdk.events.ISErrorListener
        public void onError(Throwable th) {
            IronLog.INTERNAL.error(th.getMessage());
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[sp.b.values().length];
            c = iArr;
            try {
                iArr[sp.b.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[sp.b.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[sp.b.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[sp.b.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[s.d.values().length];
            b = iArr2;
            try {
                iArr2[s.d.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[s.d.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[IronSource.AD_UNIT.values().length];
            a = iArr3;
            try {
                iArr3[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public interface c {
        void a(String str);
    }

    public static class d {
        public static volatile p a = new p(null);

        private d() {
        }
    }

    private p() {
        this(qm.S().f(), qm.M().b(), qm.S().B(), qm.S().v(), qm.M().q());
    }

    public /* synthetic */ p(a aVar) {
        this();
    }

    public p(rf rfVar, rf.a aVar, fg fgVar, ff ffVar, bi.a aVar2) {
        this.a = getClass().getName();
        this.b = "!SDK-VERSION-STRING!:com.ironsource:mediationsdk:\u200b8.9.1";
        this.l = new Object();
        this.m = null;
        this.n = null;
        this.o = "";
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.u = false;
        this.y = null;
        this.B = true;
        this.D = "sessionDepth";
        this.P = null;
        this.n0 = false;
        this.c = rfVar;
        this.d = aVar;
        this.e = fgVar;
        this.f = ffVar;
        this.g = aVar2;
        t();
        this.k = new AtomicBoolean();
        this.z = new HashSet();
        this.A = new HashSet();
        this.G = false;
        this.F = false;
        this.H = false;
        this.t = new AtomicBoolean(true);
        this.X = new AtomicBoolean(false);
        this.E = 0;
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = false;
        this.w = IronSourceUtils.getSessionId();
        this.M = Boolean.FALSE;
        this.b0 = false;
        this.O = null;
        this.Q = null;
        this.V = null;
        this.W = null;
        this.R = null;
        this.Y = false;
        this.e0 = new ConcurrentHashMap<>();
        this.g0 = new ConcurrentHashMap<>();
        this.f0 = new ConcurrentHashMap<>();
        this.h0 = null;
        this.i0 = null;
        this.j0 = null;
        this.d0 = 1;
        this.k0 = new lc();
        dk dkVar = new dk();
        this.l0 = dkVar;
        this.m0 = new oe(dkVar);
        this.p0 = new a();
        this.o0 = null;
        this.q0 = new qg.a();
        this.r0 = new qg.b();
    }

    private boolean A() {
        qs qsVar = this.m;
        return (qsVar == null || qsVar.c() == null || this.m.c().d() == null) ? false : true;
    }

    private boolean B() {
        return A() && D();
    }

    private boolean D() {
        qs qsVar = this.m;
        return (qsVar == null || qsVar.j() == null || this.m.j().b() == null || this.m.j().b().size() <= 0) ? false : true;
    }

    private boolean E() {
        qs qsVar = this.m;
        return (qsVar == null || qsVar.c() == null || this.m.c().e() == null) ? false : true;
    }

    private boolean F() {
        return E() && G();
    }

    private boolean G() {
        qs qsVar = this.m;
        return (qsVar == null || qsVar.j() == null || this.m.j().c() == null || this.m.j().c().isEmpty()) ? false : true;
    }

    private boolean I() {
        qs qsVar = this.m;
        return (qsVar == null || qsVar.c() == null || this.m.c().f() == null) ? false : true;
    }

    private boolean J() {
        return I() && K();
    }

    private boolean K() {
        qs qsVar = this.m;
        return (qsVar == null || qsVar.j() == null || this.m.j().d() == null || this.m.j().d().size() <= 0) ? false : true;
    }

    private void Q() {
        if (this.V == null || !this.X.compareAndSet(false, true)) {
            return;
        }
        IronLog.CALLBACK.verbose("onInitializationCompleted()");
        er.i().a(new wb(80514, IronSourceUtils.getMediationAdditionalData(false)));
        this.V.onInitializationComplete();
    }

    private void S() {
        ConcurrentHashMap concurrentHashMapC = tk.b().c();
        if (concurrentHashMapC.containsKey("is_deviceid_optout")) {
            String str = (String) ((List) concurrentHashMapC.get("is_deviceid_optout")).get(0);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ua.a.b(!MetaDataUtils.getMetaDataBooleanValue(str));
        }
    }

    private void T() {
        if (this.H) {
            V();
            return;
        }
        boolean zH = this.m.c().c().d().h();
        this.c0 = zH;
        if (zH) {
            U();
        } else {
            b0();
        }
    }

    private void U() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> listA = a((ArrayList<String>) this.m.j().a());
        if (listA.size() > 0) {
            this.U = new f6(listA, this.m.c().c(), IronSourceUtils.getUserIdForNetworks(), tk.b(), this.C);
            s();
        } else {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            a(83314, mediationAdditionalData);
            a(IronSource.AD_UNIT.BANNER, false);
        }
    }

    private void V() {
        this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.m.j().a().size(); i++) {
            String str = (String) this.m.j().a().get(i);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.m.k().b(str));
            }
        }
        if (arrayList.isEmpty()) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
            a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            a(83314, mediationAdditionalData);
            a(IronSource.AD_UNIT.BANNER, false);
            return;
        }
        synchronized (this.f0) {
            t6 t6VarC = this.m.c().c();
            qa.a aVar = new qa.a("Mediation");
            if (t6VarC.k()) {
                aVar.a("isOneFlow", 1);
            }
            this.j0 = new com.ironsource.mediationsdk.demandOnly.c(arrayList, t6VarC, k(), l(), new qa.b(sj.i(), aVar));
        }
        for (com.ironsource.mediationsdk.demandOnly.h.b bVar : this.f0.values()) {
            this.j0.a(bVar.g(), bVar.c());
        }
        this.f0.clear();
    }

    private void W() {
        this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Interstitial started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.m.j().b().size(); i++) {
            String str = (String) this.m.j().b().get(i);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.m.k().b(str));
            }
        }
        if (arrayList.isEmpty()) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
            a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            a(82314, mediationAdditionalData);
            a(IronSource.AD_UNIT.INTERSTITIAL, false);
            return;
        }
        synchronized (this.e0) {
            this.h0 = a((List<NetworkSettings>) arrayList);
        }
        Iterator<com.ironsource.mediationsdk.demandOnly.h.d> it = this.e0.values().iterator();
        while (it.hasNext()) {
            this.h0.a(it.next());
        }
        this.e0.clear();
    }

    private void X() {
        this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.m.j().d().size(); i++) {
            String str = (String) this.m.j().d().get(i);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.m.k().b(str));
            }
        }
        if (arrayList.isEmpty()) {
            a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        synchronized (this.g0) {
            this.i0 = b(arrayList);
        }
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        Iterator<com.ironsource.mediationsdk.demandOnly.h.d> it = this.g0.values().iterator();
        while (it.hasNext()) {
            this.i0.a(it.next());
        }
        this.g0.clear();
    }

    private void Y() {
        if (this.G) {
            W();
        } else {
            Z();
        }
    }

    private void Z() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> listA = a((ArrayList<String>) this.m.j().b());
        if (listA.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            a(82314, mediationAdditionalData);
            a(IronSource.AD_UNIT.INTERSTITIAL, false);
            return;
        }
        lj ljVar = new lj(listA, this.m.c().d(), IronSourceUtils.getUserIdForNetworks(), tk.b(), this.C);
        this.S = ljVar;
        Boolean bool = this.y;
        if (bool != null) {
            ljVar.a(this.x, bool.booleanValue());
        }
        if (this.b0) {
            this.b0 = false;
            this.S.A();
        }
    }

    private int a(cr crVar) {
        return !this.a0 && !this.Y && crVar.k().e() ? 2 : 1;
    }

    private com.ironsource.mediationsdk.demandOnly.f a(List<NetworkSettings> list) {
        qj qjVarD = this.m.c().d();
        qa.a aVar = new qa.a("Mediation");
        if (qjVarD.j()) {
            aVar.a("isOneFlow", 1);
        }
        return new com.ironsource.mediationsdk.demandOnly.f(list, qjVarD, com.ironsource.mediationsdk.c.b(), this.q0, k(), l(), new qa.b(sj.i(), aVar));
    }

    private IronSourceError a(s.d dVar) {
        if (!this.K) {
            return new IronSourceError(510, "ironSource SDK was not initialized");
        }
        if (!this.H) {
            return new IronSourceError(510, "ironSource SDK was not initialized using Demand Only mode");
        }
        if (dVar == s.d.c) {
            return new IronSourceError(510, "ironSource initialization failed");
        }
        if (dVar == s.d.b && s.c().d()) {
            return new IronSourceError(510, "ironSource initialization in progress");
        }
        return null;
    }

    private qs a(Context context, String str, c cVar) {
        Exception e;
        qs qsVar = null;
        if (!IronSourceUtils.isNetworkConnected(context)) {
            return null;
        }
        try {
            String advertiserId = getAdvertiserId(context);
            if (TextUtils.isEmpty(advertiserId)) {
                advertiserId = this.c.M(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str2 = advertiserId;
            IronSourceSegment ironSourceSegment = this.C;
            String strSendPostRequest = HttpFunctions.sendPostRequest(ServerURL.buildInitURL(context, k(), str, str2, n(), this.Y, ironSourceSegment != null ? ironSourceSegment.getSegmentData() : null, y()), ui.a().toString(), cVar);
            if (strSendPostRequest == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return null;
            }
            if (IronSourceUtils.isEncryptedResponse()) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("encrypt");
                JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(strSendPostRequest);
                String strOptString = jSONObjectJsonObjectInit.optString("response", null);
                if (TextUtils.isEmpty(strOptString)) {
                    ironLog.warning("encryptedResponse is empty - return null");
                    return null;
                }
                strSendPostRequest = a(strOptString, Boolean.valueOf(jSONObjectJsonObjectInit.optBoolean("compression", false)));
                if (TextUtils.isEmpty(strSendPostRequest)) {
                    ironLog.warning("encoded response invalid - return null");
                    R();
                    return null;
                }
            }
            qs qsVar2 = new qs(context, k(), str, strSendPostRequest);
            try {
                qsVar2.a(qs.a.d);
                if (qsVar2.p()) {
                    return qsVar2;
                }
                IronLog.INTERNAL.warning("response invalid - return null");
                return null;
            } catch (Exception e2) {
                e = e2;
                qsVar = qsVar2;
                n9.d().a(e);
                IronLog.INTERNAL.warning("exception = " + e);
                return qsVar;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    private String a(String str, Boolean bool) {
        return bool.booleanValue() ? IronSourceAES.decryptAndDecompress(jb.b().c(), str) : IronSourceAES.decode(jb.b().c(), str);
    }

    private List<NetworkSettings> a(ArrayList<String> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            String str = arrayList.get(i);
            if (!TextUtils.isEmpty(str)) {
                arrayList2.add(this.m.k().b(str));
            }
        }
        return arrayList2;
    }

    private void a(int i, JSONObject jSONObject) {
        sj.i().a(new wb(i, jSONObject));
    }

    private void a(f4 f4Var, Context context, qs qsVar) {
        sj.i().a(f4Var.c(), context);
        sj.i().b(f4Var.d(), context);
        sj.i().b(f4Var.f());
        sj.i().a(f4Var.e());
        sj.i().c(f4Var.a());
        sj.i().c(f4Var.i(), context);
        sj.i().a(f4Var.h(), context);
        sj.i().b(f4Var.j(), context);
        sj.i().d(f4Var.g(), context);
        sj.i().a(qsVar.c().b().i());
        sj.i().a(f4Var.k());
        sj.i().d(f4Var.b());
    }

    private void a(i4 i4Var) {
        ua uaVar = ua.a;
        uaVar.c(i4Var.g());
        uaVar.a(i4Var.f());
        uaVar.a(i4Var.j());
        this.f.a(i4Var);
    }

    private synchronized void a(io ioVar) {
        this.W = ioVar;
    }

    private void a(IronSource.AD_UNIT ad_unit) {
        String str = ad_unit + " ad unit has already been initialized";
        this.h.log(IronSourceLogger.IronSourceTag.API, str, 3);
        IronSourceUtils.sendAutomationLog(str);
    }

    private void a(IronSource.AD_UNIT ad_unit, boolean z) {
        ConcurrentHashMap concurrentHashMap;
        int i = b.a[ad_unit.ordinal()];
        if (i == 1) {
            if (!this.F) {
                if (this.Y) {
                    if (this.Z) {
                        this.Z = false;
                        n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
                        return;
                    }
                    return;
                }
                if (z || I() || this.A.contains(ad_unit)) {
                    hq.a().a(false, null);
                    return;
                }
                return;
            }
            Iterator<com.ironsource.mediationsdk.demandOnly.h.d> it = this.g0.values().iterator();
            while (it.hasNext()) {
                String strC = it.next().c();
                ((ISDemandOnlyRewardedVideoListener) this.r0.a(strC)).onRewardedVideoAdLoadFailed(strC, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Rewarded Video"));
            }
            concurrentHashMap = this.g0;
        } else if (i != 2) {
            if (i != 3) {
                return;
            }
            if (!this.H) {
                if (this.M.booleanValue()) {
                    this.M = Boolean.FALSE;
                    n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(602, "init() had failed"));
                    this.N = null;
                    this.O = null;
                    return;
                }
                return;
            }
            for (com.ironsource.mediationsdk.demandOnly.h.b bVar : this.f0.values()) {
                ISDemandOnlyBannerLayout iSDemandOnlyBannerLayoutG = bVar.g();
                if (iSDemandOnlyBannerLayoutG != null) {
                    iSDemandOnlyBannerLayoutG.getListener().a(bVar.c(), ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Banner"));
                }
            }
            concurrentHashMap = this.f0;
        } else {
            if (!this.G) {
                if (this.b0) {
                    this.b0 = false;
                    n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                    return;
                }
                return;
            }
            Iterator<com.ironsource.mediationsdk.demandOnly.h.d> it2 = this.e0.values().iterator();
            while (it2.hasNext()) {
                String strC2 = it2.next().c();
                ((ISDemandOnlyInterstitialListener) this.q0.a(strC2)).onInterstitialAdLoadFailed(strC2, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Interstitial"));
            }
            concurrentHashMap = this.e0;
        }
        concurrentHashMap.clear();
    }

    private synchronized void a(com.ironsource.mediationsdk.demandOnly.h.d dVar, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        String strC = dVar.c();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + strC);
        try {
            if (!this.J) {
                ironLog.error("initISDemandOnly() must be called before loadISDemandOnlyInterstitial()");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strC, new IronSourceError(510, "initISDemandOnly() must be called before loadISDemandOnlyInterstitial()"));
                return;
            }
            if (!this.G) {
                ironLog.error("Interstitial was initialized in mediation mode. Use loadInterstitial instead");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strC, new IronSourceError(510, "Interstitial was initialized in mediation mode. Use loadInterstitial instead"));
                return;
            }
            s.d dVarA = s.c().a();
            if (dVarA == s.d.c) {
                ironLog.error("init() had failed");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strC, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                return;
            }
            IronSourceError ironSourceErrorA = dVar.a();
            if (ironSourceErrorA != null) {
                if (ironSourceErrorA.getErrorCode() == 1060) {
                    b(82321, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                }
                ironLog.error(ironSourceErrorA.toString());
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strC, ironSourceErrorA);
                return;
            }
            e(dVar.e());
            if (dVarA == s.d.b) {
                if (s.c().d()) {
                    ironLog.error("init() had failed");
                    iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strC, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                } else {
                    synchronized (this.e0) {
                        this.e0.put(dVar.c(), dVar);
                    }
                    if (!TextUtils.isEmpty(dVar.c())) {
                        a(83003, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                    }
                }
                return;
            }
            if (!B()) {
                ironLog.error("No interstitial configurations found");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strC, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
                return;
            }
            synchronized (this.e0) {
                com.ironsource.mediationsdk.demandOnly.f fVar = this.h0;
                if (fVar != null) {
                    fVar.a(dVar);
                    return;
                }
                this.e0.put(dVar.c(), dVar);
                if (!TextUtils.isEmpty(dVar.b())) {
                    a(83003, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                }
                return;
            }
            throw th;
        } catch (Throwable th) {
            n9.d().a(th);
            IronLog.API.error(th.getMessage());
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(strC, new IronSourceError(510, th.getMessage()));
        }
    }

    private void a(qs qsVar) {
        if (u() && d(qsVar)) {
            AdQualityBridge adQualityBridge = new AdQualityBridge(ContextProvider.getInstance().getApplicationContext(), k(), l(), new g1(), qsVar.c().b().g().a());
            this.o0 = adQualityBridge;
            IronSourceSegment ironSourceSegment = this.C;
            if (ironSourceSegment != null) {
                adQualityBridge.setSegment(ironSourceSegment);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c8 */
    /* JADX WARN: Code duplicated, block: B:34:? */
    private void a(qs qsVar, Context context) {
        f4 f4VarG;
        mp mpVar;
        boolean zL = I() ? qsVar.c().f().m().l() : false;
        boolean zL2 = A() ? qsVar.c().d().i().l() : false;
        boolean zL3 = v() ? qsVar.c().c().g().l() : false;
        boolean zL4 = E() ? qsVar.c().e().g().l() : false;
        np npVarH = qsVar.c().b().h();
        boolean zI = npVarH.i();
        if (zL) {
            b(qsVar.c().f().m(), context, qsVar);
        } else {
            er.i().b(false);
        }
        if (zL2) {
            f4VarG = qsVar.c().d().i();
        } else {
            if (!zL3) {
                if (zL4) {
                    f4VarG = qsVar.c().e().g();
                } else {
                    sj.i().b(false);
                }
                mpVar = mp.P;
                mpVar.b(zI);
                if (zI) {
                    mpVar.b(npVarH.j(), context);
                    mpVar.c(npVarH.l(), context);
                    mpVar.a(npVarH.k(), context);
                    mpVar.a(npVarH.g());
                    mpVar.d(npVarH.h());
                }
            }
            f4VarG = qsVar.c().c().g();
        }
        a(f4VarG, context, qsVar);
        mpVar = mp.P;
        mpVar.b(zI);
        if (zI) {
            mpVar.b(npVarH.j(), context);
            mpVar.c(npVarH.l(), context);
            mpVar.a(npVarH.k(), context);
            mpVar.a(npVarH.g());
            mpVar.d(npVarH.h());
        }
    }

    private void a(String str, q8 q8Var) {
        if (a(str, 1, 128)) {
            return;
        }
        q8Var.a(ErrorBuilder.buildInvalidKeyValueError("dynamicUserId", "dynamicUserId is invalid, should be between 1-128 chars in length."));
    }

    private void a(JSONObject jSONObject, Object[][] objArr) {
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    jSONObject.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e) {
                n9.d().a(e);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "IronSourceObject addToDictionary: " + Log.getStackTraceString(e), 3);
            }
        }
    }

    private void a(boolean z, String str) {
        if (z) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.F, true, this.d0);
            if (str != null) {
                a(mediationAdditionalData, new Object[][]{new Object[]{"placement", str}});
            }
            b(1110, mediationAdditionalData);
        }
    }

    private void a(boolean z, boolean z2, int i, JSONObject jSONObject, boolean z3) {
        String str;
        try {
            StringBuilder sb = new StringBuilder();
            if (z2) {
                Object[] objArr = new Object[1];
                objArr[0] = Boolean.valueOf(ContextProvider.getInstance().getCurrentActiveActivity() != null);
                str = String.format(",Activity=%s", objArr);
                sb.append(str);
            } else if (!z) {
                sb.append(",");
                str = "init_context_flow";
                sb.append(str);
            }
            sb.append(String.format(",cachedUserAgent=%s", Boolean.valueOf(this.c.r())));
            jSONObject.put("ext1", sb.toString());
            jSONObject.put("sessionDepth", i);
            if (z3) {
                jSONObject.put(z2 ? "isMultipleAdObjects" : "isMultipleAdUnits", 1);
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        er.i().a(new wb(14, jSONObject));
    }

    private synchronized void a(boolean z, boolean z2, boolean z3, IronSource.AD_UNIT... ad_unitArr) {
        JSONObject mediationAdditionalData;
        int i = 0;
        for (IronSource.AD_UNIT ad_unit : ad_unitArr) {
            if (ad_unit.equals(IronSource.AD_UNIT.INTERSTITIAL)) {
                this.J = true;
            } else if (ad_unit.equals(IronSource.AD_UNIT.BANNER)) {
                this.K = true;
            } else if (ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                this.I = true;
            } else if (ad_unit.equals(IronSource.AD_UNIT.NATIVE_AD)) {
                this.L = true;
            }
        }
        if (s.c().a() == s.d.c) {
            try {
                if (this.i != null) {
                    int length = ad_unitArr.length;
                    while (i < length) {
                        IronSource.AD_UNIT ad_unit2 = ad_unitArr[i];
                        if (!this.z.contains(ad_unit2)) {
                            a(ad_unit2, true);
                        }
                        i++;
                    }
                }
            } catch (Exception e) {
                n9.d().a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
        if (!z()) {
            mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z2);
            int length2 = ad_unitArr.length;
            while (i < length2) {
                IronSource.AD_UNIT ad_unit3 = ad_unitArr[i];
                if (this.z.contains(ad_unit3)) {
                    this.h.log(IronSourceLogger.IronSourceTag.API, ad_unit3 + " ad unit has started initializing.", 3);
                } else {
                    this.z.add(ad_unit3);
                    this.A.add(ad_unit3);
                    try {
                        mediationAdditionalData.put(ad_unit3.toString(), true);
                    } catch (Exception e2) {
                        n9.d().a(e2);
                        IronLog.INTERNAL.error(e2.toString());
                    }
                }
                i++;
            }
            JSONObject jSONObject = mediationAdditionalData;
            int i2 = 1 + this.E;
            this.E = i2;
            a(z, z2, i2, jSONObject, z3);
        } else {
            if (this.v == null) {
                return;
            }
            try {
                new rm().a(this.m.c().b().d().b(), y());
            } catch (Exception e3) {
                n9.d().a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
            mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z2);
            for (IronSource.AD_UNIT ad_unit4 : ad_unitArr) {
                if (this.z.contains(ad_unit4)) {
                    a(ad_unit4);
                } else {
                    this.z.add(ad_unit4);
                    this.A.add(ad_unit4);
                    try {
                        mediationAdditionalData.put(ad_unit4.toString(), true);
                    } catch (Exception e4) {
                        n9.d().a(e4);
                        IronLog.INTERNAL.error(e4.toString());
                    }
                    List<IronSource.AD_UNIT> list = this.v;
                    if (list == null || !list.contains(ad_unit4)) {
                        a(ad_unit4, false);
                    } else {
                        b(ad_unit4);
                    }
                }
            }
            JSONObject jSONObject2 = mediationAdditionalData;
            int i3 = 1 + this.E;
            this.E = i3;
            a(z, z2, i3, jSONObject2, z3);
        }
    }

    private boolean a(com.ironsource.mediationsdk.demandOnly.h.b bVar) {
        if (s.c().a() != s.d.b) {
            return false;
        }
        synchronized (this.f0) {
            this.f0.put(bVar.c(), bVar);
        }
        return true;
    }

    private boolean a(String str, int i, int i2) {
        return str != null && str.length() >= i && str.length() <= i2;
    }

    private void a0() {
        this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in programmatic mode", 0);
        List<NetworkSettings> listA = a((ArrayList<String>) this.m.j().d());
        if (listA.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.d0);
            a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            b(81314, mediationAdditionalData);
            a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        q qVar = new q(listA, this.m.c().f(), k(), IronSourceUtils.getUserIdForNetworks(), tk.b().a(), this.C);
        this.Q = qVar;
        Boolean bool = this.y;
        if (bool != null) {
            qVar.shouldTrackNetworkState(this.x, bool.booleanValue());
        }
    }

    private com.ironsource.mediationsdk.demandOnly.k b(List<NetworkSettings> list) {
        cr crVarF = this.m.c().f();
        qa.a aVar = new qa.a("Mediation");
        if (crVarF.d()) {
            aVar.a("isOneFlow", 1);
        }
        return new com.ironsource.mediationsdk.demandOnly.k(list, crVarF, com.ironsource.mediationsdk.c.b(), this.r0, k(), l(), new qa.b(er.i(), aVar));
    }

    private void b(int i, JSONObject jSONObject) {
        er.i().a(new wb(i, jSONObject));
    }

    private void b(f4 f4Var, Context context, qs qsVar) {
        er.i().a(f4Var.c(), context);
        er.i().b(f4Var.d(), context);
        er.i().b(f4Var.f());
        er.i().a(f4Var.e());
        er.i().c(f4Var.a());
        er.i().c(f4Var.i(), context);
        er.i().a(f4Var.h(), context);
        er.i().b(f4Var.j(), context);
        er.i().d(f4Var.g(), context);
        er.i().a(qsVar.c().b().i());
        er.i().a(f4Var.k());
        er.i().d(f4Var.b());
    }

    private void b(IronSource.AD_UNIT ad_unit) {
        int i = b.a[ad_unit.ordinal()];
        if (i == 1) {
            c0();
        } else if (i == 2) {
            Y();
        } else {
            if (i != 3) {
                return;
            }
            T();
        }
    }

    private void b(qs qsVar) {
        this.j.setDebugLevel(qsVar.c().b().g().b());
        this.h.setLoggerDebugLevel(com.ironsource.mediationsdk.logger.a.c, qsVar.c().b().g().a());
    }

    private synchronized void b(boolean z) {
        this.u = z;
    }

    private boolean b(com.ironsource.mediationsdk.demandOnly.h.b bVar) {
        synchronized (this.f0) {
            if (this.j0 != null) {
                return false;
            }
            this.f0.put(bVar.c(), bVar);
            return true;
        }
    }

    private boolean b(List<IronSource.AD_UNIT> list, boolean z, r8 r8Var) {
        IronLog.INTERNAL.verbose();
        try {
            this.j.a(r8Var.b().g().d());
            this.v = list;
            b(true);
            this.h.log(IronSourceLogger.IronSourceTag.API, "onInitSuccess()", 1);
            IronSourceUtils.sendAutomationLog("init success");
            if (z) {
                JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
                try {
                    mediationAdditionalData.put("revived", true);
                } catch (JSONException e) {
                    n9.d().a(e);
                    IronLog.INTERNAL.error(e.toString());
                }
                er.i().a(new wb(114, mediationAdditionalData));
            }
            int iB = r8Var.b().e().b();
            if (iB >= 0) {
                y8 y8Var = new y8();
                y8Var.a(iB);
                y8Var.a(iB, this.m.k().d());
            }
            sj.i().h();
            er.i().h();
            com.ironsource.mediationsdk.c.b().b(k(), l());
            for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
                if (this.z.contains(ad_unit)) {
                    if (list.contains(ad_unit)) {
                        b(ad_unit);
                    } else {
                        a(ad_unit, false);
                    }
                }
            }
            Q();
            io ioVarO = o();
            if (ioVarO != null) {
                ioVarO.a(this.m);
            }
            return true;
        } catch (Exception e2) {
            n9.d().a(e2);
            IronLog.INTERNAL.error(e2.toString());
            io ioVarO2 = o();
            if (ioVarO2 != null) {
                ioVarO2.onInitFailed(new IronSourceError(2050, "onInitSuccess() had failed"));
            }
            return false;
        }
    }

    private void b0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> listA = a((ArrayList<String>) this.m.j().a());
        if (listA.size() > 0) {
            this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in programmatic mode", 0);
            this.R = new w(listA, new k(k(), IronSourceUtils.getUserIdForNetworks(), this.m.c().c()), tk.b().a(), this.C);
            s();
        } else {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
            a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            a(83314, mediationAdditionalData);
            a(IronSource.AD_UNIT.BANNER, false);
        }
    }

    private void c(Context context) {
        AtomicBoolean atomicBoolean = this.k;
        if (atomicBoolean == null || !atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        xt.a().a(new he(context));
        sj.i().a(context, this.C);
        er.i().a(context, this.C);
        mp.P.a(context, this.C);
    }

    private void c(boolean z) {
        dk dkVar;
        vr vrVar;
        if (z) {
            dkVar = this.l0;
            vrVar = vr.c;
        } else {
            dkVar = this.l0;
            vrVar = vr.b;
        }
        dkVar.a(vrVar);
    }

    private boolean c(qs qsVar) {
        return qsVar != null && qsVar.o();
    }

    private void c0() {
        if (this.F) {
            X();
            return;
        }
        cr crVarF = this.m.c().f();
        this.a0 = crVarF.k().h();
        this.d0 = a(crVarF);
        if (this.Y || this.a0) {
            d0();
        } else {
            a0();
        }
    }

    private void d(Activity activity, String str) {
        try {
            InterstitialPlacement interstitialPlacementI = i(str);
            if (interstitialPlacementI == null) {
                interstitialPlacementI = f();
            }
            if (interstitialPlacementI == null) {
                this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showProgrammaticInterstitial error: empty default placement in response", 3);
                wg.a().a(new IronSourceError(1020, "showProgrammaticInterstitial error: empty default placement in response"), null);
                return;
            }
            if (activity != null) {
                e(activity);
            } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "Activity must be provided in showInterstitial when initializing SDK with context", 3);
                wg.a().a(new IronSourceError(510, "Activity must be provided in showInterstitial when initializing SDK with context"), null);
                return;
            }
            this.S.a(activity, new Placement(interstitialPlacementI));
        } catch (Exception e) {
            n9.d().a(e);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "showProgrammaticInterstitial()", e);
        }
    }

    private boolean d(qs qsVar) {
        com.ironsource.mediationsdk.adquality.a aVarA = qsVar.c().a();
        return this.o0 == null && aVarA != null && aVarA.b() && AdQualityBridge.adQualityAvailable();
    }

    private void d0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> listA = a((ArrayList<String>) this.m.j().d());
        if (listA.size() <= 0) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.d0);
            a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
            b(81314, mediationAdditionalData);
            a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
            return;
        }
        zq zqVar = new zq(listA, this.m.c().f(), IronSourceUtils.getUserIdForNetworks(), this.Y, tk.b(), this.C);
        this.T = zqVar;
        Boolean bool = this.y;
        if (bool != null) {
            zqVar.a(this.x, bool.booleanValue());
        }
        if (this.Z && this.Y) {
            this.Z = false;
            this.T.A();
        }
    }

    private void e(Activity activity) {
        ContextProvider.getInstance().updateActivity(activity);
        IronLog.INTERNAL.verbose("activity is updated to: " + activity.hashCode());
    }

    private void e(Activity activity, String str) {
        Exception e;
        Placement placementL;
        try {
            placementL = l(str);
            try {
                if (placementL == null) {
                    placementL = g();
                }
                if (placementL == null) {
                    this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showProgrammaticRewardedVideo error: empty default placement in response", 3);
                    hq.a().a(new IronSourceError(1021, "showProgrammaticRewardedVideo error: empty default placement in response"), null);
                    return;
                }
            } catch (Exception e2) {
                e = e2;
                n9.d().a(e);
                this.h.logException(IronSourceLogger.IronSourceTag.API, "showProgrammaticRewardedVideo()", e);
            }
        } catch (Exception e3) {
            e = e3;
            placementL = null;
        }
        if (activity != null) {
            e(activity);
        } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "Activity must be provided in showRewardedVideo when initializing SDK with context", 3);
            hq.a().a(ErrorBuilder.buildInitFailedError("Activity must be provided in showRewardedVideo when initializing SDK with context", "Rewarded Video"), null);
            return;
        }
        zq zqVar = this.T;
        if (zqVar != null && (this.Y || this.a0)) {
            zqVar.a(activity, placementL);
            return;
        }
        hg hgVar = this.Q;
        if (hgVar != null) {
            hgVar.a(activity, placementL);
            return;
        }
        this.h.log(IronSourceLogger.IronSourceTag.API, "showProgrammaticRewardedVideo - show called before init completed, managers not initiated yet", 3);
        hq.a().a(new IronSourceError(1023, "showProgrammaticRewardedVideo - show called before init completed, managers not initiated yet"), null);
    }

    private InterstitialPlacement f() {
        qj qjVarD = this.m.c().d();
        if (qjVarD != null) {
            return qjVarD.a();
        }
        return null;
    }

    private g7 g(String str) {
        g7 g7VarA;
        t6 t6VarC = this.m.c().c();
        if (t6VarC == null) {
            return new ib();
        }
        return (TextUtils.isEmpty(str) || (g7VarA = t6VarC.a(str)) == null) ? t6VarC.i() : g7VarA;
    }

    private Placement g() {
        cr crVarF = this.m.c().f();
        if (crVarF != null) {
            return crVarF.a();
        }
        return null;
    }

    private qa h() {
        return new qa.b(er.i(), new qa.a("IronSource"));
    }

    private sp.b h(String str) {
        qs qsVar = this.m;
        if (qsVar == null || qsVar.c() == null || this.m.c().d() == null) {
            return sp.b.d;
        }
        InterstitialPlacement interstitialPlacementI = null;
        try {
            interstitialPlacementI = i(str);
            if (interstitialPlacementI == null && (interstitialPlacementI = f()) == null) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "Default placement was not found", 3);
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return interstitialPlacementI == null ? sp.b.d : a(interstitialPlacementI);
    }

    private InterstitialPlacement i(String str) {
        qj qjVarD = this.m.c().d();
        if (qjVarD != null) {
            return qjVarD.a(str);
        }
        return null;
    }

    public static p j() {
        return d.a;
    }

    private sp.b k(String str) {
        qs qsVar = this.m;
        if (qsVar == null || qsVar.c() == null || this.m.c().f() == null) {
            return sp.b.d;
        }
        Placement placementL = null;
        try {
            placementL = l(str);
            if (placementL == null && (placementL = g()) == null) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "Default placement was not found", 3);
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return placementL == null ? sp.b.d : a(placementL);
    }

    private Placement l(String str) {
        cr crVarF = this.m.c().f();
        if (crVarF != null) {
            return crVarF.a(str);
        }
        return null;
    }

    private synchronized io o() {
        return this.W;
    }

    private boolean q(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    private q8 r(String str) {
        IronSourceError ironSourceError;
        String str2;
        q8 q8Var = new q8();
        if (str != null) {
            if (a(str, 5, 10)) {
                str2 = q(str) ? "length should be between 5-10 characters" : "should contain only english characters and numbers";
                return q8Var;
            }
            ironSourceError = ErrorBuilder.buildInvalidCredentialsError("appKey", str, str2);
        } else {
            ironSourceError = new IronSourceError(506, "Init Fail - appKey is missing");
        }
        q8Var.a(ironSourceError);
        return q8Var;
    }

    private void s() {
        if (this.M.booleanValue()) {
            IronLog.INTERNAL.verbose("load banner after init");
            this.M = Boolean.FALSE;
            a(this.N, this.O);
            this.N = null;
            this.O = null;
        }
    }

    private void t() {
        this.h = IronSourceLoggerManager.getLogger(0);
        com.ironsource.mediationsdk.logger.b bVar = new com.ironsource.mediationsdk.logger.b(null, 1);
        this.j = bVar;
        this.h.addLogger(bVar);
        this.i = new cm();
    }

    private boolean u() {
        try {
            IronLog.INTERNAL.verbose("AdQuality SDK exist: " + IronSourceAdQuality.class.getName());
            return true;
        } catch (Throwable th) {
            n9.d().a(th);
            IronLog.INTERNAL.verbose("No AdQuality SDK found");
            return false;
        }
    }

    private boolean v() {
        qs qsVar = this.m;
        return (qsVar == null || qsVar.c() == null || this.m.c().c() == null) ? false : true;
    }

    private boolean w() {
        return v() && x();
    }

    private boolean x() {
        qs qsVar = this.m;
        return (qsVar == null || qsVar.j() == null || this.m.j().a() == null || this.m.j().a().size() <= 0) ? false : true;
    }

    private synchronized boolean z() {
        return this.u;
    }

    public boolean C() {
        Throwable th;
        boolean z;
        try {
            if (this.G) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "Interstitial was initialized in demand only mode. Use isISDemandOnlyInterstitialReady instead", 3);
                return false;
            }
            lj ljVar = this.S;
            boolean z2 = ljVar != null && ljVar.u();
            try {
                sj.i().a(new wb(z2 ? 2101 : 2102, IronSourceUtils.getMediationAdditionalData(false, true, 1)));
                this.h.log(IronSourceLogger.IronSourceTag.API, "isInterstitialReady():" + z2, 1);
                return z2;
            } catch (Throwable th2) {
                z = z2;
                th = th2;
                n9.d().a(th);
                IronSourceLoggerManager ironSourceLoggerManager = this.h;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                ironSourceLoggerManager.log(ironSourceTag, "isInterstitialReady():" + z, 1);
                this.h.logException(ironSourceTag, "isInterstitialReady()", th);
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0033 */
    public boolean H() {
        Throwable th;
        boolean z;
        boolean z2;
        try {
            if (this.F) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "Rewarded Video was initialized in demand only mode. Use isISDemandOnlyRewardedVideoAvailable instead", 3);
                return false;
            }
            if (this.Y || this.a0) {
                zq zqVar = this.T;
                if (zqVar == null || !zqVar.u()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                hg hgVar = this.Q;
                if (hgVar == null || !hgVar.d()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            try {
                JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
                a(mediationAdditionalData, new Object[][]{new Object[]{"programmatic", Integer.valueOf(this.d0)}});
                er.i().a(new wb(z2 ? 1101 : 1102, mediationAdditionalData));
                this.h.log(IronSourceLogger.IronSourceTag.API, "isRewardedVideoAvailable():" + z2, 1);
                return z2;
            } catch (Throwable th2) {
                z = z2;
                th = th2;
                n9.d().a(th);
                IronSourceLoggerManager ironSourceLoggerManager = this.h;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                ironSourceLoggerManager.log(ironSourceTag, "isRewardedVideoAvailable():" + z, 1);
                this.h.logException(ironSourceTag, "isRewardedVideoAvailable()", th);
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }

    public boolean L() {
        return z();
    }

    public void M() {
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadInterstitial()", 1);
        try {
            if (this.G) {
                this.h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", 3);
                n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", "Interstitial"));
                return;
            }
            if (!this.J) {
                this.h.log(ironSourceTag, "init() must be called before loadInterstitial()", 3);
                n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() must be called before loadInterstitial()", "Interstitial"));
                return;
            }
            s.d dVarA = s.c().a();
            if (dVarA == s.d.c) {
                this.h.log(ironSourceTag, "init() had failed", 3);
                n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                return;
            }
            if (dVarA == s.d.b) {
                if (!s.c().d()) {
                    this.b0 = true;
                    return;
                } else {
                    this.h.log(ironSourceTag, "init() had failed", 3);
                    n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                    return;
                }
            }
            if (!B()) {
                this.h.log(ironSourceTag, "No interstitial configurations found", 3);
                n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
                return;
            }
            lj ljVar = this.S;
            if (ljVar == null) {
                this.b0 = true;
            } else {
                ljVar.A();
            }
        } catch (Throwable th) {
            n9.d().a(th);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "loadInterstitial()", th);
            n.a().b(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(510, th.getMessage()));
        }
    }

    public void N() {
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadRewardedVideo()", 1);
        try {
            if (this.F) {
                this.h.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", 3);
                n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", "Rewarded Video"));
                return;
            }
            if (!this.Y && !this.n0) {
                this.h.log(ironSourceTag, "Rewarded Video is not initiated with manual load", 3);
                return;
            }
            if (!this.I) {
                this.h.log(ironSourceTag, "init() must be called before loadRewardedVideo()", 3);
                n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() must be called before loadRewardedVideo()", "Rewarded Video"));
                return;
            }
            s.d dVarA = s.c().a();
            if (dVarA == s.d.c) {
                this.h.log(ironSourceTag, "init() had failed", 3);
                n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
                return;
            }
            if (dVarA == s.d.b) {
                if (!s.c().d()) {
                    this.Z = true;
                    return;
                } else {
                    this.h.log(ironSourceTag, "init() had failed", 3);
                    n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
                    return;
                }
            }
            if (!J()) {
                this.h.log(ironSourceTag, "No rewarded video configurations found", 3);
                n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", "Rewarded Video"));
                return;
            }
            zq zqVar = this.T;
            if (zqVar == null) {
                this.Z = true;
            } else {
                zqVar.A();
            }
        } catch (Throwable th) {
            n9.d().a(th);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "loadRewardedVideo()", th);
            n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, new IronSourceError(510, th.getMessage()));
        }
    }

    public void O() {
        lj ljVar = this.S;
        if (ljVar != null) {
            ljVar.a(null);
        }
        zq zqVar = this.T;
        if (zqVar != null) {
            zqVar.a(null);
        }
        f6 f6Var = this.U;
        if (f6Var != null) {
            f6Var.a(null);
        }
        this.n0 = false;
    }

    public void P() {
        IronLog.API.info("removing all impression data listeners");
        tk.b().d();
        hg hgVar = this.Q;
        if (hgVar != null) {
            hgVar.c();
        }
        w wVar = this.R;
        if (wVar != null) {
            wVar.c();
        }
    }

    public void R() {
        if (s0) {
            return;
        }
        s0 = true;
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
        try {
            mediationAdditionalData.put("status", "false");
            mediationAdditionalData.put("errorCode", 1);
        } catch (JSONException e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        er.i().a(new wb(114, mediationAdditionalData));
    }

    public ISDemandOnlyBannerLayout a(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBannerForDemandOnly()", 1);
        if (activity == null) {
            this.h.log(ironSourceTag, "createBannerForDemandOnly() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new ISDemandOnlyBannerLayout(activity, iSBannerSize);
    }

    public synchronized IronSourceError a(Context context, String str, boolean z, InitializationListener initializationListener, io ioVar, IronSource.AD_UNIT... ad_unitArr) {
        IronLog.INTERNAL.verbose("GitHash: 5411e20");
        if (!ik.a(context, "Init Failed - provided context is null")) {
            d("Provided context is null");
            return new IronSourceError(2000, "Provided context is null");
        }
        this.g.a(context);
        boolean z2 = context instanceof Activity;
        if (z2) {
            e((Activity) context);
        }
        if (initializationListener != null) {
            this.V = initializationListener;
        }
        AtomicBoolean atomicBoolean = this.t;
        if (atomicBoolean == null || !atomicBoolean.compareAndSet(true, false)) {
            if (ad_unitArr != null) {
                a(z2, z, ioVar != null, ad_unitArr);
                if (z() && !z) {
                    Q();
                }
            } else {
                this.h.log(IronSourceLogger.IronSourceTag.API, "Multiple calls to init without ad units are not allowed", 3);
            }
            es esVarB = fs.a.b();
            if (z()) {
                a(this.m);
                return new IronSourceError(2040, "Already finished init");
            }
            if (esVarB == es.c) {
                return new IronSourceError(2060, "Legacy init failed");
            }
            if (esVarB == es.a) {
                return new IronSourceError(2020, "Already called new init");
            }
            if (ioVar != null) {
                a(ioVar);
            }
            return new IronSourceError(2030, "Old Api init in progress");
        }
        fs.a.a(ioVar == null);
        if ((ad_unitArr == null || ad_unitArr.length == 0) && ioVar == null) {
            for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
                this.z.add(ad_unit);
            }
            this.I = true;
            this.J = true;
            this.K = true;
            this.L = true;
        } else {
            for (IronSource.AD_UNIT ad_unit2 : ad_unitArr) {
                this.z.add(ad_unit2);
                this.A.add(ad_unit2);
                if (ad_unit2.equals(IronSource.AD_UNIT.INTERSTITIAL)) {
                    this.J = true;
                }
                if (ad_unit2.equals(IronSource.AD_UNIT.BANNER)) {
                    this.K = true;
                }
                if (ad_unit2.equals(IronSource.AD_UNIT.NATIVE_AD)) {
                    this.L = true;
                }
                if (ad_unit2.equals(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                    this.I = true;
                }
            }
        }
        IronLog.API.info("init(appKey:" + str + ")");
        q8 q8VarR = r(str);
        if (q8VarR.b()) {
            this.n = str;
        }
        qs qsVarA = a(context, this.n);
        if (qsVarA != null) {
            IronLog.INTERNAL.verbose("init cache exists");
            a(qsVarA.c().b().e());
        } else {
            IronLog.INTERNAL.verbose("init cache does not exist");
        }
        ContextProvider.getInstance().updateAppContext(context.getApplicationContext());
        this.d.a(context.getApplicationContext(), TimeUnit.HOURS.toMillis(ua.a.d()));
        this.l0.g(IronSourceUtils.getSDKVersion());
        this.l0.a(jg.a());
        this.l0.b(IronSourceUtils.isGooglePlayInstalled(context));
        this.l0.a(i1.a());
        S();
        c(context);
        if (this.n == null) {
            s.c().f();
            if (this.z.contains(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                hq.a().a(false, null);
            }
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, q8VarR.a().toString(), 1);
            return new IronSourceError(2010, "App key is null");
        }
        this.l0.a(context);
        this.l0.c(this.n);
        this.l0.h(this.w);
        if (this.B) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z);
            if (ad_unitArr != null) {
                for (IronSource.AD_UNIT ad_unit3 : ad_unitArr) {
                    try {
                        mediationAdditionalData.put(ad_unit3.toString(), true);
                    } catch (Exception e) {
                        n9.d().a(e);
                    }
                }
            }
            int i = this.E + 1;
            this.E = i;
            a(z2, z, i, mediationAdditionalData, ioVar != null);
            this.B = false;
        }
        return null;
    }

    public qs a(Context context, String str) {
        if (wi.a(context)) {
            c8 c8VarC = wi.c(context);
            String strD = c8VarC.d();
            String strF = c8VarC.f();
            String strE = c8VarC.e();
            if (strD.equals(str)) {
                qs qsVar = new qs(context, strD, strF, strE);
                qsVar.a(qs.a.c);
                return qsVar;
            }
        }
        return null;
    }

    public sp.b a(InterstitialPlacement interstitialPlacement) {
        return this.e.a(ContextProvider.getInstance().getApplicationContext(), interstitialPlacement, IronSource.AD_UNIT.INTERSTITIAL);
    }

    public sp.b a(Placement placement) {
        return this.e.a(ContextProvider.getInstance().getApplicationContext(), placement, IronSource.AD_UNIT.REWARDED_VIDEO);
    }

    public String a(Context context) {
        String strCompressAndEncrypt;
        iv ivVarJ;
        qa qaVarH = h();
        es esVar = null;
        try {
            es esVarA = fs.a.a();
            try {
                qaVarH.a(83005, esVarA);
                if (context == null) {
                    IronLog.API.error("bidding data cannot be retrieved, context required");
                    qaVarH.a(83008, null);
                    return null;
                }
                if (esVarA == es.a) {
                    IronLog.API.error("bidding data cannot be retrieved, SDK not initialized");
                    qaVarH.a(83011, null);
                    return null;
                }
                s.c().g();
                qs qsVar = this.m;
                boolean zE = (qsVar == null || (ivVarJ = qsVar.c().b().j()) == null) ? true : ivVarJ.e();
                this.l0.b(context);
                JSONObject jSONObjectA = new hv().a(context);
                com.ironsource.mediationsdk.d.b().a(jSONObjectA, true);
                strCompressAndEncrypt = zE ? IronSourceAES.compressAndEncrypt(jSONObjectA.toString()) : IronSourceAES.encrypt(jSONObjectA.toString());
                if (TextUtils.isEmpty(strCompressAndEncrypt)) {
                    qaVarH.a(83006, esVarA);
                }
                qaVarH.a(83010, esVarA);
                return strCompressAndEncrypt;
            } catch (Exception unused) {
                esVar = esVarA;
                qaVarH.a(83007, esVar);
                esVarA = esVar;
                strCompressAndEncrypt = null;
            }
        } catch (Exception unused2) {
        }
    }

    public String a(String str, sp.b bVar) {
        if (bVar == null) {
            return null;
        }
        int i = b.c[bVar.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return null;
        }
        return "placement " + str + " is capped";
    }

    public HashSet<String> a(String str, String str2) {
        qs qsVar = this.m;
        return qsVar == null ? new HashSet<>() : qsVar.k().a(str, str2);
    }

    public synchronized List<IronSource.AD_UNIT> a(Context context, String str, boolean z, IronSource.AD_UNIT... ad_unitArr) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        if ((ad_unitArr == null || ad_unitArr.length == 0) && z) {
            if (this.I) {
                a(IronSource.AD_UNIT.REWARDED_VIDEO);
            } else {
                this.F = true;
                arrayList.add(IronSource.AD_UNIT.REWARDED_VIDEO);
            }
            if (this.J) {
                a(IronSource.AD_UNIT.INTERSTITIAL);
            } else {
                this.G = true;
                arrayList.add(IronSource.AD_UNIT.INTERSTITIAL);
            }
            if (this.K) {
                a(IronSource.AD_UNIT.BANNER);
            } else {
                this.H = true;
                arrayList.add(IronSource.AD_UNIT.BANNER);
            }
        } else {
            for (IronSource.AD_UNIT ad_unit : ad_unitArr) {
                if (ad_unit.equals(IronSource.AD_UNIT.INTERSTITIAL)) {
                    if (this.J) {
                        a(ad_unit);
                    } else {
                        this.G = true;
                        if (!arrayList.contains(ad_unit)) {
                            arrayList.add(ad_unit);
                        }
                    }
                }
                if (ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                    if (this.I) {
                        a(ad_unit);
                    } else {
                        this.F = true;
                        if (!arrayList.contains(ad_unit)) {
                            arrayList.add(ad_unit);
                        }
                    }
                }
                if (ad_unit.equals(IronSource.AD_UNIT.BANNER)) {
                    if (this.K) {
                        a(ad_unit);
                    } else {
                        this.H = true;
                        if (!arrayList.contains(ad_unit)) {
                            arrayList.add(ad_unit);
                        }
                    }
                }
            }
        }
        if (context != null) {
            if (context instanceof Activity) {
                e((Activity) context);
            }
            ContextProvider.getInstance().updateAppContext(context.getApplicationContext());
        }
        return arrayList;
    }

    public void a() {
        if (this.M.booleanValue()) {
            this.M = Boolean.FALSE;
            n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(603, "init() had failed"));
            this.N = null;
            this.O = null;
        }
        if (this.b0) {
            this.b0 = false;
            n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
        }
        if (this.Z) {
            this.Z = false;
            n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
        }
        synchronized (this.e0) {
            Iterator<com.ironsource.mediationsdk.demandOnly.h.d> it = this.e0.values().iterator();
            while (it.hasNext()) {
                String strC = it.next().c();
                ((ISDemandOnlyInterstitialListener) this.q0.a(strC)).onInterstitialAdLoadFailed(strC, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
            }
            this.e0.clear();
        }
        synchronized (this.g0) {
            Iterator<com.ironsource.mediationsdk.demandOnly.h.d> it2 = this.g0.values().iterator();
            while (it2.hasNext()) {
                String strC2 = it2.next().c();
                ((ISDemandOnlyRewardedVideoListener) this.r0.a(strC2)).onRewardedVideoAdLoadFailed(strC2, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
            }
            this.g0.clear();
        }
        synchronized (this.f0) {
            for (com.ironsource.mediationsdk.demandOnly.h.b bVar : this.f0.values()) {
                ISDemandOnlyBannerLayout iSDemandOnlyBannerLayoutG = bVar.g();
                if (iSDemandOnlyBannerLayoutG != null) {
                    iSDemandOnlyBannerLayoutG.getListener().a(bVar.c(), ErrorBuilder.buildInitFailedError("init() had failed", "Banner"));
                }
            }
            this.f0.clear();
        }
    }

    public void a(long j, qs.a aVar) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(y());
        try {
            mediationAdditionalData.put("duration", j);
            mediationAdditionalData.put("sessionDepth", this.E);
            mediationAdditionalData.put("ext1", aVar.a());
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        er.i().a(new wb(514, mediationAdditionalData));
    }

    public void a(Activity activity) {
        try {
            if (FeaturesManager.getInstance().getStopUseOnResumeAndPause()) {
                return;
            }
            this.h.log(IronSourceLogger.IronSourceTag.API, "onPause()", 1);
            ContextProvider.getInstance().onPause(activity);
        } catch (Throwable th) {
            n9.d().a(th);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "onPause()", th);
        }
    }

    public synchronized void a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        com.ironsource.mediationsdk.demandOnly.h.b bVarA = new com.ironsource.mediationsdk.demandOnly.h.c().b(str).a(activity).a(iSDemandOnlyBannerLayout).a(IronSource.AD_UNIT.BANNER).a();
        IronSourceError ironSourceErrorA = bVarA.a();
        if (ironSourceErrorA != null) {
            this.h.log(IronSourceLogger.IronSourceTag.API, ironSourceErrorA.getErrorMessage(), 3);
            if (iSDemandOnlyBannerLayout != null) {
                iSDemandOnlyBannerLayout.getListener().a(str, ironSourceErrorA);
            }
            return;
        }
        IronSourceError ironSourceErrorA2 = a(s.c().a());
        if (ironSourceErrorA2 != null) {
            this.h.log(IronSourceLogger.IronSourceTag.API, ironSourceErrorA2.getErrorMessage(), 3);
            iSDemandOnlyBannerLayout.getListener().a(str, ironSourceErrorA2);
            return;
        }
        ContextProvider.getInstance().updateActivity(activity);
        if (a(bVarA)) {
            return;
        }
        if (!w()) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            iSDemandOnlyBannerLayout.getListener().a(str, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
        } else {
            if (b(bVarA)) {
                return;
            }
            this.j0.a(iSDemandOnlyBannerLayout, str);
        }
    }

    public synchronized void a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        com.ironsource.mediationsdk.demandOnly.h.b bVarA = new com.ironsource.mediationsdk.demandOnly.h.c().b(str).a(activity).a(true).a(str2).a(iSDemandOnlyBannerLayout).a(IronSource.AD_UNIT.BANNER).a();
        IronSourceError ironSourceErrorA = bVarA.a();
        if (ironSourceErrorA != null) {
            this.h.log(IronSourceLogger.IronSourceTag.API, ironSourceErrorA.getErrorMessage(), 3);
            if (iSDemandOnlyBannerLayout != null) {
                iSDemandOnlyBannerLayout.getListener().a(str, ironSourceErrorA);
            }
            return;
        }
        IronSourceError ironSourceErrorA2 = a(s.c().a());
        if (ironSourceErrorA2 != null) {
            this.h.log(IronSourceLogger.IronSourceTag.API, ironSourceErrorA2.getErrorMessage(), 3);
            iSDemandOnlyBannerLayout.getListener().a(str, ironSourceErrorA2);
            return;
        }
        ContextProvider.getInstance().updateActivity(activity);
        if (a(bVarA)) {
            return;
        }
        if (!w()) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            iSDemandOnlyBannerLayout.getListener().a(str, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
        } else {
            if (b(bVarA)) {
                return;
            }
            this.j0.a(iSDemandOnlyBannerLayout, str, str2);
        }
    }

    public synchronized void a(Activity activity, String str) {
        a(new com.ironsource.mediationsdk.demandOnly.h.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.INTERSTITIAL).b(), (ISDemandOnlyInterstitialListener) this.q0.a(str));
    }

    public synchronized void a(Activity activity, String str, String str2) {
        a(new com.ironsource.mediationsdk.demandOnly.h.c().b(str).a(str2).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(true).a(IronSource.AD_UNIT.REWARDED_VIDEO).b(), (ISDemandOnlyRewardedVideoListener) this.r0.a(str));
    }

    public synchronized void a(Context context, String str, boolean z, InitializationListener initializationListener, IronSource.AD_UNIT... ad_unitArr) {
        c(z);
        if (a(context, str, z, initializationListener, null, ad_unitArr) == null) {
            s.c().a(this);
            s.c().a(this.k0);
            s.c().a(context, str, this.o, ad_unitArr);
        }
    }

    public synchronized void a(Context context, String str, IronSource.AD_UNIT... ad_unitArr) {
        List<IronSource.AD_UNIT> listA = a(context, str, true, ad_unitArr);
        if (!listA.isEmpty()) {
            a(context, str, true, (InitializationListener) null, (IronSource.AD_UNIT[]) listA.toArray(new IronSource.AD_UNIT[listA.size()]));
        }
    }

    public void a(IronSource.AD_UNIT ad_unit, ju juVar) {
        f6 f6Var;
        zq zqVar;
        lj ljVar;
        if (this.n0) {
            if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL && (ljVar = this.S) != null) {
                ljVar.a(juVar);
            }
            if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO && (zqVar = this.T) != null) {
                zqVar.a(juVar);
            }
            if (ad_unit != IronSource.AD_UNIT.BANNER || (f6Var = this.U) == null) {
                return;
            }
            f6Var.a(juVar);
        }
    }

    public void a(IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        if (ad_unit == null) {
            IronLog.API.error("AdUnit should not be null.");
            return;
        }
        IronLog ironLog = IronLog.API;
        Object[] objArr = new Object[2];
        objArr[0] = ad_unit.name();
        objArr[1] = waterfallConfiguration == null ? "NULL" : waterfallConfiguration.toString();
        ironLog.info(String.format("(%s, %s)", objArr));
        wb wbVar = new wb(53, IronSourceUtils.getMediationAdditionalData(false));
        wbVar.a("ext1", waterfallConfiguration == null ? "" : waterfallConfiguration.toJsonString());
        er.i().a(wbVar, ad_unit);
        this.l0.a(ad_unit, waterfallConfiguration);
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout) {
        f6 f6Var;
        this.h.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            if (!this.c0 || (f6Var = this.U) == null) {
                w wVar = this.R;
                if (wVar != null) {
                    wVar.a(ironSourceBannerLayout);
                }
            } else {
                f6Var.a(ironSourceBannerLayout);
            }
        } catch (Throwable th) {
            n9.d().a(th);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "destroyBanner()", th);
        }
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout, String str) {
        IronLog.INTERNAL.verbose("placementName = " + str);
        if (this.H) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildInitFailedError("Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", "Banner"));
            return;
        }
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) {
            StringBuilder sb = new StringBuilder();
            sb.append("loadBanner can't be called - ");
            sb.append(ironSourceBannerLayout == null ? "banner layout is null " : "banner layout is destroyed");
            String string = sb.toString();
            this.h.log(IronSourceLogger.IronSourceTag.API, string, 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError(string));
            return;
        }
        if (!this.K) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "init() must be called before loadBanner()", 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError("init() must be called before loadBanner()"));
            return;
        }
        if (ironSourceBannerLayout.getSize().getDescription().equals("CUSTOM") && (ironSourceBannerLayout.getSize().getWidth() <= 0 || ironSourceBannerLayout.getSize().getHeight() <= 0)) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "loadBanner: Unsupported banner size. Height and width must be bigger than 0", 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.unsupportedBannerSize(""));
            return;
        }
        s.d dVarA = s.c().a();
        if (dVarA == s.d.c) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
            n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(600, "Init() had failed"));
            return;
        }
        if (dVarA == s.d.b) {
            if (s.c().d()) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(601, "Init() had failed"));
                return;
            } else {
                this.N = ironSourceBannerLayout;
                this.M = Boolean.TRUE;
                this.O = str;
                return;
            }
        }
        if (!w()) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(615, "the server response does not contain banner data"));
            return;
        }
        w wVar = this.R;
        if (wVar == null && this.U == null) {
            this.N = ironSourceBannerLayout;
            this.M = Boolean.TRUE;
            this.O = str;
        } else if (this.c0) {
            this.U.a(ironSourceBannerLayout, new Placement(g(str)));
        } else {
            wVar.a(ironSourceBannerLayout, g(str));
        }
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.C = ironSourceSegment;
        zq zqVar = this.T;
        if (zqVar != null) {
            zqVar.a(ironSourceSegment);
        }
        hg hgVar = this.Q;
        if (hgVar != null) {
            hgVar.a(ironSourceSegment);
        }
        lj ljVar = this.S;
        if (ljVar != null) {
            ljVar.a(ironSourceSegment);
        }
        w wVar = this.R;
        if (wVar != null) {
            wVar.a(ironSourceSegment);
        }
        f6 f6Var = this.U;
        if (f6Var != null) {
            f6Var.a(ironSourceSegment);
        }
        AdQualityBridge adQualityBridge = this.o0;
        if (adQualityBridge != null) {
            adQualityBridge.setSegment(ironSourceSegment);
        }
        sj.i().a(this.C);
        er.i().a(this.C);
        mp.P.a(this.C);
    }

    public void a(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        this.q0.a(iSDemandOnlyInterstitialListener);
    }

    public void a(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        this.r0.a(iSDemandOnlyRewardedVideoListener);
    }

    public void a(com.ironsource.mediationsdk.demandOnly.h.d dVar, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        String strC = dVar.c();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + strC);
        try {
            if (!this.I) {
                ironLog.error("initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strC, new IronSourceError(510, "initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()"));
                return;
            }
            if (!this.F) {
                ironLog.error("Rewarded video was initialized in mediation mode");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strC, new IronSourceError(510, "Rewarded video was initialized in mediation mode"));
                return;
            }
            s.d dVarA = s.c().a();
            if (dVarA == s.d.c) {
                ironLog.error("init() had failed");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strC, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
                return;
            }
            IronSourceError ironSourceErrorA = dVar.a();
            if (ironSourceErrorA != null) {
                if (ironSourceErrorA.getErrorCode() == 1060) {
                    b(81321, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                }
                ironLog.error(ironSourceErrorA.toString());
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strC, ironSourceErrorA);
                return;
            }
            e(dVar.e());
            if (dVarA == s.d.b) {
                if (s.c().d()) {
                    ironLog.error("init() had failed");
                    iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strC, ErrorBuilder.buildInitFailedError("init() had failed", "Rewarded Video"));
                    return;
                }
                synchronized (this.g0) {
                    this.g0.put(strC, dVar);
                }
                if (TextUtils.isEmpty(dVar.b())) {
                    return;
                }
                b(83002, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                return;
            }
            if (!J()) {
                ironLog.error("No rewarded video configurations found");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strC, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", "Rewarded Video"));
                return;
            }
            synchronized (this.g0) {
                com.ironsource.mediationsdk.demandOnly.k kVar = this.i0;
                if (kVar != null) {
                    kVar.a(dVar);
                    return;
                }
                this.g0.put(strC, dVar);
                if (!TextUtils.isEmpty(dVar.b())) {
                    b(83002, IronSourceUtils.getMediationAdditionalData(true, !TextUtils.isEmpty(dVar.b()), 1));
                }
                return;
            }
            n9.d().a(th);
            IronLog.API.error(th.getMessage());
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strC, new IronSourceError(510, th.getMessage()));
        } catch (Throwable th) {
            n9.d().a(th);
            IronLog.API.error(th.getMessage());
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(strC, new IronSourceError(510, th.getMessage()));
        }
    }

    public void a(ImpressionDataListener impressionDataListener) {
        if (ik.a(impressionDataListener, "removeImpressionDataListener - listener is null")) {
            tk.b().b(impressionDataListener);
            hg hgVar = this.Q;
            if (hgVar != null) {
                hgVar.a(impressionDataListener);
            }
            w wVar = this.R;
            if (wVar != null) {
                wVar.a(impressionDataListener);
            }
        }
    }

    public void a(LogListener logListener) {
        if (logListener == null) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "setLogListener(LogListener:null)", 1);
            return;
        }
        this.j.a(logListener);
        this.h.log(IronSourceLogger.IronSourceTag.API, "setLogListener(LogListener:" + logListener.getClass().getSimpleName() + ")", 1);
        er.i().a(new wb(67, IronSourceUtils.getMediationAdditionalData(false)));
    }

    public void a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        IronLog.API.info();
        wg.a().a(levelPlayInterstitialListener);
    }

    public void a(LevelPlayRewardedVideoListener levelPlayRewardedVideoListener) {
        IronLog.API.info();
        hq.a().a(levelPlayRewardedVideoListener);
    }

    public synchronized void a(LevelPlayRewardedVideoManualListener levelPlayRewardedVideoManualListener) {
        String str;
        IronLog ironLog = IronLog.API;
        ironLog.info();
        if (!this.I) {
            if (levelPlayRewardedVideoManualListener == null) {
                this.Y = false;
                str = "Disabling rewarded video manual mode";
            } else {
                this.Y = true;
                str = "Enabling rewarded video manual mode";
            }
            ironLog.info(str);
        }
        hq.a().a(levelPlayRewardedVideoManualListener);
    }

    public void a(SegmentListener segmentListener) {
        cm cmVar = this.i;
        if (cmVar != null) {
            cmVar.a(segmentListener);
            s.c().a(this.i);
        }
    }

    public synchronized void a(String str) {
        try {
            IronLog ironLog = IronLog.API;
            ironLog.info("instanceId=" + str);
            ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener = (ISDemandOnlyRewardedVideoListener) this.r0.a(str);
            try {
                if (!this.F) {
                    ironLog.error("Rewarded video was initialized in mediation mode. Use showRewardedVideo instead");
                    iSDemandOnlyRewardedVideoListener.onRewardedVideoAdShowFailed(str, new IronSourceError(508, "Rewarded video was initialized in mediation mode. Use showRewardedVideo instead"));
                    return;
                }
                com.ironsource.mediationsdk.demandOnly.k kVar = this.i0;
                if (kVar != null) {
                    kVar.b(str);
                } else {
                    ironLog.error("Rewarded video was not initiated");
                    iSDemandOnlyRewardedVideoListener.onRewardedVideoAdShowFailed(str, new IronSourceError(508, "Rewarded video was not initiated"));
                }
            } catch (Exception e) {
                n9.d().a(e);
                IronLog.API.error(e.getMessage());
                if (iSDemandOnlyRewardedVideoListener != null) {
                    iSDemandOnlyRewardedVideoListener.onRewardedVideoAdShowFailed(str, new IronSourceError(510, e.getMessage()));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(String str, List<String> list) {
        String strCheckMetaDataKeyValidity = MetaDataUtils.checkMetaDataKeyValidity(str);
        String strCheckMetaDataValueValidity = MetaDataUtils.checkMetaDataValueValidity(list);
        if (strCheckMetaDataKeyValidity.length() > 0) {
            IronLog.API.verbose(strCheckMetaDataKeyValidity);
            return;
        }
        if (strCheckMetaDataValueValidity.length() > 0) {
            IronLog.API.verbose(strCheckMetaDataValueValidity);
            return;
        }
        MetaData metaData = MetaDataUtils.formatMetaData(str, list);
        String metaDataKey = metaData.getMetaDataKey();
        List<String> metaDataValue = metaData.getMetaDataValue();
        if (!MetaDataUtils.isMediationOnlyKey(metaDataKey)) {
            com.ironsource.mediationsdk.c.b().c(metaDataKey, metaDataValue);
        } else if (z() && MetaDataUtils.isMediationKeysBeforeInit(metaDataKey)) {
            IronLog.API.error("setMetaData with key = " + metaDataKey + " must to be called before init");
        } else {
            tk.b().a(metaDataKey, metaDataValue);
        }
        try {
            ConcurrentHashMap<String, List<String>> concurrentHashMapD = com.ironsource.mediationsdk.c.b().d();
            concurrentHashMapD.putAll(tk.b().c());
            JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
            for (Map.Entry<String, List<String>> entry : concurrentHashMapD.entrySet()) {
                jSONObjectJsonObjectInit.put(entry.getKey(), entry.getValue());
            }
            this.m0.a(jSONObjectJsonObjectInit);
            this.l0.a(jSONObjectJsonObjectInit);
        } catch (JSONException e) {
            n9.d().a(e);
            IronLog.INTERNAL.error("got the following error " + e.getMessage());
        }
        er.i().a(new wb(z() ? 51 : 50, IronSourceUtils.getJsonForMetaData(str, list, metaDataValue)));
    }

    public void a(String str, JSONObject jSONObject) {
        if (ik.a(jSONObject, "setAdRevenueData - impressionData is null") && ik.a(str, "setAdRevenueData - dataSource is null")) {
            this.k0.a(str, jSONObject);
        }
    }

    public void a(List<IronSource.AD_UNIT> list, boolean z, r8 r8Var) {
        a(this.m);
        b(list, z, r8Var);
    }

    public void a(boolean z) {
        this.P = Boolean.valueOf(z);
        com.ironsource.mediationsdk.c.b().b(z);
        this.l0.a(z);
        er.i().a(new wb(z ? 40 : 41, IronSourceUtils.getMediationAdditionalData(false)));
    }

    public boolean a(g7 g7Var) {
        return this.e.b(ContextProvider.getInstance().getApplicationContext(), g7Var, IronSource.AD_UNIT.BANNER);
    }

    public boolean a(boolean z, qs qsVar) {
        a(qsVar);
        if (z()) {
            return true;
        }
        synchronized (this.l) {
            this.m = qsVar;
        }
        return b((List<IronSource.AD_UNIT>) qsVar.g(), z, qsVar.c());
    }

    public IronSourceBannerLayout b(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBanner()", 1);
        if (activity == null) {
            this.h.log(ironSourceTag, "createBanner() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new IronSourceBannerLayout(activity, iSBannerSize);
    }

    public qs b(Context context, String str, c cVar) {
        synchronized (this.l) {
            qs qsVar = this.m;
            if (qsVar != null) {
                return new qs(qsVar);
            }
            qs qsVarA = a(context, str, cVar);
            if (qsVarA == null || !qsVarA.p()) {
                IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
                qsVarA = a(context, k());
                if (qsVarA != null) {
                    IronSourceError ironSourceErrorBuildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(k(), str);
                    this.h.log(ironSourceTag, ironSourceErrorBuildUsingCachedConfigurationError.toString() + ": " + qsVarA.toString(), 1);
                    er.i().a(new wb(140, IronSourceUtils.getMediationAdditionalData(false)));
                }
            }
            if (qsVarA != null) {
                this.m = qsVarA;
                IronSourceUtils.saveLastResponse(context, qsVarA.toString());
                b(this.m, context);
                sj.i().c(true);
                er.i().c(true);
                mp.P.c(true);
            }
            return qsVarA;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a */
    public String b() {
        String str;
        if (this.L) {
            s sVarC = s.c();
            int i = b.b[sVarC.a().ordinal()];
            if (i == 1) {
                str = "init() had failed";
            } else if (i != 2) {
                str = "";
            } else if (sVarC.d()) {
                str = "init() had failed";
            } else {
                str = "init() not finished yet";
            }
        } else {
            str = "init() must be called first";
        }
        return (F() || !str.isEmpty()) ? str : "No Native Ad configurations found";
    }

    public void b(Activity activity) {
        IronLog ironLog = IronLog.API;
        ironLog.info("onResume()");
        try {
            if (!FeaturesManager.getInstance().getStopUseOnResumeAndPause()) {
                ContextProvider.getInstance().onResume(activity);
                return;
            }
            ironLog.info("onResume() is disabled");
        } catch (Throwable th) {
            this.h.logException(IronSourceLogger.IronSourceTag.API, "onResume()", th);
            n9.d().a(th);
        }
    }

    public synchronized void b(Activity activity, String str) {
        a(new com.ironsource.mediationsdk.demandOnly.h.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.REWARDED_VIDEO).b(), (ISDemandOnlyRewardedVideoListener) this.r0.a(str));
    }

    public synchronized void b(Activity activity, String str, String str2) {
        a(new com.ironsource.mediationsdk.demandOnly.h.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.INTERSTITIAL).a(true).a(str2).b(), (ISDemandOnlyInterstitialListener) this.q0.a(str));
    }

    public void b(Context context) {
        eu euVar = eu.a;
        euVar.b();
        if (!z()) {
            euVar.a(1721);
            IronLog.API.error("TestSuite cannot be launched, SDK not initialized");
            return;
        }
        if (!c(this.m)) {
            euVar.a(1722);
            IronLog.API.error("TestSuite cannot be launched, Please contact your account manager to enable it");
            return;
        }
        if (!IronSourceUtils.isNetworkConnected(context)) {
            euVar.a(1725);
            IronLog.API.error("TestSuite cannot be launched, No network connectivity");
            return;
        }
        lj ljVar = this.S;
        if (ljVar != null) {
            ljVar.J();
        }
        zq zqVar = this.T;
        if (zqVar != null) {
            zqVar.J();
        }
        f6 f6Var = this.U;
        if (f6Var != null) {
            f6Var.J();
            this.U.T();
        }
        new fu().a(context, k(), this.m.i(), IronSourceUtils.getSDKVersion(), this.m.c().g().b(), d(), this.Y);
        this.n0 = true;
        euVar.c();
    }

    public void b(IronSourceBannerLayout ironSourceBannerLayout) {
        a(ironSourceBannerLayout, "");
    }

    public void b(ImpressionDataListener impressionDataListener) {
        if (ik.a(impressionDataListener, "addImpressionDataListener - listener is null")) {
            tk.b().a(impressionDataListener);
            hg hgVar = this.Q;
            if (hgVar != null) {
                hgVar.b(impressionDataListener);
            }
            w wVar = this.R;
            if (wVar != null) {
                wVar.b(impressionDataListener);
            }
            IronLog.API.info("add impression data listener to " + impressionDataListener.getClass().getSimpleName());
        }
    }

    public void b(qs qsVar, Context context) {
        b(qsVar);
        a(qsVar, context);
    }

    public void b(String str) {
        this.h.log(IronSourceLogger.IronSourceTag.API, "showDemandOnlyInterstitial() instanceId=" + str, 1);
        ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener = (ISDemandOnlyInterstitialListener) this.q0.a(str);
        try {
            if (!this.G) {
                IronLog.API.error("Interstitial was initialized in mediation mode. Use showInterstitial instead");
                iSDemandOnlyInterstitialListener.onInterstitialAdShowFailed(str, new IronSourceError(508, "Interstitial was initialized in mediation mode. Use showInterstitial instead"));
                return;
            }
            com.ironsource.mediationsdk.demandOnly.f fVar = this.h0;
            if (fVar != null) {
                fVar.a(str);
            } else {
                IronLog.API.error("Interstitial was not initiated");
                iSDemandOnlyInterstitialListener.onInterstitialAdShowFailed(str, new IronSourceError(508, "Interstitial was not initiated"));
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.API.error(e.getMessage());
            if (iSDemandOnlyInterstitialListener != null) {
                iSDemandOnlyInterstitialListener.onInterstitialAdShowFailed(str, ErrorBuilder.buildInitFailedError("showISDemandOnlyInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"));
            }
        }
    }

    public void b(String str, JSONObject jSONObject) {
        com.ironsource.mediationsdk.c.b().b(new v(str, jSONObject));
    }

    public en c() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> listA = a((ArrayList<String>) this.m.j().c());
        if (listA.size() > 0) {
            return new en(listA, this.m.c().e(), IronSourceUtils.getUserIdForNetworks(), tk.b(), this.C);
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{"errorCode", 1010}});
        a(84314, mediationAdditionalData);
        return null;
    }

    public void c(Activity activity) {
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "showInterstitial()", 1);
        try {
            if (this.G) {
                this.h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                wg.a().a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), null);
            } else {
                if (!A()) {
                    wg.a().a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), null);
                    return;
                }
                InterstitialPlacement interstitialPlacementF = f();
                if (interstitialPlacementF != null) {
                    c(activity, interstitialPlacementF.getPlacementName());
                } else {
                    wg.a().a(new IronSourceError(1020, "showInterstitial error: empty default placement in response"), null);
                }
            }
        } catch (Exception e) {
            n9.d().a(e);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "showInterstitial()", e);
            wg.a().a(new IronSourceError(510, e.getMessage()), null);
        }
    }

    public void c(Activity activity, String str) {
        String str2 = "showInterstitial(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (this.G) {
                this.h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                wg.a().a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), null);
            } else if (A()) {
                d(activity, str);
            } else {
                wg.a().a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), null);
            }
        } catch (Exception e) {
            n9.d().a(e);
            this.h.logException(IronSourceLogger.IronSourceTag.API, str2, e);
            wg.a().a(new IronSourceError(510, e.getMessage()), null);
        }
    }

    public void c(String str) {
        this.h.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            com.ironsource.mediationsdk.demandOnly.c cVar = this.j0;
            if (cVar != null) {
                cVar.a(str);
            }
        } catch (Throwable th) {
            n9.d().a(th);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "destroyISDemandOnlyBanner()", th);
        }
    }

    public void clearRewardedVideoServerParameters() {
        this.r = null;
    }

    public Boolean d() {
        return this.P;
    }

    public void d(Activity activity) {
        if (!I()) {
            hq.a().a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", "Rewarded Video"), null);
            this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", 3);
            return;
        }
        Placement placementG = g();
        if (placementG != null) {
            f(activity, placementG.getPlacementName());
            return;
        }
        this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo error: empty default placement in response", 3);
        hq.a().a(new IronSourceError(1021, "showRewardedVideo error: empty default placement in response"), null);
    }

    public void d(String str) {
        try {
            this.h.log(IronSourceLogger.IronSourceTag.API, "onInitFailed(reason:" + str + ")", 1);
            IronSourceUtils.sendAutomationLog("Mediation init failed");
            if (this.i != null) {
                Iterator<IronSource.AD_UNIT> it = this.z.iterator();
                while (it.hasNext()) {
                    a(it.next(), true);
                }
            }
            io ioVarO = o();
            if (ioVarO != null) {
                ioVarO.onInitFailed(new IronSourceError(2060, "Legacy init failed"));
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public qs e() {
        return this.m;
    }

    public synchronized boolean e(String str) {
        com.ironsource.mediationsdk.demandOnly.f fVar;
        fVar = this.h0;
        return fVar != null && fVar.b(str);
    }

    public void f(Activity activity, String str) {
        String str2 = "showRewardedVideo(" + str + ")";
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, str2, 1);
        try {
            if (this.F) {
                this.h.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", 3);
                hq.a().a(ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", "Rewarded Video"), null);
            } else if (I()) {
                e(activity, str);
            } else {
                hq.a().a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", "Rewarded Video"), null);
            }
        } catch (Exception e) {
            n9.d().a(e);
            this.h.logException(IronSourceLogger.IronSourceTag.API, str2, e);
            hq.a().a(new IronSourceError(510, e.getMessage()), null);
        }
    }

    public synchronized boolean f(String str) {
        com.ironsource.mediationsdk.demandOnly.k kVar;
        kVar = this.i0;
        return kVar != null && kVar.a(str);
    }

    public String getAdvertiserId(Context context) {
        String strP = this.c.p(context);
        er.i().a(new wb(65, IronSourceUtils.getMediationAdditionalData(false)));
        return !TextUtils.isEmpty(strP) ? strP : "";
    }

    public InterstitialPlacement getInterstitialPlacementInfo(String str) {
        Exception e;
        InterstitialPlacement interstitialPlacementI;
        try {
            interstitialPlacementI = i(str);
            try {
                if (interstitialPlacementI == null) {
                    this.h.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    interstitialPlacementI = f();
                }
                this.h.log(IronSourceLogger.IronSourceTag.API, "getPlacementInfo(placement: " + str + "):" + interstitialPlacementI, 1);
            } catch (Exception e2) {
                e = e2;
                n9.d().a(e);
            }
        } catch (Exception e3) {
            e = e3;
            interstitialPlacementI = null;
        }
        return interstitialPlacementI;
    }

    public Placement getRewardedVideoPlacementInfo(String str) {
        Exception e;
        Placement placementL;
        try {
            placementL = l(str);
            try {
                if (placementL == null) {
                    this.h.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    placementL = g();
                }
                this.h.log(IronSourceLogger.IronSourceTag.API, "getPlacementInfo(placement: " + str + "):" + placementL, 1);
            } catch (Exception e2) {
                e = e2;
                n9.d().a(e);
            }
        } catch (Exception e3) {
            e = e3;
            placementL = null;
        }
        return placementL;
    }

    public String i() {
        return this.q;
    }

    public gn j(String str) {
        gn gnVarA;
        vm vmVarE = this.m.c().e();
        if (vmVarE == null) {
            return null;
        }
        return (TextUtils.isEmpty(str) || (gnVarA = vmVarE.a(str)) == null) ? vmVarE.e() : gnVarA;
    }

    public String k() {
        return this.n;
    }

    public String l() {
        return this.o;
    }

    public List<IronSource.AD_UNIT> m() {
        ArrayList arrayList = new ArrayList();
        Set<IronSource.AD_UNIT> set = this.z;
        if (set != null) {
            arrayList.addAll(set);
        }
        return arrayList;
    }

    public boolean m(String str) {
        if (!v()) {
            return false;
        }
        g7 g7VarA = null;
        try {
            g7VarA = this.m.c().c().a(str);
            if (g7VarA == null && (g7VarA = this.m.c().c().i()) == null) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "Banner default placement was not found", 3);
                return false;
            }
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        if (g7VarA == null) {
            return false;
        }
        return a(g7VarA);
    }

    public String n() {
        return this.s;
    }

    public boolean n(String str) {
        if (this.G) {
            return false;
        }
        boolean z = h(str) != sp.b.d;
        if (z) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.G, true, 1);
            try {
                mediationAdditionalData.put("placement", str);
                mediationAdditionalData.put("programmatic", 1);
            } catch (Exception e) {
                n9.d().a(e);
            }
            sj.i().a(new wb(2103, mediationAdditionalData));
        }
        return z;
    }

    public boolean o(String str) {
        int i;
        sp.b bVarK = k(str);
        boolean z = true;
        if (bVarK == null || ((i = b.c[bVarK.ordinal()]) != 1 && i != 2 && i != 3)) {
            z = false;
        }
        a(z, str);
        return z;
    }

    public Map<String, String> p() {
        return this.r;
    }

    public void p(String str) {
        IronLog.API.verbose("userId = " + str);
        this.o = str;
        er.i().a(new wb(52, IronSourceUtils.getJsonForUserId(false)));
        AdQualityBridge adQualityBridge = this.o0;
        if (adQualityBridge != null) {
            adQualityBridge.changeUserId(str);
        }
    }

    public IronSourceSegment q() {
        return this.C;
    }

    public String r() {
        return this.w;
    }

    public void removeInterstitialListener() {
        this.h.log(IronSourceLogger.IronSourceTag.API, "removeInterstitialListener()", 1);
        wg.a().a(null);
    }

    public void removeRewardedVideoListener() {
        this.h.log(IronSourceLogger.IronSourceTag.API, "removeRewardedVideoListener()", 1);
        hq.a().a(null);
    }

    public void setAdaptersDebug(boolean z) {
        com.ironsource.mediationsdk.c.b().a(z);
    }

    public boolean setDynamicUserId(String str) {
        try {
            q8 q8Var = new q8();
            a(str, q8Var);
            if (!q8Var.b()) {
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, q8Var.a().toString(), 2);
                return false;
            }
            this.q = str;
            er.i().a(new wb(52, IronSourceUtils.getJsonForUserId(true)));
            return true;
        } catch (Exception e) {
            n9.d().a(e);
            this.h.logException(IronSourceLogger.IronSourceTag.API, this.a + ":setDynamicUserId(dynamicUserId:" + str + ")", e);
            return false;
        }
    }

    public void setMediationType(String str) {
        try {
            String str2 = this.a + ":setMediationType(mediationType:" + str + ")";
            IronSourceLoggerManager ironSourceLoggerManager = this.h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            ironSourceLoggerManager.log(ironSourceTag, str2, 1);
            if (a(str, 1, 64) && q(str)) {
                this.s = str;
                this.l0.f(str);
            } else {
                this.h.log(ironSourceTag, " mediationType value is invalid - should be alphanumeric and 1-64 chars in length", 1);
            }
        } catch (Exception e) {
            n9.d().a(e);
            this.h.logException(IronSourceLogger.IronSourceTag.API, this.a + ":setMediationType(mediationType:" + str + ")", e);
        }
    }

    public void setRewardedVideoServerParameters(Map<String, String> map) {
        if (map != null) {
            try {
                if (map.size() == 0) {
                    return;
                }
                this.h.log(IronSourceLogger.IronSourceTag.API, this.a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", 1);
                this.r = new HashMap(map);
                wb wbVar = new wb(68, IronSourceUtils.getMediationAdditionalData(false));
                wbVar.a("ext1", map.toString());
                er.i().a(wbVar);
            } catch (Exception e) {
                n9.d().a(e);
                this.h.logException(IronSourceLogger.IronSourceTag.API, this.a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", e);
            }
        }
    }

    public void shouldTrackNetworkState(Context context, boolean z) {
        this.x = context;
        this.y = Boolean.valueOf(z);
        lj ljVar = this.S;
        if (ljVar != null) {
            ljVar.a(context, z);
        }
        if (this.a0) {
            zq zqVar = this.T;
            if (zqVar != null) {
                zqVar.a(context, z);
            }
        } else {
            hg hgVar = this.Q;
            if (hgVar != null) {
                hgVar.shouldTrackNetworkState(context, z);
            }
        }
        er.i().a(new wb(66, IronSourceUtils.getMediationAdditionalData(false)));
    }

    public boolean y() {
        return this.F || this.G || this.H;
    }
}
