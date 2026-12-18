package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.os.EnvironmentCompat;
import com.applovin.impl.a3;
import com.applovin.impl.a7;
import com.applovin.impl.b3;
import com.applovin.impl.e2;
import com.applovin.impl.e4;
import com.applovin.impl.f3;
import com.applovin.impl.f6;
import com.applovin.impl.g3;
import com.applovin.impl.h5;
import com.applovin.impl.j3;
import com.applovin.impl.k3;
import com.applovin.impl.k4;
import com.applovin.impl.l2;
import com.applovin.impl.l3;
import com.applovin.impl.l4;
import com.applovin.impl.m1;
import com.applovin.impl.m4;
import com.applovin.impl.m6;
import com.applovin.impl.mediation.MaxSegmentCollectionImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.n3;
import com.applovin.impl.n4;
import com.applovin.impl.o4;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.q5;
import com.applovin.impl.r2;
import com.applovin.impl.r5;
import com.applovin.impl.s6;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u7;
import com.applovin.impl.w3;
import com.applovin.impl.w4;
import com.applovin.impl.y1;
import com.applovin.impl.y6;
import com.applovin.impl.y7;
import com.applovin.impl.z6;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxSegmentCollection;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class k {
    public static k C0;
    public static Context D0;
    private static boolean E0;
    private static final boolean G0;
    private static volatile com.applovin.impl.c H0;
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WeakReference f216c;
    private final long d;
    private long e;
    private long f;
    private Long g;
    private long h;
    private com.applovin.impl.mediation.e i0;
    private final AppLovinSdkSettings j;
    private MaxSegmentCollection k;
    private List k0;
    private String l;
    private boolean p0;
    private volatile AppLovinSdk q;
    private String u0;
    private AppLovinSdkInitializationConfiguration v0;
    private AppLovinSdk.SdkInitializationListener y0;
    private AppLovinSdk.SdkInitializationListener z0;
    private static final Object I0 = new Object();
    private static final long F0 = System.currentTimeMillis();
    private final AtomicBoolean i = new AtomicBoolean();
    private final AtomicReference m = new AtomicReference();
    private final AtomicReference n = new AtomicReference();
    private final AtomicReference o = new AtomicReference();
    private final AtomicReference p = new AtomicReference();
    private final o r = new o(this);
    private final com.applovin.impl.f s = new com.applovin.impl.f(this);
    private final r2 t = new r2(this);
    private final m1 u = new m1(this);
    private final y6 v = new y6(this);
    private final AtomicReference w = new AtomicReference();
    private final AtomicReference x = new AtomicReference();
    private final AtomicReference y = new AtomicReference();
    private final AtomicReference z = new AtomicReference();
    private final AtomicReference A = new AtomicReference();
    private final AtomicReference B = new AtomicReference();
    private final AtomicReference C = new AtomicReference();
    private final AtomicReference D = new AtomicReference();
    private final AtomicReference E = new AtomicReference();
    private final AtomicReference F = new AtomicReference();
    private final AtomicReference G = new AtomicReference();
    private final AtomicReference H = new AtomicReference();
    private final AtomicReference I = new AtomicReference();
    private final AtomicReference J = new AtomicReference();
    private final AtomicReference K = new AtomicReference();
    private final AtomicReference L = new AtomicReference();
    private final AtomicReference M = new AtomicReference();
    private final AtomicReference N = new AtomicReference();
    private final AtomicReference O = new AtomicReference();
    private final AtomicReference P = new AtomicReference();
    private final AtomicReference Q = new AtomicReference();
    private final AtomicReference R = new AtomicReference();
    private final AtomicReference S = new AtomicReference();
    private final AtomicReference T = new AtomicReference();
    private final AtomicReference U = new AtomicReference();
    private final AtomicReference V = new AtomicReference();
    private final AtomicReference W = new AtomicReference();
    private final AtomicReference X = new AtomicReference();
    private final AtomicReference Y = new AtomicReference();
    private final AtomicReference Z = new AtomicReference();
    private final AtomicReference a0 = new AtomicReference();
    private final AtomicReference b0 = new AtomicReference();
    private final AtomicReference c0 = new AtomicReference();
    private final AtomicReference d0 = new AtomicReference();
    private final AtomicReference e0 = new AtomicReference();
    private final AtomicReference f0 = new AtomicReference();
    private final AtomicReference g0 = new AtomicReference();
    private final AtomicReference h0 = new AtomicReference();
    private final AtomicReference j0 = new AtomicReference();
    private final Object l0 = new Object();
    private final AtomicBoolean m0 = new AtomicBoolean(true);
    private final AtomicBoolean n0 = new AtomicBoolean();
    private final AtomicBoolean o0 = new AtomicBoolean();
    private boolean q0 = false;
    private boolean r0 = false;
    private boolean s0 = false;
    private int t0 = 0;
    private final Object w0 = new Object();
    private SdkConfigurationImpl x0 = new SdkConfigurationImpl(this);
    private final w4 A0 = new f6(this, true, "scheduleAdLoadIntegrationError", new q0(this));
    private final w4 B0 = new f6(this, true, "sdkInit", new r0(this));

    public class a implements h5.b {
        public a() {
        }

        public void a(JSONObject jSONObject) {
            boolean zIsValid = JsonUtils.isValid(jSONObject);
            k.this.c(jSONObject);
            if (((Boolean) k.this.a(g3.C7)).booleanValue()) {
                k kVar = k.this;
                kVar.i0 = new com.applovin.impl.mediation.e(kVar);
            }
            k.this.m().a();
            com.applovin.impl.n0.a(jSONObject, zIsValid, k.this);
            Boolean bool = JsonUtils.getBoolean(jSONObject, "smd", Boolean.FALSE);
            k.this.U().a(bool.booleanValue(), JsonUtils.getInt(jSONObject, "smd_delay_sec", 2));
            k.this.E().b();
            k kVar2 = k.this;
            kVar2.k0 = kVar2.a(jSONObject);
            if (zIsValid) {
                k.this.x0.setEnabledAmazonAdUnitIds(CollectionUtils.explode(JsonUtils.getString(jSONObject, "eaaui", "")));
            }
            k.this.s0().a(jSONObject);
            k.this.b(jSONObject);
            l2.b(((Boolean) k.this.a(l4.S5)).booleanValue());
            l2.a(((Boolean) k.this.a(l4.T5)).booleanValue());
            k.this.Q0();
            if (!((Boolean) k.this.a(l4.V2)).booleanValue() || zIsValid || !com.applovin.impl.n0.a(k.o())) {
                k.this.O0();
                return;
            }
            k.this.O();
            if (o.a()) {
                k.this.O().d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
            }
            k.this.T0();
        }
    }

    public class b implements com.applovin.impl.p0.c {
        public b() {
        }

        public void a(com.applovin.impl.p0.b bVar) {
            k.this.O();
            if (o.a()) {
                k.this.O().a("AppLovinSdk", "Terms and Privacy Policy flow completed with status: " + bVar);
            }
            k.this.o0.set(bVar.b());
            if (!bVar.a()) {
                k.this.c("Initializing SDK in MAX environment...");
                return;
            }
            k.this.O();
            if (o.a()) {
                k.this.O().a("AppLovinSdk", "Re-initializing SDK with the updated privacy settings...");
            }
            k.this.S0();
            k.this.R0();
        }
    }

    public class c implements h5.b {
        public c() {
        }

        public void a(JSONObject jSONObject) {
            k.this.c(jSONObject);
            k.this.i.set(false);
            k.this.O0();
        }
    }

    public class d implements n3.a {
        public final /* synthetic */ n3 a;

        public void b() {
        }

        public d(n3 n3Var) {
            this.a = n3Var;
        }

        public void a() {
            k.this.O();
            if (o.a()) {
                k.this.O().d("AppLovinSdk", "Connected to internet - re-initializing SDK");
            }
            synchronized (k.this.l0) {
                if (!k.this.p0) {
                    k.this.S0();
                }
            }
            this.a.b(this);
        }
    }

    public static long n() {
        return F0;
    }

    public static Context o() {
        return D0;
    }

    public void M0() {
        b(false);
    }

    public void X0() {
        a((Map) null);
    }

    public e i() {
        Object eVar = this.F.get();
        if (eVar == null) {
            synchronized (this.F) {
                eVar = this.F.get();
                if (eVar == null) {
                    eVar = new e(this);
                    this.F.set(eVar);
                }
            }
        }
        if (eVar == this.F) {
            eVar = null;
        }
        return (e) eVar;
    }

    public com.applovin.impl.i j() {
        Object iVar = this.a0.get();
        if (iVar == null) {
            synchronized (this.a0) {
                iVar = this.a0.get();
                if (iVar == null) {
                    iVar = new com.applovin.impl.i(this);
                    this.a0.set(iVar);
                }
            }
        }
        if (iVar == this.a0) {
            iVar = null;
        }
        return (com.applovin.impl.i) iVar;
    }

    public AppLovinAdServiceImpl k() {
        Object appLovinAdServiceImpl = this.m.get();
        if (appLovinAdServiceImpl == null) {
            synchronized (this.m) {
                appLovinAdServiceImpl = this.m.get();
                if (appLovinAdServiceImpl == null) {
                    appLovinAdServiceImpl = new AppLovinAdServiceImpl(this);
                    this.m.set(appLovinAdServiceImpl);
                }
            }
        }
        if (appLovinAdServiceImpl == this.m) {
            appLovinAdServiceImpl = null;
        }
        return (AppLovinAdServiceImpl) appLovinAdServiceImpl;
    }

    public g l() {
        Object gVar = this.K.get();
        if (gVar == null) {
            synchronized (this.K) {
                gVar = this.K.get();
                if (gVar == null) {
                    gVar = new g(this);
                    this.K.set(gVar);
                }
            }
        }
        if (gVar == this.K) {
            gVar = null;
        }
        return (g) gVar;
    }

    public h m() {
        Object hVar = this.X.get();
        if (hVar == null) {
            synchronized (this.X) {
                hVar = this.X.get();
                if (hVar == null) {
                    hVar = new h(this);
                    this.X.set(hVar);
                }
            }
        }
        if (hVar == this.X) {
            hVar = null;
        }
        return (h) hVar;
    }

    public ArrayService p() {
        Object arrayService = this.U.get();
        if (arrayService == null) {
            synchronized (this.U) {
                arrayService = this.U.get();
                if (arrayService == null) {
                    arrayService = new ArrayService(this);
                    this.U.set(arrayService);
                }
            }
        }
        if (arrayService == this.U) {
            arrayService = null;
        }
        return (ArrayService) arrayService;
    }

    static {
        try {
            AppLovinSdkUtils.runOnUiThread(new o0());
            G0 = true;
        } catch (Throwable unused) {
            G0 = false;
        }
    }

    private void A0() {
        Context context = D0;
        o oVarO = O();
        o4 o4VarP0 = p0();
        com.applovin.impl.p0 p0VarY = y();
        a(context);
        m0();
        j();
        p();
        c0();
        S().a(MaxAdapter.InitializationStatus.INITIALIZING);
        NativeCrashReporter.a(this);
        String str = this.a;
        if (str == null || str.length() != 86) {
            o.h("AppLovinSdk", "SDK key provided is invalid (" + this.a + "). Expected length: 86 characters.\n\nStack trace:\n" + Log.getStackTraceString(new Throwable()));
        }
        if (StringUtils.isValidString(this.f215b) && this.f215b.length() != 36) {
            String str2 = "Axon event key length " + this.f215b + " is invalid - expected 36";
            if (a7.c(this)) {
                throw new IllegalArgumentException(str2);
            }
            o.h("AppLovinSdk", str2);
        }
        if (p0VarY.l()) {
            String str3 = "Terms Flow has been replaced. " + p0VarY.g();
            if (a7.c(this)) {
                throw new IllegalStateException(str3);
            }
            o.h("AppLovinSdk", str3);
        }
        if (a7.i()) {
            o.h("AppLovinSdk", "Failed to find class for name: com.applovin.sdk.AppLovinSdk. Please ensure proguard rules have not been omitted from the build.");
        }
        if (!a7.b(this)) {
            o.h("AppLovinSdk", "Detected non-Android core JSON library. Please double-check that none of your third party libraries include custom implementation of org.json.JSONObject.");
        }
        if (a7.k(context)) {
            this.j.setVerboseLogging(true);
        }
        o0().a(l4.k, Boolean.valueOf(this.j.isVerboseLoggingEnabled()));
        l3.d(this);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        n4 n4Var = n4.c;
        if (TextUtils.isEmpty((String) o4VarP0.a(n4Var, null, defaultSharedPreferences))) {
            this.r0 = true;
            o4VarP0.b(n4Var, Boolean.toString(true), defaultSharedPreferences);
        } else {
            o4VarP0.b(n4Var, Boolean.toString(false), defaultSharedPreferences);
        }
        n4 n4Var2 = n4.d;
        if (((Boolean) o4VarP0.a(n4Var2, Boolean.FALSE)).booleanValue()) {
            if (o.a()) {
                oVarO.a("AppLovinSdk", "Initializing SDK for non-maiden launch");
            }
            this.s0 = true;
        } else {
            if (o.a()) {
                oVarO.a("AppLovinSdk", "Initializing SDK for maiden launch");
            }
            o4VarP0.b(n4Var2, Boolean.TRUE);
            o4VarP0.b(n4.r, Boolean.valueOf(p0VarY.j()));
        }
        n4 n4Var3 = n4.e;
        this.f = ((Long) o4VarP0.a(n4Var3, 0L)).longValue() + 1;
        p0().b(n4Var3, Long.valueOf(this.f));
        n4 n4Var4 = n4.f;
        this.g = (Long) o4VarP0.a(n4Var4, null);
        p0().b(n4Var4, Long.valueOf(F0));
        n4 n4Var5 = n4.g;
        String str4 = (String) o4VarP0.a(n4Var5, null);
        if (StringUtils.isValidString(str4)) {
            if (AppLovinSdk.VERSION_CODE > a7.g(str4)) {
                o4VarP0.b(n4Var5, AppLovinSdk.VERSION);
            }
        } else {
            o4VarP0.b(n4Var5, AppLovinSdk.VERSION);
        }
        v0().d(y1.e, CollectionUtils.map("details", "isInitProviderContextSet=" + E0));
    }

    public static boolean F0() {
        return G0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0() {
        synchronized (this.l0) {
            boolean zA = com.applovin.impl.n0.a(o());
            if (!G0()) {
                O();
                if (o.a()) {
                    O().a("AppLovinSdk", "non-MAX mediation detected, mediation provider is: " + V());
                }
            }
            if (!((Boolean) a(l4.W2)).booleanValue() || zA) {
                S0();
            }
            if (((Boolean) a(l4.V2)).booleanValue() && !zA) {
                O();
                if (o.a()) {
                    O().d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
                }
                T0();
            }
        }
    }

    private r N0() {
        if (!e4.f(D0)) {
            return null;
        }
        try {
            return new r(this);
        } catch (Throwable th) {
            o.b("AppLovinSdk", "Failed to initialize Privacy Sandbox Service", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O0() {
        Long l = (Long) a(l4.e3);
        if (l.longValue() >= 0 && this.i.compareAndSet(false, true)) {
            u7.a(l.longValue(), false, this, new n0(this));
        }
    }

    private Map W() {
        try {
            return JsonUtils.toStringMap(new JSONObject((String) a(l4.Y3)));
        } catch (JSONException unused) {
            return Collections.emptyMap();
        }
    }

    private void d() {
        r5 r5VarQ0 = q0();
        int i = this.t0 + 1;
        this.t0 = i;
        r5VarQ0.a((w4) new h5(i, this, new a()), r5.b.CORE);
    }

    public com.applovin.impl.a1 A() {
        Object a1Var = this.V.get();
        if (a1Var == null) {
            synchronized (this.V) {
                a1Var = this.V.get();
                if (a1Var == null) {
                    a1Var = new com.applovin.impl.a1(this);
                    this.V.set(a1Var);
                }
            }
        }
        if (a1Var == this.V) {
            a1Var = null;
        }
        return (com.applovin.impl.a1) a1Var;
    }

    public l B() {
        Object lVar = this.A.get();
        if (lVar == null) {
            synchronized (this.A) {
                lVar = this.A.get();
                if (lVar == null) {
                    lVar = new l(this);
                    this.A.set(lVar);
                }
            }
        }
        if (lVar == this.A) {
            lVar = null;
        }
        return (l) lVar;
    }

    public boolean B0() {
        boolean z;
        synchronized (this.l0) {
            z = this.q0;
        }
        return z;
    }

    public com.applovin.impl.e1 C() {
        Object e1Var = this.E.get();
        if (e1Var == null) {
            synchronized (this.E) {
                e1Var = this.E.get();
                if (e1Var == null) {
                    e1Var = new com.applovin.impl.e1(this);
                    this.E.set(e1Var);
                }
            }
        }
        if (e1Var == this.E) {
            e1Var = null;
        }
        return (com.applovin.impl.e1) e1Var;
    }

    public boolean C0() {
        return this.r0;
    }

    public String D() {
        return this.u0;
    }

    public boolean D0() {
        boolean z;
        synchronized (this.w0) {
            z = this.v0 != null;
        }
        return z;
    }

    public m1 E() {
        return this.u;
    }

    public boolean E0() {
        boolean z;
        synchronized (this.l0) {
            z = this.p0;
        }
        return z;
    }

    public EventServiceImpl G() {
        Object eventServiceImpl = this.o.get();
        if (eventServiceImpl == null) {
            synchronized (this.o) {
                eventServiceImpl = this.o.get();
                if (eventServiceImpl == null) {
                    eventServiceImpl = new EventServiceImpl(this);
                    this.o.set(eventServiceImpl);
                }
            }
        }
        if (eventServiceImpl == this.o) {
            eventServiceImpl = null;
        }
        return (EventServiceImpl) eventServiceImpl;
    }

    public m H() {
        Object mVar = this.H.get();
        if (mVar == null) {
            synchronized (this.H) {
                mVar = this.H.get();
                if (mVar == null) {
                    mVar = new m(this);
                    this.H.set(mVar);
                }
            }
        }
        if (mVar == this.H) {
            mVar = null;
        }
        return (m) mVar;
    }

    public boolean H0() {
        return a7.a("com.unity3d.player.UnityPlayerActivity");
    }

    public n I() {
        Object nVar = this.J.get();
        if (nVar == null) {
            synchronized (this.J) {
                nVar = this.J.get();
                if (nVar == null) {
                    nVar = new n(this);
                    this.J.set(nVar);
                }
            }
        }
        if (nVar == this.J) {
            nVar = null;
        }
        return (n) nVar;
    }

    public Activity J() {
        WeakReference weakReference;
        if (!((Boolean) a(l4.m4)).booleanValue() || (weakReference = this.f216c) == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    public AppLovinSdkInitializationConfiguration K() {
        return this.v0;
    }

    public long L() {
        return this.d;
    }

    public Long M() {
        return this.g;
    }

    public long N() {
        return this.f;
    }

    public o O() {
        return this.r;
    }

    public r2 P() {
        return this.t;
    }

    public void P0() {
        if (StringUtils.isValidString(this.l)) {
            return;
        }
        this.l = "max";
    }

    public com.applovin.impl.mediation.d Q() {
        Object dVar = this.h0.get();
        if (dVar == null) {
            synchronized (this.h0) {
                dVar = this.h0.get();
                if (dVar == null) {
                    dVar = new com.applovin.impl.mediation.d(this);
                    this.h0.set(dVar);
                }
            }
        }
        if (dVar == this.h0) {
            dVar = null;
        }
        return (com.applovin.impl.mediation.d) dVar;
    }

    public com.applovin.impl.mediation.e R() {
        return this.i0;
    }

    public com.applovin.impl.mediation.f S() {
        Object fVar = this.c0.get();
        if (fVar == null) {
            synchronized (this.c0) {
                fVar = this.c0.get();
                if (fVar == null) {
                    fVar = new com.applovin.impl.mediation.f(this);
                    this.c0.set(fVar);
                }
            }
        }
        if (fVar == this.c0) {
            fVar = null;
        }
        return (com.applovin.impl.mediation.f) fVar;
    }

    public void S0() {
        synchronized (this.l0) {
            this.p0 = true;
            q0().f();
            d();
        }
    }

    public com.applovin.impl.mediation.g T() {
        Object gVar = this.b0.get();
        if (gVar == null) {
            synchronized (this.b0) {
                gVar = this.b0.get();
                if (gVar == null) {
                    gVar = new com.applovin.impl.mediation.g(this);
                    this.b0.set(gVar);
                }
            }
        }
        if (gVar == this.b0) {
            gVar = null;
        }
        return (com.applovin.impl.mediation.g) gVar;
    }

    public f3 U() {
        Object f3Var = this.f0.get();
        if (f3Var == null) {
            synchronized (this.f0) {
                f3Var = this.f0.get();
                if (f3Var == null) {
                    f3Var = new f3(this);
                    this.f0.set(f3Var);
                }
            }
        }
        if (f3Var == this.f0) {
            f3Var = null;
        }
        return (f3) f3Var;
    }

    public void U0() {
        o.h("AppLovinSdk", "Resetting SDK state...");
        o0().a();
        o0().e();
        if (this.m0.compareAndSet(true, false)) {
            S0();
        } else {
            this.m0.set(true);
        }
    }

    public String V() {
        return this.l;
    }

    public void V0() {
        if (StringUtils.isValidString(this.u0)) {
            return;
        }
        this.u0 = "max";
        O();
        if (o.a()) {
            O().a("AppLovinSdk", "Detected mediation provider: MAX");
        }
    }

    public MediationServiceImpl X() {
        Object mediationServiceImpl = this.d0.get();
        if (mediationServiceImpl == null) {
            synchronized (this.d0) {
                mediationServiceImpl = this.d0.get();
                if (mediationServiceImpl == null) {
                    mediationServiceImpl = new MediationServiceImpl(this);
                    this.d0.set(mediationServiceImpl);
                }
            }
        }
        if (mediationServiceImpl == this.d0) {
            mediationServiceImpl = null;
        }
        return (MediationServiceImpl) mediationServiceImpl;
    }

    public j3 Y() {
        Object j3Var = this.z.get();
        if (j3Var == null) {
            synchronized (this.z) {
                j3Var = this.z.get();
                if (j3Var == null) {
                    j3Var = new j3(this);
                    this.z.set(j3Var);
                }
            }
        }
        if (j3Var == this.z) {
            j3Var = null;
        }
        return (j3) j3Var;
    }

    public void Y0() {
        if ("admob".equalsIgnoreCase(this.l) && ((Boolean) a(l4.C3)).booleanValue()) {
            String str = (String) a(l4.B3);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            String str2 = AppLovinSdk.VERSION;
            sb.append(str2);
            sb.append(".");
            if (str.startsWith(sb.toString())) {
                return;
            }
            String str3 = "Mismatched AdMob adapter (" + str + ") and AppLovin SDK (" + str2 + ") versions detected, which may cause compatibility issues.";
            o.h("AppLovinSdk", str3);
            AppLovinSdkUtils.runOnUiThread(true, new j0(this, str3));
        }
    }

    public k3 Z() {
        Object k3Var = this.e0.get();
        if (k3Var == null) {
            synchronized (this.e0) {
                k3Var = this.e0.get();
                if (k3Var == null) {
                    k3Var = new k3();
                    this.e0.set(k3Var);
                }
            }
        }
        if (k3Var == this.e0) {
            k3Var = null;
        }
        return (k3) k3Var;
    }

    public p a0() {
        Object pVar = this.g0.get();
        if (pVar == null) {
            synchronized (this.g0) {
                pVar = this.g0.get();
                if (pVar == null) {
                    pVar = new p(this);
                    this.g0.set(pVar);
                }
            }
        }
        if (pVar == this.g0) {
            pVar = null;
        }
        return (p) pVar;
    }

    public AppLovinNativeAdService b0() {
        Object appLovinNativeAdService = this.n.get();
        if (appLovinNativeAdService == null) {
            synchronized (this.n) {
                appLovinNativeAdService = this.n.get();
                if (appLovinNativeAdService == null) {
                    appLovinNativeAdService = new AppLovinNativeAdService(this);
                    this.n.set(appLovinNativeAdService);
                }
            }
        }
        if (appLovinNativeAdService == this.n) {
            appLovinNativeAdService = null;
        }
        return (AppLovinNativeAdService) appLovinNativeAdService;
    }

    public n3 c0() {
        Object n3Var = this.M.get();
        if (n3Var == null) {
            synchronized (this.M) {
                n3Var = this.M.get();
                if (n3Var == null) {
                    n3Var = new n3(o());
                    this.M.set(n3Var);
                }
            }
        }
        if (n3Var == this.M) {
            n3Var = null;
        }
        return (n3) n3Var;
    }

    public w3 d0() {
        Object w3Var = this.T.get();
        if (w3Var == null) {
            synchronized (this.T) {
                w3Var = this.T.get();
                if (w3Var == null) {
                    w3Var = new w3(this);
                    this.T.set(w3Var);
                }
            }
        }
        if (w3Var == this.T) {
            w3Var = null;
        }
        return (w3) w3Var;
    }

    public com.applovin.impl.c e() {
        return a(D0);
    }

    public com.applovin.impl.sdk.network.b e0() {
        Object bVar = this.Z.get();
        if (bVar == null) {
            synchronized (this.Z) {
                bVar = this.Z.get();
                if (bVar == null) {
                    bVar = new com.applovin.impl.sdk.network.b(this);
                    this.Z.set(bVar);
                }
            }
        }
        if (bVar == this.Z) {
            bVar = null;
        }
        return (com.applovin.impl.sdk.network.b) bVar;
    }

    public com.applovin.impl.sdk.a f() {
        Object aVar = this.G.get();
        if (aVar == null) {
            synchronized (this.G) {
                aVar = this.G.get();
                if (aVar == null) {
                    aVar = new com.applovin.impl.sdk.a(this);
                    this.G.set(aVar);
                }
            }
        }
        if (aVar == this.G) {
            aVar = null;
        }
        return (com.applovin.impl.sdk.a) aVar;
    }

    public PostbackServiceImpl f0() {
        Object postbackServiceImpl = this.Y.get();
        if (postbackServiceImpl == null) {
            synchronized (this.Y) {
                postbackServiceImpl = this.Y.get();
                if (postbackServiceImpl == null) {
                    postbackServiceImpl = new PostbackServiceImpl(this);
                    this.Y.set(postbackServiceImpl);
                }
            }
        }
        if (postbackServiceImpl == this.Y) {
            postbackServiceImpl = null;
        }
        return (PostbackServiceImpl) postbackServiceImpl;
    }

    public com.applovin.impl.f g() {
        return this.s;
    }

    public r g0() {
        Object objN0 = this.B.get();
        if (objN0 == null) {
            synchronized (this.B) {
                objN0 = this.B.get();
                if (objN0 == null) {
                    objN0 = N0();
                    if (objN0 == null) {
                        objN0 = this.B;
                    }
                    this.B.set(objN0);
                }
            }
        }
        if (objN0 == this.B) {
            objN0 = null;
        }
        return (r) objN0;
    }

    public com.applovin.impl.sdk.d h() {
        Object dVar = this.W.get();
        if (dVar == null) {
            synchronized (this.W) {
                dVar = this.W.get();
                if (dVar == null) {
                    dVar = new com.applovin.impl.sdk.d(this);
                    this.W.set(dVar);
                }
            }
        }
        if (dVar == this.W) {
            dVar = null;
        }
        return (com.applovin.impl.sdk.d) dVar;
    }

    public String i0() {
        return this.a;
    }

    public MaxSegmentCollectionImpl j0() {
        return (MaxSegmentCollectionImpl) this.k;
    }

    public k4 l0() {
        Object k4Var = this.O.get();
        if (k4Var == null) {
            synchronized (this.O) {
                k4Var = this.O.get();
                if (k4Var == null) {
                    k4Var = new k4(this);
                    this.O.set(k4Var);
                }
            }
        }
        if (k4Var == this.O) {
            k4Var = null;
        }
        return (k4) k4Var;
    }

    public SessionTracker m0() {
        Object sessionTracker = this.I.get();
        if (sessionTracker == null) {
            synchronized (this.I) {
                sessionTracker = this.I.get();
                if (sessionTracker == null) {
                    sessionTracker = new SessionTracker(this);
                    this.I.set(sessionTracker);
                }
            }
        }
        if (sessionTracker == this.I) {
            sessionTracker = null;
        }
        return (SessionTracker) sessionTracker;
    }

    public AppLovinSdkSettings n0() {
        return this.j;
    }

    public m4 o0() {
        Object m4Var = this.x.get();
        if (m4Var == null) {
            synchronized (this.x) {
                m4Var = this.x.get();
                if (m4Var == null) {
                    m4Var = new m4(this);
                    this.x.set(m4Var);
                }
            }
        }
        if (m4Var == this.x) {
            m4Var = null;
        }
        return (m4) m4Var;
    }

    public o4 p0() {
        Object o4Var = this.C.get();
        if (o4Var == null) {
            synchronized (this.C) {
                o4Var = this.C.get();
                if (o4Var == null) {
                    o4Var = new o4(this);
                    this.C.set(o4Var);
                }
            }
        }
        if (o4Var == this.C) {
            o4Var = null;
        }
        return (o4) o4Var;
    }

    public i q() {
        Object iVar = this.P.get();
        if (iVar == null) {
            synchronized (this.P) {
                iVar = this.P.get();
                if (iVar == null) {
                    iVar = new i(this);
                    this.P.set(iVar);
                }
            }
        }
        if (iVar == this.P) {
            iVar = null;
        }
        return (i) iVar;
    }

    public r5 q0() {
        Object r5Var = this.w.get();
        if (r5Var == null) {
            synchronized (this.w) {
                r5Var = this.w.get();
                if (r5Var == null) {
                    r5Var = new r5(this);
                    this.w.set(r5Var);
                }
            }
        }
        if (r5Var == this.w) {
            r5Var = null;
        }
        return (r5) r5Var;
    }

    public String r() {
        return this.f215b;
    }

    public m6 r0() {
        Object m6Var = this.R.get();
        if (m6Var == null) {
            synchronized (this.R) {
                m6Var = this.R.get();
                if (m6Var == null) {
                    m6Var = new m6(this);
                    this.R.set(m6Var);
                }
            }
        }
        if (m6Var == this.R) {
            m6Var = null;
        }
        return (m6) m6Var;
    }

    public s6 s0() {
        Object s6Var = this.j0.get();
        if (s6Var == null) {
            synchronized (this.j0) {
                s6Var = this.j0.get();
                if (s6Var == null) {
                    s6Var = new s6(this);
                    this.j0.set(s6Var);
                }
            }
        }
        if (s6Var == this.j0) {
            s6Var = null;
        }
        return (s6) s6Var;
    }

    public CmpServiceImpl t() {
        Object cmpServiceImpl = this.p.get();
        if (cmpServiceImpl == null) {
            synchronized (this.p) {
                cmpServiceImpl = this.p.get();
                if (cmpServiceImpl == null) {
                    cmpServiceImpl = new CmpServiceImpl(this);
                    this.p.set(cmpServiceImpl);
                }
            }
        }
        if (cmpServiceImpl == this.p) {
            cmpServiceImpl = null;
        }
        return (CmpServiceImpl) cmpServiceImpl;
    }

    public long t0() {
        if (this.h == 0) {
            return -1L;
        }
        return System.currentTimeMillis() - this.h;
    }

    public String toString() {
        return "CoreSdk{sdkKey='" + this.a + "', enabled=" + this.q0 + ", isFirstSession=" + this.r0 + '}';
    }

    public j u() {
        Object jVar = this.N.get();
        if (jVar == null) {
            synchronized (this.N) {
                jVar = this.N.get();
                if (jVar == null) {
                    jVar = new j(this);
                    this.N.set(jVar);
                }
            }
        }
        if (jVar == this.N) {
            jVar = null;
        }
        return (j) jVar;
    }

    public y6 v0() {
        return this.v;
    }

    public SdkConfigurationImpl w() {
        return this.x0;
    }

    public z6 w0() {
        Object z6Var = this.D.get();
        if (z6Var == null) {
            synchronized (this.D) {
                z6Var = this.D.get();
                if (z6Var == null) {
                    z6Var = new z6(this);
                    this.D.set(z6Var);
                }
            }
        }
        if (z6Var == this.D) {
            z6Var = null;
        }
        return (z6) z6Var;
    }

    public com.applovin.impl.m0 x() {
        Object m0Var = this.y.get();
        if (m0Var == null) {
            synchronized (this.y) {
                m0Var = this.y.get();
                if (m0Var == null) {
                    m0Var = new com.applovin.impl.m0(this);
                    this.y.set(m0Var);
                }
            }
        }
        if (m0Var == this.y) {
            m0Var = null;
        }
        return (com.applovin.impl.m0) m0Var;
    }

    public y7 x0() {
        Object y7Var = this.L.get();
        if (y7Var == null) {
            synchronized (this.L) {
                y7Var = this.L.get();
                if (y7Var == null) {
                    y7Var = new y7(this);
                    this.L.set(y7Var);
                }
            }
        }
        if (y7Var == this.L) {
            y7Var = null;
        }
        return (y7) y7Var;
    }

    public com.applovin.impl.p0 y() {
        Object p0Var = this.Q.get();
        if (p0Var == null) {
            synchronized (this.Q) {
                p0Var = this.Q.get();
                if (p0Var == null) {
                    p0Var = new com.applovin.impl.p0(this);
                    this.Q.set(p0Var);
                }
            }
        }
        if (p0Var == this.Q) {
            p0Var = null;
        }
        return (com.applovin.impl.p0) p0Var;
    }

    public AppLovinSdk y0() {
        return this.q;
    }

    public com.applovin.impl.z0 z() {
        Object z0Var = this.S.get();
        if (z0Var == null) {
            synchronized (this.S) {
                z0Var = this.S.get();
                if (z0Var == null) {
                    z0Var = new com.applovin.impl.z0(this);
                    this.S.set(z0Var);
                }
            }
        }
        if (z0Var == this.S) {
            z0Var = null;
        }
        return (com.applovin.impl.z0) z0Var;
    }

    public boolean z0() {
        return this.s0;
    }

    public k(AppLovinSdkSettings appLovinSdkSettings, Context context) {
        this.p0 = false;
        C0 = this;
        this.j = appLovinSdkSettings;
        this.d = System.currentTimeMillis();
        this.p0 = true;
        if (F0()) {
            D0 = context.getApplicationContext();
            if (context instanceof Activity) {
                this.f216c = new WeakReference((Activity) context);
                return;
            }
            return;
        }
        throw new RuntimeException("As of version 12.0.0, the AppLovin MAX SDK requires Java 8. For more information visit our docs: https://developers.applovin.com/en/android/overview/integration");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0() {
        if (q0().d()) {
            return;
        }
        O();
        if (o.a()) {
            O().a("AppLovinSdk", "Timing out adapters init...");
        }
        q0().e();
        b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0() {
        r5 r5VarQ0 = q0();
        int i = this.t0 + 1;
        this.t0 = i;
        r5VarQ0.a((w4) new h5(i, this, new c()), r5.b.CORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K0() {
        if (G0()) {
            e2.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q0() {
        if (!G0()) {
            c("Initializing SDK in non-MAX environment...");
            return;
        }
        if (!this.n0.compareAndSet(false, true)) {
            c("Consent flow is already shown. Initializing SDK in MAX environment...");
        } else if (!y().j()) {
            c("Consent flow is not enabled. Initializing SDK in MAX environment...");
        } else {
            y().a(u0(), new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T0() {
        n3 n3VarC0 = c0();
        n3VarC0.a(new d(n3VarC0));
    }

    public static void b(Context context) {
        if (context == null) {
            return;
        }
        D0 = context.getApplicationContext();
        E0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(JSONObject jSONObject) {
        if (JsonUtils.isValid(jSONObject)) {
            this.h = System.currentTimeMillis();
            com.applovin.impl.n0.c(jSONObject, this);
            com.applovin.impl.n0.b(jSONObject, this);
            com.applovin.impl.n0.a(jSONObject, this);
            b3.f(jSONObject, this);
            b3.d(jSONObject, this);
            b3.e(jSONObject, this);
            b3.g(jSONObject, this);
        }
    }

    public String F() {
        return w0().d();
    }

    public boolean G0() {
        return StringUtils.containsIgnoreCase(V(), "max");
    }

    public void R0() {
        u().a();
    }

    public void W0() {
        z().n();
    }

    public String h0() {
        return w0().a();
    }

    public Map k0() {
        MaxSegmentCollectionImpl maxSegmentCollectionImplJ0 = j0();
        if (maxSegmentCollectionImplJ0 == null) {
            return null;
        }
        return maxSegmentCollectionImplJ0.getJsonData();
    }

    public String s() {
        return w0().b();
    }

    public Activity u0() {
        Activity activityB = a(o()).b();
        if (activityB != null) {
            return activityB;
        }
        return J();
    }

    public String v() {
        return w0().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration) {
        A0();
        this.j.attachAppLovinSdk(this);
        String pluginVersion = appLovinSdkInitializationConfiguration.getPluginVersion();
        if (pluginVersion != null) {
            o.g("AppLovinSdk", "Setting plugin version: " + pluginVersion);
            o0().a(l4.B3, pluginVersion);
        }
        if (appLovinSdkInitializationConfiguration.isExceptionHandlerEnabled() && ((Boolean) a(l4.s)).booleanValue()) {
            AppLovinExceptionHandler.shared().addSdk(this);
            AppLovinExceptionHandler.shared().enable();
        }
        r5 r5VarQ0 = q0();
        w4 w4Var = this.A0;
        r5.b bVar = r5.b.CORE;
        r5VarQ0.a(w4Var, bVar);
        q0().a(this.B0, bVar);
    }

    public void a(AppLovinSdk appLovinSdk) {
        this.q = appLovinSdk;
    }

    public static String a(String str) {
        return a(str, (List) null);
    }

    public static String a(int i) {
        return a(i, (List) null);
    }

    public static String a(String str, List list) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Context contextO = o();
        return a(contextO.getResources().getIdentifier(str, TypedValues.Custom.S_STRING, contextO.getPackageName()), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        O();
        if (o.a()) {
            O().a("AppLovinSdk", str);
        }
        q0().a(new q5(this));
    }

    public static String a(int i, List list) {
        String string = o().getResources().getString(i);
        return list != null ? String.format(string, list.toArray()) : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(JSONObject jSONObject) {
        Iterator it = JsonUtils.getList(jSONObject, "error_messages", Collections.emptyList()).iterator();
        while (it.hasNext()) {
            o.h("AppLovinSdk", (String) it.next());
        }
    }

    public void c() {
        synchronized (this.l0) {
            if (!this.p0 && !this.q0) {
                S0();
            }
        }
    }

    public static com.applovin.impl.c a(Context context) {
        if (H0 == null) {
            synchronized (I0) {
                if (H0 == null) {
                    H0 = new com.applovin.impl.c(context);
                }
            }
        }
        return H0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        if (!a7.c(this)) {
            HashMap map = new HashMap();
            map.put("details", "admob");
            map.put("error_message", str);
            E().a(y1.w0, "adapterVersionMismatch", map);
            return;
        }
        throw new IllegalStateException(str);
    }

    public List c(l4 l4Var) {
        return o0().c(l4Var);
    }

    public void c(n4 n4Var) {
        p0().b(n4Var);
    }

    public void a(AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration, AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        synchronized (this.w0) {
            if (this.v0 != null) {
                o.h("AppLovinSdk", "AppLovin SDK already initialized with configuration: " + this.v0 + ". Ignoring the provided initialization configuration.");
                if (!B0() || sdkInitializationListener == null) {
                    return;
                }
                AppLovinSdkUtils.runOnUiThread(new l0(this, sdkInitializationListener));
                return;
            }
            this.e = System.currentTimeMillis();
            this.v0 = appLovinSdkInitializationConfiguration;
            this.y0 = sdkInitializationListener;
            this.a = appLovinSdkInitializationConfiguration.getSdkKey();
            this.f215b = appLovinSdkInitializationConfiguration.getAxonEventKey();
            this.l = appLovinSdkInitializationConfiguration.getMediationProvider();
            this.k = appLovinSdkInitializationConfiguration.getSegmentCollection();
            a7.a(new m0(this, appLovinSdkInitializationConfiguration));
        }
    }

    public void b(boolean z) {
        AppLovinSdk.SdkInitializationListener sdkInitializationListener;
        if (y().i() || (sdkInitializationListener = this.y0) == null) {
            return;
        }
        if (B0()) {
            this.y0 = null;
            this.z0 = null;
            S().a(MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS);
        } else {
            if (this.z0 == sdkInitializationListener) {
                return;
            }
            S().a(MaxAdapter.InitializationStatus.INITIALIZED_FAILURE);
            if (((Boolean) a(l4.p)).booleanValue()) {
                this.y0 = null;
            } else {
                this.z0 = sdkInitializationListener;
            }
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putBoolean(jSONObject, "enabled", B0());
        JsonUtils.putBoolean(jSONObject, "timeout", z);
        JsonUtils.putBoolean(jSONObject, "consent_flow_shown", this.o0.get());
        long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
        HashMap map = new HashMap();
        map.put("duration_ms", String.valueOf(jCurrentTimeMillis));
        map.put("details", jSONObject.toString());
        this.v.d(y1.i, map);
        AppLovinSdkUtils.runOnUiThreadDelayed(new k0(this, sdkInitializationListener), Math.max(0L, ((Long) a(l4.q)).longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        sdkInitializationListener.onSdkInitialized(this.x0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List a(JSONObject jSONObject) {
        List listAsList = Arrays.asList(JsonUtils.getString(jSONObject, "eaf", "").split(","));
        ArrayList arrayList = new ArrayList(listAsList.size());
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            MaxAdFormat fromString = MaxAdFormat.formatFromString((String) it.next());
            if (fromString != null) {
                arrayList.add(fromString);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        O();
        if (o.a()) {
            O().a("AppLovinSdk", "Calling back publisher's initialization completion handler...");
        }
        sdkInitializationListener.onSdkInitialized(this.x0);
    }

    public void a(boolean z) {
        synchronized (this.l0) {
            this.p0 = false;
            this.q0 = z;
        }
        if (z) {
            List listA = l3.a(this);
            if (listA.isEmpty()) {
                q0().e();
                M0();
                return;
            }
            Long l = (Long) a(g3.L6);
            f6 f6Var = new f6(this, true, "timeoutInitAdapters", new p0(this));
            O();
            if (o.a()) {
                O().a("AppLovinSdk", "Waiting for required adapters to init: " + listA + " - timing out in " + l + "ms...");
            }
            q0().a(f6Var, r5.b.TIMEOUT, l.longValue(), true);
        }
    }

    public List b(l4 l4Var) {
        return o0().b(l4Var);
    }

    public void b(n4 n4Var, Object obj) {
        p0().b(n4Var, obj);
    }

    public Object b(n4 n4Var) {
        return p0().a(n4Var);
    }

    public String b() {
        if (StringUtils.isValidString(this.u0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Map mapW = W();
        List listC = c(l4.a4);
        Boolean bool = (Boolean) a(l4.b4);
        if (mapW.isEmpty() && !bool.booleanValue()) {
            return null;
        }
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            Integer numValueOf = (Integer) a(l4.Z3);
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (numValueOf.intValue() <= 0) {
                    break;
                }
                String className = stackTraceElement.getClassName();
                Iterator it = listC.iterator();
                do {
                    if (!it.hasNext()) {
                        for (Map.Entry entry : mapW.entrySet()) {
                            if (className.startsWith((String) entry.getKey())) {
                                this.u0 = (String) entry.getValue();
                                O();
                                if (o.a()) {
                                    O().a("AppLovinSdk", "Detected mediation provider: " + this.u0);
                                }
                                return null;
                            }
                        }
                        if (bool.booleanValue()) {
                            arrayList.add(className);
                        }
                        numValueOf = Integer.valueOf(numValueOf.intValue() - 1);
                        break;
                    }
                } while (!className.startsWith((String) it.next()));
            }
        } catch (Throwable th) {
            E().a("AppLovinSdk", "detectMediationProvider", th);
        }
        this.u0 = EnvironmentCompat.MEDIA_UNKNOWN;
        O();
        if (o.a()) {
            O().k("AppLovinSdk", "Unable to detect mediation provider");
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        String strJoin = StringUtils.join(",", arrayList);
        if (!((Boolean) a(l4.c4)).booleanValue()) {
            return strJoin;
        }
        E().a(y1.d, "detectMediationProvider", CollectionUtils.hashMap("details", strJoin));
        return null;
    }

    public void a(a3 a3Var) {
        if (q0().d()) {
            return;
        }
        List listA = l3.a(this);
        if (listA.size() <= 0 || !S().a().containsAll(listA)) {
            return;
        }
        O();
        if (o.a()) {
            O().a("AppLovinSdk", "All required adapters initialized");
        }
        q0().e();
        M0();
    }

    public boolean a(MaxAdFormat maxAdFormat) {
        List list = this.k0;
        return (list == null || list.size() <= 0 || this.k0.contains(maxAdFormat)) ? false : true;
    }

    public void a() {
        String str = (String) p0().a(n4.g, null);
        if (StringUtils.isValidString(str)) {
            if (AppLovinSdk.VERSION_CODE < a7.g(str)) {
                o.h("AppLovinSdk", "Current version (" + AppLovinSdk.VERSION + ") is older than earlier installed version (" + str + "), which may cause compatibility issues.");
            }
        }
    }

    public Object a(l4 l4Var) {
        return o0().a(l4Var);
    }

    public boolean a(l4 l4Var, MaxAdFormat maxAdFormat) {
        return b(l4Var).contains(maxAdFormat);
    }

    public void a(Map map) {
        U().a(map);
    }

    public void a(Uri uri) {
        C().a(uri);
    }

    public void a(String str, Object obj, SharedPreferences.Editor editor) {
        p0().a(str, obj, editor);
    }

    public Object a(n4 n4Var) {
        return a(n4Var, (Object) null);
    }

    public Object a(n4 n4Var, Object obj) {
        return p0().a(n4Var, obj);
    }

    public Object a(String str, Object obj, Class cls, SharedPreferences sharedPreferences) {
        return o4.a(str, obj, cls, sharedPreferences);
    }

    public void a(SharedPreferences sharedPreferences) {
        p0().a(sharedPreferences);
    }
}
