package com.inmobi.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public abstract class Q0 extends ab implements Z1, wc, id, Z {
    public static final /* synthetic */ int L = 0;
    public boolean A;
    public String B;
    public final A C;
    public N D;
    public K5 E;
    public Y6 F;
    public final Handler G;
    public final LinkedHashMap H;
    public final S0 I;
    public WatermarkData J;
    public final J0 K;
    public byte a;
    public AdConfig b;
    public WeakReference c;
    public Ec d;
    public A0 e;
    public WeakReference f;
    public ArrayList g;
    public t7 h;
    public HashMap i;
    public f5 j;
    public byte k;
    public Handler l;
    public boolean m;
    public Ya n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public w9 s;
    public Y t;
    public x0 u;
    public yc v;
    public int w;
    public int x;
    public long y;
    public TreeSet z;

    public static /* synthetic */ void R() {
    }

    public static /* synthetic */ void U() {
    }

    public static final /* synthetic */ String e() {
        return "Q0";
    }

    public Integer F() {
        return null;
    }

    public abstract byte J();

    public final String L() {
        return c(0);
    }

    @WorkerThread
    public abstract /* synthetic */ void a(int i, Ya ya);

    public void a(Ya ya, boolean z) {
        wh.p.g(ya, "renderView");
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).c("Q0", "onRenderProcessGone didCrash=" + z + " state=" + ((int) this.a));
        }
        byte b = this.a;
        if (b == 0) {
            short s = z ? (short) 2214 : (short) 2213;
            m0();
            ya.a(z, s);
            return;
        }
        if (b == 1) {
            short s2 = z ? (short) 2216 : (short) 2215;
            m0();
            b(s2);
            E0 e0R = r();
            if (e0R != null) {
                e0R.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                return;
            }
            return;
        }
        if (b == 3) {
            ya.a(z, z ? (short) 2226 : (short) 2225);
            return;
        }
        if (b == 2) {
            m0();
            b(z ? (short) 2218 : (short) 2217);
            E0 e0R2 = r();
            if (e0R2 != null) {
                e0R2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                return;
            }
            return;
        }
        if (b == 4 || b == 6 || b == 7 || b != 8) {
            return;
        }
        ya.a(z, z ? (short) 2240 : (short) 2241);
    }

    @WorkerThread
    public abstract /* synthetic */ void b();

    public final String c(int i) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getPubContent ", this));
        }
        if (i > 0 && !this.A) {
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        h hVarA = a(i);
        if (hVarA != null) {
            return hVarA.x();
        }
        return null;
    }

    public final void d(byte b) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "from ");
            sbA.append((int) this.a);
            sbA.append(" to ");
            sbA.append((int) b);
            sbA.append(' ');
            sbA.append(this);
            ((g5) f5Var).d("Q0", sbA.toString());
        }
        this.a = b;
    }

    public final void e(x0 x0Var) {
        this.u = x0Var;
    }

    public final void f(E0 e0) {
        wh.p.g(e0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onLoadSuccess ", this));
        }
        AdMetaInfo adMetaInfoL = l();
        if (adMetaInfoL == null) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var2).b("Q0", "load success - ad unit null");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2107);
            return;
        }
        b((byte) 1);
        f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var3).a("Q0", "callback - onAdLoadSucceeded");
        }
        e0.c(adMetaInfoL);
    }

    public final void g(int i) {
        this.w = i;
    }

    public final void h(int i) {
        this.x = i;
    }

    public final void i() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "fireAdServedBeacon ", this));
        }
        x xVarK = k();
        if (xVarK == null) {
            return;
        }
        xVarK.a((byte) 2, null);
    }

    public final AdConfig j() {
        return this.b;
    }

    @UiThread
    public abstract void j0();

    public final x k() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "adMarkupContainer getter ", this));
        }
        byte b = this.a;
        String strE = E();
        int iHashCode = strE.hashCode();
        if (iHashCode != -1084172778) {
            if (iHashCode != 3213227) {
                if (iHashCode == 1236050372 && strE.equals("htmlUrl") && b != 0 && 1 != b && 3 != b && 8 != b) {
                    return w();
                }
            } else if (strE.equals("html") && b != 0 && 1 != b && 3 != b && 8 != b) {
                return w();
            }
        } else if (strE.equals("inmobiJson") && b != 0 && 1 != b && 3 != b && 2 != b) {
            return this.h;
        }
        return null;
    }

    public final AdMetaInfo l() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "adMetaInfo getter ", this));
        }
        h hVarM = m();
        if (hVarM != null) {
            return hVarM.d();
        }
        return null;
    }

    public final h m() {
        return a(0);
    }

    public final String n() {
        x0 x0Var = this.u;
        if (x0Var != null) {
            return x0Var.c();
        }
        return null;
    }

    public HashMap o() {
        return new HashMap();
    }

    public abstract String q();

    public Q0(Context context, Y y, E0 e0) {
        Boolean boolO;
        wh.p.g(context, "context");
        wh.p.g(y, "adPlacement");
        this.g = new ArrayList();
        this.y = -1L;
        this.z = new TreeSet();
        this.C = A.a;
        this.G = new Handler(Looper.getMainLooper());
        this.H = new LinkedHashMap();
        this.I = new S0(this);
        this.K = new J0(this);
        wh.p.f("Q0", "TAG");
        toString();
        this.c = new WeakReference(context);
        this.t = y;
        WeakReference weakReference = new WeakReference(e0);
        this.f = weakReference;
        String strQ = q();
        x0 x0Var = this.u;
        this.D = new N(weakReference, strQ, (x0Var == null || (boolO = x0Var.o()) == null) ? false : boolO.booleanValue());
        n0();
    }

    public final int A() {
        return this.x;
    }

    @WorkerThread
    public long A0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "timeSincePodShow ", this));
        }
        if (this.A) {
            return System.currentTimeMillis() - this.y;
        }
        return -1L;
    }

    public final TreeSet<Integer> B() {
        return this.z;
    }

    public final jd B0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "trySetTheLocalVideoDescriptor ", this));
        }
        h hVarM = m();
        if (hVarM == null) {
            throw new IllegalStateException("No ad");
        }
        if (!(hVarM instanceof w8)) {
            return null;
        }
        w8 w8Var = (w8) hVarM;
        j jVarB = Db.a().b(w8Var.a);
        if (jVarB == null || !jVarB.a()) {
            throw new IllegalStateException("Asset not available in cache");
        }
        String str = jVarB.c;
        String str2 = w8Var.b;
        String str3 = w8Var.c;
        ArrayList arrayList = w8Var.d;
        ArrayList arrayList2 = w8Var.e;
        AdConfig adConfig = this.b;
        wh.p.d(adConfig);
        return new jd(str, str2, str3, arrayList, arrayList2, adConfig.getVastVideo());
    }

    public final long C() {
        return this.y;
    }

    public final void C0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).b("Q0", "ad unloaded");
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).d("Q0", "AdUnit " + this + " state - UNLOADED");
        }
        d((byte) 8);
    }

    public final Handler D() {
        return this.l;
    }

    public final String E() {
        String strU;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "markupType getter ", this));
        }
        h hVarM = m();
        return (hVarM == null || (strU = hVarM.u()) == null) ? "unknown" : strU;
    }

    public final t7 G() {
        return this.h;
    }

    public final w9 H() {
        return this.s;
    }

    public final Y I() {
        return this.t;
    }

    @WorkerThread
    public String K() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getPodAdContext ", this));
        }
        if (this.A) {
            return this.B;
        }
        return null;
    }

    public final Map<String, String> M() {
        return this.t.f();
    }

    @WorkerThread
    public JSONArray N() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getRenderableAdIndexes ", this));
        }
        JSONArray jSONArray = new JSONArray();
        for (Integer num : this.z) {
            wh.p.d(num);
            jSONArray.put(num.intValue());
        }
        return jSONArray;
    }

    @WorkerThread
    public long O() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getShowTimeStamp ", this));
        }
        if (this.A) {
            return this.y;
        }
        return -1L;
    }

    @UiThread
    public final byte Q() {
        return this.a;
    }

    public final String S() {
        LinkedList linkedListF;
        h hVar;
        String strW;
        x0 x0Var = this.u;
        return (x0Var == null || (linkedListF = x0Var.f()) == null || (hVar = (h) jh.b0.X(linkedListF)) == null || (strW = hVar.w()) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : strW;
    }

    public final byte T() {
        return this.k;
    }

    public final void V() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "handleInterActive ", this));
        }
        A a = this.C;
        int iHashCode = hashCode();
        I0 i0 = new I0(this);
        a.getClass();
        A.a(iHashCode, i0);
    }

    public final boolean W() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "hasAdExpired ", this));
        }
        h hVarM = m();
        if (hVarM == null) {
            return false;
        }
        AdConfig adConfig = this.b;
        wh.p.d(adConfig);
        return hVarM.a(adConfig.getCacheConfig(q()).getTimeToLive());
    }

    @VisibleForTesting
    public final boolean X() {
        AdConfig.RenderingConfig rendering;
        AdConfig adConfig = this.b;
        return adConfig != null && (rendering = adConfig.getRendering()) != null && rendering.getEnablePubMuteControl() && Kb.o();
    }

    @SuppressLint({"SwitchIntDef"})
    public final boolean Y() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).c("Q0", "isBlockingStateForLoadWithResponse getter " + this + " state=" + ((int) this.a));
        }
        if (!t4.a.a()) {
            g();
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), true, (short) 2141);
            return true;
        }
        if (f0()) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                StringBuilder sbA = j6.a("Q0", "TAG", "Some of the dependency libraries for ");
                sbA.append(q());
                sbA.append(" not found");
                ((g5) f5Var2).b("Q0", sbA.toString());
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, (short) 2007);
            return true;
        }
        byte b = this.a;
        if (b == 1) {
            f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var3).b("Q0", "load with reasponse called while loading");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING), false, (short) 2001);
            return true;
        }
        if (b != 7) {
            return false;
        }
        f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var4).b("Q0", "ad active before load");
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, (short) 2003);
        return true;
    }

    public final boolean Z() {
        return this.o;
    }

    public final boolean a0() {
        return this.m;
    }

    public final boolean b0() {
        return this.A;
    }

    @UiThread
    public void c0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "load  ", this));
        }
        S0 s0 = this.I;
        s0.getClass();
        s0.c = SystemClock.elapsedRealtime();
        a(new K0(this), new L0(this));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bb */
    /* JADX WARN: Code duplicated, block: B:42:0x00cb */
    /* JADX WARN: Code duplicated, block: B:44:0x00cf */
    /* JADX WARN: Code duplicated, block: B:49:0x00e2 */
    /* JADX WARN: Code duplicated, block: B:51:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:56:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:57:0x00f5 */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff */
    /* JADX WARN: Code duplicated, block: B:66:0x00ef */
    public final void d0() throws IllegalStateException {
        List listC;
        Iterator it;
        int size;
        int i;
        x0 x0Var;
        List listC2;
        LinkedList linkedListF;
        h hVar;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "loadAd_ ", this));
        }
        h hVarM = m();
        if (hVarM == null || W()) {
            hVarM = null;
        }
        if (hVarM == null) {
            throw new IllegalStateException("Unable to get topAd");
        }
        String strU = hVarM.u();
        int iHashCode = strU.hashCode();
        if (iHashCode == -1084172778) {
            if (strU.equals("inmobiJson")) {
                f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    StringBuilder sbA = j6.a("Q0", "TAG", "Loading ad with impressionId : ");
                    sbA.append(hVarM.s());
                    ((g5) f5Var2).a("Q0", sbA.toString());
                }
                x0 x0Var2 = this.u;
                if (x0Var2 != null) {
                    AdConfig adConfig = this.b;
                    wh.p.d(adConfig);
                    x0Var2.a(adConfig, this, this.j);
                }
                listC = hVarM.c("win_beacon");
                if (this.A) {
                    x0 x0Var3 = this.u;
                    wh.p.d(x0Var3);
                    size = x0Var3.f().size();
                    while (i < size) {
                        x0Var = this.u;
                        if (x0Var != null) {
                            listC2 = null;
                        } else {
                            listC2 = null;
                        }
                        if (listC2 == null) {
                        }
                    }
                }
                if (listC == null) {
                    return;
                }
                it = listC.iterator();
                while (it.hasNext()) {
                    u2.a.a((String) it.next(), true, this.j);
                }
            }
            f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                StringBuilder sbA2 = j6.a("Q0", "TAG", "Can not handle fallback for");
                sbA2.append(hVarM.u());
                ((g5) f5Var3).b("Q0", sbA2.toString());
            }
            throw new IllegalStateException("Can not handle fallback for markup type: " + hVarM.u());
        }
        if (iHashCode == 3213227) {
            listC = hVarM.c("win_beacon");
            if (this.A) {
                x0 x0Var4 = this.u;
                wh.p.d(x0Var4);
                size = x0Var4.f().size();
                while (i < size) {
                    x0Var = this.u;
                    if (x0Var != null) {
                        listC2 = null;
                    } else {
                        listC2 = null;
                    }
                    if (listC2 == null) {
                    }
                }
            }
            if (listC == null) {
                return;
            }
            it = listC.iterator();
            while (it.hasNext()) {
                u2.a.a((String) it.next(), true, this.j);
            }
        }
        listC = hVarM.c("win_beacon");
        if (this.A) {
            x0 x0Var5 = this.u;
            wh.p.d(x0Var5);
            size = x0Var5.f().size();
            for (i = 1; i < size; i++) {
                x0Var = this.u;
                if (x0Var != null || (linkedListF = x0Var.f()) == null || (hVar = (h) linkedListF.get(i)) == null) {
                    listC2 = null;
                } else {
                    listC2 = hVar.c("win_beacon");
                }
                if (listC2 == null && (listC instanceof LinkedList)) {
                    ((LinkedList) listC).addAll(listC2);
                }
            }
        }
        if (listC == null) {
            return;
        }
        it = listC.iterator();
        while (it.hasNext()) {
            u2.a.a((String) it.next(), true, this.j);
        }
    }

    public final void e(int i) {
        String strT;
        String strU;
        Ya ya;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "initializeHtmlAdContainer ", this));
        }
        Context contextT = t();
        if (contextT == null) {
            return;
        }
        try {
            if (this.g.get(i) == null || ((ya = (Ya) this.g.get(i)) != null && ya.D.get())) {
                h hVarA = a(i);
                bb bbVarA = a(i, hVarA);
                byte bJ = J();
                HashMap map = this.i;
                Set set = map != null ? (Set) map.get(Integer.valueOf(i)) : null;
                h hVarA2 = a(i);
                String strS = hVarA2 != null ? hVarA2.s() : null;
                if (hVarA == null || (strT = hVarA.t()) == null) {
                    strT = "DEFAULT";
                }
                Ya ya2 = new Ya(contextT, bJ, set, strS, false, strT, 0L, bbVarA, this.j, 80);
                String strP = hVarA != null ? hVarA.p() : null;
                f5 f5Var2 = ya2.i;
                if (f5Var2 != null) {
                    String str = Ya.P0;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var2).c(str, "creativeType " + ya2 + ' ' + strP);
                }
                ya2.q0 = strP;
                if (hVarA == null || (strU = hVarA.u()) == null) {
                    strU = "html";
                }
                ya2.setMarkupTypeAdUnit(strU);
                this.g.set(i, ya2);
                if (wh.p.b(this.t.b(), "banner") || wh.p.b(this.t.b(), "audio")) {
                    ya2.setAdSize(this.t.a());
                }
                ya2.setAdType(this.t.b());
                ya2.setImmersiveMode(b(hVarA));
                AdConfig adConfig = this.b;
                wh.p.d(adConfig);
                ya2.a(this, adConfig);
                ya2.setAdPodHandler(this);
                ya2.setPlacementId(this.t.l());
                ya2.setAllowAutoRedirection(b(i));
                ya2.setContentURL(this.t.e());
                AdMetaInfo adMetaInfoL = l();
                if (adMetaInfoL != null) {
                    ya2.setCreativeId(adMetaInfoL.getCreativeID());
                }
                if (this.t.p()) {
                    ya2.e();
                }
                ya2.setTelemetryManagerMap(this.H);
                f5 f5Var3 = ya2.i;
                if (f5Var3 != null) {
                    String str2 = Ya.P0;
                    ((g5) f5Var3).c(str2, Wa.a(ya2, str2, "TAG", "initContextualData "));
                }
                ya2.I0 = new Z2(hVarA, ya2.L);
                a(hVarA, ya2);
                WatermarkData watermarkData = this.J;
                if (watermarkData != null) {
                    ya2.setWatermark(watermarkData);
                }
            }
        } catch (Exception e) {
            a((Ya) this.g.get(this.w), (short) 2136);
            f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var4).a("Q0", "Exception while initializing WebView", e);
            }
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final void e0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "makeUnitActive ", this));
        }
        this.o = false;
    }

    public boolean f0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "missingPrerequisitesForAd ", this));
        }
        try {
            wh.s.b(RecyclerView.class).f();
            wh.s.b(CustomTabsClient.class).f();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    public final void g(E0 e0) {
        Boolean boolO;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "adUnitEventListener setter ", this));
        }
        WeakReference weakReference = new WeakReference(e0);
        this.f = weakReference;
        String strQ = q();
        x0 x0Var = this.u;
        N n = new N(weakReference, strQ, (x0Var == null || (boolO = x0Var.o()) == null) ? false : boolO.booleanValue());
        this.D = n;
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.g(f5Var2, "logger");
            n.f = f5Var2;
        }
    }

    public void g0() {
        S0 s0 = this.I;
        s0.getClass();
        s0.h = SystemClock.elapsedRealtime();
    }

    public void h(Ya ya) {
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onRenderViewSignaledAdReady ", this));
        }
        if (this.o || t() == null) {
            b((short) 2186);
            return;
        }
        Handler handler = this.l;
        if (handler != null) {
            handler.post(new z6.x1(this, ya));
        } else {
            b((short) 2187);
        }
    }

    @WorkerThread
    public final S h0() {
        String string;
        Integer num;
        Integer num2;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "prepareAdRequest ", this));
        }
        Context contextT = t();
        r9 r9Var = null;
        t9 t9Var = contextT != null ? new t9(contextT, this.j) : null;
        AdConfig adConfig = this.b;
        String url = adConfig != null ? adConfig.getUrl() : null;
        AdConfig adConfig2 = this.b;
        wh.p.d(adConfig2);
        Kc kc = new Kc(adConfig2.getIncludeIdParams());
        ArrayList arrayListA = Db.a().a();
        if (arrayListA.isEmpty()) {
            string = null;
        } else {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayListA.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(URLEncoder.encode(((j) it.next()).b, "UTF-8"));
                } catch (UnsupportedEncodingException unused) {
                }
            }
            string = jSONArray.toString();
        }
        Y y = this.t;
        if (t9Var != null) {
            if (t9Var.d) {
                r9Var = new r9(kotlin.collections.a.j(new Pair[]{ih.i.a("n-h-id", t9Var.c)}));
            } else {
                f5 f5Var2 = t9Var.b;
                if (f5Var2 != null) {
                    ((g5) f5Var2).a("NovatiqDataHandler", "Novatiq disabled. skip");
                }
                r9Var = new r9(kotlin.collections.a.h());
            }
        }
        r9 r9Var2 = r9Var;
        f5 f5Var3 = this.j;
        AdConfig adConfig3 = this.b;
        S s = new S(url, kc, string, y, r9Var2, f5Var3, adConfig3 != null ? adConfig3.getApplyGzipReq() : false);
        s.C = this.t.i();
        s.B = q();
        wh.p.g("unifiedSdkJson", "<set-?>");
        s.A = "unifiedSdkJson";
        s.D = o();
        Y6 y6 = this.F;
        int iIntValue = 15000;
        ((l9) s).p = (y6 == null || (num2 = y6.d) == null) ? 15000 : num2.intValue();
        Y6 y7 = this.F;
        if (y7 != null && (num = y7.d) != null) {
            iIntValue = num.intValue();
        }
        ((l9) s).q = iIntValue;
        ((l9) s).o = X();
        return s;
    }

    public Ec i0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "provideTimeoutConfigurations ", this));
        }
        Ec ec = this.d;
        wh.p.d(ec);
        return ec;
    }

    public void j(Ya ya) {
        wh.p.g(ya, "renderView");
        byte b = this.a;
        if (b == 2) {
            C0();
            b((byte) 1);
            E0 e0R = r();
            InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
            if (e0R != null) {
                e0R.a(this, inMobiAdRequestStatus);
            } else {
                f5 f5Var = this.j;
                if (f5Var != null) {
                    ((g5) f5Var).a();
                }
            }
            b((short) 2238);
            ya.b();
            return;
        }
        if (b == 4) {
            n(ya);
            ya.b();
            b((byte) 4);
        } else {
            if (b == 6 || b == 7) {
                o(ya);
                return;
            }
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                StringBuilder sbA = j6.a("Q0", "TAG", "onUnloadCalled - invalid state - ");
                sbA.append((int) this.a);
                ((g5) f5Var2).b("Q0", sbA.toString());
            }
        }
    }

    @CallSuper
    @UiThread
    public void k0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "resetContainersForNextAd ", this));
        }
        t7 t7Var = this.h;
        if (t7Var != null) {
            t7Var.b();
        }
        this.h = null;
        int size = this.g.size();
        int i = this.x;
        if (size <= i || this.g.get(i) == null) {
            return;
        }
        a(this.x, false);
    }

    public final u6 l0() {
        String strT;
        Boolean boolO;
        String strW;
        String strP;
        String strS;
        long jL = this.t.l();
        h hVarU = u();
        String str = (hVarU == null || (strS = hVarU.s()) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : strS;
        String strValueOf = String.valueOf(this.t.m());
        String strQ = q();
        String strE = E();
        h hVarU2 = u();
        String str2 = (hVarU2 == null || (strP = hVarU2.p()) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : strP;
        h hVarU3 = u();
        String str3 = (hVarU3 == null || (strW = hVarU3.w()) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : strW;
        x0 x0Var = this.u;
        boolean zBooleanValue = (x0Var == null || (boolO = x0Var.o()) == null) ? false : boolO.booleanValue();
        h hVarU4 = u();
        return new u6(jL, str, strValueOf, strQ, strE, str2, str3, zBooleanValue, (hVarU4 == null || (strT = hVarU4.t()) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : strT);
    }

    public void m(Ya ya) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "Render view signaled ad ready, for index ");
            sbA.append(this.g.indexOf(ya));
            sbA.append(' ');
            sbA.append(this);
            ((g5) f5Var).a("Q0", sbA.toString());
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).a("Q0", "==== CHECKPOINT REACHED - LOAD SUCCESS ====");
        }
        f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            ((g5) f5Var3).b();
        }
    }

    public final void m0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).d("Q0", "AdUnit " + this + " state - FAILED");
        }
        d((byte) 3);
        b((byte) 1);
    }

    public void n(Ya ya) {
        int iL;
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).c("Q0", "onAdUnloadedAfterLoadSuccess");
        }
        if (!this.A || (iL = l(ya)) <= this.x) {
            C0();
        } else {
            this.z.remove(Integer.valueOf(iL));
        }
    }

    public final void n0() {
        wh.p.f("Q0", "TAG");
        toString();
        String strB = Kb.b();
        LinkedHashMap linkedHashMap = K2.a;
        Config configA = I2.a("ads", strB, null);
        this.b = configA instanceof AdConfig ? (AdConfig) configA : null;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "timeOutConfiguration getter ", this));
        }
        AdConfig adConfig = this.b;
        wh.p.d(adConfig);
        this.d = adConfig.getTimeouts();
        d((byte) 0);
        this.e = new A0(this, this, this.t);
        this.i = new HashMap();
        this.k = (byte) -1;
        this.l = new Handler(Looper.getMainLooper());
        this.m = false;
        this.v = new yc(this);
    }

    public void o(Ya ya) {
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).c("Q0", "onAdUnloadedAfterShowSuccess");
        }
        ya.a();
        b((byte) 4);
    }

    public final boolean o0() {
        ih.s sVar;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "shouldBlockLoadAd ", this));
        }
        h hVarM = m();
        if (hVarM != null && 4 == this.a && !W()) {
            E0 e0R = r();
            if (e0R != null) {
                f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var2).a("Q0", "ad is ready - load success");
                }
                f(e0R);
                sVar = ih.s.a;
            } else {
                sVar = null;
            }
            if (sVar == null) {
                b((short) 2188);
            }
            return true;
        }
        if (hVarM == null) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2131);
            f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var3).b("Q0", "ad no longer available");
            }
            return true;
        }
        if (2 != this.a) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2132);
            f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                StringBuilder sbA = j6.a("Q0", "TAG", "ad no longer available. state - ");
                sbA.append((int) this.a);
                ((g5) f5Var4).b("Q0", sbA.toString());
            }
            return true;
        }
        if (!W()) {
            return false;
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, (short) 2133);
        f5 f5Var5 = this.j;
        if (f5Var5 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var5).b("Q0", "ad is expired");
        }
        return true;
    }

    public final A0 p() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "adStore getter ", this));
        }
        if (this.e == null) {
            this.e = new A0(this, this, this.t);
        }
        A0 a0 = this.e;
        wh.p.d(a0);
        return a0;
    }

    public final boolean p0() {
        AdConfig adConfig;
        return wh.p.b(this.t.m(), "AB") && (adConfig = this.b) != null && adConfig.getSkipNetCheckHB();
    }

    public void q0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "signalAvailabilityChange ", this));
        }
    }

    public final E0 r() {
        f5 f5Var;
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((g5) f5Var2).c("Q0", C0.a("Q0", "TAG", "adUnitEventListener getter ", this));
        }
        E0 e0 = (E0) this.f.get();
        if (e0 == null && (f5Var = this.j) != null) {
            ((g5) f5Var).b("InMobi", "Listener was garbage collected. Unable to give callback");
        }
        return e0;
    }

    public void r0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "signalSuccess ", this));
        }
    }

    public final S0 s() {
        return this.I;
    }

    @UiThread
    public final void s0() {
        LinkedList linkedListF;
        h hVar;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "startLoadingHTMLAd ", this));
        }
        Ya ya = null;
        try {
            e(this.w);
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                wh.p.f("Q0", "TAG");
                StringBuilder sb = new StringBuilder("Loading ad with impressionId : ");
                x0 x0Var = this.u;
                sb.append((x0Var == null || (linkedListF = x0Var.f()) == null || (hVar = (h) linkedListF.get(this.w)) == null) ? null : hVar.s());
                ((g5) f5Var2).a("Q0", sb.toString());
            }
            Ya ya2 = (Ya) this.g.get(this.w);
            String strE = E();
            if (wh.p.b(strE, "html")) {
                f5 f5Var3 = this.j;
                if (f5Var3 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var3).a("Q0", "loading into weview for " + E());
                }
                if (ya2 != null) {
                    ya2.c(c(this.w));
                }
            } else if (wh.p.b(strE, "htmlUrl")) {
                f5 f5Var4 = this.j;
                if (f5Var4 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var4).a("Q0", "loading into weview for " + E());
                }
                if (ya2 != null) {
                    ya2.d(c(this.w));
                }
            }
            a(true, ya2);
            if (ya2 == null || !wh.p.b(E(), "htmlUrl")) {
                return;
            }
            k(ya2);
        } catch (Exception e) {
            f5 f5Var5 = this.j;
            if (f5Var5 != null) {
                ((g5) f5Var5).a("Q0", Ed.a(e, j6.a("Q0", "TAG", "Loading ad markup into container encountered an unexpected error: ")));
            }
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            int i = this.w;
            if (i >= 0 && i < this.g.size()) {
                ya = (Ya) this.g.get(this.w);
            }
            a(ya, (short) 2135);
        }
    }

    public final Context t() {
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    public final void t0() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdLoadCalled ", this));
        }
        HashMap map = new HashMap();
        c(map);
        c("AdLoadCalled", map);
    }

    public final h u() {
        return this.A ? a(this.w) : m();
    }

    public final void u0() {
        Boolean boolO;
        String strP;
        f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "submitAdLoadSuccessfulEvent ADunit markuptype : ");
            sbA.append(E());
            sbA.append(' ');
            sbA.append(this);
            ((g5) f5Var).c("Q0", sbA.toString());
        }
        HashMap map = new HashMap();
        long j = this.I.c;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", E());
        h hVarU = u();
        if (hVarU != null && (strP = hVarU.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        K5 k6 = this.E;
        if (k6 != null) {
            map.put("retryCount", Integer.valueOf(k6.b));
        }
        x0 x0Var = this.u;
        if (x0Var != null && (boolO = x0Var.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c("AdLoadSuccessful", map);
    }

    public final A v() {
        return this.C;
    }

    public final void v0() {
        String strP;
        Boolean boolO;
        HashMap map = new HashMap();
        c(map);
        map.put("markupType", E());
        long j = this.I.h;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("metadataBlob", S());
        K5 k6 = this.E;
        if (k6 != null) {
            map.put("retryCount", Integer.valueOf(k6.b));
        }
        x0 x0Var = this.u;
        if (x0Var != null && (boolO = x0Var.o()) != null) {
            map.put("isRewarded", boolO);
        }
        h hVarU = u();
        if (hVarU != null && (strP = hVarU.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        c("ParseSuccess", map);
    }

    public Ya w() {
        if (this.g.size() <= 0 || this.x >= this.g.size()) {
            return null;
        }
        return (Ya) this.g.get(this.x);
    }

    public final void w0() {
        Boolean boolO;
        String strP;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdShowCalled ", this));
        }
        S0 s0 = this.I;
        s0.getClass();
        s0.e = SystemClock.elapsedRealtime();
        HashMap map = new HashMap();
        map.put("markupType", E());
        long j = this.I.i;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        h hVarA = this.A ? a(this.x) : m();
        if (hVarA != null && (strP = hVarA.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        x0 x0Var = this.u;
        if (x0Var != null && (boolO = x0Var.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c("AdShowCalled", map);
    }

    public final Ya x() {
        return this.n;
    }

    public final void x0() {
        Boolean boolO;
        String strP;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdShowSuccess ", this));
        }
        HashMap map = new HashMap();
        long j = this.I.e;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", E());
        h hVarA = this.A ? a(this.x) : m();
        if (hVarA != null && (strP = hVarA.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        x0 x0Var = this.u;
        if (x0Var != null && (boolO = x0Var.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c("AdShowSuccessful", map);
    }

    public final x0 y() {
        return this.u;
    }

    public final void y0() {
        HashMap map = new HashMap();
        c(map);
        c("AdGetSignalsCalled", map);
    }

    public final int z() {
        return this.w;
    }

    public final void z0() {
        Boolean boolO;
        String strP;
        f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "submitRenderSuccessEvent ADunit markuptype : ");
            sbA.append(E());
            sbA.append(' ');
            sbA.append(this);
            ((g5) f5Var).c("Q0", sbA.toString());
        }
        HashMap map = new HashMap();
        long j = this.I.g;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("markupType", E());
        h hVarA = this.A ? a(this.x) : m();
        if (hVarA != null && (strP = hVarA.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        K5 k6 = this.E;
        if (k6 != null) {
            map.put("retryCount", Integer.valueOf(k6.b));
        }
        map.put("plType", Byte.valueOf(J()));
        x0 x0Var = this.u;
        if (x0Var != null && (boolO = x0Var.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c((Map) map);
        c("RenderSuccess", map);
    }

    public final ih.s P() {
        E0 e0R = r();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (a(e0R, jCurrentTimeMillis)) {
            return ih.s.a;
        }
        this.r = true;
        if (this.s == null) {
            this.s = new w9(this);
        }
        A a = this.C;
        int iHashCode = hashCode();
        u4 u4Var = new u4(this, jCurrentTimeMillis, this.j);
        a.getClass();
        A.a(iHashCode, u4Var);
        return ih.s.a;
    }

    public final void b(boolean z) {
        this.m = z;
    }

    @VisibleForTesting(otherwise = 2)
    public final boolean b(h hVar) {
        q0 q0VarQ;
        AdConfig.RenderingConfig rendering;
        AdConfig adConfig = this.b;
        boolean z = false;
        boolean enableImmersive = (adConfig == null || (rendering = adConfig.getRendering()) == null) ? false : rendering.getEnableImmersive();
        boolean z2 = N3.i;
        boolean zA = (hVar == null || (q0VarQ = hVar.q()) == null) ? false : q0VarQ.a(false);
        if (enableImmersive && z2 && zA) {
            z = true;
        }
        if (!z) {
            b(enableImmersive, z2, zA);
        }
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).a("Q0", "Immersive support - config, device, adResponse - (" + enableImmersive + ' ' + z2 + ' ' + zA + ')');
        }
        return z;
    }

    public final Set d(int i) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getViewabilityTrackers ", this));
        }
        HashMap map = this.i;
        if (map != null) {
            return (Set) map.get(Integer.valueOf(i));
        }
        return null;
    }

    public final void c(boolean z) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "setIsAssetReady ", this));
        }
        this.p = z;
    }

    public void i(Ya ya) {
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "RenderView visible, for index ");
            sbA.append(this.g.indexOf(ya));
            sbA.append(' ');
            sbA.append(this);
            ((g5) f5Var).a("Q0", sbA.toString());
        }
    }

    @WorkerThread
    public int l(Ya ya) {
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getCurrentRenderingPodAdIndex ", this));
        }
        if (!this.A) {
            return -1;
        }
        int iIndexOf = this.g.indexOf(ya);
        f5 f5Var2 = this.j;
        if (f5Var2 == null) {
            return iIndexOf;
        }
        ((g5) f5Var2).c("Q0", x8.a("Q0", "TAG", "getCurrentRenderingPodAdIndex ", iIndexOf));
        return iIndexOf;
    }

    @UiThread
    public final void h() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "destroyAllContainer ", this));
        }
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            a(this, i, false, 2, null);
        }
    }

    public final void d(E0 e0) {
        wh.p.g(e0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAdDisplayed ", this));
        }
        AdMetaInfo adMetaInfoL = l();
        if (adMetaInfoL == null) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var2).b("Q0", "callback onAdDisplayed failed. ad meta info is null");
            }
            a(e0, (short) 85);
            return;
        }
        f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var3).a("Q0", "callback - onAdDisplayed");
        }
        e0.a(adMetaInfoL);
    }

    @UiThread
    public final void c(x0 x0Var) {
        wh.p.g(x0Var, "adSet");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAdFetchSuccessful ", this));
        }
        if (this.a == 1) {
            this.u = x0Var;
        }
        if (!this.o && t() != null) {
            a(x0Var);
            return;
        }
        b((short) 2185);
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).b("Q0", "adUnit is destroyed");
        }
    }

    public void f(Ya ya) {
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "RenderView completed loading ad content, for index ");
            sbA.append(this.g.indexOf(ya));
            sbA.append(' ');
            sbA.append(this);
            ((g5) f5Var).a("Q0", sbA.toString());
        }
    }

    @UiThread
    public void g() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "clear ", this));
        }
        if (this.o) {
            return;
        }
        this.o = true;
        Handler handler = this.l;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((g5) f5Var2).a("Q0", C0.a("Q0", "TAG", "clearAdPods ", this));
        }
        if (this.A) {
            h();
            this.g.clear();
            this.w = 0;
            this.x = 0;
            this.z.clear();
        }
        K5 k6 = this.E;
        if (k6 != null) {
            k6.b = 0;
        }
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
        k0();
        d((byte) 0);
        f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var3).d("Q0", "AdUnit " + this + " state - CREATED");
        }
        A a = this.C;
        int iHashCode = hashCode();
        a.getClass();
        SparseArray sparseArray = A.b;
        sparseArray.remove(iHashCode);
        wh.p.f("A", "TAG");
        sparseArray.size();
        this.q = false;
        this.n = null;
        this.m = false;
        this.p = false;
        this.r = false;
        this.u = null;
        this.A = false;
    }

    public final void k(Ya ya) {
        List listC;
        int iIndexOf = this.g.indexOf(ya);
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).a("Q0", "fireLoadAdTokenUrlSuccessful : " + iIndexOf + ' ' + this);
        }
        h hVarA = a(iIndexOf);
        if (hVarA == null || (listC = hVarA.c("load_ad_token_url")) == null) {
            return;
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            u2.a.a((String) it.next(), true, this.j);
        }
    }

    @VisibleForTesting
    public final void b(boolean z, boolean z2, boolean z3) {
        Pair<String, Short> pairA = a(z, z2, z3);
        String str = (String) pairA.component1();
        short sShortValue = ((Number) pairA.component2()).shortValue();
        HashMap map = new HashMap();
        map.put("reason", str);
        map.put("errorCode", Short.valueOf(sShortValue));
        c("ImmersiveNotSupported", map);
    }

    public final void f() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "checkInteractiveAndSignal ", this));
        }
        if (this.m && this.p && this.q) {
            r0();
        }
    }

    public final boolean b(int i) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).c("Q0", "getAllowAutoRedirectionForIndex " + this + " index - " + i);
        }
        h hVarA = a(i);
        return hVarA != null && hVarA.i();
    }

    @UiThread
    public final void d(x0 x0Var) {
        wh.p.g(x0Var, "adSet");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAuctionNotClosed ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((g5) f5Var2).c("Q0", C0.a("Q0", "TAG", "handleAuctionNotClosed ", this));
        }
        if (this.a == 1) {
            this.u = x0Var;
            this.A = x0Var != null ? x0Var.n() : false;
            E0 e0R = r();
            if (e0R != null) {
                e0R.a(this.t, x0Var);
            }
        }
    }

    public static final void a(Context context, Q0 q0) {
        wh.p.g(q0, "this$0");
        H9 h9 = G9.a;
        AdConfig adConfig = q0.b;
        h9.getClass();
        try {
            if (!Omid.isActive()) {
                Omid.activate(context);
            } else {
                h9.a(adConfig);
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public void c(String str) {
        wh.p.g(str, "monetizationContext");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "setMonetizationContext ", this));
        }
        this.t.b(str);
    }

    public final void f(int i) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "resetCurrentRenderingIndex ", this));
        }
        this.x = i;
    }

    public final int b(String str) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "parseViewabilityResponseValue ", this));
        }
        if (fi.y.O(str, "track_", false, 2, null)) {
            str = str.substring(6);
            wh.p.f(str, "this as java.lang.String).substring(startIndex)");
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static final void c(Q0 q0) {
        String str;
        f5 f5Var = q0.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "startAdFetchWorker ", q0));
        }
        S0 s0 = q0.I;
        s0.getClass();
        s0.d = SystemClock.elapsedRealtime();
        f5 f5Var2 = q0.j;
        if (f5Var2 != null) {
            ((g5) f5Var2).a("Q0", C0.a("Q0", "TAG", "doAdLoadWork ", q0));
        }
        int i = 0;
        try {
            q0.d((byte) 1);
            f5 f5Var3 = q0.j;
            if (f5Var3 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var3).d("Q0", "AdUnit " + q0 + " state - LOADING");
            }
            f5 f5Var4 = q0.j;
            if (f5Var4 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var4).c("Q0", "printPublisherTestId " + q0);
            }
            Jc.a.d();
            if (q0.e((byte) 0)) {
                A a = q0.C;
                int iHashCode = q0.hashCode();
                L l = new L(q0, q0.j);
                a.getClass();
                A.a(iHashCode, l);
            } else {
                i = -2;
            }
        } catch (Exception e) {
            f5 f5Var5 = q0.j;
            if (f5Var5 != null) {
                ((g5) f5Var5).b("Q0", Ed.a(e, j6.a("Q0", "TAG", "Load failed with unexpected error: ")));
            }
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
            q0.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2000);
        }
        if (i == -2) {
            str = "Loading an ad resulted in an unexpected error";
        } else if (i == -1) {
            str = "Ad request skipped as monetization is disabled";
        } else if (i == 0) {
            str = "Fresh ad requested";
        } else if (i == 1) {
            str = "Returning pre-cached ad";
        } else if (i != 2) {
            str = "Unknown return value (" + i + ") from #doAdLoadWork()";
        } else {
            str = "Already Loading";
        }
        f5 f5Var6 = q0.j;
        if (f5Var6 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var6).c("Q0", str);
        }
    }

    @UiThread
    public final void b(InMobiAdRequestStatus inMobiAdRequestStatus, boolean z, short s) {
        wh.p.g(inMobiAdRequestStatus, "requestStatus");
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).b("Q0", "handleAdLoadFailure " + this + " errorCode - " + ((int) s));
        }
        if (this.a == 1 && z) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((g5) f5Var2).b("Q0", x8.a("Q0", "TAG", "load failed - ", s));
            }
            f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var3).d("Q0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 1);
        }
        E0 e0R = r();
        if (e0R != null) {
            e0R.a(this, inMobiAdRequestStatus);
        } else {
            f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                ((g5) f5Var4).a();
            }
        }
        if (s != 0) {
            b(s);
        }
    }

    @WorkerThread
    public void d(String str) {
        wh.p.g(str, "podAdContext");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "setPodAdContext ", this));
        }
        if (this.A) {
            this.B = str;
        }
    }

    public static final /* synthetic */ void a(Q0 q0, h hVar, Ya ya) {
        q0.getClass();
        a(hVar, ya);
    }

    public final void a(AdConfig adConfig) {
        this.b = adConfig;
    }

    public final void a(Handler handler) {
        this.l = handler;
    }

    public static final void d(Q0 q0) {
        wh.p.g(q0, "this$0");
        if (6 == q0.a) {
            q0.a(true, (short) 2158);
        }
    }

    public final void a(w9 w9Var) {
        this.s = w9Var;
    }

    public final void a(long j) {
        this.y = j;
    }

    public final void a(TreeSet<Integer> treeSet) {
        wh.p.g(treeSet, "<set-?>");
        this.z = treeSet;
    }

    @VisibleForTesting
    public final void d(boolean z) {
        this.A = z;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0216 */
    /* JADX WARN: Code duplicated, block: B:57:0x012b */
    /* JADX WARN: Code duplicated, block: B:82:0x019a */
    public final void a(Context context, Y y, E0 e0) {
        String strM;
        String strB;
        TimeoutConfigurations.AdNonABConfig banner;
        Y6 y6;
        TimeoutConfigurations.AdPreloadConfig banner2;
        TimeoutConfigurations.AdABConfig banner3;
        f5 f5Var;
        f5 f5Var2;
        f5 f5Var3;
        Boolean boolO;
        wh.p.g(context, "context");
        wh.p.g(y, "adPlacement");
        wh.p.f("Q0", "TAG");
        toString();
        a(context);
        WeakReference weakReference = new WeakReference(e0);
        this.f = weakReference;
        String strQ = q();
        x0 x0Var = this.u;
        this.D = new N(weakReference, strQ, (x0Var == null || (boolO = x0Var.o()) == null) ? false : boolO.booleanValue());
        this.t = y;
        f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            ((g5) f5Var4).a("Q0", C0.a("Q0", "TAG", "initTelemetry ", this));
        }
        this.H.put("AdImpressionSuccessful", this.I);
        f5 f5Var5 = this.j;
        if (f5Var5 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var5).c("Q0", "initInternetAvailabilityAdRetry");
        }
        if (this.b == null && (f5Var3 = this.j) != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var3).c("Q0", "adConfig is null");
            ih.s sVar = ih.s.a;
        }
        if (this.t.m() == null && (f5Var2 = this.j) != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).c("Q0", "placement.placementType is null");
            ih.s sVar2 = ih.s.a;
        }
        if (this.t.b() == null && (f5Var = this.j) != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).c("Q0", "placement.adType is null");
            ih.s sVar3 = ih.s.a;
        }
        AdConfig adConfig = this.b;
        if (adConfig != null && (strM = this.t.m()) != null && (strB = this.t.b()) != null) {
            TimeoutConfigurations.MediationConfig mediationConfigX = adConfig.getTimeouts().X();
            String strD = Lb.d();
            wh.p.g(mediationConfigX, "mediationConfig");
            wh.p.g(strM, "placementType");
            wh.p.g(strB, "adTypes");
            if (strM.equals("AB")) {
                TimeoutConfigurations.ABConfig aBConfig = mediationConfigX.getABConfig();
                int iHashCode = strB.hashCode();
                if (iHashCode != -1396342996) {
                    if (iHashCode != -1052618729) {
                        if (iHashCode != 104431) {
                            if (iHashCode == 93166550 && strB.equals("audio")) {
                                banner3 = aBConfig.getAudio();
                            } else {
                                banner3 = aBConfig.getBanner();
                            }
                        } else if (strB.equals("int")) {
                            banner3 = aBConfig.getInterstitial();
                        } else {
                            banner3 = aBConfig.getBanner();
                        }
                    } else if (strB.equals("native")) {
                        banner3 = aBConfig.getNative();
                    } else {
                        banner3 = aBConfig.getBanner();
                    }
                } else if (!strB.equals("banner")) {
                    banner3 = aBConfig.getBanner();
                } else {
                    banner3 = aBConfig.getBanner();
                }
                y6 = new Y6(X6.a(strD, banner3.getRetryInterval()), X6.a(strD, banner3.getMaxRetries()), X6.a(strD, banner3.getLoadTimeout()), null, 24);
            } else if (strM.equals("Preload")) {
                TimeoutConfigurations.PreloadConfig preloadConfig = mediationConfigX.getPreloadConfig();
                int iHashCode2 = strB.hashCode();
                if (iHashCode2 != -1396342996) {
                    if (iHashCode2 != -1052618729) {
                        if (iHashCode2 != 104431) {
                            if (iHashCode2 == 93166550 && strB.equals("audio")) {
                                banner2 = preloadConfig.getAudio();
                            } else {
                                banner2 = preloadConfig.getBanner();
                            }
                        } else if (strB.equals("int")) {
                            banner2 = preloadConfig.getInterstitial();
                        } else {
                            banner2 = preloadConfig.getBanner();
                        }
                    } else if (strB.equals("native")) {
                        banner2 = preloadConfig.getNative();
                    } else {
                        banner2 = preloadConfig.getBanner();
                    }
                } else if (!strB.equals("banner")) {
                    banner2 = preloadConfig.getBanner();
                } else {
                    banner2 = preloadConfig.getBanner();
                }
                y6 = new Y6(X6.a(strD, banner2.getRetryInterval()), X6.a(strD, banner2.getMaxRetries()), X6.a(strD, banner2.getLoadTimeout()), Integer.valueOf(X6.a(strD, banner2.getMuttTimeout())), Integer.valueOf(X6.a(strD, banner2.getPreloadTimeout())));
            } else {
                TimeoutConfigurations.NonABConfig nonABConfig = mediationConfigX.getNonABConfig();
                int iHashCode3 = strB.hashCode();
                if (iHashCode3 != -1396342996) {
                    if (iHashCode3 != -1052618729) {
                        if (iHashCode3 != 104431) {
                            if (iHashCode3 == 93166550 && strB.equals("audio")) {
                                banner = nonABConfig.getAudio();
                            } else {
                                banner = nonABConfig.getBanner();
                            }
                        } else if (strB.equals("int")) {
                            banner = nonABConfig.getInterstitial();
                        } else {
                            banner = nonABConfig.getBanner();
                        }
                    } else if (strB.equals("native")) {
                        banner = nonABConfig.getNative();
                    } else {
                        banner = nonABConfig.getBanner();
                    }
                } else if (!strB.equals("banner")) {
                    banner = nonABConfig.getBanner();
                } else {
                    banner = nonABConfig.getBanner();
                }
                y6 = new Y6(X6.a(strD, banner.getRetryInterval()), X6.a(strD, banner.getMaxRetries()), X6.a(strD, banner.getLoadTimeout()), Integer.valueOf(X6.a(strD, banner.getMuttTimeout())), 16);
            }
            this.E = new K5(y6);
            this.F = y6;
        }
        O3 o3 = N3.a;
        if (context != null && N3.h == null) {
            N3.h = Float.valueOf(new TextView(context).getTextSize());
            wh.p.f("N3", "TAG");
        } else {
            wh.p.f("N3", "TAG");
        }
        n0();
    }

    @UiThread
    public final void b(x0 x0Var) {
        wh.p.g(x0Var, "adSet");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "loadResponse ", this));
        }
        c(x0Var);
    }

    @UiThread
    public void b(E0 e0) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "handleAdScreenDisplayed ", this));
        }
    }

    public void g(Ya ya) {
        Handler handler;
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onRenderViewSignaledAdFailed ", this));
        }
        if (this.o || t() == null || (handler = this.l) == null) {
            return;
        }
        handler.post(new z6.a2(this, ya));
    }

    public static final void b(Q0 q0, Ya ya) {
        wh.p.g(q0, "this$0");
        wh.p.g(ya, "$renderView");
        q0.a(ya, (short) 2137);
    }

    public void b(Ya ya, short s) {
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onRenderViewError ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        try {
            Handler handler = this.l;
            if (handler != null) {
                handler.post(new z6.d2(this, ya, s));
            }
        } catch (Exception e) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((g5) f5Var2).b("Q0", Ed.a(e, j6.a("Q0", "TAG", "Loading ad markup into container encountered an unexpected error: ")));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0124 */
    public final short c(E0 e0) {
        Exception e;
        String str;
        JSONException e2;
        IllegalStateException e3;
        String str2;
        String str3;
        f5 f5Var;
        HashMap mapA;
        t7 t7Var;
        String str4 = "event";
        wh.p.g(e0, "adUnitEventListener");
        f5 f5Var2 = this.j;
        String str5 = "TAG";
        String str6 = "Q0";
        if (f5Var2 != null) {
            ((g5) f5Var2).c("Q0", C0.a("Q0", "TAG", "loadMarkupInContainerNative ", this));
        }
        WeakReference weakReference = new WeakReference(e0);
        try {
            try {
                byte bJ = J();
                JSONObject jSONObject = new JSONObject(L());
                AdConfig adConfig = this.b;
                wh.p.d(adConfig);
                x0 x0Var = this.u;
                if (x0Var == null) {
                    mapA = null;
                } else {
                    boolean z = p9.a;
                    mapA = p9.a(x0Var.h());
                }
                P7 p7 = new P7(bJ, jSONObject, adConfig, mapA, B0(), this.j);
                h hVarM = m();
                if (!p7.f() || t() == null || hVarM == null) {
                    return (short) 20;
                }
                f5 f5Var3 = this.j;
                if (f5Var3 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var3).a("Q0", "creating native ad container");
                }
                Context contextT = t();
                wh.p.d(contextT);
                byte bJ2 = J();
                String strS = hVarM.s();
                Set setD = d(0);
                AdConfig adConfig2 = this.b;
                wh.p.d(adConfig2);
                long jL = this.t.l();
                boolean zB = b(0);
                String strO = hVarM.o();
                str = "event";
                try {
                    try {
                        str2 = "TAG";
                        str3 = "Q0";
                        try {
                            Z2 z2 = new Z2(hVarM, this.t.l());
                            u6 u6VarL0 = l0();
                            f5 f5Var4 = this.j;
                            wh.p.g(contextT, "context");
                            wh.p.g(p7, "dataModel");
                            wh.p.g(strS, "adImpressionId");
                            wh.p.g(adConfig2, "adConfig");
                            wh.p.g(strO, "creativeId");
                            if (p7.c().contains("VIDEO")) {
                                t7Var = new A8(contextT, bJ2, p7, strS, setD, adConfig2, jL, zB, strO, z2, u6VarL0, f5Var4);
                            } else {
                                t7Var = new t7(contextT, bJ2, p7, strS, setD, adConfig2, jL, zB, strO, z2, u6VarL0, f5Var4);
                            }
                            t7Var.w = new O0(this, weakReference);
                            this.h = t7Var;
                            t7Var.R = this.H;
                            return (short) 0;
                        } catch (IllegalStateException e4) {
                            e3 = e4;
                            str5 = str2;
                            str6 = str3;
                        } catch (Exception e5) {
                            e = e5;
                            f5Var = this.j;
                            if (f5Var != null) {
                                String str7 = str3;
                                ((g5) f5Var).b(str7, Ed.a(e, j6.a(str7, str2, "Encountered unexpected error in loading ad markup into container: ")));
                            }
                            w5 w5Var = w5.a;
                            w5.d.a(c5.a(e, str));
                            return (short) 88;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        str2 = "TAG";
                        str3 = "Q0";
                        f5Var = this.j;
                        if (f5Var != null) {
                            String str8 = str3;
                            ((g5) f5Var).b(str8, Ed.a(e, j6.a(str8, str2, "Encountered unexpected error in loading ad markup into container: ")));
                        }
                        w5 w5Var2 = w5.a;
                        w5.d.a(c5.a(e, str));
                        return (short) 88;
                    }
                } catch (JSONException e7) {
                    e2 = e7;
                    str4 = str;
                    w5 w5Var3 = w5.a;
                    d2 d2Var = new d2(e2);
                    wh.p.g(d2Var, str4);
                    w5.d.a(d2Var);
                    return (short) 13;
                }
            } catch (IllegalStateException e8) {
                e3 = e8;
            }
        } catch (JSONException e9) {
            e2 = e9;
        } catch (Exception e10) {
            e = e10;
            str = "event";
        }
        f5 f5Var5 = this.j;
        if (f5Var5 != null) {
            wh.p.f(str6, str5);
            ((g5) f5Var5).a(str6, "Error while setting video descriptor", e3);
        }
        return (short) 83;
    }

    public final void e(E0 e0) {
        wh.p.g(e0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onFetchSuccess ", this));
        }
        v0();
        AdMetaInfo adMetaInfoL = l();
        if (adMetaInfoL == null) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var2).b("Q0", "ad meta info null. fail");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2106);
            return;
        }
        f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var3).a("Q0", "callback - onAdFetchSuccess");
        }
        e0.b(adMetaInfoL);
    }

    public void b(HashMap<Object, Object> map) {
        wh.p.g(map, "rewards");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAdRewardActionCompleted ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).a("Q0", "Ad reward action completed. Params:" + map);
        }
        E0 e0R = r();
        if (e0R != null) {
            e0R.b(map);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003e */
    @SuppressLint({"SwitchIntDef"})
    @UiThread
    public final boolean e(byte b) {
        int iY;
        Integer num;
        long j;
        Integer num2;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "startTimer ", this));
        }
        if (b == 0) {
            Y6 y6 = this.F;
            if (y6 == null || (num2 = y6.d) == null) {
                j = 15000;
            } else {
                iY = num2.intValue();
                j = iY;
            }
        } else if (b == 1) {
            Y6 y7 = this.F;
            if (y7 != null) {
                iY = y7.c;
                j = iY;
            } else {
                j = 15000;
            }
        } else {
            if (b == 2) {
                Y6 y8 = this.F;
                if (y8 == null || (num = y8.e) == null) {
                    j = 15000;
                } else {
                    iY = num.intValue();
                }
            } else if (b == 4) {
                Ec ec = this.d;
                wh.p.d(ec);
                iY = ec.Y();
            } else {
                f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var2).b("Q0", "Invalid value for timeOutScenario passed!. Please pass a valid value");
                }
                return false;
            }
            j = iY;
        }
        yc ycVar = this.v;
        if (ycVar == null) {
            return false;
        }
        wh.p.f("yc", "TAG");
        if (ycVar.b.containsKey(Byte.valueOf(b))) {
            wh.p.f("yc", "TAG");
            Timer timer = (Timer) ycVar.b.get(Byte.valueOf(b));
            if (timer != null) {
                timer.cancel();
                ycVar.b.remove(Byte.valueOf(b));
            }
        }
        try {
            Timer timer2 = new Timer("yc");
            ycVar.b.put(Byte.valueOf(b), timer2);
            timer2.schedule(new xc(ycVar, b), j);
            return true;
        } catch (InternalError e) {
            wh.p.f("yc", "TAG");
            e.toString();
            return false;
        } catch (OutOfMemoryError unused) {
            wh.p.f("yc", "TAG");
            I6.a((byte) 1, "yc", "Could not execute timer due to OutOfMemory.");
            ycVar.a.c(b);
            return false;
        }
    }

    public final void b(short s) {
        long j;
        long jElapsedRealtime;
        Boolean boolO;
        String strP;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdLoadFailedEvent ", this));
        }
        HashMap map = new HashMap();
        if (s == 2138 || s == 2109) {
            j = this.I.d;
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else if (s == 2139) {
            j = this.I.g;
            ScheduledExecutorService scheduledExecutorService2 = Xc.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            j = this.I.c;
            ScheduledExecutorService scheduledExecutorService3 = Xc.a;
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        map.put("latency", Long.valueOf(jElapsedRealtime - j));
        map.put("errorCode", Short.valueOf(s));
        map.put("markupType", E());
        h hVarU = u();
        if (hVarU != null && (strP = hVarU.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        K5 k6 = this.E;
        if (k6 != null) {
            map.put("retryCount", Integer.valueOf(k6.b));
        }
        x0 x0Var = this.u;
        if (x0Var != null && (boolO = x0Var.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c((Map) map);
        c("AdLoadFailed", map);
    }

    public final void b(Map<String, Object> map) {
        Boolean boolO;
        String strP;
        wh.p.g(map, "payload");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitServerError ", this));
        }
        if (this.e == null) {
            return;
        }
        if (map.get("reason") == null) {
            map.put("reason", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        }
        h hVarU = u();
        if (hVarU != null && (strP = hVarU.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        K5 k6 = this.E;
        if (k6 != null) {
            map.put("retryCount", Integer.valueOf(k6.b));
        }
        x0 x0Var = this.u;
        if (x0Var != null && (boolO = x0Var.o()) != null) {
            map.put("isRewarded", boolO);
        }
        c(map);
        A0 a0 = this.e;
        wh.p.d(a0);
        a0.a(map);
    }

    public static final void c(Q0 q0, Ya ya) {
        wh.p.g(q0, "this$0");
        wh.p.g(ya, "$renderView");
        q0.m(ya);
    }

    public void c() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAdScreenDisplayFailed ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).b("Q0", "Ad failed to display");
        }
        Handler handler = this.l;
        if (handler != null) {
            handler.post(new z6.b2(this));
        }
    }

    public final void c(HashMap map) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "constructTelemetryPayload ", this));
        }
        map.put("adType", q());
        map.put("networkType", E3.q());
        map.put("plId", Long.valueOf(this.t.l()));
        String strM = this.t.m();
        if (strM != null) {
            map.put("plType", strM);
        }
    }

    public final void b(long j) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdGetSignalsSucceeded ", this));
        }
        this.r = false;
        HashMap map = new HashMap();
        map.put("adType", q());
        map.put("latency", Long.valueOf(System.currentTimeMillis() - j));
        map.put("networkType", E3.q());
        c("AdGetSignalsSucceeded", map);
    }

    public final void c(short s) {
        h hVarM;
        Boolean boolO;
        String strP;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdShowFailed ", this));
        }
        HashMap map = new HashMap();
        long j = this.I.e;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        map.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        map.put("errorCode", Short.valueOf(s));
        map.put("markupType", E());
        if (this.A) {
            hVarM = a(this.x);
        } else {
            hVarM = m();
        }
        if (hVarM != null && (strP = hVarM.p()) != null) {
            map.put("creativeType", "\"" + strP + '\"');
        }
        x0 x0Var = this.u;
        if (x0Var != null && (boolO = x0Var.o()) != null) {
            map.put("isRewarded", boolO);
        }
        if (S().length() > 0) {
            map.put("metadataBlob", S());
        }
        c(map);
        c((Map) map);
        c("AdShowFailed", map);
    }

    public void a(Context context) {
        wh.p.g(context, "context");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "setContext ", this));
        }
        this.c = new WeakReference(context);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0087 */
    /* JADX WARN: Code duplicated, block: B:34:0x008b */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void b(String str, Map<String, Object> map) {
        h hVarU;
        String strP;
        K5 k6;
        wh.p.g(str, "eventType");
        wh.p.g(map, "kv");
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).c("Q0", "onTelemetryEvent " + this + " adState=" + ((int) this.a));
        }
        byte b = this.a;
        if (b == 3 || b == 8) {
            return;
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((g5) f5Var2).c("Q0", k6.a("Q0", "TAG", "addRetryCountToTelemetryEvent event - ", str));
        }
        switch (str.hashCode()) {
            case -1959333523:
                if (str.equals("RenderSuccess")) {
                    k6 = this.E;
                    if (k6 != null) {
                        map.put("retryCount", Integer.valueOf(k6.b));
                    }
                }
                break;
            case 167123846:
                if (str.equals("ServerFill")) {
                    k6 = this.E;
                    if (k6 != null) {
                        map.put("retryCount", Integer.valueOf(k6.b));
                    }
                }
                break;
            case 885222501:
                if (str.equals("ServerError")) {
                    k6 = this.E;
                    if (k6 != null) {
                        map.put("retryCount", Integer.valueOf(k6.b));
                    }
                }
                break;
            case 925075267:
                if (str.equals("AdLoadSuccessful")) {
                    k6 = this.E;
                    if (k6 != null) {
                        map.put("retryCount", Integer.valueOf(k6.b));
                    }
                }
                break;
            case 1881615718:
                if (str.equals("AdLoadFailed")) {
                    k6 = this.E;
                    if (k6 != null) {
                        map.put("retryCount", Integer.valueOf(k6.b));
                    }
                }
                break;
            case 1925668903:
                if (str.equals("ServerNoFill")) {
                    k6 = this.E;
                    if (k6 != null) {
                        map.put("retryCount", Integer.valueOf(k6.b));
                    }
                }
                break;
        }
        if ((wh.p.b(str, "ServerFill") ? true : wh.p.b(str, "ServerError")) && (hVarU = u()) != null && (strP = hVarU.p()) != null) {
            map.put("creativeType", strP);
        }
        c(str, map);
    }

    public final void a(f5 f5Var) {
        wh.p.g(f5Var, "logger");
        this.j = f5Var;
        A0 a0P = p();
        a0P.getClass();
        wh.p.g(f5Var, "logger");
        a0P.f = f5Var;
        N n = this.D;
        n.getClass();
        wh.p.g(f5Var, "logger");
        n.f = f5Var;
    }

    public final bb a(int i, h hVar) {
        String strP;
        String strO;
        Boolean boolO;
        String strW;
        LinkedHashMap linkedHashMap = K2.a;
        eb ebVar = new eb(((TelemetryConfig) V4.a("telemetry", "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig", null)).getMaxTemplateEvents());
        Y y = this.t;
        String strE = E();
        String str = (hVar == null || (strW = hVar.w()) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : strW;
        K5 k6 = this.E;
        int i2 = k6 != null ? k6.b : 0;
        h hVarU = u();
        if (hVarU == null || (strP = hVarU.p()) == null) {
            strP = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        h hVarU2 = u();
        if (hVarU2 == null || (strO = hVarU2.o()) == null) {
            strO = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        x0 x0Var = this.u;
        return new bb(y, strE, str, i2, strP, strO, (x0Var == null || (boolO = x0Var.o()) == null) ? false : boolO.booleanValue(), i, this.I.j, ebVar);
    }

    @UiThread
    public final void b(byte b) {
        yc ycVar;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "cancelTimer ", this));
        }
        if (b == 1 && (ycVar = this.v) != null) {
            wh.p.f("yc", "TAG");
            Timer timer = (Timer) ycVar.b.get((byte) 2);
            if (timer != null) {
                timer.cancel();
                ycVar.b.remove((byte) 2);
            }
        }
        yc ycVar2 = this.v;
        if (ycVar2 != null) {
            wh.p.f("yc", "TAG");
            Timer timer2 = (Timer) ycVar2.b.get(Byte.valueOf(b));
            if (timer2 != null) {
                timer2.cancel();
                ycVar2.b.remove(Byte.valueOf(b));
            }
        }
    }

    public final void c(Map map) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "updateIdsInTelemetryPayload ", this));
        }
        h hVarM = m();
        if (hVarM != null) {
            map.put("creativeId", "\"" + hVarM.o() + '\"');
            map.put("impressionId", "\"" + hVarM.s() + '\"');
        }
    }

    @VisibleForTesting
    public final void c(String str, Map<String, Object> map) {
        wh.p.g(str, "eventType");
        wh.p.g(map, "kv");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitTelemetryEvent ", this));
        }
        ic icVar = ic.a;
        ic.b(str, map, mc.a);
    }

    public final void b(int i, boolean z) {
        Ya ya;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "fireAdPodShowResult ", this));
        }
        ArrayList arrayList = this.g;
        wh.p.g(arrayList, "list");
        if (i < 0 || i >= arrayList.size() || (ya = (Ya) this.g.get(i)) == null) {
            return;
        }
        ya.b(z);
    }

    public void c(byte b) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).b("Q0", C0.a("Q0", "TAG", "onOOM ", this));
        }
        if (b == 0) {
            a(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), (short) 2110);
            return;
        }
        if (b == 2 || b == 1) {
            byte b2 = this.a;
            if (b2 == 0 || 1 == b2 || 2 == b2) {
                f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var2).a("Q0", "onOOM INTERNAL_LOAD_TIME_OUT or PRE_LOAD_TIME_OUT");
                }
                this.G.removeCallbacksAndMessages(null);
                m0();
                b((short) 2112);
                E0 e0R = r();
                if (e0R != null) {
                    e0R.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
                    return;
                }
                return;
            }
            return;
        }
        if (b == 4) {
            E0 e0R2 = r();
            if (e0R2 != null) {
                e0R2.g();
                return;
            }
            return;
        }
        if (b == 3) {
            f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((g5) f5Var3).a("Q0", x8.a("Q0", "TAG", "OOM Timeout scenario ignored for : ", b));
                return;
            }
            return;
        }
        f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            ((g5) f5Var4).a("Q0", x8.a("Q0", "TAG", "OOM Timeout scenario ignored for : ", b));
        }
    }

    @VisibleForTesting
    public final Pair<String, Short> a(boolean z, boolean z2, boolean z3) {
        Short sh;
        StringBuilder sb = new StringBuilder("Immersive not supported on");
        BitSet bitSet = new BitSet(3);
        ArrayList arrayList = new ArrayList();
        if (!z) {
            arrayList.add(" config");
            bitSet.set(0);
        }
        if (!z2) {
            arrayList.add(" device");
            bitSet.set(1);
        }
        if (!z3) {
            arrayList.add(" ad");
            bitSet.set(2);
        }
        sb.append(jh.b0.f0(arrayList, ",", null, null, 0, null, null, 62, null));
        wh.p.g(bitSet, "bitSet");
        if (bitSet.get(0) && bitSet.get(1) && bitSet.get(2)) {
            sh = (short) 2202;
        } else if (bitSet.get(0) && bitSet.get(1)) {
            sh = (short) 2200;
        } else if (bitSet.get(0) && bitSet.get(2)) {
            sh = (short) 2199;
        } else if (bitSet.get(1) && bitSet.get(2)) {
            sh = (short) 2201;
        } else if (bitSet.get(0)) {
            sh = (short) 2196;
        } else if (bitSet.get(1)) {
            sh = (short) 2197;
        } else {
            sh = bitSet.get(2) ? (short) 2198 : null;
        }
        short sShortValue = sh != null ? sh.shortValue() : (short) -1;
        if (sShortValue == -1) {
            return new Pair<>("Invalid Reason", (short) -1);
        }
        return new Pair<>(sb.toString(), Short.valueOf(sShortValue));
    }

    public void b(Ya ya) {
        List listC;
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "fireClickTracker ", this));
        }
        wh.p.g(ya, "renderView");
        h hVarA = a(this.g.indexOf(ya));
        if (((hVarA != null ? hVarA.p() : null) != null && wh.p.b(hVarA.p(), "video")) || hVarA == null || (listC = hVarA.c("click")) == null) {
            return;
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            u2.a.a((String) it.next(), true, this.j);
        }
    }

    public void c(Ya ya) {
        List<String> listC;
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "fireImpressionTracker ", this));
        }
        wh.p.g(ya, "renderView");
        h hVarA = a(this.g.indexOf(ya));
        if (((hVarA != null ? hVarA.p() : null) != null && wh.p.b(hVarA.p(), "video")) || hVarA == null || (listC = hVarA.c("impression")) == null) {
            return;
        }
        for (String str : listC) {
            rc telemetryOnAdImpression = ya.getTelemetryOnAdImpression();
            telemetryOnAdImpression.getClass();
            wh.p.g("adResponseTracker", "<set-?>");
            telemetryOnAdImpression.e = "adResponseTracker";
            u2.a.b(str, true, new M(this.D, telemetryOnAdImpression), this.j);
        }
    }

    public static void a(h hVar, Ya ya) {
        AdQualityControl adQualityControlE;
        n0 adQualityManager;
        if (hVar == null || (adQualityControlE = hVar.e()) == null || ya == null || (adQualityManager = ya.getAdQualityManager()) == null) {
            return;
        }
        wh.p.g(adQualityControlE, "adQualityControl");
        adQualityManager.a("adQuality session setup");
        if (!adQualityManager.a.getEnabled()) {
            adQualityManager.a("config kill switch - false. ad quality will skip");
            return;
        }
        if (adQualityManager.c.get()) {
            adQualityManager.a("session already started. skip");
            return;
        }
        adQualityManager.a("verifying control flags");
        String beacon = adQualityControlE.getBeacon();
        if (beacon != null && beacon.length() == 0) {
            adQualityManager.a("no beacon received. aborting...");
            ScheduledExecutorService scheduledExecutorService = e0.a;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
                try {
                    scheduledExecutorService.shutdownNow();
                } catch (InterruptedException unused) {
                    try {
                        scheduledExecutorService.shutdownNow();
                    } catch (Exception e) {
                        wh.p.g("AdQualityComponent", "tag");
                        wh.p.g("shutdown fail", "message");
                        Log.e("AdQualityComponent", "shutdown fail", e);
                    }
                    Thread.currentThread().interrupt();
                }
            }
            adQualityManager.a("session end - cleanup");
            adQualityManager.g = null;
            adQualityManager.f.clear();
            adQualityManager.c.set(false);
            adQualityManager.d.set(false);
            adQualityManager.a("ad quality session is already in progress. skipping...");
            return;
        }
        adQualityManager.g = adQualityControlE;
    }

    public final h a(int i) {
        Iterable iterableH;
        LinkedList linkedListF;
        LinkedList linkedListF2;
        wh.p.f("Q0", "TAG");
        toString();
        x0 x0Var = this.u;
        if (x0Var == null || (linkedListF2 = x0Var.f()) == null || (iterableH = jh.s.i(linkedListF2)) == null) {
            iterableH = jh.s.h();
        }
        if (jh.b0.L(iterableH, Integer.valueOf(i))) {
            x0 x0Var2 = this.u;
            if (x0Var2 != null && (linkedListF = x0Var2.f()) != null) {
                return (h) linkedListF.get(i);
            }
        } else {
            x0 x0Var3 = this.u;
            if (x0Var3 != null) {
                return x0Var3.p();
            }
        }
        return null;
    }

    public final void a(E0 e0, short s) {
        wh.p.g(e0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onAdShowFailed ", this));
        }
        c(s);
        e0.d();
    }

    @WorkerThread
    public void a(int i, Ya ya, Context context) {
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).c("Q0", "Show pod ad with index : " + i + " from creative: " + this.g.indexOf(ya) + ' ' + this);
        }
        if (i >= 0) {
            this.x = i;
        } else {
            this.x++;
        }
    }

    public void a(Ya ya, Context context) {
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "closeCurrentPodAd ", this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025b */
    /* JADX WARN: Code duplicated, block: B:134:0x02af */
    /* JADX WARN: Code duplicated, block: B:137:0x02cc */
    /* JADX WARN: Code duplicated, block: B:139:0x02e0 */
    /* JADX WARN: Code duplicated, block: B:147:0x02f4 */
    /* JADX WARN: Code duplicated, block: B:150:0x030f */
    /* JADX WARN: Code duplicated, block: B:152:0x0323 */
    /* JADX WARN: Code duplicated, block: B:157:0x032e */
    /* JADX WARN: Instruction removed from duplicated block: B:157:0x032e, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x0264: MOVE (r3 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]), block:B:104:0x0260 */
    /* JADX WARN: Not initialized variable reg: 26, insn: 0x0299: MOVE (r3 I:??[OBJECT, ARRAY]) = (r26 I:??[OBJECT, ARRAY]), block:B:123:0x0299 */
    public boolean a(@NonNull h hVar, int i, boolean z) {
        IllegalArgumentException e;
        JSONException e2;
        boolean z2;
        f5 f5Var;
        HashMap map;
        String message;
        boolean z3;
        f5 f5Var2;
        f5 f5Var3;
        HashMap map2;
        String message2;
        String str;
        String str2;
        boolean z4;
        AdConfig.ViewabilityConfig viewability;
        AdConfig.OmidConfig omidConfig;
        String str3 = "reason";
        String str4 = "event";
        String str5 = "errorCode";
        wh.p.g(hVar, "ad");
        f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var4).c("Q0", "didParseAdResponseAndExtractData " + this + " - index - " + i);
        }
        try {
            try {
                JSONObject jSONObjectC = hVar.c();
                try {
                    if (wh.p.b("unknown", hVar.u())) {
                        f5 f5Var5 = this.j;
                        if (f5Var5 != null) {
                            wh.p.f("Q0", "TAG");
                            ((g5) f5Var5).b("Q0", "unknown markup type. fail");
                        }
                        if (!z) {
                            return false;
                        }
                        HashMap map3 = new HashMap();
                        map3.put("errorCode", (short) 2163);
                        b((Map<String, Object>) map3);
                        return false;
                    }
                    String strX = hVar.x();
                    try {
                        try {
                            if (strX.length() > 0) {
                                long j = this.I.f;
                                ScheduledExecutorService scheduledExecutorService = Xc.a;
                                hVar.f(fi.y.K(strX, "@__imm_aft@", String.valueOf(SystemClock.elapsedRealtime() - j), false, 4, null));
                                f5 f5Var6 = this.j;
                                if (f5Var6 != null) {
                                    wh.p.f("Q0", "TAG");
                                    ((g5) f5Var6).a("Q0", "parsing of pub content success");
                                }
                                Context contextD = Kb.d();
                                HashMap map4 = this.i;
                                wh.p.d(map4);
                                if (map4.get(Integer.valueOf(i)) == null) {
                                    Integer numValueOf = Integer.valueOf(i);
                                    HashMap map5 = this.i;
                                    wh.p.d(map5);
                                    map5.put(numValueOf, new HashSet());
                                }
                                HashMap map6 = this.i;
                                wh.p.d(map6);
                                Set set = (Set) map6.get(Integer.valueOf(i));
                                if (set == null || !set.isEmpty()) {
                                    z4 = true;
                                } else {
                                    f5 f5Var7 = this.j;
                                    if (f5Var7 != null) {
                                        wh.p.f("Q0", "TAG");
                                        ((g5) f5Var7).c("Q0", "empty trackers");
                                    }
                                    AdConfig adConfig = this.b;
                                    Boolean boolValueOf = (adConfig == null || (viewability = adConfig.getViewability()) == null || (omidConfig = viewability.getOmidConfig()) == null) ? null : Boolean.valueOf(omidConfig.isOmidEnabled());
                                    f5 f5Var8 = this.j;
                                    if (f5Var8 != null) {
                                        wh.p.f("Q0", "TAG");
                                        ((g5) f5Var8).c("Q0", "OMID enable - " + boolValueOf);
                                    }
                                    if (wh.p.b(boolValueOf, Boolean.TRUE) && jSONObjectC != null && jSONObjectC.has("metaInfo")) {
                                        f5 f5Var9 = this.j;
                                        if (f5Var9 != null) {
                                            wh.p.f("Q0", "TAG");
                                            ((g5) f5Var9).c("Q0", "checking meta info");
                                        }
                                        JSONObject jSONObject = jSONObjectC.getJSONObject("metaInfo");
                                        if (jSONObject.has("omsdkInfo")) {
                                            f5 f5Var10 = this.j;
                                            if (f5Var10 != null) {
                                                wh.p.f("Q0", "TAG");
                                                ((g5) f5Var10).c("Q0", "checking OMSDK meta info");
                                            }
                                            JSONObject jSONObject2 = jSONObject.getJSONObject("omsdkInfo");
                                            if (jSONObject2.has("omidEnabled") && jSONObject2.getBoolean("omidEnabled")) {
                                                String string = jSONObject.has("creativeType") ? jSONObject.getString("creativeType") : "unknown";
                                                Handler handler = this.l;
                                                if (handler != null) {
                                                    handler.post(new z6.z1(contextD, this));
                                                }
                                                Hc hc = new Hc((byte) 3);
                                                boolean zOptBoolean = jSONObject2.optBoolean("isolateVerificationScripts");
                                                String strOptString = jSONObject2.optString("customReferenceData");
                                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("macros");
                                                byte bOptInt = (byte) jSONObject2.optInt("impressionType");
                                                wh.p.d(string);
                                                wh.p.d(strOptString);
                                                hc.b = G0.a(string, strOptString, zOptBoolean, jSONObjectOptJSONObject, bOptInt);
                                                f5 f5Var11 = this.j;
                                                if (f5Var11 != null) {
                                                    wh.p.f("Q0", "TAG");
                                                    ((g5) f5Var11).c("Q0", "Read out OMID params: " + hc.b);
                                                }
                                                set.add(hc);
                                            }
                                        }
                                    }
                                    if (jSONObjectC != null && jSONObjectC.has("viewability")) {
                                        f5 f5Var12 = this.j;
                                        if (f5Var12 != null) {
                                            wh.p.f("Q0", "TAG");
                                            ((g5) f5Var12).c("Q0", "checking viewability info");
                                        }
                                        JSONArray jSONArray = jSONObjectC.getJSONArray("viewability");
                                        wh.p.f(jSONArray, "getJSONArray(...)");
                                        HashMap mapA = a(jSONArray);
                                        if (mapA != null && !mapA.isEmpty()) {
                                            f5 f5Var13 = this.j;
                                            if (f5Var13 != null) {
                                                wh.p.f("Q0", "TAG");
                                                ((g5) f5Var13).c("Q0", "checking for inmobi trackers");
                                            }
                                            Hc hc2 = new Hc((byte) 2);
                                            hc2.b = mapA;
                                            set.add(hc2);
                                        }
                                    }
                                    if (jSONObjectC != null) {
                                        z4 = true;
                                        if (jSONObjectC.has("tracking") && wh.p.b("web", jSONObjectC.getString("tracking"))) {
                                            z2 = false;
                                            try {
                                                this.k = (byte) 0;
                                            } catch (IllegalArgumentException e3) {
                                                e = e3;
                                                str5 = "errorCode";
                                                f5Var3 = this.j;
                                                if (f5Var3 != null) {
                                                    wh.p.f("Q0", "TAG");
                                                    ((g5) f5Var3).a("Q0", "Invalid Base64 encoding in received ad.", e);
                                                }
                                                w5 w5Var = w5.a;
                                                d2 d2Var = new d2(e);
                                                wh.p.g(d2Var, "event");
                                                w5.d.a(d2Var);
                                                if (z) {
                                                    map2 = new HashMap();
                                                    map2.put(str5, (short) 2121);
                                                    message2 = e.getMessage();
                                                    if (message2 != null) {
                                                        map2.put("reason", message2);
                                                    }
                                                    b((Map<String, Object>) map2);
                                                }
                                                z3 = z2;
                                            } catch (JSONException e4) {
                                                e2 = e4;
                                                str3 = "reason";
                                                str4 = "event";
                                                str5 = "errorCode";
                                                f5Var = this.j;
                                                if (f5Var != null) {
                                                    wh.p.f("Q0", "TAG");
                                                    ((g5) f5Var).a("Q0", "Exception while parsing received ad.", e2);
                                                }
                                                w5 w5Var2 = w5.a;
                                                d2 d2Var2 = new d2(e2);
                                                wh.p.g(d2Var2, str4);
                                                w5.d.a(d2Var2);
                                                if (z) {
                                                    map = new HashMap();
                                                    map.put(str5, (short) 2120);
                                                    message = e2.getMessage();
                                                    if (message != null) {
                                                        map.put(str3, message);
                                                    }
                                                    b((Map<String, Object>) map);
                                                }
                                                z3 = z2;
                                            }
                                        }
                                    } else {
                                        z4 = true;
                                    }
                                }
                                z3 = z4;
                                f5Var2 = this.j;
                                if (f5Var2 != null) {
                                    wh.p.f("Q0", "TAG");
                                    ((g5) f5Var2).a("Q0", "Parsing result - " + z3);
                                }
                                return z3;
                            }
                            try {
                                f5 f5Var14 = this.j;
                                if (f5Var14 != null) {
                                    wh.p.f("Q0", "TAG");
                                    ((g5) f5Var14).a("Q0", "empty punContent - fail");
                                }
                                if (!z) {
                                    return false;
                                }
                                try {
                                    HashMap map7 = new HashMap();
                                    str5 = "errorCode";
                                    try {
                                        map7.put(str5, (short) 2162);
                                        b((Map<String, Object>) map7);
                                        return false;
                                    } catch (IllegalArgumentException e5) {
                                        e = e5;
                                        z2 = false;
                                        f5Var3 = this.j;
                                        if (f5Var3 != null) {
                                            wh.p.f("Q0", "TAG");
                                            ((g5) f5Var3).a("Q0", "Invalid Base64 encoding in received ad.", e);
                                        }
                                        w5 w5Var3 = w5.a;
                                        d2 d2Var3 = new d2(e);
                                        wh.p.g(d2Var3, "event");
                                        w5.d.a(d2Var3);
                                        if (z) {
                                            map2 = new HashMap();
                                            map2.put(str5, (short) 2121);
                                            message2 = e.getMessage();
                                            if (message2 != null) {
                                                map2.put("reason", message2);
                                            }
                                            b((Map<String, Object>) map2);
                                        }
                                        z3 = z2;
                                        f5Var2 = this.j;
                                        if (f5Var2 != null) {
                                            wh.p.f("Q0", "TAG");
                                            ((g5) f5Var2).a("Q0", "Parsing result - " + z3);
                                        }
                                        return z3;
                                    } catch (JSONException e6) {
                                        e2 = e6;
                                        z2 = false;
                                        f5Var = this.j;
                                        if (f5Var != null) {
                                            wh.p.f("Q0", "TAG");
                                            ((g5) f5Var).a("Q0", "Exception while parsing received ad.", e2);
                                        }
                                        w5 w5Var4 = w5.a;
                                        d2 d2Var4 = new d2(e2);
                                        wh.p.g(d2Var4, str4);
                                        w5.d.a(d2Var4);
                                        if (z) {
                                            map = new HashMap();
                                            map.put(str5, (short) 2120);
                                            message = e2.getMessage();
                                            if (message != null) {
                                                map.put(str3, message);
                                            }
                                            b((Map<String, Object>) map);
                                        }
                                        z3 = z2;
                                        f5Var2 = this.j;
                                        if (f5Var2 != null) {
                                            wh.p.f("Q0", "TAG");
                                            ((g5) f5Var2).a("Q0", "Parsing result - " + z3);
                                        }
                                        return z3;
                                    }
                                } catch (JSONException e7) {
                                    e2 = e7;
                                    str5 = "errorCode";
                                }
                            } catch (JSONException e8) {
                                e2 = e8;
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                            str5 = str2;
                        }
                    } catch (JSONException e10) {
                        e2 = e10;
                        str5 = str;
                        z2 = false;
                    }
                } catch (JSONException e11) {
                    e2 = e11;
                }
                z2 = false;
                str3 = "reason";
                str4 = "event";
            } catch (JSONException e12) {
                e2 = e12;
                str5 = "errorCode";
            }
        } catch (IllegalArgumentException e13) {
            e = e13;
            str5 = "errorCode";
        }
        f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).a("Q0", "Exception while parsing received ad.", e2);
        }
        w5 w5Var5 = w5.a;
        d2 d2Var5 = new d2(e2);
        wh.p.g(d2Var5, str4);
        w5.d.a(d2Var5);
        if (z) {
            map = new HashMap();
            map.put(str5, (short) 2120);
            message = e2.getMessage();
            if (message != null) {
                map.put(str3, message);
            }
            b((Map<String, Object>) map);
        }
        z3 = z2;
        f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).a("Q0", "Parsing result - " + z3);
        }
        return z3;
    }

    public final HashMap a(JSONArray jSONArray) {
        JSONObject jSONObject;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "parseInMobiViewabilityParams ", this));
        }
        try {
            int length = jSONArray.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    jSONObject = null;
                    break;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2.has("inmobi")) {
                    jSONObject = jSONObject2.getJSONObject("inmobi");
                    break;
                }
                i++;
            }
            if (jSONObject == null) {
                return null;
            }
            HashMap map = new HashMap();
            String strOptString = jSONObject.optString("time");
            wh.p.f(strOptString, "optString(...)");
            int iB = b(strOptString);
            if (iB != -1) {
                map.put("time", Integer.valueOf(iB));
            }
            String strOptString2 = jSONObject.optString("view");
            wh.p.f(strOptString2, "optString(...)");
            int iB2 = b(strOptString2);
            if (iB2 != -1) {
                map.put("view", Integer.valueOf(iB2));
            }
            String strOptString3 = jSONObject.optString("pixel");
            wh.p.f(strOptString3, "optString(...)");
            int iB3 = b(strOptString3);
            if (iB3 != -1) {
                map.put("pixel", Integer.valueOf(iB3));
            }
            int iOptInt = jSONObject.optInt("type");
            if (iOptInt != -1) {
                map.put("type", Integer.valueOf(iOptInt));
                if (iOptInt == 2) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("frame");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 4) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("frame");
                        wh.p.f(jSONArrayOptJSONArray2, "optJSONArray(...)");
                        map.put("frame", jSONArrayOptJSONArray2);
                    } else {
                        map.put("frame", new JSONArray("[0,0,0,0]"));
                    }
                }
            }
            return map;
        } catch (JSONException e) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((g5) f5Var2).b("Q0", D0.a(e, j6.a("Q0", "TAG", "Exception while parsing MoatParams from response : ")));
            }
            w5 w5Var = w5.a;
            d2 d2Var = new d2(e);
            wh.p.g(d2Var, "event");
            w5.d.a(d2Var);
            return null;
        }
    }

    @UiThread
    public void a(Y y, boolean z, short s) {
        wh.p.g(y, "placement");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onAssetAvailabilityChanged ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        if (s != 0) {
            b(s);
        }
        a(y, z);
    }

    public void a(Y y, boolean z) {
        wh.p.g(y, "placement");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "handleAssetAvailabilityChanged ", this));
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).a("Q0", "Asset availability changed (" + z + ") for placement ID (" + y + ')');
        }
    }

    public void a(x0 x0Var) {
        LinkedList<h> linkedListF;
        LinkedList linkedListF2;
        wh.p.g(x0Var, "adSet");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "handleAdFetchSuccessful ", this));
        }
        if (this.a == 1) {
            this.u = x0Var;
            int size = 0;
            this.A = x0Var != null ? x0Var.n() : false;
            x0 x0Var2 = this.u;
            if (x0Var2 != null && (linkedListF2 = x0Var2.f()) != null) {
                size = linkedListF2.size();
            }
            this.g = new ArrayList(size);
            x0 x0Var3 = this.u;
            if (x0Var3 != null && (linkedListF = x0Var3.f()) != null) {
                for (h hVar : linkedListF) {
                    this.g.add(null);
                }
            }
            h hVarP = x0Var.p();
            if (hVarP == null) {
                f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var2).b("Q0", "top ad is null. failed.");
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2119);
                return;
            }
            f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var3).a("Q0", "starting executor. parsing ad response");
            }
            A a = this.C;
            int iHashCode = hashCode();
            N9 n9 = new N9(this, hVarP, x0Var, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), this.j);
            a.getClass();
            A.a(iHashCode, n9);
            return;
        }
        f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "incorrect state - ");
            sbA.append((int) this.a);
            ((g5) f5Var4).b("Q0", sbA.toString());
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 2118);
    }

    @WorkerThread
    public boolean a(Ya ya) {
        wh.p.g(ya, "renderView");
        f5 f5Var = this.j;
        if (f5Var == null) {
            return false;
        }
        ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "hasNextAdInAdPod ", this));
        return false;
    }

    @UiThread
    public void a(byte b) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onTimeOut ", this));
        }
        if (b == 0) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                StringBuilder sbA = j6.a("Q0", "TAG", "AdRequestTimeOut by timer, Adstate=");
                sbA.append((int) this.a);
                ((g5) f5Var2).a("Q0", sbA.toString());
            }
            if (this.a != 3) {
                a(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), (short) 2109);
                return;
            }
            return;
        }
        if (b != 2 && b != 1) {
            if (b == 4) {
                f5 f5Var3 = this.j;
                if (f5Var3 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var3).a("Q0", "Show RequestTimeOut by show timer");
                }
                E0 e0R = r();
                if (e0R != null) {
                    e0R.g();
                    return;
                }
                return;
            }
            if (b == 3) {
                f5 f5Var4 = this.j;
                if (f5Var4 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var4).a("Q0", "Bitmap TimeOut not handled here");
                    return;
                }
                return;
            }
            f5 f5Var5 = this.j;
            if (f5Var5 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var5).a("Q0", "Unknown TimeOut ignored");
                return;
            }
            return;
        }
        f5 f5Var6 = this.j;
        if (f5Var6 != null) {
            StringBuilder sbA2 = j6.a("Q0", "TAG", "Internal LoadTimeOut by timer, Adstate=");
            sbA2.append((int) this.a);
            ((g5) f5Var6).a("Q0", sbA2.toString());
        }
        if (this.a != 3) {
            this.G.removeCallbacksAndMessages(null);
            f5 f5Var7 = this.j;
            if (f5Var7 != null) {
                StringBuilder sbA3 = j6.a("Q0", "TAG", "adUnitEventListener=");
                sbA3.append(r());
                sbA3.append(", Adstate=");
                sbA3.append((int) this.a);
                ((g5) f5Var7).a("Q0", sbA3.toString());
            }
            byte b2 = this.a;
            if (2 == b2) {
                m0();
                b(p9.a(false) == null ? (short) 2139 : (short) 2203);
                E0 e0R2 = r();
                if (e0R2 != null) {
                    e0R2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    return;
                }
                return;
            }
            if (1 == b2) {
                m0();
                b((short) 2138);
                E0 e0R3 = r();
                if (e0R3 != null) {
                    e0R3.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT));
                }
            }
        }
    }

    @UiThread
    public void a(boolean z, InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(inMobiAdRequestStatus, "status");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onDidParseAfterFetch ", this));
        }
        if (z) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var2).a("Q0", "Ad fetch successful");
            }
            f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var3).d("Q0", "AdUnit " + this + " state - AVAILABLE");
            }
            d((byte) 2);
            return;
        }
        f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var4).b("Q0", "onComplete parse success");
        }
        b(inMobiAdRequestStatus, true, (short) 0);
    }

    @UiThread
    public final void a(Y y, InMobiAdRequestStatus inMobiAdRequestStatus, short s) {
        wh.p.g(y, "placement");
        wh.p.g(inMobiAdRequestStatus, "requestStatus");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onAdFetchFailed ", this));
        }
        if (!this.o && t() != null && this.a != 3) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((g5) f5Var2).c("Q0", C0.a("Q0", "TAG", "handleMarkupFetchFailure ", this));
            }
            try {
                if (wh.p.b(this.t, y) && this.a == 1) {
                    f5 f5Var3 = this.j;
                    if (f5Var3 != null) {
                        wh.p.f("Q0", "TAG");
                        ((g5) f5Var3).b("Q0", "Failed to fetch ad for placement id: " + y + ", reason - " + inMobiAdRequestStatus.getMessage());
                    }
                    String str = "MarkupFetch failed reason is: " + inMobiAdRequestStatus.getMessage();
                    f5 f5Var4 = this.j;
                    if (f5Var4 != null) {
                        wh.p.f("Q0", "TAG");
                        ((g5) f5Var4).b("Q0", str);
                    }
                    f5 f5Var5 = this.j;
                    if (f5Var5 != null) {
                        wh.p.f("Q0", "TAG");
                        ((g5) f5Var5).d("Q0", "AdUnit " + this + " state - FAILED");
                    }
                    d((byte) 3);
                    b((byte) 1);
                    if (s != 0) {
                        a(s);
                    }
                    E0 e0R = r();
                    if (e0R != null) {
                        e0R.a(inMobiAdRequestStatus);
                        return;
                    }
                    f5 f5Var6 = this.j;
                    if (f5Var6 != null) {
                        ((g5) f5Var6).a();
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e) {
                f5 f5Var7 = this.j;
                if (f5Var7 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var7).a("Q0", "onAdFetchFailed with error: ", e);
                }
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
                return;
            }
        }
        f5 f5Var8 = this.j;
        if (f5Var8 != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "callback ignored - isDestroyed - ");
            sbA.append(this.o);
            sbA.append(" context - ");
            sbA.append(t());
            sbA.append(" state- ");
            sbA.append((int) this.a);
            ((g5) f5Var8).b("Q0", sbA.toString());
        }
    }

    @UiThread
    public final void a(boolean z, short s) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).b("Q0", "handleAdShowFailure " + this + " errorCode - " + ((int) s));
        }
        if (z) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var2).d("Q0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 4);
        }
        E0 e0R = r();
        if (e0R != null) {
            e0R.d();
        }
        if (s != 0) {
            c(s);
        }
    }

    @UiThread
    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus, boolean z, short s) {
        wh.p.g(inMobiAdRequestStatus, "requestStatus");
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).b("Q0", "handleAdFetchFailure " + this + " errorCode - " + ((int) s));
        }
        if (this.a == 3 && z) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var2).d("Q0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 1);
        }
        E0 e0R = r();
        if (e0R != null) {
            e0R.a(this, inMobiAdRequestStatus);
        }
        if (s != 0) {
            a(s);
        }
    }

    public final void a(Map<String, String> map) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).c("Q0", "setPublisherSuppliedExtras " + this + " - " + map);
        }
        this.t.a(map);
    }

    public final void a(JSONObject jSONObject) {
        wh.p.g(jSONObject, "responseJson");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAuctionClosed ", this));
        }
        new Handler(Looper.getMainLooper()).post(new z6.c2(this, jSONObject));
    }

    public static final void a(Q0 q0, JSONObject jSONObject) {
        wh.p.g(q0, "this$0");
        wh.p.g(jSONObject, "$responseJson");
        A a = q0.C;
        int iHashCode = q0.hashCode();
        w1 w1Var = new w1(q0, jSONObject, q0.j);
        a.getClass();
        A.a(iHashCode, w1Var);
    }

    public final void a(vh.a aVar, vh.l lVar) {
        wh.p.g(aVar, "onSuccess");
        wh.p.g(lVar, "onMaxRetryReached");
        f5 f5Var = this.j;
        Object o6 = null;
        if (f5Var != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "loadWithRetry ");
            K5 k6 = this.E;
            sbA.append(k6 != null ? Integer.valueOf(k6.b) : null);
            ((g5) f5Var).c("Q0", sbA.toString());
        }
        K5 k7 = this.E;
        if (k7 != null) {
            c4 c4VarA = p9.a(false);
            if (c4VarA == null) {
                o6 = M9.a;
            } else {
                int i = k7.b + 1;
                k7.b = i;
                if (i >= k7.a.b) {
                    o6 = new O6(c4VarA);
                } else {
                    o6 = ya.a;
                }
            }
        }
        if (o6 instanceof O6) {
            lVar.invoke(((O6) o6).a);
            return;
        }
        if (o6 instanceof M9) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var2).c("Q0", "load with retry success");
            }
            aVar.invoke();
            return;
        }
        if (!(o6 instanceof ya)) {
            if (o6 == null) {
                f5 f5Var3 = this.j;
                if (f5Var3 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var3).c("Q0", "shouldProceedToLoad result null. starting as if we have internet.");
                }
                aVar.invoke();
                return;
            }
            return;
        }
        f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var4).c("Q0", "load failed, retrying");
        }
        Handler handler = this.G;
        z6.y1 y1Var = new z6.y1(this, aVar, lVar);
        Y6 y6 = this.F;
        handler.postDelayed(y1Var, y6 != null ? y6.a : 1000L);
    }

    public static final void a(Q0 q0, vh.a aVar, vh.l lVar) {
        wh.p.g(q0, "this$0");
        wh.p.g(aVar, "$onSuccess");
        wh.p.g(lVar, "$onMaxRetryReached");
        f5 f5Var = q0.j;
        if (f5Var != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "Loading from retry Handler ");
            K5 k6 = q0.E;
            sbA.append(k6 != null ? Integer.valueOf(k6.b) : null);
            ((g5) f5Var).c("Q0", sbA.toString());
        }
        q0.a(aVar, lVar);
    }

    @UiThread
    public void a(byte[] bArr) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "load response ", this));
        }
        S0 s0 = this.I;
        s0.getClass();
        s0.c = SystemClock.elapsedRealtime();
        S0 s1 = this.I;
        s1.getClass();
        s1.h = SystemClock.elapsedRealtime();
        if (Y()) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var2).a("Q0", "isBlockingStateForLoadWithResponse - blocking");
                return;
            }
            return;
        }
        if (bArr != null && bArr.length != 0) {
            if (this.s == null) {
                this.s = new w9(this);
            }
            N0 n0 = new N0(this, bArr);
            if (p0()) {
                f5 f5Var3 = this.j;
                if (f5Var3 != null) {
                    wh.p.f("Q0", "TAG");
                    ((g5) f5Var3).a("Q0", "skipping internet check on load(byte[])");
                }
                n0.invoke();
                return;
            }
            f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var4).a("Q0", "starting load with retry");
            }
            a(n0, new M0(this));
            return;
        }
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD), true, (short) 2143);
        f5 f5Var5 = this.j;
        if (f5Var5 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var5).a("Q0", "null response. failing");
        }
    }

    @UiThread
    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus, short s) {
        wh.p.g(inMobiAdRequestStatus, "requestStatus");
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).b("Q0", "loadResponseFailed " + this + " errorCode - " + ((int) s));
        }
        b(inMobiAdRequestStatus, true, s);
    }

    @SuppressLint({"SwitchIntDef"})
    @VisibleForTesting
    public final boolean a(E0 e0, long j) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "isBlockingStateForGetSignals ", this));
        }
        if (this.r) {
            I6.a((byte) 2, "InMobi", "getSignals() call is already in progress. Please wait for its execution to get complete");
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var2).b("Q0", "getSignals() call is already in progress. Please wait for its execution to get complete");
            }
            return true;
        }
        if (!f0()) {
            return false;
        }
        if (e0 != null) {
            e0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
        }
        a(2007, j);
        return true;
    }

    public final void a(WeakReference<E0> weakReference, short s, InMobiAdRequestStatus inMobiAdRequestStatus) {
        wh.p.g(weakReference, "listenerWeakReference");
        wh.p.g(inMobiAdRequestStatus, "status");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onLoadAdMarkupFailed ", this));
        }
        d((byte) 3);
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).d("Q0", "AdUnit " + this + " state - FAILED");
        }
        b((byte) 1);
        if (this.o) {
            f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var3).b("Q0", "AdUnit destroyed while onLoadAdMarkupFailed");
                return;
            }
            return;
        }
        E0 e0 = weakReference.get();
        if (e0 != null) {
            if (wh.p.b("int", q())) {
                a(e0, s);
                return;
            } else {
                b(s);
                e0.a(this, inMobiAdRequestStatus);
                return;
            }
        }
        f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var4).b("Q0", "Listener was garbage collected.Unable to give callback");
        }
    }

    public final void a(WatermarkData watermarkData) {
        wh.p.g(watermarkData, "watermarkData");
        this.J = watermarkData;
        Ya yaW = w();
        if (yaW != null) {
            yaW.setWatermark(watermarkData);
        }
    }

    public static /* synthetic */ void a(Q0 q0, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroyContainer");
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        q0.a(i, z);
    }

    @UiThread
    public final void a(int i, boolean z) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).a("Q0", "Destroying container for index " + i + ' ' + this);
        }
        ArrayList arrayList = this.g;
        wh.p.g(arrayList, "list");
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        Ya ya = (Ya) this.g.get(i);
        if (ya != null) {
            ya.t0.set(z);
            ya.stopLoading();
            ya.b();
        }
        this.g.set(i, null);
    }

    public void a(Ya ya, String str, Map<String, String> map) {
        wh.p.g(ya, "renderView");
        wh.p.g(str, "trackerName");
        wh.p.g(map, "macros");
        f5 f5Var = this.j;
        if (f5Var != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var).a("Q0", "fireLandingPageTracker " + str + ' ' + this);
        }
        h hVarA = a(this.g.indexOf(ya));
        if (hVarA != null) {
            List<String> listC = hVarA.c(str);
            if (listC == null) {
                return;
            }
            for (String str2 : listC) {
                String strK = str2;
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    strK = fi.y.K(strK, entry.getKey(), entry.getValue(), false, 4, null);
                }
                u2.a.a(strK, true, this.j);
            }
            return;
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).a("Q0", "fireLandingPageTracker failed");
        }
    }

    public void a(String str) {
        wh.p.g(str, "log");
        E0 e0R = r();
        if (e0R != null) {
            e0R.a(str);
        }
    }

    @VisibleForTesting
    public final void a(Ya ya, int i) {
        wh.p.g(ya, "renderView");
        this.g.add(i, ya);
        this.z.add(Integer.valueOf(i));
    }

    @UiThread
    public void a(E0 e0) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "handleAdScreenDismissed ", this));
        }
    }

    public void a(Ya ya, short s) {
        List listC;
        f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "Render view signaled ad failed, for index ");
            sbA.append(this.g.indexOf(ya));
            sbA.append(' ');
            sbA.append(this);
            ((g5) f5Var).b("Q0", sbA.toString());
        }
        if (ya == null || !wh.p.b(ya.getMarkupType(), "htmlUrl")) {
            return;
        }
        int iIndexOf = this.g.indexOf(ya);
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).b("Q0", "fireLoadAdTokenUrlFailed : " + iIndexOf + ' ' + this);
        }
        h hVarA = a(iIndexOf);
        if (hVarA == null || (listC = hVarA.c("load_ad_token_url_failure")) == null) {
            return;
        }
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            u2.a.a((String) it.next(), true, this.j);
        }
    }

    public static final void a(Q0 q0, Ya ya, short s) {
        wh.p.g(q0, "this$0");
        wh.p.g(ya, "$renderView");
        q0.a(ya, s);
    }

    public void a(HashMap<Object, Object> map) {
        wh.p.g(map, "params");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAdInteraction ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).a("Q0", "Ad interaction. Params: " + map);
        }
        E0 e0R = r();
        if (e0R != null) {
            e0R.a(map);
        }
    }

    public void a(rc rcVar) {
        wh.p.g(rcVar, "telemetryOnAdImpression");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onImpressionFiredFromTemplate ", this));
        }
        rcVar.getClass();
        wh.p.g("imraid_impressionFired", "<set-?>");
        rcVar.e = "imraid_impressionFired";
        if (!this.o && t() != null) {
            f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var2).a("Q0", "onImpressionFiredFromTemplate");
            }
            Handler handler = this.l;
            if (handler != null) {
                handler.post(new z6.e2(this, rcVar));
                return;
            }
            return;
        }
        rcVar.b();
    }

    public static final void a(Q0 q0, rc rcVar) {
        wh.p.g(q0, "this$0");
        wh.p.g(rcVar, "$telemetryOnAdImpression");
        q0.D.a(rcVar);
    }

    public void a() {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onUserLeaveApplication ", this));
        }
        if (this.o || t() == null) {
            return;
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            wh.p.f("Q0", "TAG");
            ((g5) f5Var2).a("Q0", "User left application");
        }
        E0 e0R = r();
        if (e0R != null) {
            e0R.h();
        }
    }

    public final void a(short s) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdLoadDroppedAtSDK ", this));
        }
        HashMap map = new HashMap();
        map.put("errorCode", Short.valueOf(s));
        c(map);
        c("AdLoadDroppedAtSDK", map);
    }

    public final void a(int i, long j) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdGetSignalsFailed ", this));
        }
        this.r = false;
        HashMap map = new HashMap();
        map.put("adType", q());
        map.put("latency", Long.valueOf(System.currentTimeMillis() - j));
        map.put("networkType", E3.q());
        map.put("errorCode", Integer.valueOf(i));
        c("AdGetSignalsFailed", map);
    }

    public void a(String str, Map<String, Object> map) {
        wh.p.g(str, "eventType");
        wh.p.g(map, "kv");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onRenderViewRequestedAction ", this));
        }
        c(str, map);
    }

    /* JADX WARN: Code duplicated, block: B:136:0x03a8 */
    /* JADX WARN: Code duplicated, block: B:162:0x0414 */
    /* JADX WARN: Code duplicated, block: B:75:0x021c */
    public final void a(h hVar) {
        boolean z;
        Exception e;
        f5 f5Var;
        String str;
        String str2;
        HashMap mapA;
        String strA;
        VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithoutParameters;
        Exception e2;
        String str3;
        String str4;
        HashMap mapA2;
        String strA2;
        VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithoutParameters2;
        AdConfig.ViewabilityConfig viewability;
        hVar = hVar;
        wh.p.g(hVar, "ad");
        f5 f5Var2 = this.j;
        String str5 = "TAG";
        String str6 = "Q0";
        if (f5Var2 != null) {
            ((g5) f5Var2).c("Q0", C0.a("Q0", "TAG", "initOmidForAd ", this));
        }
        Context contextT = t();
        AdConfig adConfig = this.b;
        AdConfig.OmidConfig omidConfig = (adConfig == null || (viewability = adConfig.getViewability()) == null) ? null : viewability.getOmidConfig();
        if (omidConfig == null || omidConfig.isOmidEnabled()) {
            G9.a.getClass();
            if (Omid.isActive()) {
                boolean z2 = hVar instanceof w8;
                Set setD = d(0);
                if (setD != null) {
                    Iterator it = setD.iterator();
                    while (it.hasNext()) {
                        Hc hc = (Hc) it.next();
                        if (3 == hc.a) {
                            Iterator it2 = it;
                            if ("video" == hc.b.get("creativeType") && z2) {
                                w8 w8Var = (w8) hVar;
                                f5 f5Var3 = this.j;
                                if (f5Var3 != null) {
                                    ((g5) f5Var3).b(str6, C0.a(str6, str5, "initOmidForNativeVideoAd ", this));
                                }
                                try {
                                    f5 f5Var4 = this.j;
                                    if (f5Var4 != null) {
                                        wh.p.f(str6, str5);
                                        ((g5) f5Var4).a(str6, "Processing OMID meta data to bootstrap impression tracking for this ad response");
                                    }
                                    String str7 = w8Var.a;
                                    String str8 = w8Var.b;
                                    z = z2;
                                    try {
                                        String str9 = w8Var.c;
                                        str = str5;
                                        try {
                                            ArrayList arrayList = w8Var.d;
                                            ArrayList arrayList2 = w8Var.e;
                                            str2 = str6;
                                            try {
                                                AdConfig adConfig2 = this.b;
                                                wh.p.d(adConfig2);
                                                jd jdVar = new jd(str7, str8, str9, arrayList, arrayList2, adConfig2.getVastVideo());
                                                byte bJ = J();
                                                String strL = L();
                                                wh.p.d(strL);
                                                JSONObject jSONObject = new JSONObject(strL);
                                                AdConfig adConfig3 = this.b;
                                                wh.p.d(adConfig3);
                                                x0 x0Var = this.u;
                                                if (x0Var == null) {
                                                    mapA2 = null;
                                                } else {
                                                    boolean z3 = p9.a;
                                                    mapA2 = p9.a(x0Var.h());
                                                }
                                                f5 f5Var5 = this.j;
                                                wh.p.g(jSONObject, "pubContent");
                                                wh.p.g(adConfig3, "adConfig");
                                                P7 p7 = new P7(bJ, jSONObject, null, false, adConfig3, mapA2, jdVar, f5Var5);
                                                Object obj = p7.n("VIDEO").get(0);
                                                wh.p.e(obj, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset");
                                                C8 c8 = (C8) obj;
                                                if (contextT != null) {
                                                    ArrayList arrayList3 = new ArrayList();
                                                    for (u8 u8Var : ((D7) c8).s) {
                                                        if (wh.p.b("OMID_VIEWABILITY", u8Var.b) && (u8Var instanceof A9)) {
                                                            Map map = (Map) hc.a("macros", Map.class);
                                                            String strA3 = F0.a(((A9) u8Var).g, map);
                                                            String str10 = ((A9) u8Var).h;
                                                            String strA4 = F0.a(u8Var.d, map);
                                                            if (y2.a(strA3) && y2.a(str10)) {
                                                                verificationScriptResourceCreateVerificationScriptResourceWithoutParameters2 = VerificationScriptResource.createVerificationScriptResourceWithParameters(str10, new URL(strA4), strA3);
                                                                wh.p.d(verificationScriptResourceCreateVerificationScriptResourceWithoutParameters2);
                                                            } else {
                                                                verificationScriptResourceCreateVerificationScriptResourceWithoutParameters2 = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(new URL(strA4));
                                                                wh.p.d(verificationScriptResourceCreateVerificationScriptResourceWithoutParameters2);
                                                            }
                                                            arrayList3.add(verificationScriptResourceCreateVerificationScriptResourceWithoutParameters2);
                                                        }
                                                    }
                                                    if (arrayList3.size() != 0) {
                                                        D7 d7A = a(p7);
                                                        if (d7A != null) {
                                                            hc.b.put("videoSkippable", Boolean.TRUE);
                                                            hc.b.put("videoSkipOffset", Integer.valueOf(d7A.n));
                                                        } else {
                                                            hc.b.put("videoSkippable", Boolean.FALSE);
                                                            hc.b.put("videoSkipOffset", 0);
                                                        }
                                                        HashMap map2 = hc.b;
                                                        Object obj2 = ((D7) c8).t.get("shouldAutoPlay");
                                                        wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Any");
                                                        map2.put("videoAutoPlay", obj2);
                                                        HashMap map3 = hc.b;
                                                        String strE = this.t.e();
                                                        String str11 = (String) hc.b.get("creativeType");
                                                        wh.p.g(arrayList3, "verificationScriptResources");
                                                        H9 h9 = G9.a;
                                                        h9.getClass();
                                                        wh.p.g(arrayList3, "verificationScriptResources");
                                                        Context contextD = Kb.d();
                                                        if (contextD == null) {
                                                            strA2 = ";(function(omidGlobal) {\n  'use strict';var n;function aa(a){var b=0;return function(){return b<a.length?{done:!1,value:a[b++]}:{done:!0}}}function p(a){var b='undefined'!=typeof Symbol&&Symbol.iterator&&a[Symbol.iterator];return b?b.call(a):{next:aa(a)}}function q(a){if(!(a instanceof Array)){a=p(a);for(var b,c=[];!(b=a.next()).done;)c.push(b.value);a=c}return a}var ba='function'==typeof Object.create?Object.create:function(a){function b(){}b.prototype=a;return new b},ca;\nif('function'==typeof Object.setPrototypeOf)ca=Object.setPrototypeOf;else{var da;a:{var ea={S:!0},fa={};try{fa.__proto__=ea;da=fa.S;break a}catch(a){}da=!1}ca=da?function(a,b){a.__proto__=b;if(a.__proto__!==b)throw new TypeError(a+' is not extensible');return a}:null}var ha=ca;\nfunction r(a,b){a.prototype=ba(b.prototype);a.prototype.constructor=a;if(ha)ha(a,b);else for(var c in b)if('prototype'!=c)if(Object.defineProperties){var d=Object.getOwnPropertyDescriptor(b,c);d&&Object.defineProperty(a,c,d)}else a[c]=b[c]}function ia(a){a=['object'==typeof window&&window,'object'==typeof self&&self,'object'==typeof global&&global,a];for(var b=0;b<a.length;++b){var c=a[b];if(c&&c.Math==Math)return c}return globalThis}\nvar t=ia(this),v='function'==typeof Object.defineProperties?Object.defineProperty:function(a,b,c){a!=Array.prototype&&a!=Object.prototype&&(a[b]=c.value)};function x(a,b){if(b){var c=t;a=a.split('.');for(var d=0;d<a.length-1;d++){var e=a[d];e in c||(c[e]={});c=c[e]}a=a[a.length-1];d=c[a];b=b(d);b!=d&&null!=b&&v(c,a,{configurable:!0,writable:!0,value:b})}}x('globalThis',function(a){return a||t});function y(a,b){return Object.prototype.hasOwnProperty.call(a,b)}\nvar ja='function'==typeof Object.assign?Object.assign:function(a,b){for(var c=1;c<arguments.length;c++){var d=arguments[c];if(d)for(var e in d)y(d,e)&&(a[e]=d[e])}return a};x('Object.assign',function(a){return a||ja});function ka(){ka=function(){};t.Symbol||(t.Symbol=la)}function ma(a,b){this.a=a;v(this,'description',{configurable:!0,writable:!0,value:b})}ma.prototype.toString=function(){return this.a};\nvar la=function(){function a(c){if(this instanceof a)throw new TypeError('Symbol is not a constructor');return new ma('jscomp_symbol_'+(c||'')+'_'+b++,c)}var b=0;return a}();function z(){ka();var a=t.Symbol.iterator;a||(a=t.Symbol.iterator=t.Symbol('Symbol.iterator'));'function'!=typeof Array.prototype[a]&&v(Array.prototype,a,{configurable:!0,writable:!0,value:function(){return na(aa(this))}});z=function(){}}function na(a){z();a={next:a};a[t.Symbol.iterator]=function(){return this};return a}\nx('WeakMap',function(a){function b(h){this.a=(g+=Math.random()+1).toString();if(h){h=p(h);for(var k;!(k=h.next()).done;)k=k.value,this.set(k[0],k[1])}}function c(){}function d(h){var k=typeof h;return'object'===k&&null!==h||'function'===k}function e(h){if(!y(h,l)){var k=new c;v(h,l,{value:k})}}function f(h){var k=Object[h];k&&(Object[h]=function(m){if(m instanceof c)return m;e(m);return k(m)})}if(function(){if(!a||!Object.seal)return!1;try{var h=Object.seal({}),k=Object.seal({}),m=new a([[h,2],[k,\n3]]);if(2!=m.get(h)||3!=m.get(k))return!1;m.delete(h);m.set(k,4);return!m.has(h)&&4==m.get(k)}catch(u){return!1}}())return a;var l='$jscomp_hidden_'+Math.random();f('freeze');f('preventExtensions');f('seal');var g=0;b.prototype.set=function(h,k){if(!d(h))throw Error('Invalid WeakMap key');e(h);if(!y(h,l))throw Error('WeakMap key fail: '+h);h[l][this.a]=k;return this};b.prototype.get=function(h){return d(h)&&y(h,l)?h[l][this.a]:void 0};b.prototype.has=function(h){return d(h)&&y(h,l)&&y(h[l],this.a)};\nb.prototype.delete=function(h){return d(h)&&y(h,l)&&y(h[l],this.a)?delete h[l][this.a]:!1};return b});\nx('Map',function(a){function b(){var g={};return g.A=g.next=g.head=g}function c(g,h){var k=g.a;return na(function(){if(k){for(;k.head!=g.a;)k=k.A;for(;k.next!=k.head;)return k=k.next,{done:!1,value:h(k)};k=null}return{done:!0,value:void 0}})}function d(g,h){var k=h&&typeof h;'object'==k||'function'==k?f.has(h)?k=f.get(h):(k=''+ ++l,f.set(h,k)):k='p_'+h;var m=g.b[k];if(m&&y(g.b,k))for(g=0;g<m.length;g++){var u=m[g];if(h!==h&&u.key!==u.key||h===u.key)return{id:k,list:m,index:g,s:u}}return{id:k,list:m,\nindex:-1,s:void 0}}function e(g){this.b={};this.a=b();this.size=0;if(g){g=p(g);for(var h;!(h=g.next()).done;)h=h.value,this.set(h[0],h[1])}}if(function(){if(!a||'function'!=typeof a||!a.prototype.entries||'function'!=typeof Object.seal)return!1;try{var g=Object.seal({x:4}),h=new a(p([[g,'s']]));if('s'!=h.get(g)||1!=h.size||h.get({x:4})||h.set({x:4},'t')!=h||2!=h.size)return!1;var k=h.entries(),m=k.next();if(m.done||m.value[0]!=g||'s'!=m.value[1])return!1;m=k.next();return m.done||4!=m.value[0].x||\n't'!=m.value[1]||!k.next().done?!1:!0}catch(u){return!1}}())return a;z();var f=new WeakMap;e.prototype.set=function(g,h){g=0===g?0:g;var k=d(this,g);k.list||(k.list=this.b[k.id]=[]);k.s?k.s.value=h:(k.s={next:this.a,A:this.a.A,head:this.a,key:g,value:h},k.list.push(k.s),this.a.A.next=k.s,this.a.A=k.s,this.size++);return this};e.prototype.delete=function(g){g=d(this,g);return g.s&&g.list?(g.list.splice(g.index,1),g.list.length||delete this.b[g.id],g.s.A.next=g.s.next,g.s.next.A=g.s.A,g.s.head=null,\nthis.size--,!0):!1};e.prototype.clear=function(){this.b={};this.a=this.a.A=b();this.size=0};e.prototype.has=function(g){return!!d(this,g).s};e.prototype.get=function(g){return(g=d(this,g).s)&&g.value};e.prototype.entries=function(){return c(this,function(g){return[g.key,g.value]})};e.prototype.keys=function(){return c(this,function(g){return g.key})};e.prototype.values=function(){return c(this,function(g){return g.value})};e.prototype.forEach=function(g,h){for(var k=this.entries(),m;!(m=k.next()).done;)m=\nm.value,g.call(h,m[1],m[0],this)};e.prototype[Symbol.iterator]=e.prototype.entries;var l=0;return e});x('Object.values',function(a){return a?a:function(b){var c=[],d;for(d in b)y(b,d)&&c.push(b[d]);return c}});\nx('Set',function(a){function b(c){this.a=new Map;if(c){c=p(c);for(var d;!(d=c.next()).done;)this.add(d.value)}this.size=this.a.size}if(function(){if(!a||'function'!=typeof a||!a.prototype.entries||'function'!=typeof Object.seal)return!1;try{var c=Object.seal({x:4}),d=new a(p([c]));if(!d.has(c)||1!=d.size||d.add(c)!=d||1!=d.size||d.add({x:4})!=d||2!=d.size)return!1;var e=d.entries(),f=e.next();if(f.done||f.value[0]!=c||f.value[1]!=c)return!1;f=e.next();return f.done||f.value[0]==c||4!=f.value[0].x||\nf.value[1]!=f.value[0]?!1:e.next().done}catch(l){return!1}}())return a;z();b.prototype.add=function(c){c=0===c?0:c;this.a.set(c,c);this.size=this.a.size;return this};b.prototype.delete=function(c){c=this.a.delete(c);this.size=this.a.size;return c};b.prototype.clear=function(){this.a.clear();this.size=0};b.prototype.has=function(c){return this.a.has(c)};b.prototype.entries=function(){return this.a.entries()};b.prototype.values=function(){return this.a.values()};b.prototype.keys=b.prototype.values;\nb.prototype[Symbol.iterator]=b.prototype.values;b.prototype.forEach=function(c,d){var e=this;this.a.forEach(function(f){return c.call(d,f,f,e)})};return b});x('Object.is',function(a){return a?a:function(b,c){return b===c?0!==b||1/b===1/c:b!==b&&c!==c}});x('Array.prototype.includes',function(a){return a?a:function(b,c){var d=this;d instanceof String&&(d=String(d));var e=d.length;c=c||0;for(0>c&&(c=Math.max(c+e,0));c<e;c++){var f=d[c];if(f===b||Object.is(f,b))return!0}return!1}});\nx('Object.entries',function(a){return a?a:function(b){var c=[],d;for(d in b)y(b,d)&&c.push([d,b[d]]);return c}});\nvar A={qa:'loaded',xa:'start',ka:'firstQuartile',sa:'midpoint',ya:'thirdQuartile',ia:'complete',ta:'pause',va:'resume',ha:'bufferStart',ga:'bufferFinish',wa:'skipped',Aa:'volumeChange',ua:'playerStateChange',da:'adUserInteraction'},oa={na:'generic',za:'video',ra:'media'},pa={R:'native',oa:'html',P:'javascript'},qa={R:'native',P:'javascript',NONE:'none'},sa={ma:'full',ja:'domain',pa:'limited'},ta={fa:'backgrounded',la:'foregrounded'},ua={ea:'app',Ba:'web'};function B(a,b){this.x=null!=a.x?a.x:a.left;this.y=null!=a.y?a.y:a.top;this.width=a.width;this.height=a.height;this.endX=this.x+this.width;this.endY=this.y+this.height;this.adSessionId=a.adSessionId||void 0;this.isFriendlyObstructionFor=a.isFriendlyObstructionFor||[];this.b=a.friendlyObstructionClass||void 0;this.c=a.friendlyObstructionPurpose||void 0;this.f=a.friendlyObstructionReason||void 0;this.clipsToBounds=void 0!==a.clipsToBounds?!0===a.clipsToBounds:!0;this.g=void 0!==a.hasWindowFocus?!0===\na.hasWindowFocus:!0;this.notVisibleReason=a.notVisibleReason||void 0;this.childViews=a.childViews||[];this.isCreative=a.isCreative||!1;this.a=b}function va(a){var b={};return b.width=a.width,b.height=a.height,b}function C(a){var b={};return Object.assign({},va(a),(b.x=a.x,b.y=a.y,b))}function wa(a){var b=C(a),c={};return Object.assign({},b,(c.endX=a.endX,c.endY=a.endY,c))}function xa(a,b,c){a.x+=b;a.y+=c;a.endX+=b;a.endY+=c}\nB.prototype.J=function(a){if(null==a)return!1;a=C(a);var b=a.y,c=a.width,d=a.height;return this.x===a.x&&this.y===b&&this.width===c&&this.height===d};function ya(a){return a.width*a.height}function za(a){return 0===a.width||0===a.height};function Aa(a,b){var c=0;if(0<b.length){var d=Ba(a,b);a=d.ba;d=d.ca;for(var e=0;e<a.length-1;e++)for(var f=(a[e]+(a[e]+1))/2,l=a[e+1]-a[e],g=0;g<d.length-1;g++){for(var h=(d[g]+(d[g]+1))/2,k=d[g+1]-d[g],m=!1,u=0;u<b.length;u++){var w=C(b[u]);if(w.x<f&&w.x+w.width>f&&w.y<h&&w.y+w.height>h){m=!0;break}}m&&(c+=Math.round(l)*Math.round(k))}}return c}\nfunction Ba(a,b){a=C(a);for(var c=[],d=[],e=0;e<b.length;e++){var f=C(b[e]);f=Ca(a,f);Da(c,f.x);Da(c,f.endX);Da(d,f.y);Da(d,f.endY)}c=c.sort(function(l,g){return l-g});d=d.sort(function(l,g){return l-g});return{ba:c,ca:d}}function Ca(a,b){return{x:Math.max(a.x,b.x),y:Math.max(a.y,b.y),endX:Math.min(a.x+a.width,b.x+b.width),endY:Math.min(a.y+a.height,b.y+b.height)}}function Da(a,b){-1===a.indexOf(b)&&a.push(b)};function Ea(){this.b=this.a=this.v=this.l=this.g=this.j=void 0;this.m=0;this.h=[];this.o=[];this.u=0;this.i=[];this.c=[];this.f=[]}Ea.prototype.J=function(a){return null==a?!1:JSON.stringify(Fa(this))===JSON.stringify(Fa(a))};\nfunction Fa(a){var b=[],c=[],d={viewport:a.j,adView:{percentageInView:a.m,pixelsInView:a.u,reasons:a.f},declaredFriendlyObstructions:a.h.length};if(void 0!==a.a){d.adView.geometry=C(a.a);d.adView.geometry.pixels=ya(a.a);d.adView.onScreenGeometry=C(a.b);d.adView.onScreenGeometry.pixels=Math.max(0,ya(a.b)-Aa(a.b,a.c));for(var e=0;e<a.c.length;e++)b.push(C(a.c[e]));for(e=0;e<a.o.length;e++){var f=a.o[e],l=f,g={};l.b&&(g.obstructionClass=l.b);l.c&&(g.obstructionPurpose=l.c);l.f&&(g.obstructionReason=\nl.f);f=Ca(a.a,f);c.push(Object.assign({},{x:f.x,y:f.y,width:f.endX-f.x,height:f.endY-f.y},g))}d.adView.onScreenGeometry.obstructions=b;d.adView.onScreenGeometry.friendlyObstructions=c;void 0!==a.l&&void 0!==a.v&&(d.adView.containerGeometry=C(a.l),d.adView.onScreenContainerGeometry=C(a.v),d.adView.measuringElement=!0)}return d}function Ga(a,b){b=va(b);a.j={};a.j.width=b.width;a.j.height=b.height;a.g={};a.g.x=0;a.g.y=0;a.g.width=b.width;a.g.height=b.height;a.g.endX=b.width;a.g.endY=b.height}\nfunction Ha(){return{x:0,y:0,endX:0,endY:0,width:0,height:0}}function Ia(a,b){var c={};c.x=Math.max(a.x,b.x);c.y=Math.max(a.y,b.y);c.endX=Math.min(a.endX,b.endX);c.endY=Math.min(a.endY,b.endY);c.width=Math.max(0,c.endX-c.x);c.height=Math.max(0,c.endY-c.y);return c}function Ja(a,b){return.01<b.width-a.width||.01<b.height-a.height}function Ka(a){if(-1!==a.f.indexOf('backgrounded'))a.m=0,a.u=0;else{var b=ya(a.a);if(0!==b){var c=Math.max(0,ya(a.b)-Aa(a.b,a.c));a.m=Math.round(c/b*100);a.u=c}}}\nfunction La(a,b){if(za(b)||!a.b)b=!1;else{var c=wa(a.b),d=c.y,e=c.endX;a=c.endY;var f=b.endX;c=c.x;(f=f<c||.01>Math.abs(f-c))||(f=b.x,f=f>e||.01>Math.abs(f-e));(e=f)||(e=b.endY,e=e<d||.01>Math.abs(e-d));(d=e)||(b=b.y,d=b>a||.01>Math.abs(b-a));b=!d}return b}function D(a,b){for(var c=!1,d=0;d<a.f.length;d++)a.f[d]===b&&(c=!0);c||a.f.push(b)};function Ma(a,b,c,d,e){var f=new Ea;b=new B(b,!1);Ga(f,b);Na(a,b,f,d);if(!e)return f.f=['unmeasurable'],f.j=void 0,f.m=0,f.c=[],f.a&&(a=f.a,c={},a=new B((c.x=0,c.y=0,c.width=a.width,c.height=a.height,c),a.a),f.a=a),f.b=Ha(),f;if('backgrounded'===c)D(f,'backgrounded');else if(void 0!==f.a){for(a=0;a<f.h.length;a++)La(f,f.h[a])&&f.o.push(f.h[a]);for(a=0;a<f.i.length;a++){if(c=La(f,f.i[a])){a:{c=f.i[a];for(d=0;d<f.c.length;d++)if(f.c[d].J(c)){c=!0;break a}c=!1}c=!c}c&&(D(f,'obstructed'),f.c.push(f.i[a]))}Ka(f)}else D(f,\n'notFound');return f}\nfunction Na(a,b,c,d){var e=b.isCreative?!0:b.adSessionId===d;if(e){c.a=b;var f=wa(c.a);a=Ia(c.g,f);var l=c.a;'notAttached'===l.notVisibleReason||'noWindowFocus'===l.notVisibleReason||'noAdView'===l.notVisibleReason?(D(c,'notFound'),c.b=new B(Ha(),!1)):(l=c.a,'viewInvisible'===l.notVisibleReason||'viewGone'===l.notVisibleReason||'viewNotVisible'===l.notVisibleReason||'viewAlphaZero'===l.notVisibleReason||'viewHidden'===l.notVisibleReason||void 0!==c.a.notVisibleReason||za(c.a)?(D(c,'hidden'),c.b=new B(Ha(),\n!1)):(c.a.g||(D(c,'backgrounded'),D(c,'noWindowFocus')),Ja(a,f)&&D(c,'clipped'),c.b=new B(a,!1)))}else if(f=!0,b.a&&(f=-1!==b.isFriendlyObstructionFor.indexOf(d)?!1:!1===b.clipsToBounds),f){l=b.childViews;for(var g=0;g<l.length;g++)f=void 0!==c.a,Na(a,new B(l[g],f),c,d)}e||void 0===c.a||(b.a?-1!==b.isFriendlyObstructionFor.indexOf(d)?c.h.push(b):c.i.push(b):(e=wa(b),d=wa(c.b),C(c.b),!za(c.b)&&b.clipsToBounds&&(b=Ia(d,e),Ja(b,d)&&(D(c,'clipped'),c.b=new B(b,!1)))))};function Oa(a,b){this.y=this.x=0;this.width=a;this.height=b};function Pa(){return{apiVersion:'1.0',accessMode:'limited',environment:'app',omidJsInfo:{omidImplementer:'omsdk',serviceVersion:'1.3.37-iab3566'}}}function Qa(){this.adSessionId=null;this.c=Pa();this.o=null;this.m='foregrounded';this.l=this.i='none';this.j=this.g=this.f=this.h=this.a=this.b=this.B=this.u=null;this.C=!0;this.v=new Map}var G;function H(){G||(G=new Qa);return G};var I=function(){if('undefined'!==typeof omidGlobal&&omidGlobal)return omidGlobal;if('undefined'!==typeof global&&global)return global;if('undefined'!==typeof window&&window)return window;if('undefined'!==typeof globalThis&&globalThis)return globalThis;var a=Function('return this')();if(a)return a;throw Error('Could not determine global object context.');}();function Ra(a,b){this.a=a;this.b=b}t.Object.defineProperties(Ra.prototype,{event:{configurable:!0,enumerable:!0,get:function(){return this.a}},origin:{configurable:!0,enumerable:!0,get:function(){return this.b}}});function J(a){for(var b=[],c=0;c<arguments.length;++c)b[c]=arguments[c];Sa(function(){throw new (Function.prototype.bind.apply(Error,[null,'Could not complete the test successfully - '].concat(q(b))));},function(){return console.error.apply(console,q(b))})}function Ta(a){for(var b=[],c=0;c<arguments.length;++c)b[c]=arguments[c];Sa(function(){},function(){return console.error.apply(console,q(b))})}\nfunction Sa(a,b){'undefined'!==typeof jasmine&&jasmine?a():'undefined'!==typeof console&&console&&console.error&&b()};function Ua(){this.f=[];this.b=[];this.c=[];this.g=[];this.i={};this.a=H()}function Va(a){a.f=[];a.b=[];a.c=[];a.g=[];a.i={};G.adSessionId=null;G.c=Pa();G.o=null;G.G=void 0;G.K=void 0;G.H=null;G.I=null;G.D=null;G.m='foregrounded';G.i='none';G.l='none';G.u=null;G.B=null;G.b=null;G.a=null;G.h=null;G.f=null;G.g=null;G.j=null;G.C=!0;G.v=new Map}\nfunction Wa(a,b){void 0!==a.a&&a.a.adSessionId&&!1!==Xa(a,b)&&a.c.filter(function(c){return c.type===b.event.type}).forEach(function(c){return a.h(c.F,b.event)})}function Ya(a,b){a.f.push(b);Wa(a,b)}function Za(a,b,c){void 0!==a.a&&a.a.adSessionId&&a.f.filter(function(d){return d.event.type===b&&Xa(a,d)}).map(function(d){return d.event}).forEach(c)}\nfunction Xa(a,b){var c=b.event.type,d=-1!==Object.values(A).indexOf(c)&&'volumeChange'!==c;return'impression'===c||'loaded'===c&&a.a.a?b.origin===H().l:d?b.origin===H().i:!0}function $a(a,b,c){'media'===b||'video'===b?ab(a,c):(a.c.push({type:b,F:c}),Za(a,b,c))}function ab(a,b){Object.keys(A).forEach(function(c){c=A[c];a.c.push({type:c,F:b});Za(a,c,b)})}function bb(a,b,c,d){var e={O:c,L:d,F:b};a.g.push(e);a.b.forEach(function(f){var l=cb(f);'sessionStart'===f.event.type&&db(a,l,e);a.h(b,l)})}\nfunction eb(a,b,c){var d=K(a,'sessionError','native',{errorType:b,message:c});a.b.push(d);a.g.forEach(function(e){a.h(e.F,d.event)})}function fb(a,b){a.i=Object.assign(a.i,b);b=a.a.c;if(void 0!==b){b=Object.assign({},gb(a,hb(a,{context:b}),!0),{supportsLoadedEvent:!!a.a.a||'video'==a.a.b});Object.assign(b,{pageUrl:null,contentUrl:a.a.o});var c=K(a,'sessionStart','native',b);a.b.push(c);a.g.forEach(function(d){var e=d.F,f=cb(c);db(a,f,d);a.h(e,f)},a);ib(a)}}\nfunction db(a,b,c){c.O&&(b.data.verificationParameters=a.i[c.O]);c.L&&(c=a.a.v.get(c.L))&&(b.data.verificationParameters=c.verificationParameters,b.data.context.accessMode=c.accessMode,'full'===c.accessMode&&(a.a.g&&(b.data.context.videoElement=a.a.g),a.a.f&&(b.data.context.slotElement=a.a.f)))}function jb(a){var b=a.g,c=K(a,'sessionFinish','native');a.b.push(c);var d=a.a.c;d&&'native'==d.adSessionType||Va(a);b.forEach(function(e){return a.h(e.F,c.event)})}\nUa.prototype.h=function(a,b){for(var c=[],d=1;d<arguments.length;++d)c[d-1]=arguments[d];try{a.apply(null,q(c))}catch(e){Ta(e)}};function kb(a,b){var c=(c=H().D)?Fa(c):void 0;c=gb(a,hb(a,c));Ya(a,K(a,'impression',b,c))}function lb(a,b,c){if(a.a.a||'display'!=a.a.b)b=K(a,'loaded',b,gb(a,hb(a,void 0===c?null:c))),Ya(a,b)}\nfunction mb(a,b,c,d){'start'!==b&&'volumeChange'!==b||null!=(d&&d.deviceVolume)||(d.deviceVolume=a.a.u);if(d&&('start'===b||'volumeChange'===b)){var e=d.videoPlayerVolume,f=d.mediaPlayerVolume;null!=e?(Object.assign(d,{mediaPlayerVolume:e}),a.a.B=e):null!=f&&(Object.assign(d,{videoPlayerVolume:f}),a.a.B=f)}Ya(a,K(a,b,c,d))}\nfunction ib(a){var b=a.f.filter(function(f){return Object.values(A).includes(f.event.type)&&'video'==a.a.b&&f.origin===a.a.i||'loaded'==f.event.type&&'display'==a.a.b&&f.origin===a.a.l?!0:!1}).map(function(f){return f.event}),c=a.a.adSessionId||'',d={};b=p(b);for(var e=b.next();!e.done;d={w:d.w},e=b.next()){d.w=e.value;d.w.adSessionId||(d.w.adSessionId=c);if('loaded'==d.w.type){if(!a.a.a&&'display'==a.a.b)continue;d.w.data=gb(a,hb(a,d.w.data))}a.c.filter(function(f){return function(l){return l.type===\nf.w.type}}(d)).forEach(function(f){return function(l){return l.F(f.w)}}(d))}}function nb(a,b,c){a:{c=new Set(c);a=p(a.f.concat(a.b));for(var d=a.next();!d.done;d=a.next())if(d=d.value,c.has(d.event.type)&&d.origin!=b){b=!0;break a}b=!1}return b?(J('Event owner cannot be registered after its events have already been published.'),!1):!0}function ob(a,b){nb(a,b,Object.values(A))&&L(a,b)&&(a.a.i=b)}function pb(a,b){nb(a,b,['impression'])&&qb(a,b)&&(a.a.l=b)}\nfunction qb(a,b){var c=a.a.l;return'none'!=c&&c!=b?(J('Impression event is owned by '+(a.a.l+', not ')+(b+'.')),!1):!0}function L(a,b){var c=a.a.i;return'none'!=c&&c!=b?(J('Media events are owned by '+(a.a.i+', not '+b+'.')),!1):!0}function gb(a,b,c){c=void 0===c?!1:c;b=Object.assign({},b);a.a.b&&Object.assign(b,{mediaType:a.a.b});a.a.a&&(c||'definedByJavaScript'!==a.a.a)&&Object.assign(b,{creativeType:a.a.a});return b}function hb(a,b){return a.a.h?Object.assign({},b,{impressionType:a.a.h}):b}\nfunction K(a,b,c,d){return new Ra({adSessionId:a.a.adSessionId||'',timestamp:(new Date).getTime(),type:b,data:d},c)}function cb(a){a=a.event;return{adSessionId:a.adSessionId,timestamp:a.timestamp,type:a.type,data:a.data}};function rb(a,b,c){'container'===b&&void 0!==a.a.G&&void 0!==a.a&&null!=a.a.adSessionId&&(a.a.H=Ma(a.c,a.a.G,a.a.m,a.a.adSessionId,!0));b=a.a;var d=b.H,e=b.I;if(d)if(e){b=new Ea;var f=d.j,l=d.a,g=d.b,h=e.a,k=e.b;f&&l&&g&&h&&k&&(Ga(b,f),b.l=new B(l,!1),b.v=new B(g,!1),b.i=Object.assign([],d.i),b.c=Object.assign([],d.c),b.h=Object.assign([],d.h),b.o=Object.assign([],d.o),b.f=Object.assign([],e.f,d.f),d=b.l.x,e=b.l.y,h=new B(h,!1),k=new B(k,!1),xa(h,d,e),xa(k,d,e),b.a=h,b.b=Ia(k,g),Ka(b))}else b=d;else b=\nnull;g=a.a.D;if(b&&!b.J(g)||c)g=Fa(b),c&&(g.adView.reasons=g.adView.reasons||[c]),c=a.b,'audio'!=c.a.a&&Ya(c,K(c,'geometryChange','native',g)),a.a.D=b};function M(a){return'object'===typeof a}function sb(a){return'number'===typeof a&&!isNaN(a)&&0<=a}function N(a){return'string'===typeof a}function O(a,b){return N(a)&&-1!==Object.values(b).indexOf(a)}function tb(a){return!(!a||!a.tagName||'iframe'!==a.tagName.toLowerCase())};function P(a,b,c){this.f=a;this.K=b;this.G=c;this.c=H();this.b=null;this.a=this.g=this.u=void 0;this.I=!0;this.B=void 0;Q(this)}function Q(a){if(!a.b){var b;a:{if((b=a.f.document)&&b.getElementsByClassName&&(b=b.getElementsByClassName('omid-element'))){if(1==b.length){b=b[0];break a}1<b.length&&a.I&&(eb(a.G,'generic',\"More than one element with 'omid-element' class name.\"),a.I=!1)}b=null}if(b&&b.tagName&&'video'===b.tagName.toLowerCase())a.c.g=b;else if(b&&b.tagName)a.c.f=b;else return;ub(a)}}\nfunction ub(a){a.c.g?(a.b=a.c.g,a.i()):a.c.f&&(a.b=a.c.f,tb(a.b)?a.c.j&&a.i():a.i())}function vb(a){a.a&&(tb(a.b)?a.c.j&&(a.D(),wb(a)):(a.D(),wb(a)))}P.prototype.m=function(){this.B&&(this.f.document.removeEventListener('visibilitychange',this.B),this.B=void 0)};P.prototype.i=function(){};function wb(a){a.u&&(a.c.I=a.u,rb(a.K,'creative'))}function xb(a){if(a.a&&a.c.j){var b=new B(a.c.j,!1);xa(b,a.a.x,a.a.y);b.clipsToBounds=!0;return b}};function yb(a,b,c){return zb(a,'setInterval')(b,c)}function Ab(a,b){zb(a,'clearInterval')(b)}function Bb(a,b){zb(a,'clearTimeout')(b)}function zb(a,b){return a.a&&a.a[b]?a.a[b]:Cb(a,b)}\nfunction Db(a,b,c,d){if(a.a.document&&a.a.document.body){var e=a.a.document.createElement('img');e.width=1;e.height=1;e.style.display='none';e.src=b;c&&e.addEventListener('load',function(){return c()});d&&e.addEventListener('error',function(){return d()});a.a.document.body.appendChild(e)}else Cb(a,'sendUrl')(b,c,d)}function Cb(a,b){if(a.a&&a.a.omidNative&&a.a.omidNative[b])return a.a.omidNative[b].bind(a.a.omidNative);throw Error('Native interface method \"'+b+'\" not found.');};function R(a,b,c,d,e){P.call(this,a,c,e);this.l=b;this.h=void 0;this.j=d}r(R,P);R.prototype.m=function(){void 0!==this.h&&(Ab(this.j,this.h),this.h=void 0);P.prototype.m.call(this)};R.prototype.i=function(){var a=this;P.prototype.i.call(this);null==this.b?this.h=void 0:void 0===this.h&&(this.h=yb(this.j,function(){return Eb(a)},200),Eb(this))};\nR.prototype.D=function(){if(this.g){var a=xb(this);if(a){this.a.isCreative=!1;a.isCreative=!0;for(var b=!1,c=0;c<this.a.childViews.length;c++)if(this.a.childViews[c].isCreative){this.a.childViews[c]=a;b=!0;break}b||this.a.childViews.push(a)}else this.a.isCreative=!0;this.u=Ma(this.l,this.g,this.c.m,this.c.adSessionId,this.C())}};R.prototype.C=function(){return!0};\nfunction Eb(a){if(void 0!==a.h){b:{try{var b=a.f.top;var c=0<=b.innerHeight&&0<=b.innerWidth;break b}catch(d){}c=!1}c?(c=a.f.top,c=new B(new Oa(c.innerWidth,c.innerHeight),!1)):c=new B(new Oa(0,0),!1);b=a.b.getBoundingClientRect();if(null==b.x||isNaN(b.x))b.x=b.left;if(null==b.y||isNaN(b.y))b.y=b.top;b=new B(b,!1);c.J(a.g)&&b.J(a.a)||(a.a=b,a.a.clipsToBounds=!0,a.g=c,a.g.childViews.push(a.a),vb(a))}};function S(a,b,c,d){P.call(this,a,c,d);this.o=this.j=this.l=this.h=void 0;this.H=!1;this.v=void 0}r(S,P);S.prototype.m=function(){this.h&&this.h.disconnect();Fb(this);P.prototype.m.call(this)};S.prototype.i=function(){P.prototype.i.call(this);this.b&&(this.h||(this.h=Gb(this)),Hb(this),Ib(this.b)&&Jb(this))};\nS.prototype.D=function(){if(this.a&&this.v){var a=xb(this);if(a){var b=a;var c=this.v;var d=Math.max(a.x,c.x);var e=Math.max(a.y,c.y),f=Math.min(a.endX,c.endX);a=Math.min(a.endY,c.endY);f<=d||a<=e?d=null:(c={},d=new B((c.x=d,c.y=e,c.width=Math.abs(f-d),c.height=Math.abs(a-e),c),!1));d||(d=new B({x:0,y:0,width:0,height:0},!1))}else b=this.a,d=this.v;e=new Ea;this.g&&Ga(e,this.g);e.a=b;e.b=d;Ka(e);this.H?za(e.a)?D(e,'hidden'):100===e.m||D(e,'clipped'):D(e,'viewport');this.u=e}};S.prototype.C=function(){return!0};\nfunction Fb(a){a.l&&(a.l.disconnect(),a.l=void 0);a.j&&(a.j.disconnect(),a.j=void 0);a.o&&((0,a.f.removeEventListener)('resize',a.o),a.o=void 0)}function Hb(a){a.h&&a.b&&(a.h.unobserve(a.b),a.h.observe(a.b))}function Ib(a){a=a.getBoundingClientRect();return 0==a.width||0==a.height}\nfunction Gb(a){return new a.f.IntersectionObserver(function(b){try{if(b.length){for(var c,d=b[0],e=1;e<b.length;e++)b[e].time>d.time&&(d=b[e]);c=d;a.g=Kb(c.rootBounds);a.a=Kb(c.boundingClientRect);a.v=Kb(c.intersectionRect);a.H=!!c.isIntersecting;vb(a)}}catch(f){a.m(),eb(a.G,'generic','Problem handling IntersectionObserver callback: '+f.message)}},{root:null,rootMargin:'0px',threshold:[0,.1,.2,.3,.4,.5,.6,.7,.8,.9,1]})}\nfunction Jb(a){a.f.ResizeObserver?a.l||(a.l=Lb(a,function(){return Mb(a)}),a.l.observe(a.b)):(a.o||(a.o=function(){return Mb(a)},(0,a.f.addEventListener)('resize',a.o)),a.j||(a.j=new MutationObserver(function(){return Mb(a)}),a.j.observe(a.b,{childList:!1,attributes:!0,subtree:!1})))}function Mb(a){a.b&&!Ib(a.b)&&(Hb(a),Fb(a))}function Lb(a,b){return new a.f.ResizeObserver(b)}function Kb(a){if(a&&null!==a.x&&null!==a.y&&null!==a.width&&null!==a.height)return new B(a,!1)};function Nb(a){return a&&M(a)?Object.entries(a).reduce(function(b,c){var d=p(c);c=d.next().value;d=d.next().value;return b&&N(c)&&null!=d&&M(d)&&N(d.resourceUrl)},!0):!1};function T(a,b,c,d){this.b=a;this.method=b;this.version=c;this.a=d}function Pb(a){return!!a&&void 0!==a.omid_message_guid&&void 0!==a.omid_message_method&&void 0!==a.omid_message_version&&'string'===typeof a.omid_message_guid&&'string'===typeof a.omid_message_method&&'string'===typeof a.omid_message_version&&(void 0===a.omid_message_args||void 0!==a.omid_message_args)}function Qb(a){return new T(a.omid_message_guid,a.omid_message_method,a.omid_message_version,a.omid_message_args)}\nfunction Rb(a){var b={};b=(b.omid_message_guid=a.b,b.omid_message_method=a.method,b.omid_message_version=a.version,b);void 0!==a.a&&(b.omid_message_args=a.a);return b};function Sb(a){this.c=a};function U(a){this.c=a;this.handleExportedMessage=U.prototype.f.bind(this)}r(U,Sb);U.prototype.b=function(a,b){b=void 0===b?this.c:b;if(!b)throw Error('Message destination must be defined at construction time or when sending the message.');b.handleExportedMessage(Rb(a),this)};U.prototype.f=function(a,b){Pb(a)&&this.a&&this.a(Qb(a),b)};function Tb(a){return Ub(a,'SessionService.')}function Ub(a,b){return(a=a.match(new RegExp('^'+b+'(.*)')))&&a[1]};function Vb(a,b){this.c=b=void 0===b?I:b;var c=this;a.addEventListener('message',function(d){if('object'===typeof d.data){var e=d.data;Pb(e)&&d.source&&c.a&&c.a(Qb(e),d.source)}})}r(Vb,Sb);Vb.prototype.b=function(a,b){b=void 0===b?this.c:b;if(!b)throw Error('Message destination must be defined at construction time or when sending the message.');b.postMessage(Rb(a),'*')};function Wb(){return'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g,function(a){var b=16*Math.random()|0;return'y'===a?(b&3|8).toString(16):b.toString(16)})};function Xb(a){if(!a.a||!a.a.document)throw Error('OMID Service Script is not running within a window.');var b=a.b;a.b=[];b.forEach(function(c){try{var d=a.c.C?'limited':'full',e=O(c.accessMode,sa)?c.accessMode:null;var f=e?'full'==e&&'limited'==d?d:'domain'==e?'limited':e:d;c.accessMode=f;a:{var l=c.resourceUrl,g=a.a.location.origin;try{var h=new URL(l,g);break a}catch(V){}try{h=new URL(l);break a}catch(V){}h=null}if(d=h){var k=Wb(),m=a.a.document,u=m.createElement('iframe');u.id='omid-verification-script-frame-'+\nk;u.style.display='none';['full','limited'].includes(f)?u.srcdoc=\"<html><head>\\n<script type=\\\"text/javascript\\\">window['omidVerificationProperties'] = {\\n'serviceWindow': window.parent,\\n'injectionSource': 'app',\\n'injectionId': '\"+(k+'\\',\\n};\\x3c/script>\\n<script type=\"text/javascript\" src=\"')+d.href+'\">\\x3c/script>\\n</head><body></body></html>':'domain'==f&&(u.src=Yb(a,k,d).href);['domain','limited'].includes(f)&&(u.sandbox='allow-scripts');m.body.appendChild(u);var w=c.vendorKey,E=c.verificationParameters;\nw=void 0===w?'':w;E=void 0===E?'':E;w&&'string'===typeof w&&''!==w&&E&&'string'===typeof E&&''!==E&&(a.f.i[w]=E);a.c.v.set(k,c)}}catch(V){Ta('OMID verification script '+c.resourceUrl+' failed to load: '+V)}})}\nfunction Yb(a,b,c){var d='/.well-known/omid/omloader-v1.html#';(new Map([['verificationScriptUrl',c.href],['injectionId',b]])).forEach(function(e,f){d+=encodeURIComponent(f)+'='+encodeURIComponent(e)+'&'});b=null;try{b=new URL(d,a.a.parent.location.origin)}catch(e){throw Error('OMID Service Script cannot access the parent window.');}return b};function Zb(){var a=$b,b=ac,c=this;this.c=X;this.b=a;this.a=H();this.g=b;this.f=!1;this.registerSessionObserver(function(d){return bc(c,d)})}n=Zb.prototype;n.registerSessionObserver=function(a){bb(this.c,a)};n.setSlotElement=function(a){a&&a.tagName?(this.a.f=a,this.b&&ub(this.b)):J('setSlotElement called with a non-HTMLElement.  It will be ignored.')};n.setElementBounds=function(a){this.a.j=a;this.b&&ub(this.b);this.b&&vb(this.b)};n.error=function(a,b){eb(this.c,a,b)};\nn.registerAdEvents=function(){pb(this.c,'javascript')};n.registerMediaEvents=function(){ob(this.c,'javascript')};function Y(a,b,c){'impression'==b?qb(a.c,'javascript')&&(kb(a.c,'javascript'),a.b&&Q(a.b)):('loaded'==b?(c=void 0===c?null:c,L(a.c,'javascript')&&lb(a.c,'javascript',c)):L(a.c,'javascript')&&mb(a.c,b,'javascript',c),['loaded','start'].includes(b)&&a.b&&Q(a.b))}n.injectVerificationScriptResources=function(a){var b=this.g;b.b.push.apply(b.b,q(a));if(this.f)try{Xb(this.g)}catch(c){J(c.message)}};\nn.setCreativeType=function(a,b){b=void 0===b?null:b;if(!this.a.b||this.a.a)this.a.a=a,'video'==a||'audio'==a?this.a.b='video':'htmlDisplay'==a||'nativeDisplay'==a?this.a.b='display':'definedByJavaScript'==a&&b&&(this.a.b='none'==b?'display':'video')};n.setImpressionType=function(a){if(!this.a.b||this.a.a)this.a.h=a};\nfunction bc(a,b){if('sessionStart'===b.type){a.f=!0;try{Xb(a.g)}catch(c){J(c.message)}}'sessionFinish'===b.type&&(a.f=!1,(b=H().c)&&'native'==b.adSessionType||a.registerSessionObserver(function(c){return bc(a,c)}))}n.setClientInfo=function(a,b,c){var d=this.a.c||{};d.omidJsInfo=Object.assign({},d.omidJsInfo,{sessionClientVersion:a,partnerName:b,partnerVersion:c});this.a.c=d;return this.a.c.omidJsInfo.serviceVersion};function cc(a){return/\\d+\\.\\d+\\.\\d+(-.*)?/.test(a)}function dc(a){a=a.split('-')[0].split('.');for(var b=['1','0','3'],c=0;3>c;c++){var d=parseInt(a[c],10),e=parseInt(b[c],10);if(d>e)break;else if(d<e)return!1}return!0};function ec(a,b){return cc(a)&&dc(a)?b?b:[]:b&&'string'===typeof b?JSON.parse(b):[]};var fc=new function(){};function gc(){var a=hc;var b=void 0===b?omidGlobal:b;this.a=a;this.g=b;this.b=new U;this.g.omid=this.g.omid||{};this.g.omid.v1_SessionServiceCommunication=this.b;this.f=b&&b.addEventListener&&b.postMessage?new Vb(b):null;this.c=null;this.b.a=this.h.bind(this);this.f&&(this.f.a=this.i.bind(this))}gc.prototype.h=function(a,b){null!=Tb(a.method)&&ic(this,fc)&&jc(this,a,b,this.b)};gc.prototype.i=function(a,b){null!=Tb(a.method)&&ic(this,b)&&jc(this,a,b,this.f)};\nfunction ic(a,b){a.c||(a.c=b);return a.c!=b?(J('The source of session client messages cannot be changed from the source of the first message.'),!1):!0}\nfunction jc(a,b,c,d){function e(h){for(var k=[],m=0;m<arguments.length;++m)k[m]=arguments[m];k=new T(f,'response',g,cc(g)&&dc(g)?k:JSON.stringify(k));d.b(k,c)}var f=b.b,l=b.method,g=b.version;b=ec(g,b.a);try{kc(a,l,e,b)}catch(h){d.b(new T(f,'error',g,'\\n        name: '+h.name+'\\n        message: '+h.message+'\\n        filename: '+h.filename+'\\n        lineNumber: '+h.lineNumber+'\\n        columnNumber: '+h.columnNumber+'\\n        stack: '+h.stack+'\\n        toString(): '+h.toString()),c)}}\nfunction kc(a,b,c,d){if(null!=Tb(b))switch(Tb(b)){case 'registerAdEvents':a.a.registerAdEvents();break;case 'registerMediaEvents':a.a.registerMediaEvents();break;case 'registerSessionObserver':a.a.registerSessionObserver(c);break;case 'setSlotElement':c=p(d).next().value;a.a.setSlotElement(c);break;case 'setVideoElement':c=p(d).next().value;a=a.a;c&&c.tagName&&'video'===c.tagName.toLowerCase()?(a.a.g=c,a.b&&ub(a.b)):J('setVideoElement called with a non-HTMLVideoElement. It will be ignored.');break;\ncase 'setElementBounds':c=p(d).next().value;a.a.setElementBounds(c);break;case 'startSession':J('Session start from JS is not supported in mobile app.');break;case 'finishSession':J('Session finish from JS is not supported in mobile app.');break;case 'impressionOccurred':Y(a.a,'impression');break;case 'loaded':(c=p(d).next().value)?(b={skippable:c.isSkippable,autoPlay:c.isAutoPlay,position:c.position},c.isSkippable&&(b.skipOffset=c.skipOffset),Y(a.a,'loaded',b)):Y(a.a,'loaded');break;case 'start':b=\np(d);c=b.next().value;b=b.next().value;Y(a.a,'start',{duration:c,mediaPlayerVolume:b});break;case 'firstQuartile':Y(a.a,'firstQuartile');break;case 'midpoint':Y(a.a,'midpoint');break;case 'thirdQuartile':Y(a.a,'thirdQuartile');break;case 'complete':Y(a.a,'complete');break;case 'pause':Y(a.a,'pause');break;case 'resume':Y(a.a,'resume');break;case 'bufferStart':Y(a.a,'bufferStart');break;case 'bufferFinish':Y(a.a,'bufferFinish');break;case 'skipped':Y(a.a,'skipped');break;case 'volumeChange':c={mediaPlayerVolume:p(d).next().value};\nY(a.a,'volumeChange',c);break;case 'playerStateChange':c={state:p(d).next().value};Y(a.a,'playerStateChange',c);break;case 'adUserInteraction':c={interactionType:p(d).next().value};Y(a.a,'adUserInteraction',c);break;case 'setClientInfo':var e=p(d);b=e.next().value;d=e.next().value;e=e.next().value;a=a.a.setClientInfo(b,d,e);c(a);break;case 'injectVerificationScriptResources':c=p(d).next().value;a.a.injectVerificationScriptResources(c);break;case 'setCreativeType':c=p(d).next().value;a.a.setCreativeType(c);\nbreak;case 'setImpressionType':c=p(d).next().value;a.a.setImpressionType(c);break;case 'setContentUrl':c=p(d).next().value;a.a.a.o=c;break;case 'sessionError':b=p(d),c=b.next().value,b=b.next().value,a.a.error(c,b)}};function Z(){var a=X,b=lc,c=mc,d=$b;this.f=hc;this.a=a;this.c=b;this.h=c;this.g=d;this.b=H()}n=Z.prototype;\nn.T=function(a){if(!(!(a&&M(a)&&O(a.impressionOwner,qa))||'videoEventsOwner'in a&&null!=a.videoEventsOwner&&!O(a.videoEventsOwner,qa)||'mediaEventsOwner'in a&&null!=a.mediaEventsOwner&&!O(a.mediaEventsOwner,qa))){if(a.creativeType&&a.impressionType){var b=a.mediaEventsOwner;null==this.b.a&&this.f.setCreativeType(a.creativeType,b);null==this.b.h&&(this.b.h=a.impressionType);ob(this.a,b)}else b=a.videoEventsOwner,this.b.b=null==b||'none'===b?'display':'video',this.b.a=null,this.b.h=null,ob(this.a,b);\npb(this.a,a.impressionOwner);a&&null!=a.isolateVerificationScripts&&'boolean'===typeof a.isolateVerificationScripts&&(this.b.C=a.isolateVerificationScripts)}};\nn.W=function(a,b,c,d){var e;if(M(b)){if(e=O(b.environment,ua)&&O(b.adSessionType,pa))e=b.omidNativeInfo,e=M(e)?N(e.partnerName)&&N(e.partnerVersion):!1;e&&(e=b.app,e=M(e)?N(e.libraryVersion)&&N(e.appId):!1)}else e=!1;e&&(Nb(d)&&(this.b.v=new Map(Object.entries(d))),d=this.f,c=void 0===c?null:c,null==a&&(a=Wb()),b.canMeasureVisibility=d.b.C(),d.a.adSessionId=a,a=d.a,e=b,void 0!==e.contentUrl&&(a.o=e.contentUrl,e.contentUrl=void 0),e=a.c||{},b.omidJsInfo=Object.assign({},e.omidJsInfo||{},b.omidJsInfo||\n{}),e=b=Object.assign({},e,b),a.C||(null!=a.g?(e.videoElement=a.g,e.accessMode='full'):null!=a.f&&(e.slotElement=a.f,e.accessMode='full')),a.c=b,fb(d.c,c),d.b&&Q(d.b))};n.U=function(){var a=this.f;jb(a.c);a.b.m()};n.$=function(a){M(a)&&sb(a.x)&&sb(a.y)&&sb(a.width)&&sb(a.height)&&(this.b.G=a,rb(this.c,'container'))};n.aa=function(a){O(a,ta)&&(this.b.m=a,'backgrounded'===a?rb(this.c,'container','backgrounded'):rb(this.c,'container'))};n.X=function(a){'impression'===a&&(this.M(),this.g&&Q(this.g))};\nn.M=function(){qb(this.a,'native')&&kb(this.a,'native')};n.V=function(a){a=void 0===a?null:a;L(this.a,'native')&&lb(this.a,'native',a)};n.error=function(a,b){O(a,oa)&&eb(this.a,a,b)};n.Y=function(a,b){this.N(a,b)};n.N=function(a,b){L(this.a,'native')&&O(a,A)&&(void 0===b||M(b))&&('loaded'==a?lb(this.a,'native',b):mb(this.a,a,'native',b))};\nn.Z=function(a){if('none'!==this.a.a.i&&'number'===typeof a&&!isNaN(a)){this.b.u=a;a=this.h;var b=a.a.B;null!=b&&mb(a.b,'volumeChange','native',{mediaPlayerVolume:b,deviceVolume:a.a.u})}};Z.prototype.startSession=Z.prototype.W;Z.prototype.error=Z.prototype.error;Z.prototype.finishSession=Z.prototype.U;Z.prototype.publishAdEvent=Z.prototype.X;Z.prototype.publishImpressionEvent=Z.prototype.M;Z.prototype.publishVideoEvent=Z.prototype.Y;Z.prototype.publishMediaEvent=Z.prototype.N;\nZ.prototype.publishLoadedEvent=Z.prototype.V;Z.prototype.setNativeViewHierarchy=Z.prototype.$;Z.prototype.setState=Z.prototype.aa;Z.prototype.setDeviceVolume=Z.prototype.Z;Z.prototype.init=Z.prototype.T;function nc(){var a=X,b=oc;var c=void 0===c?I:c;this.g=a;this.a=b;this.h={};this.f={};this.c=new U;c.omid=c.omid||{};c.omid.v1_VerificationServiceCommunication=this.c;this.b=null;c&&c.addEventListener&&c.postMessage&&(this.b=new Vb(c));this.c.a=this.i.bind(this);this.b&&(this.b.a=this.j.bind(this))}function pc(a,b,c,d){Db(a.a,b,c,d)}function qc(a,b,c,d){Cb(a.a,'downloadJavaScriptResource')(b,c,d)}nc.prototype.j=function(a,b){this.b&&rc(this,a,b,this.b)};nc.prototype.i=function(a,b){rc(this,a,b,this.c)};\nfunction rc(a,b,c,d){function e(F){for(var W=[],ra=0;ra<arguments.length;++ra)W[ra]=arguments[ra];W=new T(f,'response',g,cc(g)&&dc(g)?W:JSON.stringify(W));d.b(W,c)}var f=b.b,l=b.method,g=b.version;b=ec(g,b.a);if(null!=Ub(l,'VerificationService.')){l=Ub(l,'VerificationService.');try{switch(l){case 'addEventListener':var h=p(b).next().value;$a(a.g,h,e);break;case 'addSessionListener':var k=p(b),m=k.next().value,u=k.next().value;bb(a.g,e,m,u);break;case 'sendUrl':var w=p(b).next().value;pc(a,w,function(){return e(!0)},\nfunction(){return e(!1)});break;case 'setTimeout':var E=p(b),V=E.next().value,wc=E.next().value;a.h[V]=zb(a.a,'setTimeout')(e,wc);break;case 'clearTimeout':var xc=p(b).next().value;Bb(a.a,a.h[xc]);break;case 'setInterval':var Ob=p(b),yc=Ob.next().value,zc=Ob.next().value;a.f[yc]=yb(a.a,e,zc);break;case 'clearInterval':var Ac=p(b).next().value;Ab(a.a,a.f[Ac]);break;case 'injectJavaScriptResource':var Bc=p(b).next().value;qc(a,Bc,function(F){return e(!0,F)},function(){return e(!1)});break;case 'getVersion':p(b).next();\nvar Cc=H().c.omidJsInfo;e(Cc.serviceVersion)}}catch(F){d.b(new T(f,'error',g,'\\n              name: '+F.name+'\\n              message: '+F.message+'\\n              filename: '+F.filename+'\\n              lineNumber: '+F.lineNumber+'\\n              columnNumber: '+F.columnNumber+'\\n              stack: '+F.stack+'\\n              toString(): '+F.toString()+'\\n          '),c)}}};function sc(){var a=I.document.createElement('iframe');a.id='omid_v1_present';a.name='omid_v1_present';a.style.display='none';I.document.body.appendChild(a)}function tc(){var a=new MutationObserver(function(b){b.forEach(function(c){'BODY'===c.addedNodes[0].nodeName&&(sc(),a.disconnect())})});a.observe(I.document.documentElement,{childList:!0})};var X=new Ua,oc=new function(){var a;this.a=a=void 0===a?omidGlobal:a};new nc;var uc=new function(){},vc=new function(){},lc=new function(){this.b=X;this.c=vc;this.a=H()},Dc;I?Dc=I.IntersectionObserver&&(I.MutationObserver||I.ResizeObserver)?new S(I,uc,lc,X):new R(I,vc,lc,oc,X):Dc=null;var $b=Dc,ac=new function(){var a=X;var b=void 0===b?I:b;this.f=a;this.a=b;this.c=H();this.b=[]},hc=new Zb,mc=new function(){var a=X,b=H();this.b=a;this.a=b};I.omidBridge=new Z;new gc;\nif(I.frames&&I.document&&!('omid_v1_present'in I.frames)){var Ec;if(Ec=null==I.document.body)Ec='MutationObserver'in I;Ec?tc():I.document.body?sc():I.document.write('<iframe style=\"display:none\" id=\"omid_v1_present\" name=\"omid_v1_present\"></iframe>')};\n}).call(this, this);";
                                                        } else {
                                                            strA2 = new U9(contextD, "omid_js_store").a("omid_js_string");
                                                            if (strA2 == null) {
                                                                strA2 = null;
                                                            }
                                                            if (strA2 == null) {
                                                                strA2 = ";(function(omidGlobal) {\n  'use strict';var n;function aa(a){var b=0;return function(){return b<a.length?{done:!1,value:a[b++]}:{done:!0}}}function p(a){var b='undefined'!=typeof Symbol&&Symbol.iterator&&a[Symbol.iterator];return b?b.call(a):{next:aa(a)}}function q(a){if(!(a instanceof Array)){a=p(a);for(var b,c=[];!(b=a.next()).done;)c.push(b.value);a=c}return a}var ba='function'==typeof Object.create?Object.create:function(a){function b(){}b.prototype=a;return new b},ca;\nif('function'==typeof Object.setPrototypeOf)ca=Object.setPrototypeOf;else{var da;a:{var ea={S:!0},fa={};try{fa.__proto__=ea;da=fa.S;break a}catch(a){}da=!1}ca=da?function(a,b){a.__proto__=b;if(a.__proto__!==b)throw new TypeError(a+' is not extensible');return a}:null}var ha=ca;\nfunction r(a,b){a.prototype=ba(b.prototype);a.prototype.constructor=a;if(ha)ha(a,b);else for(var c in b)if('prototype'!=c)if(Object.defineProperties){var d=Object.getOwnPropertyDescriptor(b,c);d&&Object.defineProperty(a,c,d)}else a[c]=b[c]}function ia(a){a=['object'==typeof window&&window,'object'==typeof self&&self,'object'==typeof global&&global,a];for(var b=0;b<a.length;++b){var c=a[b];if(c&&c.Math==Math)return c}return globalThis}\nvar t=ia(this),v='function'==typeof Object.defineProperties?Object.defineProperty:function(a,b,c){a!=Array.prototype&&a!=Object.prototype&&(a[b]=c.value)};function x(a,b){if(b){var c=t;a=a.split('.');for(var d=0;d<a.length-1;d++){var e=a[d];e in c||(c[e]={});c=c[e]}a=a[a.length-1];d=c[a];b=b(d);b!=d&&null!=b&&v(c,a,{configurable:!0,writable:!0,value:b})}}x('globalThis',function(a){return a||t});function y(a,b){return Object.prototype.hasOwnProperty.call(a,b)}\nvar ja='function'==typeof Object.assign?Object.assign:function(a,b){for(var c=1;c<arguments.length;c++){var d=arguments[c];if(d)for(var e in d)y(d,e)&&(a[e]=d[e])}return a};x('Object.assign',function(a){return a||ja});function ka(){ka=function(){};t.Symbol||(t.Symbol=la)}function ma(a,b){this.a=a;v(this,'description',{configurable:!0,writable:!0,value:b})}ma.prototype.toString=function(){return this.a};\nvar la=function(){function a(c){if(this instanceof a)throw new TypeError('Symbol is not a constructor');return new ma('jscomp_symbol_'+(c||'')+'_'+b++,c)}var b=0;return a}();function z(){ka();var a=t.Symbol.iterator;a||(a=t.Symbol.iterator=t.Symbol('Symbol.iterator'));'function'!=typeof Array.prototype[a]&&v(Array.prototype,a,{configurable:!0,writable:!0,value:function(){return na(aa(this))}});z=function(){}}function na(a){z();a={next:a};a[t.Symbol.iterator]=function(){return this};return a}\nx('WeakMap',function(a){function b(h){this.a=(g+=Math.random()+1).toString();if(h){h=p(h);for(var k;!(k=h.next()).done;)k=k.value,this.set(k[0],k[1])}}function c(){}function d(h){var k=typeof h;return'object'===k&&null!==h||'function'===k}function e(h){if(!y(h,l)){var k=new c;v(h,l,{value:k})}}function f(h){var k=Object[h];k&&(Object[h]=function(m){if(m instanceof c)return m;e(m);return k(m)})}if(function(){if(!a||!Object.seal)return!1;try{var h=Object.seal({}),k=Object.seal({}),m=new a([[h,2],[k,\n3]]);if(2!=m.get(h)||3!=m.get(k))return!1;m.delete(h);m.set(k,4);return!m.has(h)&&4==m.get(k)}catch(u){return!1}}())return a;var l='$jscomp_hidden_'+Math.random();f('freeze');f('preventExtensions');f('seal');var g=0;b.prototype.set=function(h,k){if(!d(h))throw Error('Invalid WeakMap key');e(h);if(!y(h,l))throw Error('WeakMap key fail: '+h);h[l][this.a]=k;return this};b.prototype.get=function(h){return d(h)&&y(h,l)?h[l][this.a]:void 0};b.prototype.has=function(h){return d(h)&&y(h,l)&&y(h[l],this.a)};\nb.prototype.delete=function(h){return d(h)&&y(h,l)&&y(h[l],this.a)?delete h[l][this.a]:!1};return b});\nx('Map',function(a){function b(){var g={};return g.A=g.next=g.head=g}function c(g,h){var k=g.a;return na(function(){if(k){for(;k.head!=g.a;)k=k.A;for(;k.next!=k.head;)return k=k.next,{done:!1,value:h(k)};k=null}return{done:!0,value:void 0}})}function d(g,h){var k=h&&typeof h;'object'==k||'function'==k?f.has(h)?k=f.get(h):(k=''+ ++l,f.set(h,k)):k='p_'+h;var m=g.b[k];if(m&&y(g.b,k))for(g=0;g<m.length;g++){var u=m[g];if(h!==h&&u.key!==u.key||h===u.key)return{id:k,list:m,index:g,s:u}}return{id:k,list:m,\nindex:-1,s:void 0}}function e(g){this.b={};this.a=b();this.size=0;if(g){g=p(g);for(var h;!(h=g.next()).done;)h=h.value,this.set(h[0],h[1])}}if(function(){if(!a||'function'!=typeof a||!a.prototype.entries||'function'!=typeof Object.seal)return!1;try{var g=Object.seal({x:4}),h=new a(p([[g,'s']]));if('s'!=h.get(g)||1!=h.size||h.get({x:4})||h.set({x:4},'t')!=h||2!=h.size)return!1;var k=h.entries(),m=k.next();if(m.done||m.value[0]!=g||'s'!=m.value[1])return!1;m=k.next();return m.done||4!=m.value[0].x||\n't'!=m.value[1]||!k.next().done?!1:!0}catch(u){return!1}}())return a;z();var f=new WeakMap;e.prototype.set=function(g,h){g=0===g?0:g;var k=d(this,g);k.list||(k.list=this.b[k.id]=[]);k.s?k.s.value=h:(k.s={next:this.a,A:this.a.A,head:this.a,key:g,value:h},k.list.push(k.s),this.a.A.next=k.s,this.a.A=k.s,this.size++);return this};e.prototype.delete=function(g){g=d(this,g);return g.s&&g.list?(g.list.splice(g.index,1),g.list.length||delete this.b[g.id],g.s.A.next=g.s.next,g.s.next.A=g.s.A,g.s.head=null,\nthis.size--,!0):!1};e.prototype.clear=function(){this.b={};this.a=this.a.A=b();this.size=0};e.prototype.has=function(g){return!!d(this,g).s};e.prototype.get=function(g){return(g=d(this,g).s)&&g.value};e.prototype.entries=function(){return c(this,function(g){return[g.key,g.value]})};e.prototype.keys=function(){return c(this,function(g){return g.key})};e.prototype.values=function(){return c(this,function(g){return g.value})};e.prototype.forEach=function(g,h){for(var k=this.entries(),m;!(m=k.next()).done;)m=\nm.value,g.call(h,m[1],m[0],this)};e.prototype[Symbol.iterator]=e.prototype.entries;var l=0;return e});x('Object.values',function(a){return a?a:function(b){var c=[],d;for(d in b)y(b,d)&&c.push(b[d]);return c}});\nx('Set',function(a){function b(c){this.a=new Map;if(c){c=p(c);for(var d;!(d=c.next()).done;)this.add(d.value)}this.size=this.a.size}if(function(){if(!a||'function'!=typeof a||!a.prototype.entries||'function'!=typeof Object.seal)return!1;try{var c=Object.seal({x:4}),d=new a(p([c]));if(!d.has(c)||1!=d.size||d.add(c)!=d||1!=d.size||d.add({x:4})!=d||2!=d.size)return!1;var e=d.entries(),f=e.next();if(f.done||f.value[0]!=c||f.value[1]!=c)return!1;f=e.next();return f.done||f.value[0]==c||4!=f.value[0].x||\nf.value[1]!=f.value[0]?!1:e.next().done}catch(l){return!1}}())return a;z();b.prototype.add=function(c){c=0===c?0:c;this.a.set(c,c);this.size=this.a.size;return this};b.prototype.delete=function(c){c=this.a.delete(c);this.size=this.a.size;return c};b.prototype.clear=function(){this.a.clear();this.size=0};b.prototype.has=function(c){return this.a.has(c)};b.prototype.entries=function(){return this.a.entries()};b.prototype.values=function(){return this.a.values()};b.prototype.keys=b.prototype.values;\nb.prototype[Symbol.iterator]=b.prototype.values;b.prototype.forEach=function(c,d){var e=this;this.a.forEach(function(f){return c.call(d,f,f,e)})};return b});x('Object.is',function(a){return a?a:function(b,c){return b===c?0!==b||1/b===1/c:b!==b&&c!==c}});x('Array.prototype.includes',function(a){return a?a:function(b,c){var d=this;d instanceof String&&(d=String(d));var e=d.length;c=c||0;for(0>c&&(c=Math.max(c+e,0));c<e;c++){var f=d[c];if(f===b||Object.is(f,b))return!0}return!1}});\nx('Object.entries',function(a){return a?a:function(b){var c=[],d;for(d in b)y(b,d)&&c.push([d,b[d]]);return c}});\nvar A={qa:'loaded',xa:'start',ka:'firstQuartile',sa:'midpoint',ya:'thirdQuartile',ia:'complete',ta:'pause',va:'resume',ha:'bufferStart',ga:'bufferFinish',wa:'skipped',Aa:'volumeChange',ua:'playerStateChange',da:'adUserInteraction'},oa={na:'generic',za:'video',ra:'media'},pa={R:'native',oa:'html',P:'javascript'},qa={R:'native',P:'javascript',NONE:'none'},sa={ma:'full',ja:'domain',pa:'limited'},ta={fa:'backgrounded',la:'foregrounded'},ua={ea:'app',Ba:'web'};function B(a,b){this.x=null!=a.x?a.x:a.left;this.y=null!=a.y?a.y:a.top;this.width=a.width;this.height=a.height;this.endX=this.x+this.width;this.endY=this.y+this.height;this.adSessionId=a.adSessionId||void 0;this.isFriendlyObstructionFor=a.isFriendlyObstructionFor||[];this.b=a.friendlyObstructionClass||void 0;this.c=a.friendlyObstructionPurpose||void 0;this.f=a.friendlyObstructionReason||void 0;this.clipsToBounds=void 0!==a.clipsToBounds?!0===a.clipsToBounds:!0;this.g=void 0!==a.hasWindowFocus?!0===\na.hasWindowFocus:!0;this.notVisibleReason=a.notVisibleReason||void 0;this.childViews=a.childViews||[];this.isCreative=a.isCreative||!1;this.a=b}function va(a){var b={};return b.width=a.width,b.height=a.height,b}function C(a){var b={};return Object.assign({},va(a),(b.x=a.x,b.y=a.y,b))}function wa(a){var b=C(a),c={};return Object.assign({},b,(c.endX=a.endX,c.endY=a.endY,c))}function xa(a,b,c){a.x+=b;a.y+=c;a.endX+=b;a.endY+=c}\nB.prototype.J=function(a){if(null==a)return!1;a=C(a);var b=a.y,c=a.width,d=a.height;return this.x===a.x&&this.y===b&&this.width===c&&this.height===d};function ya(a){return a.width*a.height}function za(a){return 0===a.width||0===a.height};function Aa(a,b){var c=0;if(0<b.length){var d=Ba(a,b);a=d.ba;d=d.ca;for(var e=0;e<a.length-1;e++)for(var f=(a[e]+(a[e]+1))/2,l=a[e+1]-a[e],g=0;g<d.length-1;g++){for(var h=(d[g]+(d[g]+1))/2,k=d[g+1]-d[g],m=!1,u=0;u<b.length;u++){var w=C(b[u]);if(w.x<f&&w.x+w.width>f&&w.y<h&&w.y+w.height>h){m=!0;break}}m&&(c+=Math.round(l)*Math.round(k))}}return c}\nfunction Ba(a,b){a=C(a);for(var c=[],d=[],e=0;e<b.length;e++){var f=C(b[e]);f=Ca(a,f);Da(c,f.x);Da(c,f.endX);Da(d,f.y);Da(d,f.endY)}c=c.sort(function(l,g){return l-g});d=d.sort(function(l,g){return l-g});return{ba:c,ca:d}}function Ca(a,b){return{x:Math.max(a.x,b.x),y:Math.max(a.y,b.y),endX:Math.min(a.x+a.width,b.x+b.width),endY:Math.min(a.y+a.height,b.y+b.height)}}function Da(a,b){-1===a.indexOf(b)&&a.push(b)};function Ea(){this.b=this.a=this.v=this.l=this.g=this.j=void 0;this.m=0;this.h=[];this.o=[];this.u=0;this.i=[];this.c=[];this.f=[]}Ea.prototype.J=function(a){return null==a?!1:JSON.stringify(Fa(this))===JSON.stringify(Fa(a))};\nfunction Fa(a){var b=[],c=[],d={viewport:a.j,adView:{percentageInView:a.m,pixelsInView:a.u,reasons:a.f},declaredFriendlyObstructions:a.h.length};if(void 0!==a.a){d.adView.geometry=C(a.a);d.adView.geometry.pixels=ya(a.a);d.adView.onScreenGeometry=C(a.b);d.adView.onScreenGeometry.pixels=Math.max(0,ya(a.b)-Aa(a.b,a.c));for(var e=0;e<a.c.length;e++)b.push(C(a.c[e]));for(e=0;e<a.o.length;e++){var f=a.o[e],l=f,g={};l.b&&(g.obstructionClass=l.b);l.c&&(g.obstructionPurpose=l.c);l.f&&(g.obstructionReason=\nl.f);f=Ca(a.a,f);c.push(Object.assign({},{x:f.x,y:f.y,width:f.endX-f.x,height:f.endY-f.y},g))}d.adView.onScreenGeometry.obstructions=b;d.adView.onScreenGeometry.friendlyObstructions=c;void 0!==a.l&&void 0!==a.v&&(d.adView.containerGeometry=C(a.l),d.adView.onScreenContainerGeometry=C(a.v),d.adView.measuringElement=!0)}return d}function Ga(a,b){b=va(b);a.j={};a.j.width=b.width;a.j.height=b.height;a.g={};a.g.x=0;a.g.y=0;a.g.width=b.width;a.g.height=b.height;a.g.endX=b.width;a.g.endY=b.height}\nfunction Ha(){return{x:0,y:0,endX:0,endY:0,width:0,height:0}}function Ia(a,b){var c={};c.x=Math.max(a.x,b.x);c.y=Math.max(a.y,b.y);c.endX=Math.min(a.endX,b.endX);c.endY=Math.min(a.endY,b.endY);c.width=Math.max(0,c.endX-c.x);c.height=Math.max(0,c.endY-c.y);return c}function Ja(a,b){return.01<b.width-a.width||.01<b.height-a.height}function Ka(a){if(-1!==a.f.indexOf('backgrounded'))a.m=0,a.u=0;else{var b=ya(a.a);if(0!==b){var c=Math.max(0,ya(a.b)-Aa(a.b,a.c));a.m=Math.round(c/b*100);a.u=c}}}\nfunction La(a,b){if(za(b)||!a.b)b=!1;else{var c=wa(a.b),d=c.y,e=c.endX;a=c.endY;var f=b.endX;c=c.x;(f=f<c||.01>Math.abs(f-c))||(f=b.x,f=f>e||.01>Math.abs(f-e));(e=f)||(e=b.endY,e=e<d||.01>Math.abs(e-d));(d=e)||(b=b.y,d=b>a||.01>Math.abs(b-a));b=!d}return b}function D(a,b){for(var c=!1,d=0;d<a.f.length;d++)a.f[d]===b&&(c=!0);c||a.f.push(b)};function Ma(a,b,c,d,e){var f=new Ea;b=new B(b,!1);Ga(f,b);Na(a,b,f,d);if(!e)return f.f=['unmeasurable'],f.j=void 0,f.m=0,f.c=[],f.a&&(a=f.a,c={},a=new B((c.x=0,c.y=0,c.width=a.width,c.height=a.height,c),a.a),f.a=a),f.b=Ha(),f;if('backgrounded'===c)D(f,'backgrounded');else if(void 0!==f.a){for(a=0;a<f.h.length;a++)La(f,f.h[a])&&f.o.push(f.h[a]);for(a=0;a<f.i.length;a++){if(c=La(f,f.i[a])){a:{c=f.i[a];for(d=0;d<f.c.length;d++)if(f.c[d].J(c)){c=!0;break a}c=!1}c=!c}c&&(D(f,'obstructed'),f.c.push(f.i[a]))}Ka(f)}else D(f,\n'notFound');return f}\nfunction Na(a,b,c,d){var e=b.isCreative?!0:b.adSessionId===d;if(e){c.a=b;var f=wa(c.a);a=Ia(c.g,f);var l=c.a;'notAttached'===l.notVisibleReason||'noWindowFocus'===l.notVisibleReason||'noAdView'===l.notVisibleReason?(D(c,'notFound'),c.b=new B(Ha(),!1)):(l=c.a,'viewInvisible'===l.notVisibleReason||'viewGone'===l.notVisibleReason||'viewNotVisible'===l.notVisibleReason||'viewAlphaZero'===l.notVisibleReason||'viewHidden'===l.notVisibleReason||void 0!==c.a.notVisibleReason||za(c.a)?(D(c,'hidden'),c.b=new B(Ha(),\n!1)):(c.a.g||(D(c,'backgrounded'),D(c,'noWindowFocus')),Ja(a,f)&&D(c,'clipped'),c.b=new B(a,!1)))}else if(f=!0,b.a&&(f=-1!==b.isFriendlyObstructionFor.indexOf(d)?!1:!1===b.clipsToBounds),f){l=b.childViews;for(var g=0;g<l.length;g++)f=void 0!==c.a,Na(a,new B(l[g],f),c,d)}e||void 0===c.a||(b.a?-1!==b.isFriendlyObstructionFor.indexOf(d)?c.h.push(b):c.i.push(b):(e=wa(b),d=wa(c.b),C(c.b),!za(c.b)&&b.clipsToBounds&&(b=Ia(d,e),Ja(b,d)&&(D(c,'clipped'),c.b=new B(b,!1)))))};function Oa(a,b){this.y=this.x=0;this.width=a;this.height=b};function Pa(){return{apiVersion:'1.0',accessMode:'limited',environment:'app',omidJsInfo:{omidImplementer:'omsdk',serviceVersion:'1.3.37-iab3566'}}}function Qa(){this.adSessionId=null;this.c=Pa();this.o=null;this.m='foregrounded';this.l=this.i='none';this.j=this.g=this.f=this.h=this.a=this.b=this.B=this.u=null;this.C=!0;this.v=new Map}var G;function H(){G||(G=new Qa);return G};var I=function(){if('undefined'!==typeof omidGlobal&&omidGlobal)return omidGlobal;if('undefined'!==typeof global&&global)return global;if('undefined'!==typeof window&&window)return window;if('undefined'!==typeof globalThis&&globalThis)return globalThis;var a=Function('return this')();if(a)return a;throw Error('Could not determine global object context.');}();function Ra(a,b){this.a=a;this.b=b}t.Object.defineProperties(Ra.prototype,{event:{configurable:!0,enumerable:!0,get:function(){return this.a}},origin:{configurable:!0,enumerable:!0,get:function(){return this.b}}});function J(a){for(var b=[],c=0;c<arguments.length;++c)b[c]=arguments[c];Sa(function(){throw new (Function.prototype.bind.apply(Error,[null,'Could not complete the test successfully - '].concat(q(b))));},function(){return console.error.apply(console,q(b))})}function Ta(a){for(var b=[],c=0;c<arguments.length;++c)b[c]=arguments[c];Sa(function(){},function(){return console.error.apply(console,q(b))})}\nfunction Sa(a,b){'undefined'!==typeof jasmine&&jasmine?a():'undefined'!==typeof console&&console&&console.error&&b()};function Ua(){this.f=[];this.b=[];this.c=[];this.g=[];this.i={};this.a=H()}function Va(a){a.f=[];a.b=[];a.c=[];a.g=[];a.i={};G.adSessionId=null;G.c=Pa();G.o=null;G.G=void 0;G.K=void 0;G.H=null;G.I=null;G.D=null;G.m='foregrounded';G.i='none';G.l='none';G.u=null;G.B=null;G.b=null;G.a=null;G.h=null;G.f=null;G.g=null;G.j=null;G.C=!0;G.v=new Map}\nfunction Wa(a,b){void 0!==a.a&&a.a.adSessionId&&!1!==Xa(a,b)&&a.c.filter(function(c){return c.type===b.event.type}).forEach(function(c){return a.h(c.F,b.event)})}function Ya(a,b){a.f.push(b);Wa(a,b)}function Za(a,b,c){void 0!==a.a&&a.a.adSessionId&&a.f.filter(function(d){return d.event.type===b&&Xa(a,d)}).map(function(d){return d.event}).forEach(c)}\nfunction Xa(a,b){var c=b.event.type,d=-1!==Object.values(A).indexOf(c)&&'volumeChange'!==c;return'impression'===c||'loaded'===c&&a.a.a?b.origin===H().l:d?b.origin===H().i:!0}function $a(a,b,c){'media'===b||'video'===b?ab(a,c):(a.c.push({type:b,F:c}),Za(a,b,c))}function ab(a,b){Object.keys(A).forEach(function(c){c=A[c];a.c.push({type:c,F:b});Za(a,c,b)})}function bb(a,b,c,d){var e={O:c,L:d,F:b};a.g.push(e);a.b.forEach(function(f){var l=cb(f);'sessionStart'===f.event.type&&db(a,l,e);a.h(b,l)})}\nfunction eb(a,b,c){var d=K(a,'sessionError','native',{errorType:b,message:c});a.b.push(d);a.g.forEach(function(e){a.h(e.F,d.event)})}function fb(a,b){a.i=Object.assign(a.i,b);b=a.a.c;if(void 0!==b){b=Object.assign({},gb(a,hb(a,{context:b}),!0),{supportsLoadedEvent:!!a.a.a||'video'==a.a.b});Object.assign(b,{pageUrl:null,contentUrl:a.a.o});var c=K(a,'sessionStart','native',b);a.b.push(c);a.g.forEach(function(d){var e=d.F,f=cb(c);db(a,f,d);a.h(e,f)},a);ib(a)}}\nfunction db(a,b,c){c.O&&(b.data.verificationParameters=a.i[c.O]);c.L&&(c=a.a.v.get(c.L))&&(b.data.verificationParameters=c.verificationParameters,b.data.context.accessMode=c.accessMode,'full'===c.accessMode&&(a.a.g&&(b.data.context.videoElement=a.a.g),a.a.f&&(b.data.context.slotElement=a.a.f)))}function jb(a){var b=a.g,c=K(a,'sessionFinish','native');a.b.push(c);var d=a.a.c;d&&'native'==d.adSessionType||Va(a);b.forEach(function(e){return a.h(e.F,c.event)})}\nUa.prototype.h=function(a,b){for(var c=[],d=1;d<arguments.length;++d)c[d-1]=arguments[d];try{a.apply(null,q(c))}catch(e){Ta(e)}};function kb(a,b){var c=(c=H().D)?Fa(c):void 0;c=gb(a,hb(a,c));Ya(a,K(a,'impression',b,c))}function lb(a,b,c){if(a.a.a||'display'!=a.a.b)b=K(a,'loaded',b,gb(a,hb(a,void 0===c?null:c))),Ya(a,b)}\nfunction mb(a,b,c,d){'start'!==b&&'volumeChange'!==b||null!=(d&&d.deviceVolume)||(d.deviceVolume=a.a.u);if(d&&('start'===b||'volumeChange'===b)){var e=d.videoPlayerVolume,f=d.mediaPlayerVolume;null!=e?(Object.assign(d,{mediaPlayerVolume:e}),a.a.B=e):null!=f&&(Object.assign(d,{videoPlayerVolume:f}),a.a.B=f)}Ya(a,K(a,b,c,d))}\nfunction ib(a){var b=a.f.filter(function(f){return Object.values(A).includes(f.event.type)&&'video'==a.a.b&&f.origin===a.a.i||'loaded'==f.event.type&&'display'==a.a.b&&f.origin===a.a.l?!0:!1}).map(function(f){return f.event}),c=a.a.adSessionId||'',d={};b=p(b);for(var e=b.next();!e.done;d={w:d.w},e=b.next()){d.w=e.value;d.w.adSessionId||(d.w.adSessionId=c);if('loaded'==d.w.type){if(!a.a.a&&'display'==a.a.b)continue;d.w.data=gb(a,hb(a,d.w.data))}a.c.filter(function(f){return function(l){return l.type===\nf.w.type}}(d)).forEach(function(f){return function(l){return l.F(f.w)}}(d))}}function nb(a,b,c){a:{c=new Set(c);a=p(a.f.concat(a.b));for(var d=a.next();!d.done;d=a.next())if(d=d.value,c.has(d.event.type)&&d.origin!=b){b=!0;break a}b=!1}return b?(J('Event owner cannot be registered after its events have already been published.'),!1):!0}function ob(a,b){nb(a,b,Object.values(A))&&L(a,b)&&(a.a.i=b)}function pb(a,b){nb(a,b,['impression'])&&qb(a,b)&&(a.a.l=b)}\nfunction qb(a,b){var c=a.a.l;return'none'!=c&&c!=b?(J('Impression event is owned by '+(a.a.l+', not ')+(b+'.')),!1):!0}function L(a,b){var c=a.a.i;return'none'!=c&&c!=b?(J('Media events are owned by '+(a.a.i+', not '+b+'.')),!1):!0}function gb(a,b,c){c=void 0===c?!1:c;b=Object.assign({},b);a.a.b&&Object.assign(b,{mediaType:a.a.b});a.a.a&&(c||'definedByJavaScript'!==a.a.a)&&Object.assign(b,{creativeType:a.a.a});return b}function hb(a,b){return a.a.h?Object.assign({},b,{impressionType:a.a.h}):b}\nfunction K(a,b,c,d){return new Ra({adSessionId:a.a.adSessionId||'',timestamp:(new Date).getTime(),type:b,data:d},c)}function cb(a){a=a.event;return{adSessionId:a.adSessionId,timestamp:a.timestamp,type:a.type,data:a.data}};function rb(a,b,c){'container'===b&&void 0!==a.a.G&&void 0!==a.a&&null!=a.a.adSessionId&&(a.a.H=Ma(a.c,a.a.G,a.a.m,a.a.adSessionId,!0));b=a.a;var d=b.H,e=b.I;if(d)if(e){b=new Ea;var f=d.j,l=d.a,g=d.b,h=e.a,k=e.b;f&&l&&g&&h&&k&&(Ga(b,f),b.l=new B(l,!1),b.v=new B(g,!1),b.i=Object.assign([],d.i),b.c=Object.assign([],d.c),b.h=Object.assign([],d.h),b.o=Object.assign([],d.o),b.f=Object.assign([],e.f,d.f),d=b.l.x,e=b.l.y,h=new B(h,!1),k=new B(k,!1),xa(h,d,e),xa(k,d,e),b.a=h,b.b=Ia(k,g),Ka(b))}else b=d;else b=\nnull;g=a.a.D;if(b&&!b.J(g)||c)g=Fa(b),c&&(g.adView.reasons=g.adView.reasons||[c]),c=a.b,'audio'!=c.a.a&&Ya(c,K(c,'geometryChange','native',g)),a.a.D=b};function M(a){return'object'===typeof a}function sb(a){return'number'===typeof a&&!isNaN(a)&&0<=a}function N(a){return'string'===typeof a}function O(a,b){return N(a)&&-1!==Object.values(b).indexOf(a)}function tb(a){return!(!a||!a.tagName||'iframe'!==a.tagName.toLowerCase())};function P(a,b,c){this.f=a;this.K=b;this.G=c;this.c=H();this.b=null;this.a=this.g=this.u=void 0;this.I=!0;this.B=void 0;Q(this)}function Q(a){if(!a.b){var b;a:{if((b=a.f.document)&&b.getElementsByClassName&&(b=b.getElementsByClassName('omid-element'))){if(1==b.length){b=b[0];break a}1<b.length&&a.I&&(eb(a.G,'generic',\"More than one element with 'omid-element' class name.\"),a.I=!1)}b=null}if(b&&b.tagName&&'video'===b.tagName.toLowerCase())a.c.g=b;else if(b&&b.tagName)a.c.f=b;else return;ub(a)}}\nfunction ub(a){a.c.g?(a.b=a.c.g,a.i()):a.c.f&&(a.b=a.c.f,tb(a.b)?a.c.j&&a.i():a.i())}function vb(a){a.a&&(tb(a.b)?a.c.j&&(a.D(),wb(a)):(a.D(),wb(a)))}P.prototype.m=function(){this.B&&(this.f.document.removeEventListener('visibilitychange',this.B),this.B=void 0)};P.prototype.i=function(){};function wb(a){a.u&&(a.c.I=a.u,rb(a.K,'creative'))}function xb(a){if(a.a&&a.c.j){var b=new B(a.c.j,!1);xa(b,a.a.x,a.a.y);b.clipsToBounds=!0;return b}};function yb(a,b,c){return zb(a,'setInterval')(b,c)}function Ab(a,b){zb(a,'clearInterval')(b)}function Bb(a,b){zb(a,'clearTimeout')(b)}function zb(a,b){return a.a&&a.a[b]?a.a[b]:Cb(a,b)}\nfunction Db(a,b,c,d){if(a.a.document&&a.a.document.body){var e=a.a.document.createElement('img');e.width=1;e.height=1;e.style.display='none';e.src=b;c&&e.addEventListener('load',function(){return c()});d&&e.addEventListener('error',function(){return d()});a.a.document.body.appendChild(e)}else Cb(a,'sendUrl')(b,c,d)}function Cb(a,b){if(a.a&&a.a.omidNative&&a.a.omidNative[b])return a.a.omidNative[b].bind(a.a.omidNative);throw Error('Native interface method \"'+b+'\" not found.');};function R(a,b,c,d,e){P.call(this,a,c,e);this.l=b;this.h=void 0;this.j=d}r(R,P);R.prototype.m=function(){void 0!==this.h&&(Ab(this.j,this.h),this.h=void 0);P.prototype.m.call(this)};R.prototype.i=function(){var a=this;P.prototype.i.call(this);null==this.b?this.h=void 0:void 0===this.h&&(this.h=yb(this.j,function(){return Eb(a)},200),Eb(this))};\nR.prototype.D=function(){if(this.g){var a=xb(this);if(a){this.a.isCreative=!1;a.isCreative=!0;for(var b=!1,c=0;c<this.a.childViews.length;c++)if(this.a.childViews[c].isCreative){this.a.childViews[c]=a;b=!0;break}b||this.a.childViews.push(a)}else this.a.isCreative=!0;this.u=Ma(this.l,this.g,this.c.m,this.c.adSessionId,this.C())}};R.prototype.C=function(){return!0};\nfunction Eb(a){if(void 0!==a.h){b:{try{var b=a.f.top;var c=0<=b.innerHeight&&0<=b.innerWidth;break b}catch(d){}c=!1}c?(c=a.f.top,c=new B(new Oa(c.innerWidth,c.innerHeight),!1)):c=new B(new Oa(0,0),!1);b=a.b.getBoundingClientRect();if(null==b.x||isNaN(b.x))b.x=b.left;if(null==b.y||isNaN(b.y))b.y=b.top;b=new B(b,!1);c.J(a.g)&&b.J(a.a)||(a.a=b,a.a.clipsToBounds=!0,a.g=c,a.g.childViews.push(a.a),vb(a))}};function S(a,b,c,d){P.call(this,a,c,d);this.o=this.j=this.l=this.h=void 0;this.H=!1;this.v=void 0}r(S,P);S.prototype.m=function(){this.h&&this.h.disconnect();Fb(this);P.prototype.m.call(this)};S.prototype.i=function(){P.prototype.i.call(this);this.b&&(this.h||(this.h=Gb(this)),Hb(this),Ib(this.b)&&Jb(this))};\nS.prototype.D=function(){if(this.a&&this.v){var a=xb(this);if(a){var b=a;var c=this.v;var d=Math.max(a.x,c.x);var e=Math.max(a.y,c.y),f=Math.min(a.endX,c.endX);a=Math.min(a.endY,c.endY);f<=d||a<=e?d=null:(c={},d=new B((c.x=d,c.y=e,c.width=Math.abs(f-d),c.height=Math.abs(a-e),c),!1));d||(d=new B({x:0,y:0,width:0,height:0},!1))}else b=this.a,d=this.v;e=new Ea;this.g&&Ga(e,this.g);e.a=b;e.b=d;Ka(e);this.H?za(e.a)?D(e,'hidden'):100===e.m||D(e,'clipped'):D(e,'viewport');this.u=e}};S.prototype.C=function(){return!0};\nfunction Fb(a){a.l&&(a.l.disconnect(),a.l=void 0);a.j&&(a.j.disconnect(),a.j=void 0);a.o&&((0,a.f.removeEventListener)('resize',a.o),a.o=void 0)}function Hb(a){a.h&&a.b&&(a.h.unobserve(a.b),a.h.observe(a.b))}function Ib(a){a=a.getBoundingClientRect();return 0==a.width||0==a.height}\nfunction Gb(a){return new a.f.IntersectionObserver(function(b){try{if(b.length){for(var c,d=b[0],e=1;e<b.length;e++)b[e].time>d.time&&(d=b[e]);c=d;a.g=Kb(c.rootBounds);a.a=Kb(c.boundingClientRect);a.v=Kb(c.intersectionRect);a.H=!!c.isIntersecting;vb(a)}}catch(f){a.m(),eb(a.G,'generic','Problem handling IntersectionObserver callback: '+f.message)}},{root:null,rootMargin:'0px',threshold:[0,.1,.2,.3,.4,.5,.6,.7,.8,.9,1]})}\nfunction Jb(a){a.f.ResizeObserver?a.l||(a.l=Lb(a,function(){return Mb(a)}),a.l.observe(a.b)):(a.o||(a.o=function(){return Mb(a)},(0,a.f.addEventListener)('resize',a.o)),a.j||(a.j=new MutationObserver(function(){return Mb(a)}),a.j.observe(a.b,{childList:!1,attributes:!0,subtree:!1})))}function Mb(a){a.b&&!Ib(a.b)&&(Hb(a),Fb(a))}function Lb(a,b){return new a.f.ResizeObserver(b)}function Kb(a){if(a&&null!==a.x&&null!==a.y&&null!==a.width&&null!==a.height)return new B(a,!1)};function Nb(a){return a&&M(a)?Object.entries(a).reduce(function(b,c){var d=p(c);c=d.next().value;d=d.next().value;return b&&N(c)&&null!=d&&M(d)&&N(d.resourceUrl)},!0):!1};function T(a,b,c,d){this.b=a;this.method=b;this.version=c;this.a=d}function Pb(a){return!!a&&void 0!==a.omid_message_guid&&void 0!==a.omid_message_method&&void 0!==a.omid_message_version&&'string'===typeof a.omid_message_guid&&'string'===typeof a.omid_message_method&&'string'===typeof a.omid_message_version&&(void 0===a.omid_message_args||void 0!==a.omid_message_args)}function Qb(a){return new T(a.omid_message_guid,a.omid_message_method,a.omid_message_version,a.omid_message_args)}\nfunction Rb(a){var b={};b=(b.omid_message_guid=a.b,b.omid_message_method=a.method,b.omid_message_version=a.version,b);void 0!==a.a&&(b.omid_message_args=a.a);return b};function Sb(a){this.c=a};function U(a){this.c=a;this.handleExportedMessage=U.prototype.f.bind(this)}r(U,Sb);U.prototype.b=function(a,b){b=void 0===b?this.c:b;if(!b)throw Error('Message destination must be defined at construction time or when sending the message.');b.handleExportedMessage(Rb(a),this)};U.prototype.f=function(a,b){Pb(a)&&this.a&&this.a(Qb(a),b)};function Tb(a){return Ub(a,'SessionService.')}function Ub(a,b){return(a=a.match(new RegExp('^'+b+'(.*)')))&&a[1]};function Vb(a,b){this.c=b=void 0===b?I:b;var c=this;a.addEventListener('message',function(d){if('object'===typeof d.data){var e=d.data;Pb(e)&&d.source&&c.a&&c.a(Qb(e),d.source)}})}r(Vb,Sb);Vb.prototype.b=function(a,b){b=void 0===b?this.c:b;if(!b)throw Error('Message destination must be defined at construction time or when sending the message.');b.postMessage(Rb(a),'*')};function Wb(){return'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g,function(a){var b=16*Math.random()|0;return'y'===a?(b&3|8).toString(16):b.toString(16)})};function Xb(a){if(!a.a||!a.a.document)throw Error('OMID Service Script is not running within a window.');var b=a.b;a.b=[];b.forEach(function(c){try{var d=a.c.C?'limited':'full',e=O(c.accessMode,sa)?c.accessMode:null;var f=e?'full'==e&&'limited'==d?d:'domain'==e?'limited':e:d;c.accessMode=f;a:{var l=c.resourceUrl,g=a.a.location.origin;try{var h=new URL(l,g);break a}catch(V){}try{h=new URL(l);break a}catch(V){}h=null}if(d=h){var k=Wb(),m=a.a.document,u=m.createElement('iframe');u.id='omid-verification-script-frame-'+\nk;u.style.display='none';['full','limited'].includes(f)?u.srcdoc=\"<html><head>\\n<script type=\\\"text/javascript\\\">window['omidVerificationProperties'] = {\\n'serviceWindow': window.parent,\\n'injectionSource': 'app',\\n'injectionId': '\"+(k+'\\',\\n};\\x3c/script>\\n<script type=\"text/javascript\" src=\"')+d.href+'\">\\x3c/script>\\n</head><body></body></html>':'domain'==f&&(u.src=Yb(a,k,d).href);['domain','limited'].includes(f)&&(u.sandbox='allow-scripts');m.body.appendChild(u);var w=c.vendorKey,E=c.verificationParameters;\nw=void 0===w?'':w;E=void 0===E?'':E;w&&'string'===typeof w&&''!==w&&E&&'string'===typeof E&&''!==E&&(a.f.i[w]=E);a.c.v.set(k,c)}}catch(V){Ta('OMID verification script '+c.resourceUrl+' failed to load: '+V)}})}\nfunction Yb(a,b,c){var d='/.well-known/omid/omloader-v1.html#';(new Map([['verificationScriptUrl',c.href],['injectionId',b]])).forEach(function(e,f){d+=encodeURIComponent(f)+'='+encodeURIComponent(e)+'&'});b=null;try{b=new URL(d,a.a.parent.location.origin)}catch(e){throw Error('OMID Service Script cannot access the parent window.');}return b};function Zb(){var a=$b,b=ac,c=this;this.c=X;this.b=a;this.a=H();this.g=b;this.f=!1;this.registerSessionObserver(function(d){return bc(c,d)})}n=Zb.prototype;n.registerSessionObserver=function(a){bb(this.c,a)};n.setSlotElement=function(a){a&&a.tagName?(this.a.f=a,this.b&&ub(this.b)):J('setSlotElement called with a non-HTMLElement.  It will be ignored.')};n.setElementBounds=function(a){this.a.j=a;this.b&&ub(this.b);this.b&&vb(this.b)};n.error=function(a,b){eb(this.c,a,b)};\nn.registerAdEvents=function(){pb(this.c,'javascript')};n.registerMediaEvents=function(){ob(this.c,'javascript')};function Y(a,b,c){'impression'==b?qb(a.c,'javascript')&&(kb(a.c,'javascript'),a.b&&Q(a.b)):('loaded'==b?(c=void 0===c?null:c,L(a.c,'javascript')&&lb(a.c,'javascript',c)):L(a.c,'javascript')&&mb(a.c,b,'javascript',c),['loaded','start'].includes(b)&&a.b&&Q(a.b))}n.injectVerificationScriptResources=function(a){var b=this.g;b.b.push.apply(b.b,q(a));if(this.f)try{Xb(this.g)}catch(c){J(c.message)}};\nn.setCreativeType=function(a,b){b=void 0===b?null:b;if(!this.a.b||this.a.a)this.a.a=a,'video'==a||'audio'==a?this.a.b='video':'htmlDisplay'==a||'nativeDisplay'==a?this.a.b='display':'definedByJavaScript'==a&&b&&(this.a.b='none'==b?'display':'video')};n.setImpressionType=function(a){if(!this.a.b||this.a.a)this.a.h=a};\nfunction bc(a,b){if('sessionStart'===b.type){a.f=!0;try{Xb(a.g)}catch(c){J(c.message)}}'sessionFinish'===b.type&&(a.f=!1,(b=H().c)&&'native'==b.adSessionType||a.registerSessionObserver(function(c){return bc(a,c)}))}n.setClientInfo=function(a,b,c){var d=this.a.c||{};d.omidJsInfo=Object.assign({},d.omidJsInfo,{sessionClientVersion:a,partnerName:b,partnerVersion:c});this.a.c=d;return this.a.c.omidJsInfo.serviceVersion};function cc(a){return/\\d+\\.\\d+\\.\\d+(-.*)?/.test(a)}function dc(a){a=a.split('-')[0].split('.');for(var b=['1','0','3'],c=0;3>c;c++){var d=parseInt(a[c],10),e=parseInt(b[c],10);if(d>e)break;else if(d<e)return!1}return!0};function ec(a,b){return cc(a)&&dc(a)?b?b:[]:b&&'string'===typeof b?JSON.parse(b):[]};var fc=new function(){};function gc(){var a=hc;var b=void 0===b?omidGlobal:b;this.a=a;this.g=b;this.b=new U;this.g.omid=this.g.omid||{};this.g.omid.v1_SessionServiceCommunication=this.b;this.f=b&&b.addEventListener&&b.postMessage?new Vb(b):null;this.c=null;this.b.a=this.h.bind(this);this.f&&(this.f.a=this.i.bind(this))}gc.prototype.h=function(a,b){null!=Tb(a.method)&&ic(this,fc)&&jc(this,a,b,this.b)};gc.prototype.i=function(a,b){null!=Tb(a.method)&&ic(this,b)&&jc(this,a,b,this.f)};\nfunction ic(a,b){a.c||(a.c=b);return a.c!=b?(J('The source of session client messages cannot be changed from the source of the first message.'),!1):!0}\nfunction jc(a,b,c,d){function e(h){for(var k=[],m=0;m<arguments.length;++m)k[m]=arguments[m];k=new T(f,'response',g,cc(g)&&dc(g)?k:JSON.stringify(k));d.b(k,c)}var f=b.b,l=b.method,g=b.version;b=ec(g,b.a);try{kc(a,l,e,b)}catch(h){d.b(new T(f,'error',g,'\\n        name: '+h.name+'\\n        message: '+h.message+'\\n        filename: '+h.filename+'\\n        lineNumber: '+h.lineNumber+'\\n        columnNumber: '+h.columnNumber+'\\n        stack: '+h.stack+'\\n        toString(): '+h.toString()),c)}}\nfunction kc(a,b,c,d){if(null!=Tb(b))switch(Tb(b)){case 'registerAdEvents':a.a.registerAdEvents();break;case 'registerMediaEvents':a.a.registerMediaEvents();break;case 'registerSessionObserver':a.a.registerSessionObserver(c);break;case 'setSlotElement':c=p(d).next().value;a.a.setSlotElement(c);break;case 'setVideoElement':c=p(d).next().value;a=a.a;c&&c.tagName&&'video'===c.tagName.toLowerCase()?(a.a.g=c,a.b&&ub(a.b)):J('setVideoElement called with a non-HTMLVideoElement. It will be ignored.');break;\ncase 'setElementBounds':c=p(d).next().value;a.a.setElementBounds(c);break;case 'startSession':J('Session start from JS is not supported in mobile app.');break;case 'finishSession':J('Session finish from JS is not supported in mobile app.');break;case 'impressionOccurred':Y(a.a,'impression');break;case 'loaded':(c=p(d).next().value)?(b={skippable:c.isSkippable,autoPlay:c.isAutoPlay,position:c.position},c.isSkippable&&(b.skipOffset=c.skipOffset),Y(a.a,'loaded',b)):Y(a.a,'loaded');break;case 'start':b=\np(d);c=b.next().value;b=b.next().value;Y(a.a,'start',{duration:c,mediaPlayerVolume:b});break;case 'firstQuartile':Y(a.a,'firstQuartile');break;case 'midpoint':Y(a.a,'midpoint');break;case 'thirdQuartile':Y(a.a,'thirdQuartile');break;case 'complete':Y(a.a,'complete');break;case 'pause':Y(a.a,'pause');break;case 'resume':Y(a.a,'resume');break;case 'bufferStart':Y(a.a,'bufferStart');break;case 'bufferFinish':Y(a.a,'bufferFinish');break;case 'skipped':Y(a.a,'skipped');break;case 'volumeChange':c={mediaPlayerVolume:p(d).next().value};\nY(a.a,'volumeChange',c);break;case 'playerStateChange':c={state:p(d).next().value};Y(a.a,'playerStateChange',c);break;case 'adUserInteraction':c={interactionType:p(d).next().value};Y(a.a,'adUserInteraction',c);break;case 'setClientInfo':var e=p(d);b=e.next().value;d=e.next().value;e=e.next().value;a=a.a.setClientInfo(b,d,e);c(a);break;case 'injectVerificationScriptResources':c=p(d).next().value;a.a.injectVerificationScriptResources(c);break;case 'setCreativeType':c=p(d).next().value;a.a.setCreativeType(c);\nbreak;case 'setImpressionType':c=p(d).next().value;a.a.setImpressionType(c);break;case 'setContentUrl':c=p(d).next().value;a.a.a.o=c;break;case 'sessionError':b=p(d),c=b.next().value,b=b.next().value,a.a.error(c,b)}};function Z(){var a=X,b=lc,c=mc,d=$b;this.f=hc;this.a=a;this.c=b;this.h=c;this.g=d;this.b=H()}n=Z.prototype;\nn.T=function(a){if(!(!(a&&M(a)&&O(a.impressionOwner,qa))||'videoEventsOwner'in a&&null!=a.videoEventsOwner&&!O(a.videoEventsOwner,qa)||'mediaEventsOwner'in a&&null!=a.mediaEventsOwner&&!O(a.mediaEventsOwner,qa))){if(a.creativeType&&a.impressionType){var b=a.mediaEventsOwner;null==this.b.a&&this.f.setCreativeType(a.creativeType,b);null==this.b.h&&(this.b.h=a.impressionType);ob(this.a,b)}else b=a.videoEventsOwner,this.b.b=null==b||'none'===b?'display':'video',this.b.a=null,this.b.h=null,ob(this.a,b);\npb(this.a,a.impressionOwner);a&&null!=a.isolateVerificationScripts&&'boolean'===typeof a.isolateVerificationScripts&&(this.b.C=a.isolateVerificationScripts)}};\nn.W=function(a,b,c,d){var e;if(M(b)){if(e=O(b.environment,ua)&&O(b.adSessionType,pa))e=b.omidNativeInfo,e=M(e)?N(e.partnerName)&&N(e.partnerVersion):!1;e&&(e=b.app,e=M(e)?N(e.libraryVersion)&&N(e.appId):!1)}else e=!1;e&&(Nb(d)&&(this.b.v=new Map(Object.entries(d))),d=this.f,c=void 0===c?null:c,null==a&&(a=Wb()),b.canMeasureVisibility=d.b.C(),d.a.adSessionId=a,a=d.a,e=b,void 0!==e.contentUrl&&(a.o=e.contentUrl,e.contentUrl=void 0),e=a.c||{},b.omidJsInfo=Object.assign({},e.omidJsInfo||{},b.omidJsInfo||\n{}),e=b=Object.assign({},e,b),a.C||(null!=a.g?(e.videoElement=a.g,e.accessMode='full'):null!=a.f&&(e.slotElement=a.f,e.accessMode='full')),a.c=b,fb(d.c,c),d.b&&Q(d.b))};n.U=function(){var a=this.f;jb(a.c);a.b.m()};n.$=function(a){M(a)&&sb(a.x)&&sb(a.y)&&sb(a.width)&&sb(a.height)&&(this.b.G=a,rb(this.c,'container'))};n.aa=function(a){O(a,ta)&&(this.b.m=a,'backgrounded'===a?rb(this.c,'container','backgrounded'):rb(this.c,'container'))};n.X=function(a){'impression'===a&&(this.M(),this.g&&Q(this.g))};\nn.M=function(){qb(this.a,'native')&&kb(this.a,'native')};n.V=function(a){a=void 0===a?null:a;L(this.a,'native')&&lb(this.a,'native',a)};n.error=function(a,b){O(a,oa)&&eb(this.a,a,b)};n.Y=function(a,b){this.N(a,b)};n.N=function(a,b){L(this.a,'native')&&O(a,A)&&(void 0===b||M(b))&&('loaded'==a?lb(this.a,'native',b):mb(this.a,a,'native',b))};\nn.Z=function(a){if('none'!==this.a.a.i&&'number'===typeof a&&!isNaN(a)){this.b.u=a;a=this.h;var b=a.a.B;null!=b&&mb(a.b,'volumeChange','native',{mediaPlayerVolume:b,deviceVolume:a.a.u})}};Z.prototype.startSession=Z.prototype.W;Z.prototype.error=Z.prototype.error;Z.prototype.finishSession=Z.prototype.U;Z.prototype.publishAdEvent=Z.prototype.X;Z.prototype.publishImpressionEvent=Z.prototype.M;Z.prototype.publishVideoEvent=Z.prototype.Y;Z.prototype.publishMediaEvent=Z.prototype.N;\nZ.prototype.publishLoadedEvent=Z.prototype.V;Z.prototype.setNativeViewHierarchy=Z.prototype.$;Z.prototype.setState=Z.prototype.aa;Z.prototype.setDeviceVolume=Z.prototype.Z;Z.prototype.init=Z.prototype.T;function nc(){var a=X,b=oc;var c=void 0===c?I:c;this.g=a;this.a=b;this.h={};this.f={};this.c=new U;c.omid=c.omid||{};c.omid.v1_VerificationServiceCommunication=this.c;this.b=null;c&&c.addEventListener&&c.postMessage&&(this.b=new Vb(c));this.c.a=this.i.bind(this);this.b&&(this.b.a=this.j.bind(this))}function pc(a,b,c,d){Db(a.a,b,c,d)}function qc(a,b,c,d){Cb(a.a,'downloadJavaScriptResource')(b,c,d)}nc.prototype.j=function(a,b){this.b&&rc(this,a,b,this.b)};nc.prototype.i=function(a,b){rc(this,a,b,this.c)};\nfunction rc(a,b,c,d){function e(F){for(var W=[],ra=0;ra<arguments.length;++ra)W[ra]=arguments[ra];W=new T(f,'response',g,cc(g)&&dc(g)?W:JSON.stringify(W));d.b(W,c)}var f=b.b,l=b.method,g=b.version;b=ec(g,b.a);if(null!=Ub(l,'VerificationService.')){l=Ub(l,'VerificationService.');try{switch(l){case 'addEventListener':var h=p(b).next().value;$a(a.g,h,e);break;case 'addSessionListener':var k=p(b),m=k.next().value,u=k.next().value;bb(a.g,e,m,u);break;case 'sendUrl':var w=p(b).next().value;pc(a,w,function(){return e(!0)},\nfunction(){return e(!1)});break;case 'setTimeout':var E=p(b),V=E.next().value,wc=E.next().value;a.h[V]=zb(a.a,'setTimeout')(e,wc);break;case 'clearTimeout':var xc=p(b).next().value;Bb(a.a,a.h[xc]);break;case 'setInterval':var Ob=p(b),yc=Ob.next().value,zc=Ob.next().value;a.f[yc]=yb(a.a,e,zc);break;case 'clearInterval':var Ac=p(b).next().value;Ab(a.a,a.f[Ac]);break;case 'injectJavaScriptResource':var Bc=p(b).next().value;qc(a,Bc,function(F){return e(!0,F)},function(){return e(!1)});break;case 'getVersion':p(b).next();\nvar Cc=H().c.omidJsInfo;e(Cc.serviceVersion)}}catch(F){d.b(new T(f,'error',g,'\\n              name: '+F.name+'\\n              message: '+F.message+'\\n              filename: '+F.filename+'\\n              lineNumber: '+F.lineNumber+'\\n              columnNumber: '+F.columnNumber+'\\n              stack: '+F.stack+'\\n              toString(): '+F.toString()+'\\n          '),c)}}};function sc(){var a=I.document.createElement('iframe');a.id='omid_v1_present';a.name='omid_v1_present';a.style.display='none';I.document.body.appendChild(a)}function tc(){var a=new MutationObserver(function(b){b.forEach(function(c){'BODY'===c.addedNodes[0].nodeName&&(sc(),a.disconnect())})});a.observe(I.document.documentElement,{childList:!0})};var X=new Ua,oc=new function(){var a;this.a=a=void 0===a?omidGlobal:a};new nc;var uc=new function(){},vc=new function(){},lc=new function(){this.b=X;this.c=vc;this.a=H()},Dc;I?Dc=I.IntersectionObserver&&(I.MutationObserver||I.ResizeObserver)?new S(I,uc,lc,X):new R(I,vc,lc,oc,X):Dc=null;var $b=Dc,ac=new function(){var a=X;var b=void 0===b?I:b;this.f=a;this.a=b;this.c=H();this.b=[]},hc=new Zb,mc=new function(){var a=X,b=H();this.b=a;this.a=b};I.omidBridge=new Z;new gc;\nif(I.frames&&I.document&&!('omid_v1_present'in I.frames)){var Ec;if(Ec=null==I.document.body)Ec='MutationObserver'in I;Ec?tc():I.document.body?sc():I.document.write('<iframe style=\"display:none\" id=\"omid_v1_present\" name=\"omid_v1_present\"></iframe>')};\n}).call(this, this);";
                                                            }
                                                        }
                                                        AdSessionContext adSessionContextCreateNativeAdSessionContext = AdSessionContext.createNativeAdSessionContext(h9.b, strA2, arrayList3, strE, str11);
                                                        wh.p.f(adSessionContextCreateNativeAdSessionContext, "createNativeAdSessionContext(...)");
                                                        map3.put("omidAdSession", new z9("native_video_ad", ImpressionType.VIEWABLE, adSessionContextCreateNativeAdSessionContext, false));
                                                        hc.b.put("deferred", Boolean.TRUE);
                                                        f5 f5Var6 = this.j;
                                                        if (f5Var6 != null) {
                                                            str3 = str;
                                                            str4 = str2;
                                                            try {
                                                                wh.p.f(str4, str3);
                                                                ((g5) f5Var6).a(str4, "OMID video ad session created and JavaScript resources injected");
                                                            } catch (Exception e3) {
                                                                e2 = e3;
                                                                f5 f5Var7 = this.j;
                                                                if (f5Var7 != null) {
                                                                    ((g5) f5Var7).b(str4, Ed.a(e2, j6.a(str4, str3, "Setting up impression tracking for OMID Native Video encountered an unexpected error: ")));
                                                                }
                                                                w5 w5Var = w5.a;
                                                                w5.d.a(c5.a(e2, "event"));
                                                            }
                                                            str5 = str3;
                                                            str6 = str4;
                                                            it = it2;
                                                            z2 = z;
                                                        }
                                                    }
                                                }
                                                it = it2;
                                                z2 = z;
                                                str5 = str;
                                                str6 = str2;
                                            } catch (Exception e4) {
                                                e2 = e4;
                                                str3 = str;
                                                str4 = str2;
                                            }
                                        } catch (Exception e5) {
                                            e2 = e5;
                                            str4 = str6;
                                            str3 = str;
                                        }
                                    } catch (Exception e6) {
                                        e2 = e6;
                                        str3 = str5;
                                        str4 = str6;
                                    }
                                } catch (Exception e7) {
                                    e2 = e7;
                                    str3 = str5;
                                    str4 = str6;
                                    z = z2;
                                }
                            } else {
                                String str12 = str5;
                                String str13 = str6;
                                z = z2;
                                f5 f5Var8 = this.j;
                                if (f5Var8 != null) {
                                    ((g5) f5Var8).c(str13, C0.a(str13, str12, "initOmidForNativeDisplayAd ", this));
                                }
                                try {
                                    byte bJ2 = J();
                                    str = str12;
                                    try {
                                        String strL2 = L();
                                        wh.p.d(strL2);
                                        JSONObject jSONObject2 = new JSONObject(strL2);
                                        AdConfig adConfig4 = this.b;
                                        wh.p.d(adConfig4);
                                        str2 = str13;
                                        try {
                                            x0 x0Var2 = this.u;
                                            if (x0Var2 == null) {
                                                mapA = null;
                                            } else {
                                                boolean z4 = p9.a;
                                                mapA = p9.a(x0Var2.h());
                                            }
                                            f5 f5Var9 = this.j;
                                            wh.p.g(jSONObject2, "pubContent");
                                            wh.p.g(adConfig4, "adConfig");
                                            try {
                                                D7 d7 = (D7) new P7(bJ2, jSONObject2, null, false, adConfig4, mapA, null, f5Var9).n("CONTAINER").get(0);
                                                if (contextT != null) {
                                                    ArrayList arrayList4 = new ArrayList();
                                                    for (u8 u8Var2 : d7.s) {
                                                        if (wh.p.b("OMID_VIEWABILITY", u8Var2.b) && (u8Var2 instanceof A9)) {
                                                            Map map4 = (Map) hc.a("macros", Map.class);
                                                            String strA5 = F0.a(((A9) u8Var2).g, map4);
                                                            String str14 = ((A9) u8Var2).h;
                                                            String strA6 = F0.a(u8Var2.d, map4);
                                                            if (y2.a(strA5) && y2.a(str14)) {
                                                                verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(str14, new URL(strA6), strA5);
                                                                wh.p.d(verificationScriptResourceCreateVerificationScriptResourceWithoutParameters);
                                                            } else {
                                                                verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(new URL(strA6));
                                                                wh.p.d(verificationScriptResourceCreateVerificationScriptResourceWithoutParameters);
                                                            }
                                                            arrayList4.add(verificationScriptResourceCreateVerificationScriptResourceWithoutParameters);
                                                        }
                                                    }
                                                    if (arrayList4.size() != 0) {
                                                        HashMap map5 = hc.b;
                                                        String strE2 = this.t.e();
                                                        String str15 = (String) hc.b.get("creativeType");
                                                        wh.p.g(arrayList4, "verificationScriptResources");
                                                        H9 h10 = G9.a;
                                                        h10.getClass();
                                                        wh.p.g(arrayList4, "verificationScriptResources");
                                                        Context contextD2 = Kb.d();
                                                        if (contextD2 == null) {
                                                            strA = ";(function(omidGlobal) {\n  'use strict';var n;function aa(a){var b=0;return function(){return b<a.length?{done:!1,value:a[b++]}:{done:!0}}}function p(a){var b='undefined'!=typeof Symbol&&Symbol.iterator&&a[Symbol.iterator];return b?b.call(a):{next:aa(a)}}function q(a){if(!(a instanceof Array)){a=p(a);for(var b,c=[];!(b=a.next()).done;)c.push(b.value);a=c}return a}var ba='function'==typeof Object.create?Object.create:function(a){function b(){}b.prototype=a;return new b},ca;\nif('function'==typeof Object.setPrototypeOf)ca=Object.setPrototypeOf;else{var da;a:{var ea={S:!0},fa={};try{fa.__proto__=ea;da=fa.S;break a}catch(a){}da=!1}ca=da?function(a,b){a.__proto__=b;if(a.__proto__!==b)throw new TypeError(a+' is not extensible');return a}:null}var ha=ca;\nfunction r(a,b){a.prototype=ba(b.prototype);a.prototype.constructor=a;if(ha)ha(a,b);else for(var c in b)if('prototype'!=c)if(Object.defineProperties){var d=Object.getOwnPropertyDescriptor(b,c);d&&Object.defineProperty(a,c,d)}else a[c]=b[c]}function ia(a){a=['object'==typeof window&&window,'object'==typeof self&&self,'object'==typeof global&&global,a];for(var b=0;b<a.length;++b){var c=a[b];if(c&&c.Math==Math)return c}return globalThis}\nvar t=ia(this),v='function'==typeof Object.defineProperties?Object.defineProperty:function(a,b,c){a!=Array.prototype&&a!=Object.prototype&&(a[b]=c.value)};function x(a,b){if(b){var c=t;a=a.split('.');for(var d=0;d<a.length-1;d++){var e=a[d];e in c||(c[e]={});c=c[e]}a=a[a.length-1];d=c[a];b=b(d);b!=d&&null!=b&&v(c,a,{configurable:!0,writable:!0,value:b})}}x('globalThis',function(a){return a||t});function y(a,b){return Object.prototype.hasOwnProperty.call(a,b)}\nvar ja='function'==typeof Object.assign?Object.assign:function(a,b){for(var c=1;c<arguments.length;c++){var d=arguments[c];if(d)for(var e in d)y(d,e)&&(a[e]=d[e])}return a};x('Object.assign',function(a){return a||ja});function ka(){ka=function(){};t.Symbol||(t.Symbol=la)}function ma(a,b){this.a=a;v(this,'description',{configurable:!0,writable:!0,value:b})}ma.prototype.toString=function(){return this.a};\nvar la=function(){function a(c){if(this instanceof a)throw new TypeError('Symbol is not a constructor');return new ma('jscomp_symbol_'+(c||'')+'_'+b++,c)}var b=0;return a}();function z(){ka();var a=t.Symbol.iterator;a||(a=t.Symbol.iterator=t.Symbol('Symbol.iterator'));'function'!=typeof Array.prototype[a]&&v(Array.prototype,a,{configurable:!0,writable:!0,value:function(){return na(aa(this))}});z=function(){}}function na(a){z();a={next:a};a[t.Symbol.iterator]=function(){return this};return a}\nx('WeakMap',function(a){function b(h){this.a=(g+=Math.random()+1).toString();if(h){h=p(h);for(var k;!(k=h.next()).done;)k=k.value,this.set(k[0],k[1])}}function c(){}function d(h){var k=typeof h;return'object'===k&&null!==h||'function'===k}function e(h){if(!y(h,l)){var k=new c;v(h,l,{value:k})}}function f(h){var k=Object[h];k&&(Object[h]=function(m){if(m instanceof c)return m;e(m);return k(m)})}if(function(){if(!a||!Object.seal)return!1;try{var h=Object.seal({}),k=Object.seal({}),m=new a([[h,2],[k,\n3]]);if(2!=m.get(h)||3!=m.get(k))return!1;m.delete(h);m.set(k,4);return!m.has(h)&&4==m.get(k)}catch(u){return!1}}())return a;var l='$jscomp_hidden_'+Math.random();f('freeze');f('preventExtensions');f('seal');var g=0;b.prototype.set=function(h,k){if(!d(h))throw Error('Invalid WeakMap key');e(h);if(!y(h,l))throw Error('WeakMap key fail: '+h);h[l][this.a]=k;return this};b.prototype.get=function(h){return d(h)&&y(h,l)?h[l][this.a]:void 0};b.prototype.has=function(h){return d(h)&&y(h,l)&&y(h[l],this.a)};\nb.prototype.delete=function(h){return d(h)&&y(h,l)&&y(h[l],this.a)?delete h[l][this.a]:!1};return b});\nx('Map',function(a){function b(){var g={};return g.A=g.next=g.head=g}function c(g,h){var k=g.a;return na(function(){if(k){for(;k.head!=g.a;)k=k.A;for(;k.next!=k.head;)return k=k.next,{done:!1,value:h(k)};k=null}return{done:!0,value:void 0}})}function d(g,h){var k=h&&typeof h;'object'==k||'function'==k?f.has(h)?k=f.get(h):(k=''+ ++l,f.set(h,k)):k='p_'+h;var m=g.b[k];if(m&&y(g.b,k))for(g=0;g<m.length;g++){var u=m[g];if(h!==h&&u.key!==u.key||h===u.key)return{id:k,list:m,index:g,s:u}}return{id:k,list:m,\nindex:-1,s:void 0}}function e(g){this.b={};this.a=b();this.size=0;if(g){g=p(g);for(var h;!(h=g.next()).done;)h=h.value,this.set(h[0],h[1])}}if(function(){if(!a||'function'!=typeof a||!a.prototype.entries||'function'!=typeof Object.seal)return!1;try{var g=Object.seal({x:4}),h=new a(p([[g,'s']]));if('s'!=h.get(g)||1!=h.size||h.get({x:4})||h.set({x:4},'t')!=h||2!=h.size)return!1;var k=h.entries(),m=k.next();if(m.done||m.value[0]!=g||'s'!=m.value[1])return!1;m=k.next();return m.done||4!=m.value[0].x||\n't'!=m.value[1]||!k.next().done?!1:!0}catch(u){return!1}}())return a;z();var f=new WeakMap;e.prototype.set=function(g,h){g=0===g?0:g;var k=d(this,g);k.list||(k.list=this.b[k.id]=[]);k.s?k.s.value=h:(k.s={next:this.a,A:this.a.A,head:this.a,key:g,value:h},k.list.push(k.s),this.a.A.next=k.s,this.a.A=k.s,this.size++);return this};e.prototype.delete=function(g){g=d(this,g);return g.s&&g.list?(g.list.splice(g.index,1),g.list.length||delete this.b[g.id],g.s.A.next=g.s.next,g.s.next.A=g.s.A,g.s.head=null,\nthis.size--,!0):!1};e.prototype.clear=function(){this.b={};this.a=this.a.A=b();this.size=0};e.prototype.has=function(g){return!!d(this,g).s};e.prototype.get=function(g){return(g=d(this,g).s)&&g.value};e.prototype.entries=function(){return c(this,function(g){return[g.key,g.value]})};e.prototype.keys=function(){return c(this,function(g){return g.key})};e.prototype.values=function(){return c(this,function(g){return g.value})};e.prototype.forEach=function(g,h){for(var k=this.entries(),m;!(m=k.next()).done;)m=\nm.value,g.call(h,m[1],m[0],this)};e.prototype[Symbol.iterator]=e.prototype.entries;var l=0;return e});x('Object.values',function(a){return a?a:function(b){var c=[],d;for(d in b)y(b,d)&&c.push(b[d]);return c}});\nx('Set',function(a){function b(c){this.a=new Map;if(c){c=p(c);for(var d;!(d=c.next()).done;)this.add(d.value)}this.size=this.a.size}if(function(){if(!a||'function'!=typeof a||!a.prototype.entries||'function'!=typeof Object.seal)return!1;try{var c=Object.seal({x:4}),d=new a(p([c]));if(!d.has(c)||1!=d.size||d.add(c)!=d||1!=d.size||d.add({x:4})!=d||2!=d.size)return!1;var e=d.entries(),f=e.next();if(f.done||f.value[0]!=c||f.value[1]!=c)return!1;f=e.next();return f.done||f.value[0]==c||4!=f.value[0].x||\nf.value[1]!=f.value[0]?!1:e.next().done}catch(l){return!1}}())return a;z();b.prototype.add=function(c){c=0===c?0:c;this.a.set(c,c);this.size=this.a.size;return this};b.prototype.delete=function(c){c=this.a.delete(c);this.size=this.a.size;return c};b.prototype.clear=function(){this.a.clear();this.size=0};b.prototype.has=function(c){return this.a.has(c)};b.prototype.entries=function(){return this.a.entries()};b.prototype.values=function(){return this.a.values()};b.prototype.keys=b.prototype.values;\nb.prototype[Symbol.iterator]=b.prototype.values;b.prototype.forEach=function(c,d){var e=this;this.a.forEach(function(f){return c.call(d,f,f,e)})};return b});x('Object.is',function(a){return a?a:function(b,c){return b===c?0!==b||1/b===1/c:b!==b&&c!==c}});x('Array.prototype.includes',function(a){return a?a:function(b,c){var d=this;d instanceof String&&(d=String(d));var e=d.length;c=c||0;for(0>c&&(c=Math.max(c+e,0));c<e;c++){var f=d[c];if(f===b||Object.is(f,b))return!0}return!1}});\nx('Object.entries',function(a){return a?a:function(b){var c=[],d;for(d in b)y(b,d)&&c.push([d,b[d]]);return c}});\nvar A={qa:'loaded',xa:'start',ka:'firstQuartile',sa:'midpoint',ya:'thirdQuartile',ia:'complete',ta:'pause',va:'resume',ha:'bufferStart',ga:'bufferFinish',wa:'skipped',Aa:'volumeChange',ua:'playerStateChange',da:'adUserInteraction'},oa={na:'generic',za:'video',ra:'media'},pa={R:'native',oa:'html',P:'javascript'},qa={R:'native',P:'javascript',NONE:'none'},sa={ma:'full',ja:'domain',pa:'limited'},ta={fa:'backgrounded',la:'foregrounded'},ua={ea:'app',Ba:'web'};function B(a,b){this.x=null!=a.x?a.x:a.left;this.y=null!=a.y?a.y:a.top;this.width=a.width;this.height=a.height;this.endX=this.x+this.width;this.endY=this.y+this.height;this.adSessionId=a.adSessionId||void 0;this.isFriendlyObstructionFor=a.isFriendlyObstructionFor||[];this.b=a.friendlyObstructionClass||void 0;this.c=a.friendlyObstructionPurpose||void 0;this.f=a.friendlyObstructionReason||void 0;this.clipsToBounds=void 0!==a.clipsToBounds?!0===a.clipsToBounds:!0;this.g=void 0!==a.hasWindowFocus?!0===\na.hasWindowFocus:!0;this.notVisibleReason=a.notVisibleReason||void 0;this.childViews=a.childViews||[];this.isCreative=a.isCreative||!1;this.a=b}function va(a){var b={};return b.width=a.width,b.height=a.height,b}function C(a){var b={};return Object.assign({},va(a),(b.x=a.x,b.y=a.y,b))}function wa(a){var b=C(a),c={};return Object.assign({},b,(c.endX=a.endX,c.endY=a.endY,c))}function xa(a,b,c){a.x+=b;a.y+=c;a.endX+=b;a.endY+=c}\nB.prototype.J=function(a){if(null==a)return!1;a=C(a);var b=a.y,c=a.width,d=a.height;return this.x===a.x&&this.y===b&&this.width===c&&this.height===d};function ya(a){return a.width*a.height}function za(a){return 0===a.width||0===a.height};function Aa(a,b){var c=0;if(0<b.length){var d=Ba(a,b);a=d.ba;d=d.ca;for(var e=0;e<a.length-1;e++)for(var f=(a[e]+(a[e]+1))/2,l=a[e+1]-a[e],g=0;g<d.length-1;g++){for(var h=(d[g]+(d[g]+1))/2,k=d[g+1]-d[g],m=!1,u=0;u<b.length;u++){var w=C(b[u]);if(w.x<f&&w.x+w.width>f&&w.y<h&&w.y+w.height>h){m=!0;break}}m&&(c+=Math.round(l)*Math.round(k))}}return c}\nfunction Ba(a,b){a=C(a);for(var c=[],d=[],e=0;e<b.length;e++){var f=C(b[e]);f=Ca(a,f);Da(c,f.x);Da(c,f.endX);Da(d,f.y);Da(d,f.endY)}c=c.sort(function(l,g){return l-g});d=d.sort(function(l,g){return l-g});return{ba:c,ca:d}}function Ca(a,b){return{x:Math.max(a.x,b.x),y:Math.max(a.y,b.y),endX:Math.min(a.x+a.width,b.x+b.width),endY:Math.min(a.y+a.height,b.y+b.height)}}function Da(a,b){-1===a.indexOf(b)&&a.push(b)};function Ea(){this.b=this.a=this.v=this.l=this.g=this.j=void 0;this.m=0;this.h=[];this.o=[];this.u=0;this.i=[];this.c=[];this.f=[]}Ea.prototype.J=function(a){return null==a?!1:JSON.stringify(Fa(this))===JSON.stringify(Fa(a))};\nfunction Fa(a){var b=[],c=[],d={viewport:a.j,adView:{percentageInView:a.m,pixelsInView:a.u,reasons:a.f},declaredFriendlyObstructions:a.h.length};if(void 0!==a.a){d.adView.geometry=C(a.a);d.adView.geometry.pixels=ya(a.a);d.adView.onScreenGeometry=C(a.b);d.adView.onScreenGeometry.pixels=Math.max(0,ya(a.b)-Aa(a.b,a.c));for(var e=0;e<a.c.length;e++)b.push(C(a.c[e]));for(e=0;e<a.o.length;e++){var f=a.o[e],l=f,g={};l.b&&(g.obstructionClass=l.b);l.c&&(g.obstructionPurpose=l.c);l.f&&(g.obstructionReason=\nl.f);f=Ca(a.a,f);c.push(Object.assign({},{x:f.x,y:f.y,width:f.endX-f.x,height:f.endY-f.y},g))}d.adView.onScreenGeometry.obstructions=b;d.adView.onScreenGeometry.friendlyObstructions=c;void 0!==a.l&&void 0!==a.v&&(d.adView.containerGeometry=C(a.l),d.adView.onScreenContainerGeometry=C(a.v),d.adView.measuringElement=!0)}return d}function Ga(a,b){b=va(b);a.j={};a.j.width=b.width;a.j.height=b.height;a.g={};a.g.x=0;a.g.y=0;a.g.width=b.width;a.g.height=b.height;a.g.endX=b.width;a.g.endY=b.height}\nfunction Ha(){return{x:0,y:0,endX:0,endY:0,width:0,height:0}}function Ia(a,b){var c={};c.x=Math.max(a.x,b.x);c.y=Math.max(a.y,b.y);c.endX=Math.min(a.endX,b.endX);c.endY=Math.min(a.endY,b.endY);c.width=Math.max(0,c.endX-c.x);c.height=Math.max(0,c.endY-c.y);return c}function Ja(a,b){return.01<b.width-a.width||.01<b.height-a.height}function Ka(a){if(-1!==a.f.indexOf('backgrounded'))a.m=0,a.u=0;else{var b=ya(a.a);if(0!==b){var c=Math.max(0,ya(a.b)-Aa(a.b,a.c));a.m=Math.round(c/b*100);a.u=c}}}\nfunction La(a,b){if(za(b)||!a.b)b=!1;else{var c=wa(a.b),d=c.y,e=c.endX;a=c.endY;var f=b.endX;c=c.x;(f=f<c||.01>Math.abs(f-c))||(f=b.x,f=f>e||.01>Math.abs(f-e));(e=f)||(e=b.endY,e=e<d||.01>Math.abs(e-d));(d=e)||(b=b.y,d=b>a||.01>Math.abs(b-a));b=!d}return b}function D(a,b){for(var c=!1,d=0;d<a.f.length;d++)a.f[d]===b&&(c=!0);c||a.f.push(b)};function Ma(a,b,c,d,e){var f=new Ea;b=new B(b,!1);Ga(f,b);Na(a,b,f,d);if(!e)return f.f=['unmeasurable'],f.j=void 0,f.m=0,f.c=[],f.a&&(a=f.a,c={},a=new B((c.x=0,c.y=0,c.width=a.width,c.height=a.height,c),a.a),f.a=a),f.b=Ha(),f;if('backgrounded'===c)D(f,'backgrounded');else if(void 0!==f.a){for(a=0;a<f.h.length;a++)La(f,f.h[a])&&f.o.push(f.h[a]);for(a=0;a<f.i.length;a++){if(c=La(f,f.i[a])){a:{c=f.i[a];for(d=0;d<f.c.length;d++)if(f.c[d].J(c)){c=!0;break a}c=!1}c=!c}c&&(D(f,'obstructed'),f.c.push(f.i[a]))}Ka(f)}else D(f,\n'notFound');return f}\nfunction Na(a,b,c,d){var e=b.isCreative?!0:b.adSessionId===d;if(e){c.a=b;var f=wa(c.a);a=Ia(c.g,f);var l=c.a;'notAttached'===l.notVisibleReason||'noWindowFocus'===l.notVisibleReason||'noAdView'===l.notVisibleReason?(D(c,'notFound'),c.b=new B(Ha(),!1)):(l=c.a,'viewInvisible'===l.notVisibleReason||'viewGone'===l.notVisibleReason||'viewNotVisible'===l.notVisibleReason||'viewAlphaZero'===l.notVisibleReason||'viewHidden'===l.notVisibleReason||void 0!==c.a.notVisibleReason||za(c.a)?(D(c,'hidden'),c.b=new B(Ha(),\n!1)):(c.a.g||(D(c,'backgrounded'),D(c,'noWindowFocus')),Ja(a,f)&&D(c,'clipped'),c.b=new B(a,!1)))}else if(f=!0,b.a&&(f=-1!==b.isFriendlyObstructionFor.indexOf(d)?!1:!1===b.clipsToBounds),f){l=b.childViews;for(var g=0;g<l.length;g++)f=void 0!==c.a,Na(a,new B(l[g],f),c,d)}e||void 0===c.a||(b.a?-1!==b.isFriendlyObstructionFor.indexOf(d)?c.h.push(b):c.i.push(b):(e=wa(b),d=wa(c.b),C(c.b),!za(c.b)&&b.clipsToBounds&&(b=Ia(d,e),Ja(b,d)&&(D(c,'clipped'),c.b=new B(b,!1)))))};function Oa(a,b){this.y=this.x=0;this.width=a;this.height=b};function Pa(){return{apiVersion:'1.0',accessMode:'limited',environment:'app',omidJsInfo:{omidImplementer:'omsdk',serviceVersion:'1.3.37-iab3566'}}}function Qa(){this.adSessionId=null;this.c=Pa();this.o=null;this.m='foregrounded';this.l=this.i='none';this.j=this.g=this.f=this.h=this.a=this.b=this.B=this.u=null;this.C=!0;this.v=new Map}var G;function H(){G||(G=new Qa);return G};var I=function(){if('undefined'!==typeof omidGlobal&&omidGlobal)return omidGlobal;if('undefined'!==typeof global&&global)return global;if('undefined'!==typeof window&&window)return window;if('undefined'!==typeof globalThis&&globalThis)return globalThis;var a=Function('return this')();if(a)return a;throw Error('Could not determine global object context.');}();function Ra(a,b){this.a=a;this.b=b}t.Object.defineProperties(Ra.prototype,{event:{configurable:!0,enumerable:!0,get:function(){return this.a}},origin:{configurable:!0,enumerable:!0,get:function(){return this.b}}});function J(a){for(var b=[],c=0;c<arguments.length;++c)b[c]=arguments[c];Sa(function(){throw new (Function.prototype.bind.apply(Error,[null,'Could not complete the test successfully - '].concat(q(b))));},function(){return console.error.apply(console,q(b))})}function Ta(a){for(var b=[],c=0;c<arguments.length;++c)b[c]=arguments[c];Sa(function(){},function(){return console.error.apply(console,q(b))})}\nfunction Sa(a,b){'undefined'!==typeof jasmine&&jasmine?a():'undefined'!==typeof console&&console&&console.error&&b()};function Ua(){this.f=[];this.b=[];this.c=[];this.g=[];this.i={};this.a=H()}function Va(a){a.f=[];a.b=[];a.c=[];a.g=[];a.i={};G.adSessionId=null;G.c=Pa();G.o=null;G.G=void 0;G.K=void 0;G.H=null;G.I=null;G.D=null;G.m='foregrounded';G.i='none';G.l='none';G.u=null;G.B=null;G.b=null;G.a=null;G.h=null;G.f=null;G.g=null;G.j=null;G.C=!0;G.v=new Map}\nfunction Wa(a,b){void 0!==a.a&&a.a.adSessionId&&!1!==Xa(a,b)&&a.c.filter(function(c){return c.type===b.event.type}).forEach(function(c){return a.h(c.F,b.event)})}function Ya(a,b){a.f.push(b);Wa(a,b)}function Za(a,b,c){void 0!==a.a&&a.a.adSessionId&&a.f.filter(function(d){return d.event.type===b&&Xa(a,d)}).map(function(d){return d.event}).forEach(c)}\nfunction Xa(a,b){var c=b.event.type,d=-1!==Object.values(A).indexOf(c)&&'volumeChange'!==c;return'impression'===c||'loaded'===c&&a.a.a?b.origin===H().l:d?b.origin===H().i:!0}function $a(a,b,c){'media'===b||'video'===b?ab(a,c):(a.c.push({type:b,F:c}),Za(a,b,c))}function ab(a,b){Object.keys(A).forEach(function(c){c=A[c];a.c.push({type:c,F:b});Za(a,c,b)})}function bb(a,b,c,d){var e={O:c,L:d,F:b};a.g.push(e);a.b.forEach(function(f){var l=cb(f);'sessionStart'===f.event.type&&db(a,l,e);a.h(b,l)})}\nfunction eb(a,b,c){var d=K(a,'sessionError','native',{errorType:b,message:c});a.b.push(d);a.g.forEach(function(e){a.h(e.F,d.event)})}function fb(a,b){a.i=Object.assign(a.i,b);b=a.a.c;if(void 0!==b){b=Object.assign({},gb(a,hb(a,{context:b}),!0),{supportsLoadedEvent:!!a.a.a||'video'==a.a.b});Object.assign(b,{pageUrl:null,contentUrl:a.a.o});var c=K(a,'sessionStart','native',b);a.b.push(c);a.g.forEach(function(d){var e=d.F,f=cb(c);db(a,f,d);a.h(e,f)},a);ib(a)}}\nfunction db(a,b,c){c.O&&(b.data.verificationParameters=a.i[c.O]);c.L&&(c=a.a.v.get(c.L))&&(b.data.verificationParameters=c.verificationParameters,b.data.context.accessMode=c.accessMode,'full'===c.accessMode&&(a.a.g&&(b.data.context.videoElement=a.a.g),a.a.f&&(b.data.context.slotElement=a.a.f)))}function jb(a){var b=a.g,c=K(a,'sessionFinish','native');a.b.push(c);var d=a.a.c;d&&'native'==d.adSessionType||Va(a);b.forEach(function(e){return a.h(e.F,c.event)})}\nUa.prototype.h=function(a,b){for(var c=[],d=1;d<arguments.length;++d)c[d-1]=arguments[d];try{a.apply(null,q(c))}catch(e){Ta(e)}};function kb(a,b){var c=(c=H().D)?Fa(c):void 0;c=gb(a,hb(a,c));Ya(a,K(a,'impression',b,c))}function lb(a,b,c){if(a.a.a||'display'!=a.a.b)b=K(a,'loaded',b,gb(a,hb(a,void 0===c?null:c))),Ya(a,b)}\nfunction mb(a,b,c,d){'start'!==b&&'volumeChange'!==b||null!=(d&&d.deviceVolume)||(d.deviceVolume=a.a.u);if(d&&('start'===b||'volumeChange'===b)){var e=d.videoPlayerVolume,f=d.mediaPlayerVolume;null!=e?(Object.assign(d,{mediaPlayerVolume:e}),a.a.B=e):null!=f&&(Object.assign(d,{videoPlayerVolume:f}),a.a.B=f)}Ya(a,K(a,b,c,d))}\nfunction ib(a){var b=a.f.filter(function(f){return Object.values(A).includes(f.event.type)&&'video'==a.a.b&&f.origin===a.a.i||'loaded'==f.event.type&&'display'==a.a.b&&f.origin===a.a.l?!0:!1}).map(function(f){return f.event}),c=a.a.adSessionId||'',d={};b=p(b);for(var e=b.next();!e.done;d={w:d.w},e=b.next()){d.w=e.value;d.w.adSessionId||(d.w.adSessionId=c);if('loaded'==d.w.type){if(!a.a.a&&'display'==a.a.b)continue;d.w.data=gb(a,hb(a,d.w.data))}a.c.filter(function(f){return function(l){return l.type===\nf.w.type}}(d)).forEach(function(f){return function(l){return l.F(f.w)}}(d))}}function nb(a,b,c){a:{c=new Set(c);a=p(a.f.concat(a.b));for(var d=a.next();!d.done;d=a.next())if(d=d.value,c.has(d.event.type)&&d.origin!=b){b=!0;break a}b=!1}return b?(J('Event owner cannot be registered after its events have already been published.'),!1):!0}function ob(a,b){nb(a,b,Object.values(A))&&L(a,b)&&(a.a.i=b)}function pb(a,b){nb(a,b,['impression'])&&qb(a,b)&&(a.a.l=b)}\nfunction qb(a,b){var c=a.a.l;return'none'!=c&&c!=b?(J('Impression event is owned by '+(a.a.l+', not ')+(b+'.')),!1):!0}function L(a,b){var c=a.a.i;return'none'!=c&&c!=b?(J('Media events are owned by '+(a.a.i+', not '+b+'.')),!1):!0}function gb(a,b,c){c=void 0===c?!1:c;b=Object.assign({},b);a.a.b&&Object.assign(b,{mediaType:a.a.b});a.a.a&&(c||'definedByJavaScript'!==a.a.a)&&Object.assign(b,{creativeType:a.a.a});return b}function hb(a,b){return a.a.h?Object.assign({},b,{impressionType:a.a.h}):b}\nfunction K(a,b,c,d){return new Ra({adSessionId:a.a.adSessionId||'',timestamp:(new Date).getTime(),type:b,data:d},c)}function cb(a){a=a.event;return{adSessionId:a.adSessionId,timestamp:a.timestamp,type:a.type,data:a.data}};function rb(a,b,c){'container'===b&&void 0!==a.a.G&&void 0!==a.a&&null!=a.a.adSessionId&&(a.a.H=Ma(a.c,a.a.G,a.a.m,a.a.adSessionId,!0));b=a.a;var d=b.H,e=b.I;if(d)if(e){b=new Ea;var f=d.j,l=d.a,g=d.b,h=e.a,k=e.b;f&&l&&g&&h&&k&&(Ga(b,f),b.l=new B(l,!1),b.v=new B(g,!1),b.i=Object.assign([],d.i),b.c=Object.assign([],d.c),b.h=Object.assign([],d.h),b.o=Object.assign([],d.o),b.f=Object.assign([],e.f,d.f),d=b.l.x,e=b.l.y,h=new B(h,!1),k=new B(k,!1),xa(h,d,e),xa(k,d,e),b.a=h,b.b=Ia(k,g),Ka(b))}else b=d;else b=\nnull;g=a.a.D;if(b&&!b.J(g)||c)g=Fa(b),c&&(g.adView.reasons=g.adView.reasons||[c]),c=a.b,'audio'!=c.a.a&&Ya(c,K(c,'geometryChange','native',g)),a.a.D=b};function M(a){return'object'===typeof a}function sb(a){return'number'===typeof a&&!isNaN(a)&&0<=a}function N(a){return'string'===typeof a}function O(a,b){return N(a)&&-1!==Object.values(b).indexOf(a)}function tb(a){return!(!a||!a.tagName||'iframe'!==a.tagName.toLowerCase())};function P(a,b,c){this.f=a;this.K=b;this.G=c;this.c=H();this.b=null;this.a=this.g=this.u=void 0;this.I=!0;this.B=void 0;Q(this)}function Q(a){if(!a.b){var b;a:{if((b=a.f.document)&&b.getElementsByClassName&&(b=b.getElementsByClassName('omid-element'))){if(1==b.length){b=b[0];break a}1<b.length&&a.I&&(eb(a.G,'generic',\"More than one element with 'omid-element' class name.\"),a.I=!1)}b=null}if(b&&b.tagName&&'video'===b.tagName.toLowerCase())a.c.g=b;else if(b&&b.tagName)a.c.f=b;else return;ub(a)}}\nfunction ub(a){a.c.g?(a.b=a.c.g,a.i()):a.c.f&&(a.b=a.c.f,tb(a.b)?a.c.j&&a.i():a.i())}function vb(a){a.a&&(tb(a.b)?a.c.j&&(a.D(),wb(a)):(a.D(),wb(a)))}P.prototype.m=function(){this.B&&(this.f.document.removeEventListener('visibilitychange',this.B),this.B=void 0)};P.prototype.i=function(){};function wb(a){a.u&&(a.c.I=a.u,rb(a.K,'creative'))}function xb(a){if(a.a&&a.c.j){var b=new B(a.c.j,!1);xa(b,a.a.x,a.a.y);b.clipsToBounds=!0;return b}};function yb(a,b,c){return zb(a,'setInterval')(b,c)}function Ab(a,b){zb(a,'clearInterval')(b)}function Bb(a,b){zb(a,'clearTimeout')(b)}function zb(a,b){return a.a&&a.a[b]?a.a[b]:Cb(a,b)}\nfunction Db(a,b,c,d){if(a.a.document&&a.a.document.body){var e=a.a.document.createElement('img');e.width=1;e.height=1;e.style.display='none';e.src=b;c&&e.addEventListener('load',function(){return c()});d&&e.addEventListener('error',function(){return d()});a.a.document.body.appendChild(e)}else Cb(a,'sendUrl')(b,c,d)}function Cb(a,b){if(a.a&&a.a.omidNative&&a.a.omidNative[b])return a.a.omidNative[b].bind(a.a.omidNative);throw Error('Native interface method \"'+b+'\" not found.');};function R(a,b,c,d,e){P.call(this,a,c,e);this.l=b;this.h=void 0;this.j=d}r(R,P);R.prototype.m=function(){void 0!==this.h&&(Ab(this.j,this.h),this.h=void 0);P.prototype.m.call(this)};R.prototype.i=function(){var a=this;P.prototype.i.call(this);null==this.b?this.h=void 0:void 0===this.h&&(this.h=yb(this.j,function(){return Eb(a)},200),Eb(this))};\nR.prototype.D=function(){if(this.g){var a=xb(this);if(a){this.a.isCreative=!1;a.isCreative=!0;for(var b=!1,c=0;c<this.a.childViews.length;c++)if(this.a.childViews[c].isCreative){this.a.childViews[c]=a;b=!0;break}b||this.a.childViews.push(a)}else this.a.isCreative=!0;this.u=Ma(this.l,this.g,this.c.m,this.c.adSessionId,this.C())}};R.prototype.C=function(){return!0};\nfunction Eb(a){if(void 0!==a.h){b:{try{var b=a.f.top;var c=0<=b.innerHeight&&0<=b.innerWidth;break b}catch(d){}c=!1}c?(c=a.f.top,c=new B(new Oa(c.innerWidth,c.innerHeight),!1)):c=new B(new Oa(0,0),!1);b=a.b.getBoundingClientRect();if(null==b.x||isNaN(b.x))b.x=b.left;if(null==b.y||isNaN(b.y))b.y=b.top;b=new B(b,!1);c.J(a.g)&&b.J(a.a)||(a.a=b,a.a.clipsToBounds=!0,a.g=c,a.g.childViews.push(a.a),vb(a))}};function S(a,b,c,d){P.call(this,a,c,d);this.o=this.j=this.l=this.h=void 0;this.H=!1;this.v=void 0}r(S,P);S.prototype.m=function(){this.h&&this.h.disconnect();Fb(this);P.prototype.m.call(this)};S.prototype.i=function(){P.prototype.i.call(this);this.b&&(this.h||(this.h=Gb(this)),Hb(this),Ib(this.b)&&Jb(this))};\nS.prototype.D=function(){if(this.a&&this.v){var a=xb(this);if(a){var b=a;var c=this.v;var d=Math.max(a.x,c.x);var e=Math.max(a.y,c.y),f=Math.min(a.endX,c.endX);a=Math.min(a.endY,c.endY);f<=d||a<=e?d=null:(c={},d=new B((c.x=d,c.y=e,c.width=Math.abs(f-d),c.height=Math.abs(a-e),c),!1));d||(d=new B({x:0,y:0,width:0,height:0},!1))}else b=this.a,d=this.v;e=new Ea;this.g&&Ga(e,this.g);e.a=b;e.b=d;Ka(e);this.H?za(e.a)?D(e,'hidden'):100===e.m||D(e,'clipped'):D(e,'viewport');this.u=e}};S.prototype.C=function(){return!0};\nfunction Fb(a){a.l&&(a.l.disconnect(),a.l=void 0);a.j&&(a.j.disconnect(),a.j=void 0);a.o&&((0,a.f.removeEventListener)('resize',a.o),a.o=void 0)}function Hb(a){a.h&&a.b&&(a.h.unobserve(a.b),a.h.observe(a.b))}function Ib(a){a=a.getBoundingClientRect();return 0==a.width||0==a.height}\nfunction Gb(a){return new a.f.IntersectionObserver(function(b){try{if(b.length){for(var c,d=b[0],e=1;e<b.length;e++)b[e].time>d.time&&(d=b[e]);c=d;a.g=Kb(c.rootBounds);a.a=Kb(c.boundingClientRect);a.v=Kb(c.intersectionRect);a.H=!!c.isIntersecting;vb(a)}}catch(f){a.m(),eb(a.G,'generic','Problem handling IntersectionObserver callback: '+f.message)}},{root:null,rootMargin:'0px',threshold:[0,.1,.2,.3,.4,.5,.6,.7,.8,.9,1]})}\nfunction Jb(a){a.f.ResizeObserver?a.l||(a.l=Lb(a,function(){return Mb(a)}),a.l.observe(a.b)):(a.o||(a.o=function(){return Mb(a)},(0,a.f.addEventListener)('resize',a.o)),a.j||(a.j=new MutationObserver(function(){return Mb(a)}),a.j.observe(a.b,{childList:!1,attributes:!0,subtree:!1})))}function Mb(a){a.b&&!Ib(a.b)&&(Hb(a),Fb(a))}function Lb(a,b){return new a.f.ResizeObserver(b)}function Kb(a){if(a&&null!==a.x&&null!==a.y&&null!==a.width&&null!==a.height)return new B(a,!1)};function Nb(a){return a&&M(a)?Object.entries(a).reduce(function(b,c){var d=p(c);c=d.next().value;d=d.next().value;return b&&N(c)&&null!=d&&M(d)&&N(d.resourceUrl)},!0):!1};function T(a,b,c,d){this.b=a;this.method=b;this.version=c;this.a=d}function Pb(a){return!!a&&void 0!==a.omid_message_guid&&void 0!==a.omid_message_method&&void 0!==a.omid_message_version&&'string'===typeof a.omid_message_guid&&'string'===typeof a.omid_message_method&&'string'===typeof a.omid_message_version&&(void 0===a.omid_message_args||void 0!==a.omid_message_args)}function Qb(a){return new T(a.omid_message_guid,a.omid_message_method,a.omid_message_version,a.omid_message_args)}\nfunction Rb(a){var b={};b=(b.omid_message_guid=a.b,b.omid_message_method=a.method,b.omid_message_version=a.version,b);void 0!==a.a&&(b.omid_message_args=a.a);return b};function Sb(a){this.c=a};function U(a){this.c=a;this.handleExportedMessage=U.prototype.f.bind(this)}r(U,Sb);U.prototype.b=function(a,b){b=void 0===b?this.c:b;if(!b)throw Error('Message destination must be defined at construction time or when sending the message.');b.handleExportedMessage(Rb(a),this)};U.prototype.f=function(a,b){Pb(a)&&this.a&&this.a(Qb(a),b)};function Tb(a){return Ub(a,'SessionService.')}function Ub(a,b){return(a=a.match(new RegExp('^'+b+'(.*)')))&&a[1]};function Vb(a,b){this.c=b=void 0===b?I:b;var c=this;a.addEventListener('message',function(d){if('object'===typeof d.data){var e=d.data;Pb(e)&&d.source&&c.a&&c.a(Qb(e),d.source)}})}r(Vb,Sb);Vb.prototype.b=function(a,b){b=void 0===b?this.c:b;if(!b)throw Error('Message destination must be defined at construction time or when sending the message.');b.postMessage(Rb(a),'*')};function Wb(){return'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g,function(a){var b=16*Math.random()|0;return'y'===a?(b&3|8).toString(16):b.toString(16)})};function Xb(a){if(!a.a||!a.a.document)throw Error('OMID Service Script is not running within a window.');var b=a.b;a.b=[];b.forEach(function(c){try{var d=a.c.C?'limited':'full',e=O(c.accessMode,sa)?c.accessMode:null;var f=e?'full'==e&&'limited'==d?d:'domain'==e?'limited':e:d;c.accessMode=f;a:{var l=c.resourceUrl,g=a.a.location.origin;try{var h=new URL(l,g);break a}catch(V){}try{h=new URL(l);break a}catch(V){}h=null}if(d=h){var k=Wb(),m=a.a.document,u=m.createElement('iframe');u.id='omid-verification-script-frame-'+\nk;u.style.display='none';['full','limited'].includes(f)?u.srcdoc=\"<html><head>\\n<script type=\\\"text/javascript\\\">window['omidVerificationProperties'] = {\\n'serviceWindow': window.parent,\\n'injectionSource': 'app',\\n'injectionId': '\"+(k+'\\',\\n};\\x3c/script>\\n<script type=\"text/javascript\" src=\"')+d.href+'\">\\x3c/script>\\n</head><body></body></html>':'domain'==f&&(u.src=Yb(a,k,d).href);['domain','limited'].includes(f)&&(u.sandbox='allow-scripts');m.body.appendChild(u);var w=c.vendorKey,E=c.verificationParameters;\nw=void 0===w?'':w;E=void 0===E?'':E;w&&'string'===typeof w&&''!==w&&E&&'string'===typeof E&&''!==E&&(a.f.i[w]=E);a.c.v.set(k,c)}}catch(V){Ta('OMID verification script '+c.resourceUrl+' failed to load: '+V)}})}\nfunction Yb(a,b,c){var d='/.well-known/omid/omloader-v1.html#';(new Map([['verificationScriptUrl',c.href],['injectionId',b]])).forEach(function(e,f){d+=encodeURIComponent(f)+'='+encodeURIComponent(e)+'&'});b=null;try{b=new URL(d,a.a.parent.location.origin)}catch(e){throw Error('OMID Service Script cannot access the parent window.');}return b};function Zb(){var a=$b,b=ac,c=this;this.c=X;this.b=a;this.a=H();this.g=b;this.f=!1;this.registerSessionObserver(function(d){return bc(c,d)})}n=Zb.prototype;n.registerSessionObserver=function(a){bb(this.c,a)};n.setSlotElement=function(a){a&&a.tagName?(this.a.f=a,this.b&&ub(this.b)):J('setSlotElement called with a non-HTMLElement.  It will be ignored.')};n.setElementBounds=function(a){this.a.j=a;this.b&&ub(this.b);this.b&&vb(this.b)};n.error=function(a,b){eb(this.c,a,b)};\nn.registerAdEvents=function(){pb(this.c,'javascript')};n.registerMediaEvents=function(){ob(this.c,'javascript')};function Y(a,b,c){'impression'==b?qb(a.c,'javascript')&&(kb(a.c,'javascript'),a.b&&Q(a.b)):('loaded'==b?(c=void 0===c?null:c,L(a.c,'javascript')&&lb(a.c,'javascript',c)):L(a.c,'javascript')&&mb(a.c,b,'javascript',c),['loaded','start'].includes(b)&&a.b&&Q(a.b))}n.injectVerificationScriptResources=function(a){var b=this.g;b.b.push.apply(b.b,q(a));if(this.f)try{Xb(this.g)}catch(c){J(c.message)}};\nn.setCreativeType=function(a,b){b=void 0===b?null:b;if(!this.a.b||this.a.a)this.a.a=a,'video'==a||'audio'==a?this.a.b='video':'htmlDisplay'==a||'nativeDisplay'==a?this.a.b='display':'definedByJavaScript'==a&&b&&(this.a.b='none'==b?'display':'video')};n.setImpressionType=function(a){if(!this.a.b||this.a.a)this.a.h=a};\nfunction bc(a,b){if('sessionStart'===b.type){a.f=!0;try{Xb(a.g)}catch(c){J(c.message)}}'sessionFinish'===b.type&&(a.f=!1,(b=H().c)&&'native'==b.adSessionType||a.registerSessionObserver(function(c){return bc(a,c)}))}n.setClientInfo=function(a,b,c){var d=this.a.c||{};d.omidJsInfo=Object.assign({},d.omidJsInfo,{sessionClientVersion:a,partnerName:b,partnerVersion:c});this.a.c=d;return this.a.c.omidJsInfo.serviceVersion};function cc(a){return/\\d+\\.\\d+\\.\\d+(-.*)?/.test(a)}function dc(a){a=a.split('-')[0].split('.');for(var b=['1','0','3'],c=0;3>c;c++){var d=parseInt(a[c],10),e=parseInt(b[c],10);if(d>e)break;else if(d<e)return!1}return!0};function ec(a,b){return cc(a)&&dc(a)?b?b:[]:b&&'string'===typeof b?JSON.parse(b):[]};var fc=new function(){};function gc(){var a=hc;var b=void 0===b?omidGlobal:b;this.a=a;this.g=b;this.b=new U;this.g.omid=this.g.omid||{};this.g.omid.v1_SessionServiceCommunication=this.b;this.f=b&&b.addEventListener&&b.postMessage?new Vb(b):null;this.c=null;this.b.a=this.h.bind(this);this.f&&(this.f.a=this.i.bind(this))}gc.prototype.h=function(a,b){null!=Tb(a.method)&&ic(this,fc)&&jc(this,a,b,this.b)};gc.prototype.i=function(a,b){null!=Tb(a.method)&&ic(this,b)&&jc(this,a,b,this.f)};\nfunction ic(a,b){a.c||(a.c=b);return a.c!=b?(J('The source of session client messages cannot be changed from the source of the first message.'),!1):!0}\nfunction jc(a,b,c,d){function e(h){for(var k=[],m=0;m<arguments.length;++m)k[m]=arguments[m];k=new T(f,'response',g,cc(g)&&dc(g)?k:JSON.stringify(k));d.b(k,c)}var f=b.b,l=b.method,g=b.version;b=ec(g,b.a);try{kc(a,l,e,b)}catch(h){d.b(new T(f,'error',g,'\\n        name: '+h.name+'\\n        message: '+h.message+'\\n        filename: '+h.filename+'\\n        lineNumber: '+h.lineNumber+'\\n        columnNumber: '+h.columnNumber+'\\n        stack: '+h.stack+'\\n        toString(): '+h.toString()),c)}}\nfunction kc(a,b,c,d){if(null!=Tb(b))switch(Tb(b)){case 'registerAdEvents':a.a.registerAdEvents();break;case 'registerMediaEvents':a.a.registerMediaEvents();break;case 'registerSessionObserver':a.a.registerSessionObserver(c);break;case 'setSlotElement':c=p(d).next().value;a.a.setSlotElement(c);break;case 'setVideoElement':c=p(d).next().value;a=a.a;c&&c.tagName&&'video'===c.tagName.toLowerCase()?(a.a.g=c,a.b&&ub(a.b)):J('setVideoElement called with a non-HTMLVideoElement. It will be ignored.');break;\ncase 'setElementBounds':c=p(d).next().value;a.a.setElementBounds(c);break;case 'startSession':J('Session start from JS is not supported in mobile app.');break;case 'finishSession':J('Session finish from JS is not supported in mobile app.');break;case 'impressionOccurred':Y(a.a,'impression');break;case 'loaded':(c=p(d).next().value)?(b={skippable:c.isSkippable,autoPlay:c.isAutoPlay,position:c.position},c.isSkippable&&(b.skipOffset=c.skipOffset),Y(a.a,'loaded',b)):Y(a.a,'loaded');break;case 'start':b=\np(d);c=b.next().value;b=b.next().value;Y(a.a,'start',{duration:c,mediaPlayerVolume:b});break;case 'firstQuartile':Y(a.a,'firstQuartile');break;case 'midpoint':Y(a.a,'midpoint');break;case 'thirdQuartile':Y(a.a,'thirdQuartile');break;case 'complete':Y(a.a,'complete');break;case 'pause':Y(a.a,'pause');break;case 'resume':Y(a.a,'resume');break;case 'bufferStart':Y(a.a,'bufferStart');break;case 'bufferFinish':Y(a.a,'bufferFinish');break;case 'skipped':Y(a.a,'skipped');break;case 'volumeChange':c={mediaPlayerVolume:p(d).next().value};\nY(a.a,'volumeChange',c);break;case 'playerStateChange':c={state:p(d).next().value};Y(a.a,'playerStateChange',c);break;case 'adUserInteraction':c={interactionType:p(d).next().value};Y(a.a,'adUserInteraction',c);break;case 'setClientInfo':var e=p(d);b=e.next().value;d=e.next().value;e=e.next().value;a=a.a.setClientInfo(b,d,e);c(a);break;case 'injectVerificationScriptResources':c=p(d).next().value;a.a.injectVerificationScriptResources(c);break;case 'setCreativeType':c=p(d).next().value;a.a.setCreativeType(c);\nbreak;case 'setImpressionType':c=p(d).next().value;a.a.setImpressionType(c);break;case 'setContentUrl':c=p(d).next().value;a.a.a.o=c;break;case 'sessionError':b=p(d),c=b.next().value,b=b.next().value,a.a.error(c,b)}};function Z(){var a=X,b=lc,c=mc,d=$b;this.f=hc;this.a=a;this.c=b;this.h=c;this.g=d;this.b=H()}n=Z.prototype;\nn.T=function(a){if(!(!(a&&M(a)&&O(a.impressionOwner,qa))||'videoEventsOwner'in a&&null!=a.videoEventsOwner&&!O(a.videoEventsOwner,qa)||'mediaEventsOwner'in a&&null!=a.mediaEventsOwner&&!O(a.mediaEventsOwner,qa))){if(a.creativeType&&a.impressionType){var b=a.mediaEventsOwner;null==this.b.a&&this.f.setCreativeType(a.creativeType,b);null==this.b.h&&(this.b.h=a.impressionType);ob(this.a,b)}else b=a.videoEventsOwner,this.b.b=null==b||'none'===b?'display':'video',this.b.a=null,this.b.h=null,ob(this.a,b);\npb(this.a,a.impressionOwner);a&&null!=a.isolateVerificationScripts&&'boolean'===typeof a.isolateVerificationScripts&&(this.b.C=a.isolateVerificationScripts)}};\nn.W=function(a,b,c,d){var e;if(M(b)){if(e=O(b.environment,ua)&&O(b.adSessionType,pa))e=b.omidNativeInfo,e=M(e)?N(e.partnerName)&&N(e.partnerVersion):!1;e&&(e=b.app,e=M(e)?N(e.libraryVersion)&&N(e.appId):!1)}else e=!1;e&&(Nb(d)&&(this.b.v=new Map(Object.entries(d))),d=this.f,c=void 0===c?null:c,null==a&&(a=Wb()),b.canMeasureVisibility=d.b.C(),d.a.adSessionId=a,a=d.a,e=b,void 0!==e.contentUrl&&(a.o=e.contentUrl,e.contentUrl=void 0),e=a.c||{},b.omidJsInfo=Object.assign({},e.omidJsInfo||{},b.omidJsInfo||\n{}),e=b=Object.assign({},e,b),a.C||(null!=a.g?(e.videoElement=a.g,e.accessMode='full'):null!=a.f&&(e.slotElement=a.f,e.accessMode='full')),a.c=b,fb(d.c,c),d.b&&Q(d.b))};n.U=function(){var a=this.f;jb(a.c);a.b.m()};n.$=function(a){M(a)&&sb(a.x)&&sb(a.y)&&sb(a.width)&&sb(a.height)&&(this.b.G=a,rb(this.c,'container'))};n.aa=function(a){O(a,ta)&&(this.b.m=a,'backgrounded'===a?rb(this.c,'container','backgrounded'):rb(this.c,'container'))};n.X=function(a){'impression'===a&&(this.M(),this.g&&Q(this.g))};\nn.M=function(){qb(this.a,'native')&&kb(this.a,'native')};n.V=function(a){a=void 0===a?null:a;L(this.a,'native')&&lb(this.a,'native',a)};n.error=function(a,b){O(a,oa)&&eb(this.a,a,b)};n.Y=function(a,b){this.N(a,b)};n.N=function(a,b){L(this.a,'native')&&O(a,A)&&(void 0===b||M(b))&&('loaded'==a?lb(this.a,'native',b):mb(this.a,a,'native',b))};\nn.Z=function(a){if('none'!==this.a.a.i&&'number'===typeof a&&!isNaN(a)){this.b.u=a;a=this.h;var b=a.a.B;null!=b&&mb(a.b,'volumeChange','native',{mediaPlayerVolume:b,deviceVolume:a.a.u})}};Z.prototype.startSession=Z.prototype.W;Z.prototype.error=Z.prototype.error;Z.prototype.finishSession=Z.prototype.U;Z.prototype.publishAdEvent=Z.prototype.X;Z.prototype.publishImpressionEvent=Z.prototype.M;Z.prototype.publishVideoEvent=Z.prototype.Y;Z.prototype.publishMediaEvent=Z.prototype.N;\nZ.prototype.publishLoadedEvent=Z.prototype.V;Z.prototype.setNativeViewHierarchy=Z.prototype.$;Z.prototype.setState=Z.prototype.aa;Z.prototype.setDeviceVolume=Z.prototype.Z;Z.prototype.init=Z.prototype.T;function nc(){var a=X,b=oc;var c=void 0===c?I:c;this.g=a;this.a=b;this.h={};this.f={};this.c=new U;c.omid=c.omid||{};c.omid.v1_VerificationServiceCommunication=this.c;this.b=null;c&&c.addEventListener&&c.postMessage&&(this.b=new Vb(c));this.c.a=this.i.bind(this);this.b&&(this.b.a=this.j.bind(this))}function pc(a,b,c,d){Db(a.a,b,c,d)}function qc(a,b,c,d){Cb(a.a,'downloadJavaScriptResource')(b,c,d)}nc.prototype.j=function(a,b){this.b&&rc(this,a,b,this.b)};nc.prototype.i=function(a,b){rc(this,a,b,this.c)};\nfunction rc(a,b,c,d){function e(F){for(var W=[],ra=0;ra<arguments.length;++ra)W[ra]=arguments[ra];W=new T(f,'response',g,cc(g)&&dc(g)?W:JSON.stringify(W));d.b(W,c)}var f=b.b,l=b.method,g=b.version;b=ec(g,b.a);if(null!=Ub(l,'VerificationService.')){l=Ub(l,'VerificationService.');try{switch(l){case 'addEventListener':var h=p(b).next().value;$a(a.g,h,e);break;case 'addSessionListener':var k=p(b),m=k.next().value,u=k.next().value;bb(a.g,e,m,u);break;case 'sendUrl':var w=p(b).next().value;pc(a,w,function(){return e(!0)},\nfunction(){return e(!1)});break;case 'setTimeout':var E=p(b),V=E.next().value,wc=E.next().value;a.h[V]=zb(a.a,'setTimeout')(e,wc);break;case 'clearTimeout':var xc=p(b).next().value;Bb(a.a,a.h[xc]);break;case 'setInterval':var Ob=p(b),yc=Ob.next().value,zc=Ob.next().value;a.f[yc]=yb(a.a,e,zc);break;case 'clearInterval':var Ac=p(b).next().value;Ab(a.a,a.f[Ac]);break;case 'injectJavaScriptResource':var Bc=p(b).next().value;qc(a,Bc,function(F){return e(!0,F)},function(){return e(!1)});break;case 'getVersion':p(b).next();\nvar Cc=H().c.omidJsInfo;e(Cc.serviceVersion)}}catch(F){d.b(new T(f,'error',g,'\\n              name: '+F.name+'\\n              message: '+F.message+'\\n              filename: '+F.filename+'\\n              lineNumber: '+F.lineNumber+'\\n              columnNumber: '+F.columnNumber+'\\n              stack: '+F.stack+'\\n              toString(): '+F.toString()+'\\n          '),c)}}};function sc(){var a=I.document.createElement('iframe');a.id='omid_v1_present';a.name='omid_v1_present';a.style.display='none';I.document.body.appendChild(a)}function tc(){var a=new MutationObserver(function(b){b.forEach(function(c){'BODY'===c.addedNodes[0].nodeName&&(sc(),a.disconnect())})});a.observe(I.document.documentElement,{childList:!0})};var X=new Ua,oc=new function(){var a;this.a=a=void 0===a?omidGlobal:a};new nc;var uc=new function(){},vc=new function(){},lc=new function(){this.b=X;this.c=vc;this.a=H()},Dc;I?Dc=I.IntersectionObserver&&(I.MutationObserver||I.ResizeObserver)?new S(I,uc,lc,X):new R(I,vc,lc,oc,X):Dc=null;var $b=Dc,ac=new function(){var a=X;var b=void 0===b?I:b;this.f=a;this.a=b;this.c=H();this.b=[]},hc=new Zb,mc=new function(){var a=X,b=H();this.b=a;this.a=b};I.omidBridge=new Z;new gc;\nif(I.frames&&I.document&&!('omid_v1_present'in I.frames)){var Ec;if(Ec=null==I.document.body)Ec='MutationObserver'in I;Ec?tc():I.document.body?sc():I.document.write('<iframe style=\"display:none\" id=\"omid_v1_present\" name=\"omid_v1_present\"></iframe>')};\n}).call(this, this);";
                                                        } else {
                                                            strA = new U9(contextD2, "omid_js_store").a("omid_js_string");
                                                            if (strA == null) {
                                                                strA = null;
                                                            }
                                                            if (strA == null) {
                                                                strA = ";(function(omidGlobal) {\n  'use strict';var n;function aa(a){var b=0;return function(){return b<a.length?{done:!1,value:a[b++]}:{done:!0}}}function p(a){var b='undefined'!=typeof Symbol&&Symbol.iterator&&a[Symbol.iterator];return b?b.call(a):{next:aa(a)}}function q(a){if(!(a instanceof Array)){a=p(a);for(var b,c=[];!(b=a.next()).done;)c.push(b.value);a=c}return a}var ba='function'==typeof Object.create?Object.create:function(a){function b(){}b.prototype=a;return new b},ca;\nif('function'==typeof Object.setPrototypeOf)ca=Object.setPrototypeOf;else{var da;a:{var ea={S:!0},fa={};try{fa.__proto__=ea;da=fa.S;break a}catch(a){}da=!1}ca=da?function(a,b){a.__proto__=b;if(a.__proto__!==b)throw new TypeError(a+' is not extensible');return a}:null}var ha=ca;\nfunction r(a,b){a.prototype=ba(b.prototype);a.prototype.constructor=a;if(ha)ha(a,b);else for(var c in b)if('prototype'!=c)if(Object.defineProperties){var d=Object.getOwnPropertyDescriptor(b,c);d&&Object.defineProperty(a,c,d)}else a[c]=b[c]}function ia(a){a=['object'==typeof window&&window,'object'==typeof self&&self,'object'==typeof global&&global,a];for(var b=0;b<a.length;++b){var c=a[b];if(c&&c.Math==Math)return c}return globalThis}\nvar t=ia(this),v='function'==typeof Object.defineProperties?Object.defineProperty:function(a,b,c){a!=Array.prototype&&a!=Object.prototype&&(a[b]=c.value)};function x(a,b){if(b){var c=t;a=a.split('.');for(var d=0;d<a.length-1;d++){var e=a[d];e in c||(c[e]={});c=c[e]}a=a[a.length-1];d=c[a];b=b(d);b!=d&&null!=b&&v(c,a,{configurable:!0,writable:!0,value:b})}}x('globalThis',function(a){return a||t});function y(a,b){return Object.prototype.hasOwnProperty.call(a,b)}\nvar ja='function'==typeof Object.assign?Object.assign:function(a,b){for(var c=1;c<arguments.length;c++){var d=arguments[c];if(d)for(var e in d)y(d,e)&&(a[e]=d[e])}return a};x('Object.assign',function(a){return a||ja});function ka(){ka=function(){};t.Symbol||(t.Symbol=la)}function ma(a,b){this.a=a;v(this,'description',{configurable:!0,writable:!0,value:b})}ma.prototype.toString=function(){return this.a};\nvar la=function(){function a(c){if(this instanceof a)throw new TypeError('Symbol is not a constructor');return new ma('jscomp_symbol_'+(c||'')+'_'+b++,c)}var b=0;return a}();function z(){ka();var a=t.Symbol.iterator;a||(a=t.Symbol.iterator=t.Symbol('Symbol.iterator'));'function'!=typeof Array.prototype[a]&&v(Array.prototype,a,{configurable:!0,writable:!0,value:function(){return na(aa(this))}});z=function(){}}function na(a){z();a={next:a};a[t.Symbol.iterator]=function(){return this};return a}\nx('WeakMap',function(a){function b(h){this.a=(g+=Math.random()+1).toString();if(h){h=p(h);for(var k;!(k=h.next()).done;)k=k.value,this.set(k[0],k[1])}}function c(){}function d(h){var k=typeof h;return'object'===k&&null!==h||'function'===k}function e(h){if(!y(h,l)){var k=new c;v(h,l,{value:k})}}function f(h){var k=Object[h];k&&(Object[h]=function(m){if(m instanceof c)return m;e(m);return k(m)})}if(function(){if(!a||!Object.seal)return!1;try{var h=Object.seal({}),k=Object.seal({}),m=new a([[h,2],[k,\n3]]);if(2!=m.get(h)||3!=m.get(k))return!1;m.delete(h);m.set(k,4);return!m.has(h)&&4==m.get(k)}catch(u){return!1}}())return a;var l='$jscomp_hidden_'+Math.random();f('freeze');f('preventExtensions');f('seal');var g=0;b.prototype.set=function(h,k){if(!d(h))throw Error('Invalid WeakMap key');e(h);if(!y(h,l))throw Error('WeakMap key fail: '+h);h[l][this.a]=k;return this};b.prototype.get=function(h){return d(h)&&y(h,l)?h[l][this.a]:void 0};b.prototype.has=function(h){return d(h)&&y(h,l)&&y(h[l],this.a)};\nb.prototype.delete=function(h){return d(h)&&y(h,l)&&y(h[l],this.a)?delete h[l][this.a]:!1};return b});\nx('Map',function(a){function b(){var g={};return g.A=g.next=g.head=g}function c(g,h){var k=g.a;return na(function(){if(k){for(;k.head!=g.a;)k=k.A;for(;k.next!=k.head;)return k=k.next,{done:!1,value:h(k)};k=null}return{done:!0,value:void 0}})}function d(g,h){var k=h&&typeof h;'object'==k||'function'==k?f.has(h)?k=f.get(h):(k=''+ ++l,f.set(h,k)):k='p_'+h;var m=g.b[k];if(m&&y(g.b,k))for(g=0;g<m.length;g++){var u=m[g];if(h!==h&&u.key!==u.key||h===u.key)return{id:k,list:m,index:g,s:u}}return{id:k,list:m,\nindex:-1,s:void 0}}function e(g){this.b={};this.a=b();this.size=0;if(g){g=p(g);for(var h;!(h=g.next()).done;)h=h.value,this.set(h[0],h[1])}}if(function(){if(!a||'function'!=typeof a||!a.prototype.entries||'function'!=typeof Object.seal)return!1;try{var g=Object.seal({x:4}),h=new a(p([[g,'s']]));if('s'!=h.get(g)||1!=h.size||h.get({x:4})||h.set({x:4},'t')!=h||2!=h.size)return!1;var k=h.entries(),m=k.next();if(m.done||m.value[0]!=g||'s'!=m.value[1])return!1;m=k.next();return m.done||4!=m.value[0].x||\n't'!=m.value[1]||!k.next().done?!1:!0}catch(u){return!1}}())return a;z();var f=new WeakMap;e.prototype.set=function(g,h){g=0===g?0:g;var k=d(this,g);k.list||(k.list=this.b[k.id]=[]);k.s?k.s.value=h:(k.s={next:this.a,A:this.a.A,head:this.a,key:g,value:h},k.list.push(k.s),this.a.A.next=k.s,this.a.A=k.s,this.size++);return this};e.prototype.delete=function(g){g=d(this,g);return g.s&&g.list?(g.list.splice(g.index,1),g.list.length||delete this.b[g.id],g.s.A.next=g.s.next,g.s.next.A=g.s.A,g.s.head=null,\nthis.size--,!0):!1};e.prototype.clear=function(){this.b={};this.a=this.a.A=b();this.size=0};e.prototype.has=function(g){return!!d(this,g).s};e.prototype.get=function(g){return(g=d(this,g).s)&&g.value};e.prototype.entries=function(){return c(this,function(g){return[g.key,g.value]})};e.prototype.keys=function(){return c(this,function(g){return g.key})};e.prototype.values=function(){return c(this,function(g){return g.value})};e.prototype.forEach=function(g,h){for(var k=this.entries(),m;!(m=k.next()).done;)m=\nm.value,g.call(h,m[1],m[0],this)};e.prototype[Symbol.iterator]=e.prototype.entries;var l=0;return e});x('Object.values',function(a){return a?a:function(b){var c=[],d;for(d in b)y(b,d)&&c.push(b[d]);return c}});\nx('Set',function(a){function b(c){this.a=new Map;if(c){c=p(c);for(var d;!(d=c.next()).done;)this.add(d.value)}this.size=this.a.size}if(function(){if(!a||'function'!=typeof a||!a.prototype.entries||'function'!=typeof Object.seal)return!1;try{var c=Object.seal({x:4}),d=new a(p([c]));if(!d.has(c)||1!=d.size||d.add(c)!=d||1!=d.size||d.add({x:4})!=d||2!=d.size)return!1;var e=d.entries(),f=e.next();if(f.done||f.value[0]!=c||f.value[1]!=c)return!1;f=e.next();return f.done||f.value[0]==c||4!=f.value[0].x||\nf.value[1]!=f.value[0]?!1:e.next().done}catch(l){return!1}}())return a;z();b.prototype.add=function(c){c=0===c?0:c;this.a.set(c,c);this.size=this.a.size;return this};b.prototype.delete=function(c){c=this.a.delete(c);this.size=this.a.size;return c};b.prototype.clear=function(){this.a.clear();this.size=0};b.prototype.has=function(c){return this.a.has(c)};b.prototype.entries=function(){return this.a.entries()};b.prototype.values=function(){return this.a.values()};b.prototype.keys=b.prototype.values;\nb.prototype[Symbol.iterator]=b.prototype.values;b.prototype.forEach=function(c,d){var e=this;this.a.forEach(function(f){return c.call(d,f,f,e)})};return b});x('Object.is',function(a){return a?a:function(b,c){return b===c?0!==b||1/b===1/c:b!==b&&c!==c}});x('Array.prototype.includes',function(a){return a?a:function(b,c){var d=this;d instanceof String&&(d=String(d));var e=d.length;c=c||0;for(0>c&&(c=Math.max(c+e,0));c<e;c++){var f=d[c];if(f===b||Object.is(f,b))return!0}return!1}});\nx('Object.entries',function(a){return a?a:function(b){var c=[],d;for(d in b)y(b,d)&&c.push([d,b[d]]);return c}});\nvar A={qa:'loaded',xa:'start',ka:'firstQuartile',sa:'midpoint',ya:'thirdQuartile',ia:'complete',ta:'pause',va:'resume',ha:'bufferStart',ga:'bufferFinish',wa:'skipped',Aa:'volumeChange',ua:'playerStateChange',da:'adUserInteraction'},oa={na:'generic',za:'video',ra:'media'},pa={R:'native',oa:'html',P:'javascript'},qa={R:'native',P:'javascript',NONE:'none'},sa={ma:'full',ja:'domain',pa:'limited'},ta={fa:'backgrounded',la:'foregrounded'},ua={ea:'app',Ba:'web'};function B(a,b){this.x=null!=a.x?a.x:a.left;this.y=null!=a.y?a.y:a.top;this.width=a.width;this.height=a.height;this.endX=this.x+this.width;this.endY=this.y+this.height;this.adSessionId=a.adSessionId||void 0;this.isFriendlyObstructionFor=a.isFriendlyObstructionFor||[];this.b=a.friendlyObstructionClass||void 0;this.c=a.friendlyObstructionPurpose||void 0;this.f=a.friendlyObstructionReason||void 0;this.clipsToBounds=void 0!==a.clipsToBounds?!0===a.clipsToBounds:!0;this.g=void 0!==a.hasWindowFocus?!0===\na.hasWindowFocus:!0;this.notVisibleReason=a.notVisibleReason||void 0;this.childViews=a.childViews||[];this.isCreative=a.isCreative||!1;this.a=b}function va(a){var b={};return b.width=a.width,b.height=a.height,b}function C(a){var b={};return Object.assign({},va(a),(b.x=a.x,b.y=a.y,b))}function wa(a){var b=C(a),c={};return Object.assign({},b,(c.endX=a.endX,c.endY=a.endY,c))}function xa(a,b,c){a.x+=b;a.y+=c;a.endX+=b;a.endY+=c}\nB.prototype.J=function(a){if(null==a)return!1;a=C(a);var b=a.y,c=a.width,d=a.height;return this.x===a.x&&this.y===b&&this.width===c&&this.height===d};function ya(a){return a.width*a.height}function za(a){return 0===a.width||0===a.height};function Aa(a,b){var c=0;if(0<b.length){var d=Ba(a,b);a=d.ba;d=d.ca;for(var e=0;e<a.length-1;e++)for(var f=(a[e]+(a[e]+1))/2,l=a[e+1]-a[e],g=0;g<d.length-1;g++){for(var h=(d[g]+(d[g]+1))/2,k=d[g+1]-d[g],m=!1,u=0;u<b.length;u++){var w=C(b[u]);if(w.x<f&&w.x+w.width>f&&w.y<h&&w.y+w.height>h){m=!0;break}}m&&(c+=Math.round(l)*Math.round(k))}}return c}\nfunction Ba(a,b){a=C(a);for(var c=[],d=[],e=0;e<b.length;e++){var f=C(b[e]);f=Ca(a,f);Da(c,f.x);Da(c,f.endX);Da(d,f.y);Da(d,f.endY)}c=c.sort(function(l,g){return l-g});d=d.sort(function(l,g){return l-g});return{ba:c,ca:d}}function Ca(a,b){return{x:Math.max(a.x,b.x),y:Math.max(a.y,b.y),endX:Math.min(a.x+a.width,b.x+b.width),endY:Math.min(a.y+a.height,b.y+b.height)}}function Da(a,b){-1===a.indexOf(b)&&a.push(b)};function Ea(){this.b=this.a=this.v=this.l=this.g=this.j=void 0;this.m=0;this.h=[];this.o=[];this.u=0;this.i=[];this.c=[];this.f=[]}Ea.prototype.J=function(a){return null==a?!1:JSON.stringify(Fa(this))===JSON.stringify(Fa(a))};\nfunction Fa(a){var b=[],c=[],d={viewport:a.j,adView:{percentageInView:a.m,pixelsInView:a.u,reasons:a.f},declaredFriendlyObstructions:a.h.length};if(void 0!==a.a){d.adView.geometry=C(a.a);d.adView.geometry.pixels=ya(a.a);d.adView.onScreenGeometry=C(a.b);d.adView.onScreenGeometry.pixels=Math.max(0,ya(a.b)-Aa(a.b,a.c));for(var e=0;e<a.c.length;e++)b.push(C(a.c[e]));for(e=0;e<a.o.length;e++){var f=a.o[e],l=f,g={};l.b&&(g.obstructionClass=l.b);l.c&&(g.obstructionPurpose=l.c);l.f&&(g.obstructionReason=\nl.f);f=Ca(a.a,f);c.push(Object.assign({},{x:f.x,y:f.y,width:f.endX-f.x,height:f.endY-f.y},g))}d.adView.onScreenGeometry.obstructions=b;d.adView.onScreenGeometry.friendlyObstructions=c;void 0!==a.l&&void 0!==a.v&&(d.adView.containerGeometry=C(a.l),d.adView.onScreenContainerGeometry=C(a.v),d.adView.measuringElement=!0)}return d}function Ga(a,b){b=va(b);a.j={};a.j.width=b.width;a.j.height=b.height;a.g={};a.g.x=0;a.g.y=0;a.g.width=b.width;a.g.height=b.height;a.g.endX=b.width;a.g.endY=b.height}\nfunction Ha(){return{x:0,y:0,endX:0,endY:0,width:0,height:0}}function Ia(a,b){var c={};c.x=Math.max(a.x,b.x);c.y=Math.max(a.y,b.y);c.endX=Math.min(a.endX,b.endX);c.endY=Math.min(a.endY,b.endY);c.width=Math.max(0,c.endX-c.x);c.height=Math.max(0,c.endY-c.y);return c}function Ja(a,b){return.01<b.width-a.width||.01<b.height-a.height}function Ka(a){if(-1!==a.f.indexOf('backgrounded'))a.m=0,a.u=0;else{var b=ya(a.a);if(0!==b){var c=Math.max(0,ya(a.b)-Aa(a.b,a.c));a.m=Math.round(c/b*100);a.u=c}}}\nfunction La(a,b){if(za(b)||!a.b)b=!1;else{var c=wa(a.b),d=c.y,e=c.endX;a=c.endY;var f=b.endX;c=c.x;(f=f<c||.01>Math.abs(f-c))||(f=b.x,f=f>e||.01>Math.abs(f-e));(e=f)||(e=b.endY,e=e<d||.01>Math.abs(e-d));(d=e)||(b=b.y,d=b>a||.01>Math.abs(b-a));b=!d}return b}function D(a,b){for(var c=!1,d=0;d<a.f.length;d++)a.f[d]===b&&(c=!0);c||a.f.push(b)};function Ma(a,b,c,d,e){var f=new Ea;b=new B(b,!1);Ga(f,b);Na(a,b,f,d);if(!e)return f.f=['unmeasurable'],f.j=void 0,f.m=0,f.c=[],f.a&&(a=f.a,c={},a=new B((c.x=0,c.y=0,c.width=a.width,c.height=a.height,c),a.a),f.a=a),f.b=Ha(),f;if('backgrounded'===c)D(f,'backgrounded');else if(void 0!==f.a){for(a=0;a<f.h.length;a++)La(f,f.h[a])&&f.o.push(f.h[a]);for(a=0;a<f.i.length;a++){if(c=La(f,f.i[a])){a:{c=f.i[a];for(d=0;d<f.c.length;d++)if(f.c[d].J(c)){c=!0;break a}c=!1}c=!c}c&&(D(f,'obstructed'),f.c.push(f.i[a]))}Ka(f)}else D(f,\n'notFound');return f}\nfunction Na(a,b,c,d){var e=b.isCreative?!0:b.adSessionId===d;if(e){c.a=b;var f=wa(c.a);a=Ia(c.g,f);var l=c.a;'notAttached'===l.notVisibleReason||'noWindowFocus'===l.notVisibleReason||'noAdView'===l.notVisibleReason?(D(c,'notFound'),c.b=new B(Ha(),!1)):(l=c.a,'viewInvisible'===l.notVisibleReason||'viewGone'===l.notVisibleReason||'viewNotVisible'===l.notVisibleReason||'viewAlphaZero'===l.notVisibleReason||'viewHidden'===l.notVisibleReason||void 0!==c.a.notVisibleReason||za(c.a)?(D(c,'hidden'),c.b=new B(Ha(),\n!1)):(c.a.g||(D(c,'backgrounded'),D(c,'noWindowFocus')),Ja(a,f)&&D(c,'clipped'),c.b=new B(a,!1)))}else if(f=!0,b.a&&(f=-1!==b.isFriendlyObstructionFor.indexOf(d)?!1:!1===b.clipsToBounds),f){l=b.childViews;for(var g=0;g<l.length;g++)f=void 0!==c.a,Na(a,new B(l[g],f),c,d)}e||void 0===c.a||(b.a?-1!==b.isFriendlyObstructionFor.indexOf(d)?c.h.push(b):c.i.push(b):(e=wa(b),d=wa(c.b),C(c.b),!za(c.b)&&b.clipsToBounds&&(b=Ia(d,e),Ja(b,d)&&(D(c,'clipped'),c.b=new B(b,!1)))))};function Oa(a,b){this.y=this.x=0;this.width=a;this.height=b};function Pa(){return{apiVersion:'1.0',accessMode:'limited',environment:'app',omidJsInfo:{omidImplementer:'omsdk',serviceVersion:'1.3.37-iab3566'}}}function Qa(){this.adSessionId=null;this.c=Pa();this.o=null;this.m='foregrounded';this.l=this.i='none';this.j=this.g=this.f=this.h=this.a=this.b=this.B=this.u=null;this.C=!0;this.v=new Map}var G;function H(){G||(G=new Qa);return G};var I=function(){if('undefined'!==typeof omidGlobal&&omidGlobal)return omidGlobal;if('undefined'!==typeof global&&global)return global;if('undefined'!==typeof window&&window)return window;if('undefined'!==typeof globalThis&&globalThis)return globalThis;var a=Function('return this')();if(a)return a;throw Error('Could not determine global object context.');}();function Ra(a,b){this.a=a;this.b=b}t.Object.defineProperties(Ra.prototype,{event:{configurable:!0,enumerable:!0,get:function(){return this.a}},origin:{configurable:!0,enumerable:!0,get:function(){return this.b}}});function J(a){for(var b=[],c=0;c<arguments.length;++c)b[c]=arguments[c];Sa(function(){throw new (Function.prototype.bind.apply(Error,[null,'Could not complete the test successfully - '].concat(q(b))));},function(){return console.error.apply(console,q(b))})}function Ta(a){for(var b=[],c=0;c<arguments.length;++c)b[c]=arguments[c];Sa(function(){},function(){return console.error.apply(console,q(b))})}\nfunction Sa(a,b){'undefined'!==typeof jasmine&&jasmine?a():'undefined'!==typeof console&&console&&console.error&&b()};function Ua(){this.f=[];this.b=[];this.c=[];this.g=[];this.i={};this.a=H()}function Va(a){a.f=[];a.b=[];a.c=[];a.g=[];a.i={};G.adSessionId=null;G.c=Pa();G.o=null;G.G=void 0;G.K=void 0;G.H=null;G.I=null;G.D=null;G.m='foregrounded';G.i='none';G.l='none';G.u=null;G.B=null;G.b=null;G.a=null;G.h=null;G.f=null;G.g=null;G.j=null;G.C=!0;G.v=new Map}\nfunction Wa(a,b){void 0!==a.a&&a.a.adSessionId&&!1!==Xa(a,b)&&a.c.filter(function(c){return c.type===b.event.type}).forEach(function(c){return a.h(c.F,b.event)})}function Ya(a,b){a.f.push(b);Wa(a,b)}function Za(a,b,c){void 0!==a.a&&a.a.adSessionId&&a.f.filter(function(d){return d.event.type===b&&Xa(a,d)}).map(function(d){return d.event}).forEach(c)}\nfunction Xa(a,b){var c=b.event.type,d=-1!==Object.values(A).indexOf(c)&&'volumeChange'!==c;return'impression'===c||'loaded'===c&&a.a.a?b.origin===H().l:d?b.origin===H().i:!0}function $a(a,b,c){'media'===b||'video'===b?ab(a,c):(a.c.push({type:b,F:c}),Za(a,b,c))}function ab(a,b){Object.keys(A).forEach(function(c){c=A[c];a.c.push({type:c,F:b});Za(a,c,b)})}function bb(a,b,c,d){var e={O:c,L:d,F:b};a.g.push(e);a.b.forEach(function(f){var l=cb(f);'sessionStart'===f.event.type&&db(a,l,e);a.h(b,l)})}\nfunction eb(a,b,c){var d=K(a,'sessionError','native',{errorType:b,message:c});a.b.push(d);a.g.forEach(function(e){a.h(e.F,d.event)})}function fb(a,b){a.i=Object.assign(a.i,b);b=a.a.c;if(void 0!==b){b=Object.assign({},gb(a,hb(a,{context:b}),!0),{supportsLoadedEvent:!!a.a.a||'video'==a.a.b});Object.assign(b,{pageUrl:null,contentUrl:a.a.o});var c=K(a,'sessionStart','native',b);a.b.push(c);a.g.forEach(function(d){var e=d.F,f=cb(c);db(a,f,d);a.h(e,f)},a);ib(a)}}\nfunction db(a,b,c){c.O&&(b.data.verificationParameters=a.i[c.O]);c.L&&(c=a.a.v.get(c.L))&&(b.data.verificationParameters=c.verificationParameters,b.data.context.accessMode=c.accessMode,'full'===c.accessMode&&(a.a.g&&(b.data.context.videoElement=a.a.g),a.a.f&&(b.data.context.slotElement=a.a.f)))}function jb(a){var b=a.g,c=K(a,'sessionFinish','native');a.b.push(c);var d=a.a.c;d&&'native'==d.adSessionType||Va(a);b.forEach(function(e){return a.h(e.F,c.event)})}\nUa.prototype.h=function(a,b){for(var c=[],d=1;d<arguments.length;++d)c[d-1]=arguments[d];try{a.apply(null,q(c))}catch(e){Ta(e)}};function kb(a,b){var c=(c=H().D)?Fa(c):void 0;c=gb(a,hb(a,c));Ya(a,K(a,'impression',b,c))}function lb(a,b,c){if(a.a.a||'display'!=a.a.b)b=K(a,'loaded',b,gb(a,hb(a,void 0===c?null:c))),Ya(a,b)}\nfunction mb(a,b,c,d){'start'!==b&&'volumeChange'!==b||null!=(d&&d.deviceVolume)||(d.deviceVolume=a.a.u);if(d&&('start'===b||'volumeChange'===b)){var e=d.videoPlayerVolume,f=d.mediaPlayerVolume;null!=e?(Object.assign(d,{mediaPlayerVolume:e}),a.a.B=e):null!=f&&(Object.assign(d,{videoPlayerVolume:f}),a.a.B=f)}Ya(a,K(a,b,c,d))}\nfunction ib(a){var b=a.f.filter(function(f){return Object.values(A).includes(f.event.type)&&'video'==a.a.b&&f.origin===a.a.i||'loaded'==f.event.type&&'display'==a.a.b&&f.origin===a.a.l?!0:!1}).map(function(f){return f.event}),c=a.a.adSessionId||'',d={};b=p(b);for(var e=b.next();!e.done;d={w:d.w},e=b.next()){d.w=e.value;d.w.adSessionId||(d.w.adSessionId=c);if('loaded'==d.w.type){if(!a.a.a&&'display'==a.a.b)continue;d.w.data=gb(a,hb(a,d.w.data))}a.c.filter(function(f){return function(l){return l.type===\nf.w.type}}(d)).forEach(function(f){return function(l){return l.F(f.w)}}(d))}}function nb(a,b,c){a:{c=new Set(c);a=p(a.f.concat(a.b));for(var d=a.next();!d.done;d=a.next())if(d=d.value,c.has(d.event.type)&&d.origin!=b){b=!0;break a}b=!1}return b?(J('Event owner cannot be registered after its events have already been published.'),!1):!0}function ob(a,b){nb(a,b,Object.values(A))&&L(a,b)&&(a.a.i=b)}function pb(a,b){nb(a,b,['impression'])&&qb(a,b)&&(a.a.l=b)}\nfunction qb(a,b){var c=a.a.l;return'none'!=c&&c!=b?(J('Impression event is owned by '+(a.a.l+', not ')+(b+'.')),!1):!0}function L(a,b){var c=a.a.i;return'none'!=c&&c!=b?(J('Media events are owned by '+(a.a.i+', not '+b+'.')),!1):!0}function gb(a,b,c){c=void 0===c?!1:c;b=Object.assign({},b);a.a.b&&Object.assign(b,{mediaType:a.a.b});a.a.a&&(c||'definedByJavaScript'!==a.a.a)&&Object.assign(b,{creativeType:a.a.a});return b}function hb(a,b){return a.a.h?Object.assign({},b,{impressionType:a.a.h}):b}\nfunction K(a,b,c,d){return new Ra({adSessionId:a.a.adSessionId||'',timestamp:(new Date).getTime(),type:b,data:d},c)}function cb(a){a=a.event;return{adSessionId:a.adSessionId,timestamp:a.timestamp,type:a.type,data:a.data}};function rb(a,b,c){'container'===b&&void 0!==a.a.G&&void 0!==a.a&&null!=a.a.adSessionId&&(a.a.H=Ma(a.c,a.a.G,a.a.m,a.a.adSessionId,!0));b=a.a;var d=b.H,e=b.I;if(d)if(e){b=new Ea;var f=d.j,l=d.a,g=d.b,h=e.a,k=e.b;f&&l&&g&&h&&k&&(Ga(b,f),b.l=new B(l,!1),b.v=new B(g,!1),b.i=Object.assign([],d.i),b.c=Object.assign([],d.c),b.h=Object.assign([],d.h),b.o=Object.assign([],d.o),b.f=Object.assign([],e.f,d.f),d=b.l.x,e=b.l.y,h=new B(h,!1),k=new B(k,!1),xa(h,d,e),xa(k,d,e),b.a=h,b.b=Ia(k,g),Ka(b))}else b=d;else b=\nnull;g=a.a.D;if(b&&!b.J(g)||c)g=Fa(b),c&&(g.adView.reasons=g.adView.reasons||[c]),c=a.b,'audio'!=c.a.a&&Ya(c,K(c,'geometryChange','native',g)),a.a.D=b};function M(a){return'object'===typeof a}function sb(a){return'number'===typeof a&&!isNaN(a)&&0<=a}function N(a){return'string'===typeof a}function O(a,b){return N(a)&&-1!==Object.values(b).indexOf(a)}function tb(a){return!(!a||!a.tagName||'iframe'!==a.tagName.toLowerCase())};function P(a,b,c){this.f=a;this.K=b;this.G=c;this.c=H();this.b=null;this.a=this.g=this.u=void 0;this.I=!0;this.B=void 0;Q(this)}function Q(a){if(!a.b){var b;a:{if((b=a.f.document)&&b.getElementsByClassName&&(b=b.getElementsByClassName('omid-element'))){if(1==b.length){b=b[0];break a}1<b.length&&a.I&&(eb(a.G,'generic',\"More than one element with 'omid-element' class name.\"),a.I=!1)}b=null}if(b&&b.tagName&&'video'===b.tagName.toLowerCase())a.c.g=b;else if(b&&b.tagName)a.c.f=b;else return;ub(a)}}\nfunction ub(a){a.c.g?(a.b=a.c.g,a.i()):a.c.f&&(a.b=a.c.f,tb(a.b)?a.c.j&&a.i():a.i())}function vb(a){a.a&&(tb(a.b)?a.c.j&&(a.D(),wb(a)):(a.D(),wb(a)))}P.prototype.m=function(){this.B&&(this.f.document.removeEventListener('visibilitychange',this.B),this.B=void 0)};P.prototype.i=function(){};function wb(a){a.u&&(a.c.I=a.u,rb(a.K,'creative'))}function xb(a){if(a.a&&a.c.j){var b=new B(a.c.j,!1);xa(b,a.a.x,a.a.y);b.clipsToBounds=!0;return b}};function yb(a,b,c){return zb(a,'setInterval')(b,c)}function Ab(a,b){zb(a,'clearInterval')(b)}function Bb(a,b){zb(a,'clearTimeout')(b)}function zb(a,b){return a.a&&a.a[b]?a.a[b]:Cb(a,b)}\nfunction Db(a,b,c,d){if(a.a.document&&a.a.document.body){var e=a.a.document.createElement('img');e.width=1;e.height=1;e.style.display='none';e.src=b;c&&e.addEventListener('load',function(){return c()});d&&e.addEventListener('error',function(){return d()});a.a.document.body.appendChild(e)}else Cb(a,'sendUrl')(b,c,d)}function Cb(a,b){if(a.a&&a.a.omidNative&&a.a.omidNative[b])return a.a.omidNative[b].bind(a.a.omidNative);throw Error('Native interface method \"'+b+'\" not found.');};function R(a,b,c,d,e){P.call(this,a,c,e);this.l=b;this.h=void 0;this.j=d}r(R,P);R.prototype.m=function(){void 0!==this.h&&(Ab(this.j,this.h),this.h=void 0);P.prototype.m.call(this)};R.prototype.i=function(){var a=this;P.prototype.i.call(this);null==this.b?this.h=void 0:void 0===this.h&&(this.h=yb(this.j,function(){return Eb(a)},200),Eb(this))};\nR.prototype.D=function(){if(this.g){var a=xb(this);if(a){this.a.isCreative=!1;a.isCreative=!0;for(var b=!1,c=0;c<this.a.childViews.length;c++)if(this.a.childViews[c].isCreative){this.a.childViews[c]=a;b=!0;break}b||this.a.childViews.push(a)}else this.a.isCreative=!0;this.u=Ma(this.l,this.g,this.c.m,this.c.adSessionId,this.C())}};R.prototype.C=function(){return!0};\nfunction Eb(a){if(void 0!==a.h){b:{try{var b=a.f.top;var c=0<=b.innerHeight&&0<=b.innerWidth;break b}catch(d){}c=!1}c?(c=a.f.top,c=new B(new Oa(c.innerWidth,c.innerHeight),!1)):c=new B(new Oa(0,0),!1);b=a.b.getBoundingClientRect();if(null==b.x||isNaN(b.x))b.x=b.left;if(null==b.y||isNaN(b.y))b.y=b.top;b=new B(b,!1);c.J(a.g)&&b.J(a.a)||(a.a=b,a.a.clipsToBounds=!0,a.g=c,a.g.childViews.push(a.a),vb(a))}};function S(a,b,c,d){P.call(this,a,c,d);this.o=this.j=this.l=this.h=void 0;this.H=!1;this.v=void 0}r(S,P);S.prototype.m=function(){this.h&&this.h.disconnect();Fb(this);P.prototype.m.call(this)};S.prototype.i=function(){P.prototype.i.call(this);this.b&&(this.h||(this.h=Gb(this)),Hb(this),Ib(this.b)&&Jb(this))};\nS.prototype.D=function(){if(this.a&&this.v){var a=xb(this);if(a){var b=a;var c=this.v;var d=Math.max(a.x,c.x);var e=Math.max(a.y,c.y),f=Math.min(a.endX,c.endX);a=Math.min(a.endY,c.endY);f<=d||a<=e?d=null:(c={},d=new B((c.x=d,c.y=e,c.width=Math.abs(f-d),c.height=Math.abs(a-e),c),!1));d||(d=new B({x:0,y:0,width:0,height:0},!1))}else b=this.a,d=this.v;e=new Ea;this.g&&Ga(e,this.g);e.a=b;e.b=d;Ka(e);this.H?za(e.a)?D(e,'hidden'):100===e.m||D(e,'clipped'):D(e,'viewport');this.u=e}};S.prototype.C=function(){return!0};\nfunction Fb(a){a.l&&(a.l.disconnect(),a.l=void 0);a.j&&(a.j.disconnect(),a.j=void 0);a.o&&((0,a.f.removeEventListener)('resize',a.o),a.o=void 0)}function Hb(a){a.h&&a.b&&(a.h.unobserve(a.b),a.h.observe(a.b))}function Ib(a){a=a.getBoundingClientRect();return 0==a.width||0==a.height}\nfunction Gb(a){return new a.f.IntersectionObserver(function(b){try{if(b.length){for(var c,d=b[0],e=1;e<b.length;e++)b[e].time>d.time&&(d=b[e]);c=d;a.g=Kb(c.rootBounds);a.a=Kb(c.boundingClientRect);a.v=Kb(c.intersectionRect);a.H=!!c.isIntersecting;vb(a)}}catch(f){a.m(),eb(a.G,'generic','Problem handling IntersectionObserver callback: '+f.message)}},{root:null,rootMargin:'0px',threshold:[0,.1,.2,.3,.4,.5,.6,.7,.8,.9,1]})}\nfunction Jb(a){a.f.ResizeObserver?a.l||(a.l=Lb(a,function(){return Mb(a)}),a.l.observe(a.b)):(a.o||(a.o=function(){return Mb(a)},(0,a.f.addEventListener)('resize',a.o)),a.j||(a.j=new MutationObserver(function(){return Mb(a)}),a.j.observe(a.b,{childList:!1,attributes:!0,subtree:!1})))}function Mb(a){a.b&&!Ib(a.b)&&(Hb(a),Fb(a))}function Lb(a,b){return new a.f.ResizeObserver(b)}function Kb(a){if(a&&null!==a.x&&null!==a.y&&null!==a.width&&null!==a.height)return new B(a,!1)};function Nb(a){return a&&M(a)?Object.entries(a).reduce(function(b,c){var d=p(c);c=d.next().value;d=d.next().value;return b&&N(c)&&null!=d&&M(d)&&N(d.resourceUrl)},!0):!1};function T(a,b,c,d){this.b=a;this.method=b;this.version=c;this.a=d}function Pb(a){return!!a&&void 0!==a.omid_message_guid&&void 0!==a.omid_message_method&&void 0!==a.omid_message_version&&'string'===typeof a.omid_message_guid&&'string'===typeof a.omid_message_method&&'string'===typeof a.omid_message_version&&(void 0===a.omid_message_args||void 0!==a.omid_message_args)}function Qb(a){return new T(a.omid_message_guid,a.omid_message_method,a.omid_message_version,a.omid_message_args)}\nfunction Rb(a){var b={};b=(b.omid_message_guid=a.b,b.omid_message_method=a.method,b.omid_message_version=a.version,b);void 0!==a.a&&(b.omid_message_args=a.a);return b};function Sb(a){this.c=a};function U(a){this.c=a;this.handleExportedMessage=U.prototype.f.bind(this)}r(U,Sb);U.prototype.b=function(a,b){b=void 0===b?this.c:b;if(!b)throw Error('Message destination must be defined at construction time or when sending the message.');b.handleExportedMessage(Rb(a),this)};U.prototype.f=function(a,b){Pb(a)&&this.a&&this.a(Qb(a),b)};function Tb(a){return Ub(a,'SessionService.')}function Ub(a,b){return(a=a.match(new RegExp('^'+b+'(.*)')))&&a[1]};function Vb(a,b){this.c=b=void 0===b?I:b;var c=this;a.addEventListener('message',function(d){if('object'===typeof d.data){var e=d.data;Pb(e)&&d.source&&c.a&&c.a(Qb(e),d.source)}})}r(Vb,Sb);Vb.prototype.b=function(a,b){b=void 0===b?this.c:b;if(!b)throw Error('Message destination must be defined at construction time or when sending the message.');b.postMessage(Rb(a),'*')};function Wb(){return'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g,function(a){var b=16*Math.random()|0;return'y'===a?(b&3|8).toString(16):b.toString(16)})};function Xb(a){if(!a.a||!a.a.document)throw Error('OMID Service Script is not running within a window.');var b=a.b;a.b=[];b.forEach(function(c){try{var d=a.c.C?'limited':'full',e=O(c.accessMode,sa)?c.accessMode:null;var f=e?'full'==e&&'limited'==d?d:'domain'==e?'limited':e:d;c.accessMode=f;a:{var l=c.resourceUrl,g=a.a.location.origin;try{var h=new URL(l,g);break a}catch(V){}try{h=new URL(l);break a}catch(V){}h=null}if(d=h){var k=Wb(),m=a.a.document,u=m.createElement('iframe');u.id='omid-verification-script-frame-'+\nk;u.style.display='none';['full','limited'].includes(f)?u.srcdoc=\"<html><head>\\n<script type=\\\"text/javascript\\\">window['omidVerificationProperties'] = {\\n'serviceWindow': window.parent,\\n'injectionSource': 'app',\\n'injectionId': '\"+(k+'\\',\\n};\\x3c/script>\\n<script type=\"text/javascript\" src=\"')+d.href+'\">\\x3c/script>\\n</head><body></body></html>':'domain'==f&&(u.src=Yb(a,k,d).href);['domain','limited'].includes(f)&&(u.sandbox='allow-scripts');m.body.appendChild(u);var w=c.vendorKey,E=c.verificationParameters;\nw=void 0===w?'':w;E=void 0===E?'':E;w&&'string'===typeof w&&''!==w&&E&&'string'===typeof E&&''!==E&&(a.f.i[w]=E);a.c.v.set(k,c)}}catch(V){Ta('OMID verification script '+c.resourceUrl+' failed to load: '+V)}})}\nfunction Yb(a,b,c){var d='/.well-known/omid/omloader-v1.html#';(new Map([['verificationScriptUrl',c.href],['injectionId',b]])).forEach(function(e,f){d+=encodeURIComponent(f)+'='+encodeURIComponent(e)+'&'});b=null;try{b=new URL(d,a.a.parent.location.origin)}catch(e){throw Error('OMID Service Script cannot access the parent window.');}return b};function Zb(){var a=$b,b=ac,c=this;this.c=X;this.b=a;this.a=H();this.g=b;this.f=!1;this.registerSessionObserver(function(d){return bc(c,d)})}n=Zb.prototype;n.registerSessionObserver=function(a){bb(this.c,a)};n.setSlotElement=function(a){a&&a.tagName?(this.a.f=a,this.b&&ub(this.b)):J('setSlotElement called with a non-HTMLElement.  It will be ignored.')};n.setElementBounds=function(a){this.a.j=a;this.b&&ub(this.b);this.b&&vb(this.b)};n.error=function(a,b){eb(this.c,a,b)};\nn.registerAdEvents=function(){pb(this.c,'javascript')};n.registerMediaEvents=function(){ob(this.c,'javascript')};function Y(a,b,c){'impression'==b?qb(a.c,'javascript')&&(kb(a.c,'javascript'),a.b&&Q(a.b)):('loaded'==b?(c=void 0===c?null:c,L(a.c,'javascript')&&lb(a.c,'javascript',c)):L(a.c,'javascript')&&mb(a.c,b,'javascript',c),['loaded','start'].includes(b)&&a.b&&Q(a.b))}n.injectVerificationScriptResources=function(a){var b=this.g;b.b.push.apply(b.b,q(a));if(this.f)try{Xb(this.g)}catch(c){J(c.message)}};\nn.setCreativeType=function(a,b){b=void 0===b?null:b;if(!this.a.b||this.a.a)this.a.a=a,'video'==a||'audio'==a?this.a.b='video':'htmlDisplay'==a||'nativeDisplay'==a?this.a.b='display':'definedByJavaScript'==a&&b&&(this.a.b='none'==b?'display':'video')};n.setImpressionType=function(a){if(!this.a.b||this.a.a)this.a.h=a};\nfunction bc(a,b){if('sessionStart'===b.type){a.f=!0;try{Xb(a.g)}catch(c){J(c.message)}}'sessionFinish'===b.type&&(a.f=!1,(b=H().c)&&'native'==b.adSessionType||a.registerSessionObserver(function(c){return bc(a,c)}))}n.setClientInfo=function(a,b,c){var d=this.a.c||{};d.omidJsInfo=Object.assign({},d.omidJsInfo,{sessionClientVersion:a,partnerName:b,partnerVersion:c});this.a.c=d;return this.a.c.omidJsInfo.serviceVersion};function cc(a){return/\\d+\\.\\d+\\.\\d+(-.*)?/.test(a)}function dc(a){a=a.split('-')[0].split('.');for(var b=['1','0','3'],c=0;3>c;c++){var d=parseInt(a[c],10),e=parseInt(b[c],10);if(d>e)break;else if(d<e)return!1}return!0};function ec(a,b){return cc(a)&&dc(a)?b?b:[]:b&&'string'===typeof b?JSON.parse(b):[]};var fc=new function(){};function gc(){var a=hc;var b=void 0===b?omidGlobal:b;this.a=a;this.g=b;this.b=new U;this.g.omid=this.g.omid||{};this.g.omid.v1_SessionServiceCommunication=this.b;this.f=b&&b.addEventListener&&b.postMessage?new Vb(b):null;this.c=null;this.b.a=this.h.bind(this);this.f&&(this.f.a=this.i.bind(this))}gc.prototype.h=function(a,b){null!=Tb(a.method)&&ic(this,fc)&&jc(this,a,b,this.b)};gc.prototype.i=function(a,b){null!=Tb(a.method)&&ic(this,b)&&jc(this,a,b,this.f)};\nfunction ic(a,b){a.c||(a.c=b);return a.c!=b?(J('The source of session client messages cannot be changed from the source of the first message.'),!1):!0}\nfunction jc(a,b,c,d){function e(h){for(var k=[],m=0;m<arguments.length;++m)k[m]=arguments[m];k=new T(f,'response',g,cc(g)&&dc(g)?k:JSON.stringify(k));d.b(k,c)}var f=b.b,l=b.method,g=b.version;b=ec(g,b.a);try{kc(a,l,e,b)}catch(h){d.b(new T(f,'error',g,'\\n        name: '+h.name+'\\n        message: '+h.message+'\\n        filename: '+h.filename+'\\n        lineNumber: '+h.lineNumber+'\\n        columnNumber: '+h.columnNumber+'\\n        stack: '+h.stack+'\\n        toString(): '+h.toString()),c)}}\nfunction kc(a,b,c,d){if(null!=Tb(b))switch(Tb(b)){case 'registerAdEvents':a.a.registerAdEvents();break;case 'registerMediaEvents':a.a.registerMediaEvents();break;case 'registerSessionObserver':a.a.registerSessionObserver(c);break;case 'setSlotElement':c=p(d).next().value;a.a.setSlotElement(c);break;case 'setVideoElement':c=p(d).next().value;a=a.a;c&&c.tagName&&'video'===c.tagName.toLowerCase()?(a.a.g=c,a.b&&ub(a.b)):J('setVideoElement called with a non-HTMLVideoElement. It will be ignored.');break;\ncase 'setElementBounds':c=p(d).next().value;a.a.setElementBounds(c);break;case 'startSession':J('Session start from JS is not supported in mobile app.');break;case 'finishSession':J('Session finish from JS is not supported in mobile app.');break;case 'impressionOccurred':Y(a.a,'impression');break;case 'loaded':(c=p(d).next().value)?(b={skippable:c.isSkippable,autoPlay:c.isAutoPlay,position:c.position},c.isSkippable&&(b.skipOffset=c.skipOffset),Y(a.a,'loaded',b)):Y(a.a,'loaded');break;case 'start':b=\np(d);c=b.next().value;b=b.next().value;Y(a.a,'start',{duration:c,mediaPlayerVolume:b});break;case 'firstQuartile':Y(a.a,'firstQuartile');break;case 'midpoint':Y(a.a,'midpoint');break;case 'thirdQuartile':Y(a.a,'thirdQuartile');break;case 'complete':Y(a.a,'complete');break;case 'pause':Y(a.a,'pause');break;case 'resume':Y(a.a,'resume');break;case 'bufferStart':Y(a.a,'bufferStart');break;case 'bufferFinish':Y(a.a,'bufferFinish');break;case 'skipped':Y(a.a,'skipped');break;case 'volumeChange':c={mediaPlayerVolume:p(d).next().value};\nY(a.a,'volumeChange',c);break;case 'playerStateChange':c={state:p(d).next().value};Y(a.a,'playerStateChange',c);break;case 'adUserInteraction':c={interactionType:p(d).next().value};Y(a.a,'adUserInteraction',c);break;case 'setClientInfo':var e=p(d);b=e.next().value;d=e.next().value;e=e.next().value;a=a.a.setClientInfo(b,d,e);c(a);break;case 'injectVerificationScriptResources':c=p(d).next().value;a.a.injectVerificationScriptResources(c);break;case 'setCreativeType':c=p(d).next().value;a.a.setCreativeType(c);\nbreak;case 'setImpressionType':c=p(d).next().value;a.a.setImpressionType(c);break;case 'setContentUrl':c=p(d).next().value;a.a.a.o=c;break;case 'sessionError':b=p(d),c=b.next().value,b=b.next().value,a.a.error(c,b)}};function Z(){var a=X,b=lc,c=mc,d=$b;this.f=hc;this.a=a;this.c=b;this.h=c;this.g=d;this.b=H()}n=Z.prototype;\nn.T=function(a){if(!(!(a&&M(a)&&O(a.impressionOwner,qa))||'videoEventsOwner'in a&&null!=a.videoEventsOwner&&!O(a.videoEventsOwner,qa)||'mediaEventsOwner'in a&&null!=a.mediaEventsOwner&&!O(a.mediaEventsOwner,qa))){if(a.creativeType&&a.impressionType){var b=a.mediaEventsOwner;null==this.b.a&&this.f.setCreativeType(a.creativeType,b);null==this.b.h&&(this.b.h=a.impressionType);ob(this.a,b)}else b=a.videoEventsOwner,this.b.b=null==b||'none'===b?'display':'video',this.b.a=null,this.b.h=null,ob(this.a,b);\npb(this.a,a.impressionOwner);a&&null!=a.isolateVerificationScripts&&'boolean'===typeof a.isolateVerificationScripts&&(this.b.C=a.isolateVerificationScripts)}};\nn.W=function(a,b,c,d){var e;if(M(b)){if(e=O(b.environment,ua)&&O(b.adSessionType,pa))e=b.omidNativeInfo,e=M(e)?N(e.partnerName)&&N(e.partnerVersion):!1;e&&(e=b.app,e=M(e)?N(e.libraryVersion)&&N(e.appId):!1)}else e=!1;e&&(Nb(d)&&(this.b.v=new Map(Object.entries(d))),d=this.f,c=void 0===c?null:c,null==a&&(a=Wb()),b.canMeasureVisibility=d.b.C(),d.a.adSessionId=a,a=d.a,e=b,void 0!==e.contentUrl&&(a.o=e.contentUrl,e.contentUrl=void 0),e=a.c||{},b.omidJsInfo=Object.assign({},e.omidJsInfo||{},b.omidJsInfo||\n{}),e=b=Object.assign({},e,b),a.C||(null!=a.g?(e.videoElement=a.g,e.accessMode='full'):null!=a.f&&(e.slotElement=a.f,e.accessMode='full')),a.c=b,fb(d.c,c),d.b&&Q(d.b))};n.U=function(){var a=this.f;jb(a.c);a.b.m()};n.$=function(a){M(a)&&sb(a.x)&&sb(a.y)&&sb(a.width)&&sb(a.height)&&(this.b.G=a,rb(this.c,'container'))};n.aa=function(a){O(a,ta)&&(this.b.m=a,'backgrounded'===a?rb(this.c,'container','backgrounded'):rb(this.c,'container'))};n.X=function(a){'impression'===a&&(this.M(),this.g&&Q(this.g))};\nn.M=function(){qb(this.a,'native')&&kb(this.a,'native')};n.V=function(a){a=void 0===a?null:a;L(this.a,'native')&&lb(this.a,'native',a)};n.error=function(a,b){O(a,oa)&&eb(this.a,a,b)};n.Y=function(a,b){this.N(a,b)};n.N=function(a,b){L(this.a,'native')&&O(a,A)&&(void 0===b||M(b))&&('loaded'==a?lb(this.a,'native',b):mb(this.a,a,'native',b))};\nn.Z=function(a){if('none'!==this.a.a.i&&'number'===typeof a&&!isNaN(a)){this.b.u=a;a=this.h;var b=a.a.B;null!=b&&mb(a.b,'volumeChange','native',{mediaPlayerVolume:b,deviceVolume:a.a.u})}};Z.prototype.startSession=Z.prototype.W;Z.prototype.error=Z.prototype.error;Z.prototype.finishSession=Z.prototype.U;Z.prototype.publishAdEvent=Z.prototype.X;Z.prototype.publishImpressionEvent=Z.prototype.M;Z.prototype.publishVideoEvent=Z.prototype.Y;Z.prototype.publishMediaEvent=Z.prototype.N;\nZ.prototype.publishLoadedEvent=Z.prototype.V;Z.prototype.setNativeViewHierarchy=Z.prototype.$;Z.prototype.setState=Z.prototype.aa;Z.prototype.setDeviceVolume=Z.prototype.Z;Z.prototype.init=Z.prototype.T;function nc(){var a=X,b=oc;var c=void 0===c?I:c;this.g=a;this.a=b;this.h={};this.f={};this.c=new U;c.omid=c.omid||{};c.omid.v1_VerificationServiceCommunication=this.c;this.b=null;c&&c.addEventListener&&c.postMessage&&(this.b=new Vb(c));this.c.a=this.i.bind(this);this.b&&(this.b.a=this.j.bind(this))}function pc(a,b,c,d){Db(a.a,b,c,d)}function qc(a,b,c,d){Cb(a.a,'downloadJavaScriptResource')(b,c,d)}nc.prototype.j=function(a,b){this.b&&rc(this,a,b,this.b)};nc.prototype.i=function(a,b){rc(this,a,b,this.c)};\nfunction rc(a,b,c,d){function e(F){for(var W=[],ra=0;ra<arguments.length;++ra)W[ra]=arguments[ra];W=new T(f,'response',g,cc(g)&&dc(g)?W:JSON.stringify(W));d.b(W,c)}var f=b.b,l=b.method,g=b.version;b=ec(g,b.a);if(null!=Ub(l,'VerificationService.')){l=Ub(l,'VerificationService.');try{switch(l){case 'addEventListener':var h=p(b).next().value;$a(a.g,h,e);break;case 'addSessionListener':var k=p(b),m=k.next().value,u=k.next().value;bb(a.g,e,m,u);break;case 'sendUrl':var w=p(b).next().value;pc(a,w,function(){return e(!0)},\nfunction(){return e(!1)});break;case 'setTimeout':var E=p(b),V=E.next().value,wc=E.next().value;a.h[V]=zb(a.a,'setTimeout')(e,wc);break;case 'clearTimeout':var xc=p(b).next().value;Bb(a.a,a.h[xc]);break;case 'setInterval':var Ob=p(b),yc=Ob.next().value,zc=Ob.next().value;a.f[yc]=yb(a.a,e,zc);break;case 'clearInterval':var Ac=p(b).next().value;Ab(a.a,a.f[Ac]);break;case 'injectJavaScriptResource':var Bc=p(b).next().value;qc(a,Bc,function(F){return e(!0,F)},function(){return e(!1)});break;case 'getVersion':p(b).next();\nvar Cc=H().c.omidJsInfo;e(Cc.serviceVersion)}}catch(F){d.b(new T(f,'error',g,'\\n              name: '+F.name+'\\n              message: '+F.message+'\\n              filename: '+F.filename+'\\n              lineNumber: '+F.lineNumber+'\\n              columnNumber: '+F.columnNumber+'\\n              stack: '+F.stack+'\\n              toString(): '+F.toString()+'\\n          '),c)}}};function sc(){var a=I.document.createElement('iframe');a.id='omid_v1_present';a.name='omid_v1_present';a.style.display='none';I.document.body.appendChild(a)}function tc(){var a=new MutationObserver(function(b){b.forEach(function(c){'BODY'===c.addedNodes[0].nodeName&&(sc(),a.disconnect())})});a.observe(I.document.documentElement,{childList:!0})};var X=new Ua,oc=new function(){var a;this.a=a=void 0===a?omidGlobal:a};new nc;var uc=new function(){},vc=new function(){},lc=new function(){this.b=X;this.c=vc;this.a=H()},Dc;I?Dc=I.IntersectionObserver&&(I.MutationObserver||I.ResizeObserver)?new S(I,uc,lc,X):new R(I,vc,lc,oc,X):Dc=null;var $b=Dc,ac=new function(){var a=X;var b=void 0===b?I:b;this.f=a;this.a=b;this.c=H();this.b=[]},hc=new Zb,mc=new function(){var a=X,b=H();this.b=a;this.a=b};I.omidBridge=new Z;new gc;\nif(I.frames&&I.document&&!('omid_v1_present'in I.frames)){var Ec;if(Ec=null==I.document.body)Ec='MutationObserver'in I;Ec?tc():I.document.body?sc():I.document.write('<iframe style=\"display:none\" id=\"omid_v1_present\" name=\"omid_v1_present\"></iframe>')};\n}).call(this, this);";
                                                            }
                                                        }
                                                        AdSessionContext adSessionContextCreateNativeAdSessionContext2 = AdSessionContext.createNativeAdSessionContext(h10.b, strA, arrayList4, strE2, str15);
                                                        wh.p.f(adSessionContextCreateNativeAdSessionContext2, "createNativeAdSessionContext(...)");
                                                        try {
                                                            map5.put("omidAdSession", new z9("native_display_ad", ImpressionType.VIEWABLE, adSessionContextCreateNativeAdSessionContext2, false));
                                                            hc.b.put("deferred", Boolean.TRUE);
                                                            f5 f5Var10 = this.j;
                                                            if (f5Var10 != null) {
                                                                str12 = str;
                                                                str6 = str2;
                                                                try {
                                                                    wh.p.f(str6, str12);
                                                                    ((g5) f5Var10).a(str6, "OMID video ad session created and JavaScript resources injected");
                                                                } catch (Exception e8) {
                                                                    e = e8;
                                                                    f5Var = this.j;
                                                                    if (f5Var != null) {
                                                                        ((g5) f5Var).b(str6, Ed.a(e, j6.a(str6, str12, "Setting up impression tracking for OMID Native Display encountered an unexpected error: ")));
                                                                    }
                                                                    w5 w5Var2 = w5.a;
                                                                    w5.d.a(c5.a(e, "event"));
                                                                }
                                                                str6 = str6;
                                                                it = it2;
                                                                z2 = z;
                                                                str5 = str12;
                                                            } else {
                                                                it = it2;
                                                                z2 = z;
                                                                str5 = str;
                                                                str6 = str2;
                                                            }
                                                        } catch (Exception e9) {
                                                            e = e9;
                                                            str12 = str;
                                                            str6 = str2;
                                                            f5Var = this.j;
                                                            if (f5Var != null) {
                                                                ((g5) f5Var).b(str6, Ed.a(e, j6.a(str6, str12, "Setting up impression tracking for OMID Native Display encountered an unexpected error: ")));
                                                            }
                                                            w5 w5Var3 = w5.a;
                                                            w5.d.a(c5.a(e, "event"));
                                                            str6 = str6;
                                                            it = it2;
                                                            z2 = z;
                                                            str5 = str12;
                                                        }
                                                    }
                                                }
                                                it = it2;
                                                z2 = z;
                                                str5 = str;
                                                str6 = str2;
                                            } catch (Exception e10) {
                                                e = e10;
                                            }
                                        } catch (Exception e11) {
                                            e = e11;
                                            str12 = str;
                                            f5Var = this.j;
                                            if (f5Var != null) {
                                                ((g5) f5Var).b(str6, Ed.a(e, j6.a(str6, str12, "Setting up impression tracking for OMID Native Display encountered an unexpected error: ")));
                                            }
                                            w5 w5Var4 = w5.a;
                                            w5.d.a(c5.a(e, "event"));
                                            str6 = str6;
                                            it = it2;
                                            z2 = z;
                                            str5 = str12;
                                        }
                                    } catch (Exception e12) {
                                        e = e12;
                                        str12 = str;
                                    }
                                } catch (Exception e13) {
                                    e = e13;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final D7 a(P7 p7) {
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "isSkippableVideo ", this));
        }
        Iterator it = p7.c().iterator();
        while (it.hasNext()) {
            D7 d7 = (D7) p7.n((String) it.next()).get(0);
            if (2 == d7.k) {
                return d7;
            }
        }
        return null;
    }

    public final void a(boolean z, Ya ya) {
        Set<Hc> setD;
        AdConfig.ViewabilityConfig viewability;
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).a("Q0", C0.a("Q0", "TAG", "omidSessionForHtmlMarkup ", this));
        }
        AdConfig adConfig = this.b;
        AdConfig.OmidConfig omidConfig = (adConfig == null || (viewability = adConfig.getViewability()) == null) ? null : viewability.getOmidConfig();
        if (omidConfig == null || omidConfig.isOmidEnabled()) {
            G9.a.getClass();
            if (Omid.isActive() && (setD = d(this.g.indexOf(ya))) != null) {
                for (Hc hc : setD) {
                    if (3 == hc.a) {
                        try {
                            String str = (String) hc.a("creativeType", String.class);
                            String str2 = (String) hc.a("customReferenceData", String.class);
                            Boolean bool = (Boolean) hc.a("isolateVerificationScripts", Boolean.class);
                            Byte b = (Byte) hc.a("impressionType", Byte.class);
                            z9 z9VarA = (str == null || bool == null || b == null) ? null : C9.a(str, ya, bool.booleanValue(), this.t.e(), b.byteValue(), str2);
                            if (z9VarA != null) {
                                hc.b.put("omidAdSession", z9VarA);
                                hc.b.put("deferred", Boolean.valueOf(z));
                                f5 f5Var2 = this.j;
                                if (f5Var2 != null) {
                                    wh.p.f("Q0", "TAG");
                                    ((g5) f5Var2).a("Q0", "OMID ad session created and WebView container registered with OMID");
                                }
                            } else {
                                f5 f5Var3 = this.j;
                                if (f5Var3 != null) {
                                    wh.p.f("Q0", "TAG");
                                    ((g5) f5Var3).a("Q0", "Ignoring IAB meta data for this ad markup");
                                }
                            }
                        } catch (Exception e) {
                            f5 f5Var4 = this.j;
                            if (f5Var4 != null) {
                                ((g5) f5Var4).b("Q0", Ed.a(e, j6.a("Q0", "TAG", "Setting up impression tracking for IAB encountered an unexpected error: ")));
                            }
                            w5 w5Var = w5.a;
                            w5.d.a(c5.a(e, "event"));
                        }
                    }
                }
            }
        }
    }

    public static final void a(Q0 q0, h hVar, String str) {
        f5 f5Var = q0.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "updateAdForBlob ", q0));
        }
        hVar.e(str);
        f5 f5Var2 = q0.j;
        if (f5Var2 != null) {
            ((g5) f5Var2).c("Q0", C0.a("Q0", "TAG", "updateAd ", q0));
        }
        x0 x0Var = q0.u;
        if (x0Var != null) {
            x0Var.a(hVar);
        }
    }

    public void a(String str, String str2) {
        wh.p.g(str, "blob");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "saveBlob ", this));
        }
        A a = this.C;
        int iHashCode = hashCode();
        P0 p0 = new P0(this, str2, str);
        a.getClass();
        A.a(iHashCode, p0);
    }

    public void a(String str, String str2, a2 a2Var, String str3) {
        wh.p.g(str, "jsCallbackNamespace");
        wh.p.g(str2, "callback");
        wh.p.g(a2Var, "receiver");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getBlob ", this));
        }
        A a = this.C;
        int iHashCode = hashCode();
        H0 h0 = new H0(this, str3, a2Var, str, str2);
        a.getClass();
        A.a(iHashCode, h0);
    }

    @UiThread
    public void a(h hVar, boolean z, short s) {
        x0 x0Var;
        wh.p.g(hVar, "ad");
        f5 f5Var = this.j;
        if (f5Var != null) {
            ((g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onVastProcessCompleted ", this));
        }
        h hVarM = m();
        if (hVarM == null || W()) {
            hVarM = null;
        }
        if (hVarM == null) {
            return;
        }
        f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            StringBuilder sbA = j6.a("Q0", "TAG", "Vast processing completed for ad with impressionId : ");
            sbA.append(hVarM.s());
            ((g5) f5Var2).c("Q0", sbA.toString());
        }
        String strU = hVarM.u();
        int iHashCode = strU.hashCode();
        if (iHashCode != -1084172778) {
            if (iHashCode != 3213227) {
                if (iHashCode == 1236050372 && strU.equals("htmlUrl")) {
                    return;
                }
            } else if (strU.equals("html")) {
                return;
            }
        } else if (strU.equals("inmobiJson")) {
            if (this.a == 2 && (x0Var = this.u) != null) {
                x0Var.a(hVar);
                A0 a0P = p();
                String strK = x0Var.k();
                a0P.getClass();
                wh.p.g(hVar, "primaryAd");
                wh.p.g(strK, "clientReqId");
                Set setY = hVar.y();
                if (setY.isEmpty()) {
                    a0P.a.a(a0P.c, true, (short) 0);
                    return;
                }
                String string = UUID.randomUUID().toString();
                wh.p.f(string, "toString(...)");
                k kVar = new k(string, setY, a0P.g, null, 16);
                String strF = hVar.f();
                if (strF != null) {
                    r1.a(kVar, strF);
                    return;
                }
                return;
            }
            f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                wh.p.f("Q0", "TAG");
                ((g5) f5Var3).b("Q0", "Found inconsistent state after vast processing");
                return;
            }
            return;
        }
        f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            StringBuilder sbA2 = j6.a("Q0", "TAG", "Can not handle fallback for");
            sbA2.append(hVarM.u());
            ((g5) f5Var4).b("Q0", sbA2.toString());
        }
        throw new IllegalStateException("Can not handle fallback for markup type: " + hVarM.u());
    }
}
