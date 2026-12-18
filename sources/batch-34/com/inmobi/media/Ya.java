package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Base64;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.RootConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.partials.InMobiNetworkBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class Ya extends V1 implements InterfaceC0038x, a2, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, L9, Aa {
    public static final Ia N0 = new Ia();
    public static final Ga O0 = new Ga();
    public static final String P0 = Ya.class.getSimpleName();
    public static final v1 Q0 = new v1(Boolean.FALSE, Ha.a, false, true);
    public boolean A;
    public Map A0;
    public boolean B;
    public final La B0;
    public String C;
    public final Xa C0;
    public final AtomicBoolean D;
    public String D0;
    public final Object E;
    public final Ra E0;
    public final Object F;
    public final Pa F0;
    public boolean G;
    public final Ja G0;
    public final boolean H;
    public boolean H0;
    public View I;
    public Z2 I0;
    public WebChromeClient.CustomViewCallback J;
    public final Sa J0;
    public int K;
    public final Ua K0;
    public long L;
    public final Ta L0;
    public String M;
    public Nd M0;
    public final AtomicBoolean N;
    public final fb O;
    public String P;
    public Map Q;
    public Z1 R;
    public InterfaceC0038x S;
    public boolean T;
    public boolean U;
    public Z V;
    public md W;
    public final boolean a0;
    public final byte b;
    public int b0;
    public final Set c;
    public String c0;
    public String d;
    public int[] d0;
    public final boolean e;
    public long e0;
    public String f;
    public int f0;
    public long g;
    public final Ka g0;
    public final bb h;
    public final Qa h0;
    public final f5 i;
    public int i0;
    public byte j;
    public int j0;
    public WeakReference k;
    public final Z6 k0;
    public WeakReference l;
    public final GestureDetector l0;
    public ab m;
    public boolean m0;
    public final Va n;
    public boolean n0;
    public String o;
    public U3 o0;
    public f7 p;
    public S3 p0;
    public AdConfig q;
    public String q0;
    public boolean r;
    public K9 r0;
    public boolean s;
    public n0 s0;
    public JSONObject t;
    public final AtomicBoolean t0;
    public JSONObject u;
    public boolean u0;
    public boolean v;
    public I v0;
    public boolean w;
    public String w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public Pd y0;
    public qd z;
    public boolean z0;

    public static final void a(Ya ya, byte[] bArr, WatermarkData watermarkData) {
        wh.p.g(ya, "this$0");
        wh.p.g(bArr, "$overlayBytes");
        wh.p.g(watermarkData, "$watermarkData");
        if (ya.N.get()) {
            return;
        }
        f5 f5Var = ya.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "adding overlay to renderview");
        }
        Context context = ya.getContext();
        wh.p.f(context, "getContext(...)");
        FrameLayout frameLayoutA = Ad.a(context, bArr, watermarkData.getAlpha());
        wh.p.g(frameLayoutA, "overlayLayout");
        wh.p.g(ya, "renderView");
        if (ya.getParent() != null) {
            ViewParent parent = ya.getParent();
            wh.p.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).addView(frameLayoutA, 0);
        }
        ya.getViewableAd().a(frameLayoutA, FriendlyObstructionPurpose.NOT_VISIBLE);
        ya.N.set(true);
    }

    public static /* synthetic */ void getAdType$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getCloseAssetArea$annotations() {
    }

    public static /* synthetic */ void getImpressionType$annotations() {
    }

    public static /* synthetic */ void getMarkupType$annotations() {
    }

    public static /* synthetic */ void getMarkupTypeAdUnit$annotations() {
    }

    public static /* synthetic */ void getPlacementType$annotations() {
    }

    public static /* synthetic */ void getViewState$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getWindowInsetListener$annotations() {
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public final void b() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "destroyContainer "));
        }
        if (this.D.get()) {
            return;
        }
        if (!this.y) {
            this.y = true;
            return;
        }
        this.D.set(true);
        Pd pd = this.y0;
        if (pd != null) {
            pd.a();
        }
        Z2 z2 = this.I0;
        if (z2 != null) {
            z2.b();
        }
        this.G = true;
        this.K = -1;
        removeJavascriptInterface("sdkController");
        f7 f7Var = this.p;
        AdConfig adConfig = null;
        if (f7Var != null) {
            S6 s6 = f7Var.d;
            if (s6 != null) {
                s6.a();
            }
            f7Var.d = null;
            S6 s7 = f7Var.e;
            if (s7 != null) {
                s7.a();
            }
            f7Var.e = null;
            S6 s8 = f7Var.f;
            if (s8 != null) {
                s8.a();
            }
            f7Var.f = null;
        }
        this.k.clear();
        WeakReference weakReference = this.l;
        if (weakReference != null) {
            weakReference.clear();
        }
        md mdVar = this.W;
        if (mdVar != null) {
            mdVar.e();
        }
        md mdVar2 = this.W;
        if (mdVar2 != null) {
            mdVar2.a();
        }
        u();
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            ((g5) f5Var2).a(str2, Wa.a(this, str2, "TAG", "stopTrackingAudioVolume "));
        }
        C0033s c0033s = C0033s.a;
        C0033s.c(this.i, this.g0);
        setFriendlyViews(null);
        this.p0 = null;
        this.m = null;
        this.S = null;
        this.V = null;
        this.m0 = false;
        ViewParent parent = getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this);
            removeAllViews();
        }
        AdConfig adConfig2 = this.q;
        if (adConfig2 == null) {
            wh.p.y("mAdConfig");
        } else {
            adConfig = adConfig2;
        }
        AdConfig.OmidConfig omidConfig = adConfig.getViewability().getOmidConfig();
        if (this.a0 && omidConfig.isOmidEnabled()) {
            G9.a.getClass();
            if (Omid.isActive()) {
                new cb(this, omidConfig.getWebViewRetainTime()).a();
                return;
            }
        }
        destroy();
    }

    public final void c(boolean z) {
        n0 n0Var;
        AdQualityControl adQualityControl;
        Activity activity;
        n0 n0Var2;
        AdQualityControl adQualityControl2;
        qd qdVar = z ? qd.c : qd.b;
        if (this.z == qdVar || this.G) {
            return;
        }
        this.z = qdVar;
        if (z) {
            getListener().i(this);
        }
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "fireViewableChange " + this + ' ' + z);
        }
        b("window.mraidview.broadcastEvent('viewableChange'," + z + ");");
        n0 n0Var3 = this.s0;
        if (n0Var3 != null) {
            qd qdVar2 = this.z;
            wh.p.g(qdVar2, "adViewableStatus");
            n0Var3.h = qdVar2;
        }
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            StringBuilder sbA = j6.a(str2, "TAG", "fireAQSession - ");
            sbA.append(getAdType());
            sbA.append(" type - sdk - ");
            sbA.append(Build.VERSION.SDK_INT);
            ((g5) f5Var2).a(str2, sbA.toString());
        }
        if (!wh.p.b(getAdType(), "int") || Build.VERSION.SDK_INT < 29 || (activity = (Activity) this.k.get()) == null) {
            n0 n0Var4 = this.s0;
            if (n0Var4 == null) {
                wh.p.y("adQualityManager");
                n0Var = null;
            } else {
                n0Var = n0Var4;
            }
            n0Var.getClass();
            wh.p.g(this, "adView");
            if (!n0Var.a()) {
                n0Var.a("session state invalid");
                return;
            }
            n0Var.a("session start trigger...");
            n0Var.c.set(true);
            AdQualityControl adQualityControl3 = n0Var.g;
            if (adQualityControl3 == null || !adQualityControl3.getTakeScreenshot() || (adQualityControl = n0Var.g) == null) {
                return;
            }
            n0Var.a(this, (long) (adQualityControl.getScreenshotDelayInSeconds() * 1000), false, null);
            return;
        }
        n0 n0Var5 = this.s0;
        if (n0Var5 == null) {
            wh.p.y("adQualityManager");
            n0Var2 = null;
        } else {
            n0Var2 = n0Var5;
        }
        n0Var2.getClass();
        wh.p.g(activity, "activity");
        if (!n0Var2.a()) {
            n0Var2.a("session state invalid");
            return;
        }
        n0Var2.a("session start trigger...");
        n0Var2.c.set(true);
        AdQualityControl adQualityControl4 = n0Var2.g;
        if (adQualityControl4 == null || !adQualityControl4.getTakeScreenshot() || (adQualityControl2 = n0Var2.g) == null) {
            return;
        }
        n0Var2.a(activity, (long) (adQualityControl2.getScreenshotDelayInSeconds() * 1000), false, null);
    }

    public final void d(String str) {
        fb fbVar = this.O;
        if (fbVar != null) {
            fbVar.b();
        }
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "loadUrlInWebView "));
        }
        this.G = false;
        if (this.D.get() || str == null) {
            return;
        }
        InMobiNetworkBridge.webviewLoadUrl(this, str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch("com.inmobi", this, me);
        return super.dispatchTouchEvent(me);
    }

    public final void e(boolean z) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "processUseCustomCloseRequest " + this + ' ' + z);
        }
        setUseCustomClose(z);
        v();
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public Object getDataModel() {
        return null;
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public View getVideoContainerView() {
        return null;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        wh.p.g(motionEvent, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        wh.p.g(motionEvent, "e");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        wh.p.g(motionEvent2, "e2");
        return false;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        wh.p.g(motionEvent2, "e2");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        wh.p.g(motionEvent, "e");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Ya(Context context, byte b, Set set, String str, boolean z, String str2, long j, bb bbVar, f5 f5Var, int i) {
        set = (i & 4) != 0 ? null : set;
        str = (i & 8) != 0 ? null : str;
        z = (i & 16) != 0 ? false : z;
        str2 = (i & 32) != 0 ? "DEFAULT" : str2;
        j = (i & 64) != 0 ? -1L : j;
        bbVar = (i & 128) != 0 ? null : bbVar;
        wh.p.g(context, "context");
        wh.p.g(str2, "landingScheme");
        Context applicationContext = context.getApplicationContext();
        wh.p.f(applicationContext, "getApplicationContext(...)");
        super(applicationContext);
        this.b = b;
        this.c = set;
        this.d = str;
        this.e = z;
        this.f = str2;
        this.g = j;
        this.h = bbVar;
        this.i = f5Var;
        this.k = new WeakReference(null);
        this.n = new Va();
        this.o = "Default";
        this.v = true;
        this.w = true;
        this.y = true;
        this.z = qd.a;
        this.D = new AtomicBoolean(false);
        this.E = new Object();
        this.F = new Object();
        this.H = true;
        this.K = -1;
        this.L = Long.MIN_VALUE;
        this.N = new AtomicBoolean(false);
        this.g0 = new Ka(this);
        this.h0 = new Qa(this);
        this.i0 = Integer.MIN_VALUE;
        this.j0 = Integer.MIN_VALUE;
        this.t0 = new AtomicBoolean(true);
        this.B0 = new La(this);
        this.C0 = new Xa(this);
        this.D0 = "html";
        this.E0 = new Ra(this);
        this.F0 = new Pa(this);
        this.G0 = new Ja(this);
        wh.p.f(P0, "TAG");
        toString();
        N0.getClass();
        Q0.a();
        this.S = this;
        this.a0 = true;
        this.r0 = new K9();
        this.k0 = new Z6(this);
        GestureDetector gestureDetector = new GestureDetector(context, this);
        gestureDetector.setOnDoubleTapListener(this);
        gestureDetector.setIsLongpressEnabled(b == 1);
        this.l0 = gestureDetector;
        if (bbVar != null) {
            this.O = new fb(bbVar);
        }
        Ea.a(this, f5Var);
        this.J0 = new Sa(this);
        this.K0 = new Ua(this);
        this.L0 = new Ta(this);
        this.M0 = (this.H0 || y2.a(context)) ? new Nd(0, 44, 44, 0) : new Nd(0, 0, 0, 0);
    }

    private final AdConfig.MraidConfig getMraidConfig() {
        AdConfig adConfig = this.q;
        if (adConfig == null) {
            wh.p.y("mAdConfig");
            adConfig = null;
        }
        return adConfig.getMraidConfig();
    }

    public final o6 f() {
        u6 u6Var;
        String str;
        Y y;
        String strB;
        Y y2;
        String strM;
        Y y3;
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "initLandingPageHandler "));
        }
        p6 p6Var = new p6(this.e, this.f, getAdConfig().isCCTEnabled(), getAdConfig().getPartialTabsEnabled());
        Context context = getContext();
        wh.p.f(context, "getContext(...)");
        Pa pa = this.F0;
        Ra ra = this.E0;
        if (this.e) {
            u6Var = null;
        } else {
            bb bbVar = this.h;
            long jL = (bbVar == null || (y3 = bbVar.a) == null) ? 0L : y3.l();
            String impressionId = getImpressionId();
            String str3 = RootConfig.DEFAULT_URL;
            String str4 = impressionId == null ? RootConfig.DEFAULT_URL : impressionId;
            bb bbVar2 = this.h;
            String str5 = (bbVar2 == null || (y2 = bbVar2.a) == null || (strM = y2.m()) == null) ? RootConfig.DEFAULT_URL : strM;
            bb bbVar3 = this.h;
            String str6 = (bbVar3 == null || (y = bbVar3.a) == null || (strB = y.b()) == null) ? RootConfig.DEFAULT_URL : strB;
            bb bbVar4 = this.h;
            String str7 = (bbVar4 == null || (str = bbVar4.b) == null) ? RootConfig.DEFAULT_URL : str;
            String str8 = bbVar4 != null ? bbVar4.e : RootConfig.DEFAULT_URL;
            if (bbVar4 != null) {
                str3 = bbVar4.c;
            }
            u6Var = new u6(jL, str4, str5, str6, str7, str8, str3, bbVar4 != null ? bbVar4.g : false, this.f);
        }
        return new o6(context, p6Var, pa, ra, this, u6Var, this.i);
    }

    public final void g() {
        if (this.z0) {
            f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                wh.p.f(str, "TAG");
                ((g5) f5Var).a(str, "fireAdFailed " + this + " - Ad is already unloaded");
                return;
            }
            return;
        }
        this.n0 = true;
        fb fbVar = this.O;
        if (fbVar != null) {
            Map mapA = fbVar.a();
            long j = fbVar.b;
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            ic icVar = ic.a;
            ic.b("FireAdFailed", mapA, mc.a);
        }
        getListener().g(this);
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public AdConfig getAdConfig() {
        AdConfig adConfig = this.q;
        if (adConfig != null) {
            return adConfig;
        }
        wh.p.y("mAdConfig");
        return null;
    }

    public final Z getAdPodHandler() {
        return this.V;
    }

    public final n0 getAdQualityManager() {
        n0 n0Var = this.s0;
        if (n0Var != null) {
            return n0Var;
        }
        wh.p.y("adQualityManager");
        return null;
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public String getAdType() {
        return this.P;
    }

    public final boolean getAllowAutoRedirection() {
        return this.U;
    }

    public final String getBeaconUrl() {
        return this.w0;
    }

    public final Nd getCloseAssetArea() {
        return this.M0;
    }

    public final long getConfiguredArea() {
        return this.e0;
    }

    public Context getContainerContext() {
        Activity activity = (Activity) this.k.get();
        if (activity != null) {
            return activity;
        }
        Context context = getContext();
        wh.p.f(context, "getContext(...)");
        return context;
    }

    public final String getContentURL() {
        return this.c0;
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public String getCreativeId() {
        return this.M;
    }

    public final String getCurrentPosition() {
        JSONObject jSONObject = this.u;
        String string = jSONObject != null ? jSONObject.toString() : null;
        return string == null ? RootConfig.DEFAULT_URL : string;
    }

    public final Object getCurrentPositionMonitor() {
        return this.F;
    }

    @WorkerThread
    public final int getCurrentRenderingPodAdIndex() {
        Z z = this.V;
        if (z != null) {
            return ((Q0) z).l(this);
        }
        return 0;
    }

    public final String getDefaultPosition() {
        JSONObject jSONObject = this.t;
        String string = jSONObject != null ? jSONObject.toString() : null;
        return string == null ? RootConfig.DEFAULT_URL : string;
    }

    public final Object getDefaultPositionMonitor() {
        return this.E;
    }

    public final S3 getEmbeddedBrowserJSCallbacks() {
        return this.p0;
    }

    public Map<View, FriendlyObstructionPurpose> getFriendlyViews() {
        return this.Q;
    }

    public final Activity getFullScreenActivity() {
        return (Activity) this.k.get();
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public InterfaceC0037w getFullScreenEventsListener() {
        return this.J0;
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public String getImpressionId() {
        return this.d;
    }

    public final byte getImpressionType() {
        return this.j;
    }

    public final String getLandingScheme() {
        return this.f;
    }

    public final ab getListener() {
        ab abVar = this.m;
        if (abVar != null) {
            return abVar;
        }
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "listener getter "));
        }
        Ga ga = O0;
        this.m = ga;
        return ga;
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public String getMarkupType() {
        return this.D0;
    }

    public final String getMarkupTypeAdUnit() {
        return this.D0;
    }

    public final f7 getMediaProcessor() {
        return this.p;
    }

    public final int getMinimumPixelsPainted() {
        return this.f0;
    }

    public final String getMraidJsString() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "mraidJsString getter "));
        }
        Context context = getContext();
        wh.p.f(context, "getContext(...)");
        String strA = new U9(context, "mraid_js_store").a("mraid_js_string");
        if (strA == null) {
            f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str2 = P0;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).a(str2, "Returning default Mraid Js string.");
            }
            return "var imIsObjValid=function(a){return\"undefined\"!=typeof a&&null!=a?!0:!1},EventListeners=function(a){this.event=a;this.count=0;var b=[];this.add=function(a){b.push(a);++this.count};this.remove=function(a){var f=!1,d=this;b=b.filter(function(b){if(b=b===a)--d.count,f=!0;return!b});return f};this.removeAll=function(){b=[];this.count=0};this.broadcast=function(a){b.forEach(function(f){try{f.apply({},a)}catch(b){}})};this.toString=function(){var c=[a,\":\"];b.forEach(function(a){c.push(\"|\",String(a),\"|\")});\nreturn c.join(\"\")}},InmobiObj=function(){this.listeners=[];this.addEventListener=function(a,b){try{if(imIsObjValid(b)&&imIsObjValid(a)){var c=this.listeners;c[a]||(c[a]=new EventListeners);c[a].add(b);\"micIntensityChange\"==a&&window.imraidview.startListeningMicIntensity();\"deviceMuted\"==a&&window.imraidview.startListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&window.imraidview.startListeningDeviceVolumeChange();\"volumeChange\"==a&&window.imraidview.startListeningVolumeChange();\"headphones\"==a&&\nwindow.imraidview.startListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&window.imraidview.startListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&window.imraidview.registerDownloaderCallbacks()}}catch(f){this.log(f)}};this.removeEventListener=function(a,b){if(imIsObjValid(a)){var c=this.listeners;imIsObjValid(c[a])&&(imIsObjValid(b)?c[a].remove(b):c[a].removeAll());\"micIntensityChange\"==a&&0==c[a].count&&window.imraidview.stopListeningMicIntensity();\"deviceMuted\"==a&&0==c[a].count&&\nwindow.imraidview.stopListeningDeviceMuteEvents();\"deviceVolumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningDeviceVolumeChange();\"volumeChange\"==a&&0==c[a].count&&window.imraidview.stopListeningVolumeChange();\"headphones\"==a&&0==c[a].count&&window.imraidview.stopListeningHeadphonePluggedEvents();\"backButtonPressed\"==a&&0==c[a].count&&window.imraidview.stopListeningForBackButtonPressedEvent();\"downloadStatusChanged\"==a&&0==c[a].count&&window.imraidview.unregisterDownloaderCallbacks()}};\nthis.broadcastEvent=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)b[c]=arguments[c];c=b.shift();try{this.listeners[c]&&this.listeners[c].broadcast(b)}catch(f){}}};this.sendSaveContentResult=function(a){if(imIsObjValid(a)){for(var b=Array(arguments.length),c=0;c<arguments.length;c++)if(2==c){var f=arguments[c],f=JSON.parse(f);b[c]=f}else b[c]=arguments[c];f=b[1];\"success\"!=f&&(c=b[0].substring(b[0].indexOf(\"_\")+1),imraid.saveContentIDMap[c]&&delete imraid.saveContentIDMap[c]);\nwindow.imraid.broadcastEvent(b[0],b[1],b[2])}}},__im__iosNativeMessageHandler=void 0;window.webkit&&(window.webkit.messageHandlers&&window.webkit.messageHandlers.nativeMessageHandler)&&(__im__iosNativeMessageHandler=window.webkit.messageHandlers.nativeMessageHandler);\nvar __im__iosNativeCall={nativeCallInFlight:!1,nativeCallQueue:[],executeNativeCall:function(a){this.nativeCallInFlight?this.nativeCallQueue.push(a):(this.nativeCallInFlight=!0,imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=a)},nativeCallComplete:function(a){0==this.nativeCallQueue.length?this.nativeCallInFlight=!1:(a=this.nativeCallQueue.shift(),imIsObjValid(__im__iosNativeMessageHandler)?__im__iosNativeMessageHandler.postMessage(a):window.location=\na)}},IOSNativeCall=function(){this.urlScheme=\"\";this.executeNativeCall=function(a){if(imIsObjValid(__im__iosNativeMessageHandler)){f={};f.command=a;f.scheme=this.urlScheme;for(var b={},c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b[arguments[c]]=\"\"+d);f.params=b}else for(var f=this.urlScheme+\"://\"+a,d,b=!0,c=1;c<arguments.length;c+=2)d=arguments[c+1],null!=d&&(b?(f+=\"?\",b=!1):f+=\"&\",f+=arguments[c]+\"=\"+escape(d));__im__iosNativeCall.executeNativeCall(f);return\"OK\"};this.nativeCallComplete=\nfunction(a){__im__iosNativeCall.nativeCallComplete(a);return\"OK\"};this.updateKV=function(a,b){this[a]=b;var c=this.broadcastMap[a];c&&this.broadcastEvent(c,b)}};\n(function(){var a=window.mraidview={};a.orientationProperties={allowOrientationChange:!0,forceOrientation:\"none\",direction:\"right\"};var b=[],c=!1;a.detectAndBlockFraud=function(f){a.isPossibleFraud()&&a.fireRedirectFraudBeacon(f);return!1};a.popupBlocked=function(f){a.firePopupBlockedBeacon(f)};a.zeroPad=function(a){var c=\"\";10>a&&(c+=\"0\");return c+a};a.supports=function(a){console.log(\"bridge: supports (MRAID)\");if(\"string\"!=typeof a)window.mraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\n\"supports\");else return\"false\"!=sdkController.supports(\"window.mraidview\",a)};a.useCustomClose=function(a){try{sdkController.useCustomClose(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"use CustomClose: \"+c)}};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};a.stackCommands=function(a,d){c?b.push(a):(eval(a),d&&(c=!0))};a.setOrientationProperties=function(f){try{f?(\"undefined\"!=typeof f.allowOrientationChange&&(a.orientationProperties.allowOrientationChange=\nf.allowOrientationChange),\"undefined\"!=typeof f.forceOrientation&&(a.orientationProperties.forceOrientation=f.forceOrientation)):f=null,sdkController.setOrientationProperties(\"window.mraidview\",a.stringify(a.orientationProperties))}catch(c){imraidview.showAlert(\"setOrientationProperties: \"+c+\", props = \"+f)}};a.getOrientationProperties=function(){return{forceOrientation:a.orientationProperties.forceOrientation,allowOrientationChange:a.orientationProperties.allowOrientationChange}};a.resizeProps=null;\na.open=function(a){\"undefined\"==typeof a&&(a=null);try{sdkController.open(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"open: \"+c)}};a.getScreenSize=function(){try{return eval(\"(\"+sdkController.getScreenSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getScreenSize: \"+a)}};a.getMaxSize=function(){try{return eval(\"(\"+sdkController.getMaxSize(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getMaxSize: \"+a)}};a.getCurrentPosition=function(){try{return eval(\"(\"+sdkController.getCurrentPosition(\"window.mraidview\")+\n\")\")}catch(a){imraidview.showAlert(\"getCurrentPosition: \"+a)}};a.getDefaultPosition=function(){try{return eval(\"(\"+sdkController.getDefaultPosition(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getDefaultPosition: \"+a)}};a.getState=function(){try{return String(sdkController.getState(\"window.mraidview\"))}catch(a){imraidview.showAlert(\"getState: \"+a)}};a.isViewable=function(){if(imraidview.fallbackViewabilityEnabled())return imraidview.checkFallbackViewable();try{return sdkController.isViewable(\"window.mraidview\")}catch(a){imraidview.showAlert(\"isViewable: \"+\na)}};a.getPlacementType=function(){return sdkController.getPlacementType(\"window.mraidview\")};a.close=function(){try{sdkController.close(\"window.mraidview\")}catch(a){imraidview.showAlert(\"close: \"+a)}};\"function\"!=typeof String.prototype.startsWith&&(String.prototype.startsWith=function(a){return 0==this.indexOf(a)});a.playVideo=function(a){var c=\"\";null!=a&&(c=a);try{sdkController.playVideo(\"window.mraidview\",c)}catch(b){imraidview.showAlert(\"playVideo: \"+b)}};a.stringify=function(c){if(\"undefined\"===\ntypeof JSON){var b=\"\",e;if(\"undefined\"==typeof c.length)return a.stringifyArg(c);for(e=0;e<c.length;e++)0<e&&(b+=\",\"),b+=a.stringifyArg(c[e]);return b+\"]\"}return JSON.stringify(c)};a.stringifyArg=function(a){var c,b,g;b=typeof a;c=\"\";if(\"number\"===b||\"boolean\"===b)c+=args;else if(a instanceof Array)c=c+\"[\"+a+\"]\";else if(a instanceof Object){b=!0;c+=\"{\";for(g in a)null!==a[g]&&(b||(c+=\",\"),c=c+'\"'+g+'\":',b=typeof a[g],c=\"number\"===b||\"boolean\"===b?c+a[g]:\"function\"===typeof a[g]?c+'\"\"':a[g]instanceof\nObject?c+this.stringify(args[i][g]):c+'\"'+a[g]+'\"',b=!1);c+=\"}\"}else a=a.replace(/\\\\/g,\"\\\\\\\\\"),a=a.replace(/\"/g,'\\\\\"'),c=c+'\"'+a+'\"';imraidview.showAlert(\"json:\"+c);return c};getPID=function(a){var c=\"\";null!=a&&(\"undefined\"!=typeof a.id&&null!=a.id)&&(c=a.id);return c};a.storePicture=function(c){console.log(\"bridge: storePicture\");if(\"string\"!=typeof c)window.mraid.broadcastEvent(\"error\",\"storePicture method expects url as string parameter\",\"storePicture\");else{if(a.supports(\"storePicture\"))return!window.confirm(\"Do you want to download the file?\")?\n(window.mraid.broadcastEvent(\"error\",\"Store picture on \"+c+\" was cancelled by user.\",\"storePicture\"),!1):sdkController.storePicture(\"window.mraidview\",c);window.mraid.broadcastEvent(\"error\",\"Store picture on \"+c+\" was cancelled because it is unsupported in this device/app.\",\"storePicture\")}};a.fireMediaTrackingEvent=function(a,c){};a.fireMediaErrorEvent=function(a,c){};a.fireMediaTimeUpdateEvent=function(a,c,b){};a.fireMediaCloseEvent=function(a,c,b){};a.fireMediaVolumeChangeEvent=function(a,c,b){};\na.broadcastEvent=function(){window.mraid.broadcastEvent.apply(window.mraid,arguments)};a.unload=function(){try{sdkController.unload(\"window.mraidview\")}catch(a){}};a.getCurrentAppOrientation=function(){var c;switch(a.orientation){case 0:case 180:c=\"portrait\";break;case 90:case 270:c=\"landscape\";break;default:c=\"none\"}return{orientation:c,locked:!1}};a.expand=function(a){try{\"undefined\"==typeof a&&(a=null),sdkController.expand(\"window.mraidview\",a)}catch(c){imraidview.showAlert(\"executeNativeExpand: \"+\nc+\", URL = \"+a)}};a.setExpandProperties=function(c){try{c?this.props=c:c=null;if(\"undefined\"!=typeof c.lockOrientation&&null!=c.lockOrientation&&\"undefined\"!=typeof c.orientation&&null!=c.orientation){var b={};b.allowOrientationChange=!c.lockOrientation;b.forceOrientation=c.orientation;a.setOrientationProperties(b)}sdkController.setExpandProperties(\"window.mraidview\",a.stringify(c))}catch(e){imraidview.showAlert(\"executeNativesetExpandProperties: \"+e+\", props = \"+c)}};a.getExpandProperties=function(){try{return eval(\"(\"+\nsdkController.getExpandProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getExpandProperties: \"+a)}};a.resizeProps=null;a.setResizeProperties=function(c){var b,e;try{b=parseInt(c.width);e=parseInt(c.height);if(isNaN(b)||isNaN(e)||1>b||1>e)throw\"Invalid\";c.width=b;c.height=e;a.resizeProps=c;sdkController.setResizeProperties(\"window.mraidview\",a.stringify(c))}catch(g){window.mraid.broadcastEvent(\"error\",\"Invalid properties.\",\"setResizeProperties\")}};a.getResizeProperties=function(){try{return eval(\"(\"+\nsdkController.getResizeProperties(\"window.mraidview\")+\")\")}catch(a){imraidview.showAlert(\"getResizeProperties: \"+a)}};a.resize=function(){if(null==a.resizeProps)window.mraid.broadcastEvent(\"error\",\"Valid resize dimensions must be provided before calling resize\",\"resize\");else try{sdkController.resize(\"window.mraidview\")}catch(c){imraidview.showAlert(\"resize called in bridge\")}}})();\n(function(){var a=window.mraid=new InmobiObj,b=window.mraidview,c=!1;b.isAdShownToUser=!1;b.onUserInteraction=function(){imraidview.onUserInteraction();c=!0};b.isPossibleFraud=function(){return a.supports(\"redirectFraudDetection\")&&(!b.isAdShownToUser||!c)};b.fireRedirectFraudBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var c={};c.trigger=a;c.isAdShown=b.isAdShownToUser.toString();inmobi.recordEvent(135,c)}};b.getSdkVersionInt=function(){for(var a=imraid.getSdkVersion().split(\".\"),\nc=a.length,b=\"\",g=0;g<c;g++)b+=a[g];return parseInt(b)};b.firePopupBlockedBeacon=function(a){if(\"undefined\"!=typeof inmobi&&inmobi.recordEvent){var c={};c.trigger=a;inmobi.recordEvent(136,c)}};window.onbeforeunload=function(){b.detectAndBlockFraud(\"redirect\")};a.addEventListener(\"viewableChange\",function(a){a&&!b.isAdShownToUser&&(b.isAdShownToUser=!0)});a.useCustomClose=b.useCustomClose;a.close=b.close;a.getExpandProperties=function(){if(1083<=b.getSdkVersionInt())return window.mraid.broadcastEvent(\"error\",\n\"Method not supported\",\"getExpandProperties\"),null;window.mraid.broadcastEvent(\"error\",\"MRAID getExpandProperties is deprecated\",\"getExpandProperties\");return b.getExpandProperties()};a.setExpandProperties=function(c){1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"setExpandProperties\"):(\"undefined\"!=typeof c&&(\"useCustomClose\"in c&&\"undefined\"!=typeof a.getState()&&\"expanded\"!=a.getState())&&a.useCustomClose(c.useCustomClose),window.mraid.broadcastEvent(\"error\",\n\"MRAID setExpandProperties is deprecated\",\"setExpandProperties\"),b.setExpandProperties(c))};a.getResizeProperties=function(){if(1083<=b.getSdkVersionInt())return window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"getResizeProperties\"),null;window.mraid.broadcastEvent(\"error\",\"MRAID getResizeProperties is deprecated\",\"getResizeProperties\");return b.getResizeProperties()};a.setResizeProperties=function(a){1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\n\"setResizeProperties\"):(window.mraid.broadcastEvent(\"error\",\"MRAID setResizeProperties is deprecated\",\"setResizeProperties\"),b.setResizeProperties(a))};a.getOrientationProperties=b.getOrientationProperties;a.setOrientationProperties=b.setOrientationProperties;a.expand=function(a){try{1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"expand\"):(window.mraid.broadcastEvent(\"error\",\"MRAID expand is deprecated\",\"expand\"),b.expand(a))}catch(c){window.mraid.broadcastEvent(\"error\",\n\"error\",\"expand\")}};a.getMaxSize=b.getMaxSize;a.getState=b.getState;a.isViewable=b.isViewable;a.createCalendarEvent=function(a){window.mraid.broadcastEvent(\"error\",\"Method not supported\",\"createCalendarEvent\")};a.open=function(c){b.detectAndBlockFraud(\"mraid.open\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"open\"):b.open(c))};a.resize=function(){try{1083<=b.getSdkVersionInt()?window.mraid.broadcastEvent(\"error\",\"MRAID resize not supported\",\"resize\"):(window.mraid.broadcastEvent(\"error\",\n\"MRAID resize is deprecated\",\"resize\"),b.expand())}catch(a){window.mraid.broadcastEvent(\"error\",\"error\",\"expand\")}};a.getVersion=function(){return\"3.0\"};a.getPlacementType=b.getPlacementType;a.playVideo=function(a){b.playVideo(a)};a.getScreenSize=b.getScreenSize;a.getCurrentPosition=b.getCurrentPosition;a.getDefaultPosition=b.getDefaultPosition;a.supports=function(a){return b.supports(a)};a.storePicture=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"storePicture\"):\nb.storePicture(c)};a.unload=function(){b.unload()};a.getCurrentAppOrientation=b.getCurrentAppOrientation;a.getLocation=function(){return null};a.getAudioVolume=b.getAudioVolume})();\n(function(){var a=window.imraidview={},b=!1;a.setOrientationProperties=function(c){try{c?(\"undefined\"!=typeof c.allowOrientationChange&&(mraidview.orientationProperties.allowOrientationChange=c.allowOrientationChange),\"undefined\"!=typeof c.forceOrientation&&(mraidview.orientationProperties.forceOrientation=c.forceOrientation),\"undefined\"!=typeof c.direction&&(mraidview.orientationProperties.direction=c.direction)):c=null,sdkController.setOrientationProperties(\"window.imraidview\",mraidview.stringify(mraidview.orientationProperties))}catch(b){a.showAlert(\"setOrientationProperties: \"+\nb+\", props = \"+c)}};a.getOrientationProperties=function(){return mraidview.orientationProperties};a.firePostStatusEvent=function(a){window.imraid.broadcastEvent(\"postStatus\",a)};a.fireMediaTrackingEvent=function(a,b){var d={};d.name=a;var e=\"inmobi_media_\"+a;\"undefined\"!=typeof b&&(null!=b&&\"\"!=b)&&(e=e+\"_\"+b);window.imraid.broadcastEvent(e,d)};a.fireMediaErrorEvent=function(a,b){var d={name:\"error\"};d.code=b;var e=\"inmobi_media_\"+d.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(e=e+\"_\"+a);window.imraid.broadcastEvent(e,\nd)};a.fireMediaTimeUpdateEvent=function(a,b,d){var e={name:\"timeupdate\",target:{}};e.target.currentTime=b;e.target.duration=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.saveContent=function(a,b,d){window.imraid.addEventListener(\"saveContent_\"+a,d);sdkController.saveContent(\"window.imraidview\",a,b)};a.cancelSaveContent=function(a){sdkController.cancelSaveContent(\"window.imraidview\",a)};a.disableCloseRegion=function(a){sdkController.disableCloseRegion(\"window.imraidview\",\na)};a.fireGalleryImageSelectedEvent=function(a,b,d){var e=new Image;e.src=\"data:image/jpeg;base64,\"+a;e.width=b;e.height=d;window.imraid.broadcastEvent(\"galleryImageSelected\",e)};a.fireCameraPictureCatpturedEvent=function(a,b,d){var e=new Image;e.src=\"data:image/jpeg;base64,\"+a;e.width=b;e.height=d;window.imraid.broadcastEvent(\"cameraPictureCaptured\",e)};a.fireMediaCloseEvent=function(a,b,d){var e={name:\"close\"};e.viaUserInteraction=b;e.target={};e.target.currentTime=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=\ntypeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.fireMediaVolumeChangeEvent=function(a,b,d){var e={name:\"volumechange\",target:{}};e.target.volume=b;e.target.muted=d;b=\"inmobi_media_\"+e.name;\"undefined\"!=typeof a&&(null!=a&&\"\"!=a)&&(b=b+\"_\"+a);window.imraid.broadcastEvent(b,e)};a.fireDeviceMuteChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceMuted\",a)};a.fireDeviceVolumeChangeEvent=function(a){window.imraid.broadcastEvent(\"deviceVolumeChange\",a)};a.fireHeadphonePluggedEvent=\nfunction(a){window.imraid.broadcastEvent(\"headphones\",a)};a.showAlert=function(a){sdkController.showAlert(\"window.imraidview\",a)};a.openExternal=function(c,b){try{600<=getSdkVersionInt()?sdkController.openExternal(\"window.imraidview\",c,b):sdkController.openExternal(\"window.imraidview\",c)}catch(d){a.showAlert(\"openExternal: \"+d)}};a.log=function(c){try{sdkController.log(\"window.imraidview\",c)}catch(b){a.showAlert(\"log: \"+b)}};a.getPlatform=function(){return\"android\"};a.asyncPing=function(c){try{sdkController.asyncPing(\"window.imraidview\",\nc)}catch(b){a.showAlert(\"asyncPing: \"+b)}};a.startListeningDeviceMuteEvents=function(){sdkController.registerDeviceMuteEventListener(\"window.imraidview\")};a.stopListeningDeviceMuteEvents=function(){sdkController.unregisterDeviceMuteEventListener(\"window.imraidview\")};a.startListeningDeviceVolumeChange=function(){sdkController.registerDeviceVolumeChangeEventListener(\"window.imraidview\")};a.stopListeningDeviceVolumeChange=function(){sdkController.unregisterDeviceVolumeChangeEventListener(\"window.imraidview\")};\na.startListeningHeadphonePluggedEvents=function(){sdkController.registerHeadphonePluggedEventListener(\"window.imraidview\")};a.stopListeningHeadphonePluggedEvents=function(){sdkController.unregisterHeadphonePluggedEventListener(\"window.imraidview\")};getSdkVersionInt=function(){for(var c=a.getSdkVersion().split(\".\"),b=c.length,d=\"\",e=0;e<b;e++)d+=c[e];return parseInt(d)};a.getSdkVersionInt=getSdkVersionInt;a.getSdkVersion=function(){return window._im_imaiview.getSdkVersion()};a.supports=function(a){console.log(\"bridge: supports (IMRAID)\");\nif(\"string\"!=typeof a)window.imraid.broadcastEvent(\"error\",\"Supports method expects string parameter\",\"supports\");else return\"false\"!=sdkController.supports(\"window.imraidview\",a)};a.postToSocial=function(c,b,d,e){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"postToSocial\");a.log(\"Method postToSocial not supported\")};a.incentCompleted=function(a){if(\"object\"!=typeof a||null==a)sdkController.incentCompleted(\"window.imraidview\",null);else try{sdkController.incentCompleted(\"window.imraidview\",\nJSON.stringify(a))}catch(b){sdkController.incentCompleted(\"window.imraidview\",null)}};a.getOrientation=function(){try{return String(sdkController.getOrientation(\"window.imraidview\"))}catch(c){a.showAlert(\"getOrientation: \"+c)}};a.acceptAction=function(c){try{sdkController.acceptAction(\"window.imraidview\",mraidview.stringify(c))}catch(b){a.showAlert(\"acceptAction: \"+b+\", params = \"+c)}};a.rejectAction=function(c){try{sdkController.rejectAction(\"window.imraidview\",mraidview.stringify(c))}catch(b){a.showAlert(\"rejectAction: \"+\nb+\", params = \"+c)}};a.updateToPassbook=function(c){window.imraid.broadcastEvent(\"error\",\"Method not supported\",\"updateToPassbook\");a.log(\"Method not supported\")};a.isDeviceMuted=function(){return\"false\"!=sdkController.isDeviceMuted(\"window.imraidview\")};a.getDeviceVolume=function(){return 603>=getSdkVersionInt()?-1:sdkController.getDeviceVolume(\"window.imraidview\")};a.isHeadPhonesPlugged=function(){return\"false\"!=sdkController.isHeadphonePlugged(\"window.imraidview\")};a.sendSaveContentResult=function(){window.imraid.sendSaveContentResult.apply(window.imraid,\narguments)};a.broadcastEvent=function(){window.imraid.broadcastEvent.apply(window.imraid,arguments)};a.disableBackButton=function(a){void 0==a||\"boolean\"!=typeof a?console.log(\"disableBackButton called with invalid params\"):sdkController.disableBackButton(\"window.imraidview\",a)};a.isBackButtonDisabled=function(){return sdkController.isBackButtonDisabled(\"window.imraidview\")};a.startListeningForBackButtonPressedEvent=function(){sdkController.registerBackButtonPressedEventListener(\"window.imraidview\")};\na.stopListeningForBackButtonPressedEvent=function(){sdkController.unregisterBackButtonPressedEventListener(\"window.imraidview\")};a.hideStatusBar=function(){};a.setOpaqueBackground=function(){};a.startDownloader=function(a,b,d){682<=getSdkVersionInt()&&sdkController.startDownloader(\"window.imraidview\",a,b,d)};a.registerDownloaderCallbacks=function(){682<=getSdkVersionInt()&&sdkController.registerDownloaderCallbacks(\"window.imraidview\")};a.unregisterDownloaderCallbacks=function(){682<=getSdkVersionInt()&&\nsdkController.unregisterDownloaderCallbacks(\"window.imraidview\")};a.getDownloadProgress=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadProgress(\"window.imraidview\"):-1};a.getDownloadStatus=function(){return 682<=getSdkVersionInt()?sdkController.getDownloadStatus(\"window.imraidview\"):-1};a.fireEvent=function(a){700<=getSdkVersionInt()&&(\"fireSkip\"===a?sdkController.fireSkip(\"window.imraidview\"):\"fireComplete\"===a?sdkController.fireComplete(\"window.imraidview\"):\"showEndCard\"===a&&\nsdkController.showEndCard(\"window.imraidview\"))};a.saveBlob=function(a){700<=getSdkVersionInt()&&sdkController.saveBlob(\"window.imraidview\",a)};a.getBlob=function(a,b){700<=getSdkVersionInt()&&sdkController.getBlob(a,b)};a.setCloseEndCardTracker=function(a){700<=getSdkVersionInt()&&sdkController.setCloseEndCardTracker(\"window.imraidview\",a)};a.getRenderableAdIndexes=function(){try{if(917<=getSdkVersionInt())return sdkController.getRenderableAdIndexes(\"window.imraidview\")}catch(a){}return\"[]\"};a.getCurrentRenderingIndex=\nfunction(){try{if(917<=getSdkVersionInt())return sdkController.getCurrentRenderingIndex(\"window.imraidview\")}catch(a){}return-1};a.showAd=function(a){try{917<=getSdkVersionInt()&&sdkController.showAd(\"window.imraidview\",a)}catch(b){}};a.timeSinceShow=function(){try{if(917<=getSdkVersionInt())return sdkController.timeSinceShow(\"window.imraidview\")}catch(a){}return-1};a.getShowTimeStamp=function(){try{if(917<=getSdkVersionInt())return sdkController.getShowTimeStamp(\"window.imraidview\")}catch(a){}return-1};\na.closeAll=function(){try{917<=getSdkVersionInt()&&sdkController.closeAll(\"window.imraidview\")}catch(a){}};a.loadAd=function(a){try{917<=getSdkVersionInt()&&sdkController.loadAd(\"window.imraidview\",a)}catch(b){}};a.setAdContext=function(a){try{917<=getSdkVersionInt()&&sdkController.setAdContext(\"window.imraidview\",a)}catch(b){}};a.getAdContext=function(){try{if(917<=getSdkVersionInt())return sdkController.getAdContext(\"window.imraidview\")}catch(a){}return\"\"};a.openWithoutTracker=function(a){try{\"undefined\"==\ntypeof a&&(a=null),sdkController.openWithoutTracker(\"window.imraidview\",a)}catch(b){}};a.impressionRendered=function(){window.imraid.broadcastEvent(\"impressionRendered\")};a.customExpandInNative=function(a,b,d){try{void 0==a||\"string\"!=typeof a?console.log(\"url called with invalid params\"):void 0==b||\"number\"!=typeof b?console.log(\"screenPercentage called with invalid params\"):void 0==d||\"boolean\"!=typeof d?console.log(\"hideCloseButton called with invalid params\"):sdkController.customExpandInNative(\"window.imraidview\",\na,b,d)}catch(e){}};a.customExpand=function(b,f,d,e,g){try{void 0==d||\"number\"!=typeof d?console.log(\"screenPercentage called with invalid params\"):void 0==f||\"number\"!=typeof f?console.log(\"inputType called with invalid params\"):void 0==e||\"boolean\"!=typeof e?console.log(\"topNavBarVisible called with invalid params\"):void 0==g||\"boolean\"!=typeof g?console.log(\"bottomNavBarVisible called with invalid params\"):sdkController.customExpand(\"window.imraidview\",b,f,d,e,g)}catch(h){a.showAlert(\"executeNativeCustomExpand: \"+\nh+\", input = \"+b+\", inputType = \"+f+\", screenPercentage = \"+d+\", bottomNavBarVisible = \"+g+\", topNavBarVisible = \"+e)}};a.closeCustomExpand=function(){try{sdkController.closeCustomExpand(\"window.imraidview\")}catch(a){}};a.onGestureDetected=function(a,b){window.imraid.broadcastEvent(\"onGestureDetected\",a,b)};a.onUserLandingCompleted=function(){window.imraid.broadcastEvent(\"onUserLandingCompleted\")};a.onUserInteraction=function(){window.imraid.broadcastEvent(\"onUserInteraction\")};a.impressionFired=\nfunction(){try{sdkController.impressionFired(\"window.imraidview\")}catch(a){}};a.getMaxDeviceVolume=function(){try{return sdkController.getMaxDeviceVolume(\"window.imraidview\")}catch(a){return 15}};a.zoom=function(a){try{sdkController.zoom(\"window.imraidview\",a)}catch(b){}};a.onAudioStateChanged=function(a){try{sdkController.onAudioStateChanged(\"window.imraidview\",a)}catch(b){}};a.submitAdReport=function(a){try{sdkController.submitAdReport(\"window.imraidview\",void 0!=a.adQualityUrl?a.adQualityUrl:null,\nvoid 0!=a.enableUserAdReportScreenshot?a.enableUserAdReportScreenshot:null,void 0!=a.templateInfo?a.templateInfo:null)}catch(b){}};a.logTelemetryEvent=function(a){try{var b=void 0!=a.eventType?a.eventType:null,d=void 0!=a.payload?a.payload:null;a=null;null!=d&&(a=mraidview.stringify(d));sdkController.logTelemetryEvent(\"window.imraidview\",b,a)}catch(e){}};a.onUserAudioMuteInteraction=function(a){try{sdkController.onUserAudioMuteInteraction(\"window.imraidview\",a)}catch(b){}};a.enableFallbackViewabilityFunctionality=\nfunction(){b=!0;a.checkFallbackViewable()&&window.mraid.broadcastEvent(\"viewableChange\",!0);mraid.addEventListener(\"sizeChange\",function(){window.mraid.broadcastEvent(\"viewableChange\",a.checkFallbackViewable())})};a.checkFallbackViewable=function(){try{var b=mraidview.getCurrentPosition(),f=b.height;return 40<=b.width&&40<=f?!0:!1}catch(d){a.showAlert(\"checkFallbackViewable: \"+d)}};a.fallbackViewabilityEnabled=function(){return b};a.getSafeArea=function(){try{return JSON.parse(sdkController.getSafeArea(\"window.imraidview\"))}catch(a){return null}}})();\n(function(){var a=window.imraid=new InmobiObj,b=window.imraidview;a.getOrientation=b.getOrientation;a.setOrientationProperties=b.setOrientationProperties;a.getOrientationProperties=b.getOrientationProperties;a.saveContentIDMap={};a.saveContent=function(c,d,e){var g=arguments.length,h,k=null;if(3>g){if(\"function\"===typeof arguments[g-1])h=arguments[g-1];else return;k={reason:1}}else a.saveContentIDMap[c]&&(h=arguments[2],k={reason:11,url:arguments[1]});\"function\"!==!h&&(k?(window.imraid.addEventListener(\"saveContent_failed_\"+\nc,h),window.imraid.sendSaveContentResult(\"saveContent_failed_\"+c,\"failed\",JSON.stringify(k))):(a.removeEventListener(\"saveContent_\"+c),a.saveContentIDMap[c]=!0,b.saveContent(c,d,e)))};a.cancelSaveContent=function(a){b.cancelSaveContent(a)};a.asyncPing=function(c){\"string\"!=typeof c?a.broadcastEvent(\"error\",\"URL is required.\",\"asyncPing\"):b.asyncPing(c)};a.disableCloseRegion=b.disableCloseRegion;a.getSdkVersion=b.getSdkVersion;a.log=function(c){\"undefined\"==typeof c?a.broadcastEvent(\"error\",\"message is required.\",\n\"log\"):\"string\"==typeof c?b.log(c):b.log(JSON.stringify(c))};a.getInMobiAIVersion=function(){return\"2.0\"};a.getVendorName=function(){return\"inmobi\"};a.openExternal=function(a,c){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imraid.openExternal\")||b.openExternal(a,c)};a.updateToPassbook=function(c){mraidview.detectAndBlockFraud(\"imraid.updateToPassbook\")||(\"string\"!=typeof c?a.broadcastEvent(\"error\",\"Request must specify a valid URL\",\"updateToPassbook\"):\nb.updateToPassbook(c))};a.postToSocial=function(a,c,e,g){mraidview.detectAndBlockFraud(\"imraid.postToSocial\")||b.postToSocial(a,c,e,g)};a.getPlatform=b.getPlatform;a.incentCompleted=b.incentCompleted;a.loadSKStore=b.loadSKStore;a.showSKStore=function(a){mraidview.detectAndBlockFraud(\"imraid.showSKStore\")||b.showSKStore(a)};a.skoverlay=b.skoverlay;a.skoverlayWithSkan=b.skoverlayWithSkan;a.zoom=b.zoom;a.dismissSKOverlay=b.dismissSKOverlay;a.supports=function(a){return b.supports(a)};a.isDeviceMuted=\nfunction(){return!imIsObjValid(a.listeners.deviceMuted)?-1:b.isDeviceMuted()};a.isHeadPhonesPlugged=function(){return!imIsObjValid(a.listeners.headphones)?!1:b.isHeadPhonesPlugged()};a.getDeviceVolume=function(){return b.getDeviceVolume()};a.setDeviceVolume=function(a){b.setDeviceVolume(a)};a.hideStatusBar=function(){b.hideStatusBar()};a.setOpaqueBackground=function(){b.setOpaqueBackground()};a.getRenderableAdIndexes=b.getRenderableAdIndexes;a.getCurrentRenderingIndex=b.getCurrentRenderingIndex;a.showAd=\nb.showAd;a.timeSinceShow=b.timeSinceShow;a.closeAll=b.closeAll;a.loadAd=b.loadAd;a.setAdContext=b.setAdContext;a.getAdContext=b.getAdContext;a.getShowTimeStamp=b.getShowTimeStamp;a.disableBackButton=b.disableBackButton;a.isBackButtonDisabled=b.isBackButtonDisabled;a.startDownloader=b.startDownloader;a.getDownloadProgress=b.getDownloadProgress;a.getDownloadStatus=b.getDownloadStatus;a.fireEvent=b.fireEvent;a.saveBlob=b.saveBlob;a.getBlob=b.getBlob;a.setCloseEndCardTracker=b.setCloseEndCardTracker;\na.openWithoutTracker=b.openWithoutTracker;a.impressionRendered=b.impressionRendered;a.onGestureDetected=b.onGestureDetected;a.onUserLandingCompleted=b.onUserLandingCompleted;a.customExpand=b.customExpand;a.closeCustomExpand=b.closeCustomExpand;a.customExpandInNative=b.customExpandInNative;a.impressionFired=b.impressionFired;a.getImraidVersion=b.getImraidVersion;a.getMaxDeviceVolume=b.getMaxDeviceVolume;a.onAudioStateChanged=b.onAudioStateChanged;a.onUserAudioMuteInteraction=b.onUserAudioMuteInteraction;\na.submitAdReport=b.submitAdReport;a.enableFallbackViewabilityFunctionality=b.enableFallbackViewabilityFunctionality;a.logTelemetryEvent=b.logTelemetryEvent;a.getSafeArea=b.getSafeArea;a.onReceviedSKANCallback=b.onReceviedSKANCallback;a.getOpenMode=b.getOpenMode;try{a.addEventListener(\"onUserLandingCompleted\",function(){1080>b.getSdkVersionInt()&&a.broadcastEvent(\"onUserLandingInitialized\")})}catch(c){}})();\n(function(){var a=window._im_imaiview={ios:{}};window.imaiview=a;a.broadcastEvent=function(){for(var a=Array(arguments.length),c=0;c<arguments.length;c++)a[c]=arguments[c];c=a.shift();try{window.mraid.broadcastEvent(c,a)}catch(f){}};a.getPlatform=function(){return\"android\"};a.getPlatformVersion=function(){return sdkController.getPlatformVersion(\"window.imaiview\")};a.log=function(a){sdkController.log(\"window.imaiview\",a)};a.openEmbedded=function(a){sdkController.openEmbedded(\"window.imaiview\",a)};\na.openExternal=function(a,c){600<=getSdkVersionInt()?sdkController.openExternal(\"window.imaiview\",a,c):sdkController.openExternal(\"window.imaiview\",a)};a.ping=function(a,c){sdkController.ping(\"window.imaiview\",a,c)};a.pingInWebView=function(a,c){sdkController.pingInWebView(\"window.imaiview\",a,c)};a.getSdkVersion=function(){try{var a=sdkController.getSdkVersion(\"window.imaiview\");if(\"string\"==typeof a&&null!=a)return a}catch(c){return\"3.7.0\"}};a.onUserInteraction=function(a){if(\"object\"!=typeof a||\nnull==a)sdkController.onUserInteraction(\"window.imaiview\",null);else try{sdkController.onUserInteraction(\"window.imaiview\",JSON.stringify(a))}catch(c){sdkController.onUserInteraction(\"window.imaiview\",null)}};a.fireAdReady=function(){sdkController.fireAdReady(\"window.imaiview\")};a.fireAdFailed=function(){sdkController.fireAdFailed(\"window.imaiview\")};a.broadcastEvent=function(){window.imai.broadcastEvent.apply(window.imai,arguments)}})();\n(function(){var a=window._im_imaiview;window._im_imai=new InmobiObj;window._im_imai.ios=new InmobiObj;var b=window._im_imai;window.imai=window._im_imai;b.matchString=function(a,b){if(\"string\"!=typeof a||null==a||null==b)return-1;var d=-1;try{d=a.indexOf(b)}catch(e){}return d};b.isHttpUrl=function(a){return\"string\"!=typeof a||null==a?!1:0==b.matchString(a,\"http://\")?!0:0==b.matchString(a,\"https://\")?!0:!1};b.appendTapParams=function(a,f,d){if(!imIsObjValid(f)||!imIsObjValid(d))return a;b.isHttpUrl(a)&&\n(a=-1==b.matchString(a,\"?\")?a+(\"?u-tap-o=\"+f+\",\"+d):a+(\"&u-tap-o=\"+f+\",\"+d));return a};b.performAdClick=function(a,f){f=f||event;if(imIsObjValid(a)){var d=a.clickConfig,e=a.landingConfig;if(!imIsObjValid(d)&&!imIsObjValid(e))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var g=null,h=null,k=null,m=null,n=null,l=null,q=null,p=null;if(imIsObjValid(f))try{m=f.changedTouches[0].pageX,n=f.changedTouches[0].pageY}catch(r){n=\nm=0}imIsObjValid(e)?imIsObjValid(d)?(l=e.url,q=e.fallbackUrl,p=e.urlType,g=d.url,h=d.pingWV,k=d.fr):(l=e.url,p=e.urlType):(l=d.url,p=d.urlType);d=b.getPlatform();try{if(\"boolean\"!=typeof k&&\"number\"!=typeof k||null==k)k=!0;if(0>k||1<k)k=!0;if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=!0;if(0>h||1<h)h=!0;if(\"number\"!=typeof p||null==p)p=0;g=b.appendTapParams(g,m,n);imIsObjValid(g)?!0==h?b.pingInWebView(g,k):b.ping(g,k):b.log(\"clickurl provided is null.\");if(imIsObjValid(l))switch(imIsObjValid(g)||\n(l=b.appendTapParams(l,m,n)),p){case 1:b.openEmbedded(l);break;case 2:\"ios\"==d?b.ios.openItunesProductView(l):this.broadcastEvent(\"error\",\"Cannot process openItunesProductView for os\"+d);break;default:b.openExternal(l,q)}else b.log(\"Landing url provided is null.\")}catch(s){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.performActionClick=function(a,f){f=f||event;if(imIsObjValid(a)){var d=a.clickConfig,e=a.landingConfig;\nif(!imIsObjValid(d)&&!imIsObjValid(e))b.log(\"click/landing config are invalid, Nothing to process .\"),this.broadcastEvent(\"error\",\"click/landing config are invalid, Nothing to process .\");else{var g=null,h=null,k=null,m=null,n=null;if(imIsObjValid(f))try{m=f.changedTouches[0].pageX,n=f.changedTouches[0].pageY}catch(l){n=m=0}imIsObjValid(d)&&(g=d.url,h=d.pingWV,k=d.fr);try{if(\"boolean\"!=typeof k&&\"number\"!=typeof k||null==k)k=!0;if(0>k||1<k)k=!0;if(\"boolean\"!=typeof h&&\"number\"!=typeof h||null==h)h=\n!0;if(0>h||1<h)h=!0;g=b.appendTapParams(g,m,n);imIsObjValid(g)?!0==h?b.pingInWebView(g,k):b.ping(g,k):b.log(\"clickurl provided is null.\");b.onUserInteraction(e)}catch(q){}}}else b.log(\" invalid config, nothing to process .\"),this.broadcastEvent(\"error\",\"invalid config, nothing to process .\")};b.getVersion=function(){return\"1.0\"};b.getPlatform=a.getPlatform;b.getPlatformVersion=a.getPlatformVersion;b.log=a.log;b.openEmbedded=function(b){console.log(\"openEmbedded is deprecated, will be removed in future version\");\nmraidview.detectAndBlockFraud(\"imai.openEmbedded\")||a.openEmbedded(b)};b.openExternal=function(b,f){console.log(\"openExternal is deprecated, will be removed in future version\");mraidview.detectAndBlockFraud(\"imai.openExternal\")||a.openExternal(b,f)};b.ping=a.ping;b.pingInWebView=a.pingInWebView;b.onUserInteraction=a.onUserInteraction;b.getSdkVersion=a.getSdkVersion;b.loadSKStore=a.loadSKStore;b.showSKStore=function(b){mraidview.detectAndBlockFraud(\"imai.showSKStore\")||a.showSKStore(b)};b.ios.openItunesProductView=\nfunction(b){mraidview.detectAndBlockFraud(\"imai.ios.openItunesProductView\")||a.ios.openItunesProductView(b)};b.fireAdReady=a.fireAdReady;b.fireAdFailed=a.fireAdFailed})();";
        }
        f5 f5Var3 = this.i;
        if (f5Var3 == null) {
            return strA;
        }
        String str3 = P0;
        wh.p.f(str3, "TAG");
        ((g5) f5Var3).a(str3, "Returning fetched Mraid Js string.");
        return strA;
    }

    public final K9 getOrientationProperties() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "getOrientationProperties "));
        }
        return this.r0;
    }

    public final long getPlacementId() {
        return this.L;
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public byte getPlacementType() {
        return this.b;
    }

    public InterfaceC0038x getReferenceContainer() {
        return this.S;
    }

    @WorkerThread
    public final JSONArray getRenderableAdIndexes() {
        JSONArray jSONArrayN;
        Z z = this.V;
        return (z == null || (jSONArrayN = ((Q0) z).N()) == null) ? new JSONArray() : jSONArrayN;
    }

    public final AdConfig.RenderingConfig getRenderingConfig() {
        AdConfig adConfig = this.q;
        if (adConfig == null) {
            wh.p.y("mAdConfig");
            adConfig = null;
        }
        return adConfig.getRendering();
    }

    public final JSONObject getSafeArea() {
        Pd pd = this.y0;
        if (pd == null) {
            return null;
        }
        Integer numF = N3.f();
        Od od = (numF == null && (numF = N3.g) == null) ? null : (Od) pd.d.get(Integer.valueOf(numF.intValue()));
        if (od != null) {
            return od.a();
        }
        return null;
    }

    public final boolean getShouldFireLandingPageBeacons() {
        return this.x0;
    }

    @WorkerThread
    public final long getShowTimeStamp() {
        Z z = this.V;
        if (z != null) {
            return ((Q0) z).O();
        }
        return 0L;
    }

    public Map<String, S0> getTelemetryManagerMap() {
        return this.A0;
    }

    public rc getTelemetryOnAdImpression() {
        Map<String, S0> telemetryManagerMap = getTelemetryManagerMap();
        return new rc(telemetryManagerMap != null ? telemetryManagerMap.get("AdImpressionSuccessful") : null, this.q0, getCreativeId(), getMarkupType());
    }

    @VisibleForTesting
    public final boolean getUnloaded() {
        return this.z0;
    }

    public final rd getVISIBILITY_CHANGE_LISTENER() {
        return this.G0;
    }

    public final String getViewState() {
        return this.o;
    }

    public long getViewTouchTimestamp() {
        return this.g;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082 */
    @Override // com.inmobi.media.InterfaceC0038x
    public md getViewableAd() {
        boolean z;
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "viewableAd getter "));
        }
        if (this.W == null) {
            this.W = new q5(this, new nd(this), new C4(this.j, this.q0, this.i0, this.j0, getVisibilityTrackingMinPercentage(), this.i), this.i);
            Set<Hc> set = this.c;
            if (set != null) {
                for (Hc hc : set) {
                    try {
                        if (hc.a == 3) {
                            Object obj = hc.b.get("omidAdSession");
                            z9 z9Var = obj instanceof z9 ? (z9) obj : null;
                            if (hc.b.containsKey("deferred")) {
                                Object obj2 = hc.b.get("deferred");
                                wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                if (((Boolean) obj2).booleanValue()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            } else {
                                z = false;
                            }
                            Object obj3 = hc.b.get("customReferenceData");
                            String str2 = obj3 instanceof String ? (String) obj3 : null;
                            if (z && z9Var != null) {
                                String str3 = this.c0;
                                H9 h9 = G9.a;
                                h9.getClass();
                                wh.p.g(this, "webView");
                                AdSessionContext adSessionContextCreateHtmlAdSessionContext = AdSessionContext.createHtmlAdSessionContext(h9.b, this, str3, str2);
                                wh.p.f(adSessionContextCreateHtmlAdSessionContext, "createHtmlAdSessionContext(...)");
                                if (adSessionContextCreateHtmlAdSessionContext != null) {
                                    z9Var.c = adSessionContextCreateHtmlAdSessionContext;
                                }
                            }
                            if (z9Var != null) {
                                md mdVar = this.W;
                                wh.p.d(mdVar);
                                this.W = new D9(this, mdVar, z9Var, this.i);
                            } else {
                                f5 f5Var2 = this.i;
                                if (f5Var2 != null) {
                                    String str4 = P0;
                                    wh.p.f(str4, "TAG");
                                    ((g5) f5Var2).b(str4, "Did not find a OMID ad session; the IAB decorator will not be applied.");
                                }
                            }
                        }
                    } catch (Exception e) {
                        f5 f5Var3 = this.i;
                        if (f5Var3 != null) {
                            String str5 = P0;
                            ((g5) f5Var3).b(str5, Ed.a(e, j6.a(str5, "TAG", "Exception occurred while creating the HTML viewable ad : ")));
                        }
                    }
                }
            }
        }
        md mdVar2 = this.W;
        wh.p.d(mdVar2);
        return mdVar2;
    }

    public final int[] getViewableFrameArray() {
        return this.d0;
    }

    public final Md getWindowInsetListener() {
        return this.C0;
    }

    public final void h() {
        if (this.D.get()) {
            f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                wh.p.f(str, "TAG");
                ((g5) f5Var).b(str, "fireAdReady called on destroyed view");
                return;
            }
            return;
        }
        if (this.z0) {
            f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str2 = P0;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).a(str2, "fireAdReady " + this + " - Ad is already unloaded");
                return;
            }
            return;
        }
        fb fbVar = this.O;
        if (fbVar != null) {
            Map mapA = fbVar.a();
            long j = fbVar.b;
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            ic icVar = ic.a;
            ic.b("FireAdReady", mapA, mc.a);
        }
        f5 f5Var3 = this.i;
        if (f5Var3 != null) {
            String str3 = P0;
            ((g5) f5Var3).a(str3, Wa.a(this, str3, "TAG", "fireAdReady "));
        }
        this.m0 = true;
        if (this.j == 0) {
            j();
        }
        y();
        getListener().h(this);
    }

    public final void i() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "fireClickTrackers "));
        }
        Z2 z2 = this.I0;
        if (z2 != null && !z2.g.get()) {
            z2.d.g = 1;
            wh.p.d(z2.c);
        }
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            ((g5) f5Var2).a(str2, Wa.a(this, str2, "TAG", "fireOnUserInteraction "));
        }
        b("window.imraidview.onUserInteraction();");
        getListener().b(this);
    }

    public final void j() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "fireImpression "));
        }
        if (wh.p.b("video", this.q0) || wh.p.b("audio", this.q0)) {
            return;
        }
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            ((g5) f5Var2).a(str2, Wa.a(this, str2, "TAG", "recordContextualData "));
        }
        Z2 z2 = this.I0;
        if (z2 != null) {
            z2.a();
        }
        b("window.imraidview.impressionRendered();");
        getListener().c(this);
    }

    public final boolean k() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            StringBuilder sbA = j6.a(str, "TAG", "hasUserInteracted ");
            sbA.append(getViewTouchTimestamp());
            sbA.append(' ');
            sbA.append(getRenderingConfig().getUserTouchResetTime());
            ((g5) f5Var).a(str, sbA.toString());
        }
        return !getRenderingConfig().getAutoRedirectionEnforcement() || this.U || (getViewTouchTimestamp() != -1 && SystemClock.elapsedRealtime() - getViewTouchTimestamp() < getRenderingConfig().getUserTouchResetTime());
    }

    public final void m() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "onUserLandingCompleted "));
        }
        b("window.imraid.broadcastEvent('onUserLandingCompleted');");
    }

    public final void n() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "processUnload "));
        }
        if (this.D.get()) {
            f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str2 = P0;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).b(str2, "unload called on destroyed view");
                return;
            }
            return;
        }
        if (!l()) {
            f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str3 = P0;
                wh.p.f(str3, "TAG");
                ((g5) f5Var3).b(str3, "mraid 3.0 is not enabled");
                return;
            }
            return;
        }
        if (this.n0) {
            f5 f5Var4 = this.i;
            if (f5Var4 != null) {
                String str4 = P0;
                wh.p.f(str4, "TAG");
                ((g5) f5Var4).b(str4, "unload called on failed view");
                return;
            }
            return;
        }
        if (this.z0) {
            return;
        }
        this.z0 = true;
        P6 p6 = (P6) m4.d.getValue();
        z6.z3 z3Var = new z6.z3(this);
        p6.getClass();
        wh.p.g(z3Var, "runnable");
        p6.a.post(z3Var);
    }

    public final void o() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "setCurrentPosition "));
        }
        this.u = new JSONObject();
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        try {
            JSONObject jSONObject = this.u;
            if (jSONObject != null) {
                jSONObject.put("x", y2.b(iArr[0] / N3.b()));
            }
            JSONObject jSONObject2 = this.u;
            if (jSONObject2 != null) {
                jSONObject2.put("y", y2.b(iArr[1] / N3.b()));
            }
            int iB = y2.b(getWidth() / N3.b());
            int iB2 = y2.b(getHeight() / N3.b());
            JSONObject jSONObject3 = this.u;
            if (jSONObject3 != null) {
                jSONObject3.put("width", iB);
            }
            JSONObject jSONObject4 = this.u;
            if (jSONObject4 != null) {
                jSONObject4.put("height", iB2);
            }
        } catch (JSONException unused) {
        }
        synchronized (this.F) {
            this.w = false;
            this.F.notifyAll();
            ih.s sVar = ih.s.a;
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "onAttachedToWindow "));
        }
        super.onAttachedToWindow();
        f7 f7Var = this.p;
        if (f7Var != null) {
            S6 s6 = f7Var.d;
            if (s6 != null) {
                s6.b();
            }
            S6 s7 = f7Var.e;
            if (s7 != null) {
                s7.b();
            }
            S6 s8 = f7Var.f;
            if (s8 != null) {
                s8.b();
            }
        }
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            ((g5) f5Var2).c(str2, Wa.a(this, str2, "TAG", "setIsViewHardwareAccelerated "));
        }
        this.r = isHardwareAccelerated();
        if (this.l == null) {
            ViewParent parent = getParent();
            this.l = new WeakReference(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        v();
        f5 f5Var3 = this.i;
        if (f5Var3 != null) {
            String str3 = P0;
            ((g5) f5Var3).a(str3, Wa.a(this, str3, "TAG", "startTrackingExposure "));
        }
        if (!l() || this.e) {
            f5 f5Var4 = this.i;
            if (f5Var4 != null) {
                String str4 = P0;
                wh.p.f(str4, "TAG");
                ((g5) f5Var4).b(str4, "exposureTracker is already initialized");
            }
        } else {
            this.v0 = new I(this, getAdConfig().getMraid3Config().getExposureChangeInterval(), this.h0, this.i);
        }
        I i = this.v0;
        if (i != null) {
            if (i.i.compareAndSet(false, true)) {
                Throwable th = Result.exceptionOrNull-impl(z2.a(new F(i)));
                if (th != null) {
                    f5 f5Var5 = i.d;
                    if (f5Var5 != null) {
                        ((g5) f5Var5).b("AdExposureTracker", "Error starting exposure tracking - " + th.getMessage());
                    }
                    i.i.set(false);
                    w5 w5Var = w5.a;
                    d2 d2Var = new d2(th);
                    wh.p.g(d2Var, "event");
                    w5.d.a(d2Var);
                }
            } else {
                f5 f5Var6 = i.d;
                if (f5Var6 != null) {
                    ((g5) f5Var6).c("AdExposureTracker", "Exposure tracking is already started");
                }
            }
        }
        f5 f5Var7 = this.i;
        if (f5Var7 != null) {
            String str5 = P0;
            ((g5) f5Var7).a(str5, Wa.a(this, str5, "TAG", "startTrackingAudioVolume "));
        }
        if (l() && !this.e) {
            C0033s c0033s = C0033s.a;
            C0033s.a(this.i, this.g0);
        }
        f5 f5Var8 = this.i;
        if (f5Var8 != null) {
            String str6 = P0;
            wh.p.f(str6, "TAG");
            ((g5) f5Var8).a(str6, "==== CHECKPOINT REACHED - VISIBLE ====");
        }
        f5 f5Var9 = this.i;
        if (f5Var9 != null) {
            ((g5) f5Var9).b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "onDetachedFromWindow "));
        }
        U3 u3 = this.o0;
        n0 n0Var = null;
        if (u3 != null) {
            U3.a(u3, 8, true, null, 12);
        }
        f7 f7Var = this.p;
        if (f7Var != null) {
            S6 s6 = f7Var.d;
            if (s6 != null) {
                s6.a();
            }
            S6 s7 = f7Var.e;
            if (s7 != null) {
                s7.a();
            }
            S6 s8 = f7Var.f;
            if (s8 != null) {
                s8.a();
            }
        }
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).a(str2, "Detached from window");
        }
        n0 n0Var2 = this.s0;
        if (n0Var2 == null) {
            wh.p.y("adQualityManager");
        } else {
            n0Var = n0Var2;
        }
        if (n0Var.d.get()) {
            n0Var.a("session end is already triggered");
        } else if (!n0Var.a.getEnabled()) {
            n0Var.a("config kill switch - false. ad quality will skip");
        } else if (n0Var.g == null) {
            n0Var.a("setup not done. ignore trigger");
        } else {
            n0Var.d.set(true);
            n0Var.a(false);
        }
        if (this.t0.get()) {
            ((ScheduledThreadPoolExecutor) m4.b.getValue()).schedule(new z6.y3(this), 1L, TimeUnit.SECONDS);
        }
        v();
        u();
        f5 f5Var3 = this.i;
        if (f5Var3 != null) {
            String str3 = P0;
            ((g5) f5Var3).a(str3, Wa.a(this, str3, "TAG", "stopTrackingAudioVolume "));
        }
        C0033s c0033s = C0033s.a;
        C0033s.c(this.i, this.g0);
        try {
            super.onDetachedFromWindow();
        } catch (IllegalArgumentException e) {
            f5 f5Var4 = this.i;
            if (f5Var4 != null) {
                String str4 = P0;
                StringBuilder sbA = j6.a(str4, "TAG", "Detaching WebView from window encountered an error ( ");
                sbA.append(e.getMessage());
                sbA.append(" )");
                ((g5) f5Var4).b(str4, sbA.toString());
            }
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        wh.p.g(motionEvent, "e");
        if (!getRenderingConfig().getSupportedGestures().contains(1)) {
            f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                wh.p.f(str, "TAG");
                ((g5) f5Var).c(str, "Double tap gesture is disabled from config");
            }
            return false;
        }
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).a(str2, "onDoubleTapEvent detected \n " + motionEvent);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        if (motionEvent.getAction() == 1) {
            JSONArray jSONArray = new JSONArray();
            try {
                jSONArray.put(y2.c(motionEvent.getX()));
                jSONArray.put(y2.c(motionEvent.getY()));
            } catch (JSONException e) {
                f5 f5Var3 = this.i;
                if (f5Var3 != null) {
                    String str3 = P0;
                    wh.p.f(str3, "TAG");
                    ((g5) f5Var3).a(str3, "Exception in onDoubleTap", e);
                }
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONArray);
            b("window.imraidview.onGestureDetected('1', '" + jSONArray2 + "');");
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        wh.p.g(motionEvent, "e");
        if (!getRenderingConfig().getSupportedGestures().contains(5)) {
            f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                wh.p.f(str, "TAG");
                ((g5) f5Var).c(str, "LongPress gesture is disabled from config");
                return;
            }
            return;
        }
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).a(str2, "onLongPress detected \n " + motionEvent);
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(y2.c(motionEvent.getX()));
            jSONArray.put(y2.c(motionEvent.getY()));
        } catch (JSONException e) {
            f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str3 = P0;
                wh.p.f(str3, "TAG");
                ((g5) f5Var3).a(str3, "Exception in onLongPress", e);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        b("window.imraidview.onGestureDetected('5', '" + jSONArray2 + "');");
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        wh.p.g(motionEvent, "e");
        if (!getRenderingConfig().getSupportedGestures().contains(0)) {
            f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                wh.p.f(str, "TAG");
                ((g5) f5Var).c(str, "Click gesture is disabled from config");
            }
            return false;
        }
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).a(str2, "onSingleTapConfirmed detected \n " + motionEvent);
        }
        JSONArray jSONArray = new JSONArray();
        try {
            jSONArray.put(y2.c(motionEvent.getX()));
            jSONArray.put(y2.c(motionEvent.getY()));
        } catch (JSONException e) {
            f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str3 = P0;
                wh.p.f(str3, "TAG");
                ((g5) f5Var3).a(str3, "Exception in onSingleTapConfirmed", e);
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONArray);
        b("window.imraidview.onGestureDetected('0', '" + jSONArray2 + "');");
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        wh.p.g(motionEvent, "e");
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "onSingleTapUp detected \n " + motionEvent);
        }
        setViewTouchTimestamp(SystemClock.elapsedRealtime());
        return false;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "onSizeChanged "));
        }
        super.onSizeChanged(i, i2, i3, i4);
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            wh.p.f(str2, "TAG");
            ((g5) f5Var2).a(str2, "onSizeChanged (" + i + ", " + i2 + ')');
        }
        if (i == 0 || i2 == 0) {
            return;
        }
        int iB = y2.b(i / N3.b());
        int iB2 = y2.b(i2 / N3.b());
        f5 f5Var3 = this.i;
        if (f5Var3 != null) {
            String str3 = P0;
            wh.p.f(str3, "TAG");
            ((g5) f5Var3).a(str3, "fireSizeChanged " + this + " w-" + iB + " h-" + iB2);
        }
        b("window.mraidview.broadcastEvent('sizeChange'," + iB + ',' + iB2 + ");");
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wh.p.g(motionEvent, "event");
        if (!Float.isNaN(motionEvent.getX()) && !Float.isNaN(motionEvent.getY())) {
            f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "onTouchEvent "));
            }
            if (this.b == 1) {
                this.k0.a(motionEvent);
            }
            this.l0.onTouchEvent(motionEvent);
            setViewTouchTimestamp(SystemClock.elapsedRealtime());
            return super.onTouchEvent(motionEvent);
        }
        if (!this.u0) {
            f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str2 = P0;
                wh.p.f(str2, "TAG");
                ((g5) f5Var2).b(str2, "onTouchEvent Invalid Coordinates " + motionEvent);
            }
            this.u0 = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047 */
    @Override // android.webkit.WebView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "onWindowFocusChanged " + this + " - " + z);
        }
        super.onWindowFocusChanged(z);
        if (z) {
            if (isShown()) {
                z4 z4Var = C4.k;
                if (z4Var.a(this, this, this.j0, null) && z4Var.a(this, this, this.j0)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        Activity fullScreenActivity = getFullScreenActivity();
        if (fullScreenActivity == null || !fullScreenActivity.isInMultiWindowMode()) {
            c(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c */
    @Override // android.webkit.WebView, android.view.View
    public final void onWindowVisibilityChanged(int i) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onWindowVisibilityChanged " + this + ' ' + i);
        }
        super.onWindowVisibilityChanged(i);
        boolean z = true;
        boolean z2 = i == 0;
        if (z2) {
            int visibilityTrackingMinPercentage = getVisibilityTrackingMinPercentage();
            if (isShown()) {
                z4 z4Var = C4.k;
                if (!z4Var.a(this, this, visibilityTrackingMinPercentage, null) || !z4Var.a(this, this, visibilityTrackingMinPercentage)) {
                    z = false;
                }
            } else {
                z = false;
            }
        } else {
            z = z2;
        }
        c(z);
    }

    public final void p() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "setDefaultPosition "));
        }
        int[] iArr = new int[2];
        this.t = new JSONObject();
        if (this.l == null) {
            ViewParent parent = getParent();
            this.l = new WeakReference(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        }
        WeakReference weakReference = this.l;
        try {
            if ((weakReference != null ? (ViewGroup) weakReference.get() : null) != null) {
                WeakReference weakReference2 = this.l;
                if (weakReference2 != null && (viewGroup3 = (ViewGroup) weakReference2.get()) != null) {
                    viewGroup3.getLocationOnScreen(iArr);
                }
                JSONObject jSONObject = this.t;
                if (jSONObject != null) {
                    jSONObject.put("x", y2.b(iArr[0] / N3.b()));
                }
                JSONObject jSONObject2 = this.t;
                if (jSONObject2 != null) {
                    jSONObject2.put("y", y2.b(iArr[1] / N3.b()));
                }
                WeakReference weakReference3 = this.l;
                int iB = y2.b(((weakReference3 == null || (viewGroup2 = (ViewGroup) weakReference3.get()) == null) ? 0 : viewGroup2.getWidth()) / N3.b());
                WeakReference weakReference4 = this.l;
                int iB2 = y2.b(((weakReference4 == null || (viewGroup = (ViewGroup) weakReference4.get()) == null) ? 0 : viewGroup.getHeight()) / N3.b());
                JSONObject jSONObject3 = this.t;
                if (jSONObject3 != null) {
                    jSONObject3.put("width", iB);
                }
                JSONObject jSONObject4 = this.t;
                if (jSONObject4 != null) {
                    jSONObject4.put("height", iB2);
                }
            } else {
                JSONObject jSONObject5 = this.t;
                if (jSONObject5 != null) {
                    jSONObject5.put("x", 0);
                }
                JSONObject jSONObject6 = this.t;
                if (jSONObject6 != null) {
                    jSONObject6.put("y", 0);
                }
                JSONObject jSONObject7 = this.t;
                if (jSONObject7 != null) {
                    jSONObject7.put("width", 0);
                }
                JSONObject jSONObject8 = this.t;
                if (jSONObject8 != null) {
                    jSONObject8.put("height", 0);
                }
            }
        } catch (JSONException unused) {
        }
        synchronized (this.E) {
            this.v = false;
            this.E.notifyAll();
            ih.s sVar = ih.s.a;
        }
    }

    public final void q() {
        int webImpressionMinPercentageViewed;
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "setFallbackImpressionMinPercentageViewed "));
        }
        AdConfig adConfig = null;
        if (wh.p.b("video", this.q0)) {
            AdConfig adConfig2 = this.q;
            if (adConfig2 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig2;
            }
            webImpressionMinPercentageViewed = adConfig.getViewability().getVideoImpressionMinPercentageViewed();
        } else if (!wh.p.b("audio", this.q0)) {
            AdConfig adConfig3 = this.q;
            if (adConfig3 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig3;
            }
            webImpressionMinPercentageViewed = adConfig.getViewability().getWebImpressionMinPercentageViewed();
        } else if (wh.p.b("audio", getAdType())) {
            AdConfig adConfig4 = this.q;
            if (adConfig4 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig4;
            }
            webImpressionMinPercentageViewed = adConfig.getViewability().getAudioImpressionMinPercentageViewed();
        } else {
            AdConfig adConfig5 = this.q;
            if (adConfig5 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig5;
            }
            webImpressionMinPercentageViewed = adConfig.getViewability().getWebImpressionMinPercentageViewed();
        }
        this.j0 = webImpressionMinPercentageViewed;
    }

    public final void r() {
        int webImpressionMinTimeViewed;
        AdConfig adConfig = null;
        if (wh.p.b("video", this.q0)) {
            AdConfig adConfig2 = this.q;
            if (adConfig2 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig2;
            }
            webImpressionMinTimeViewed = adConfig.getViewability().getVideoImpressionMinTimeViewed();
        } else if (!wh.p.b("audio", this.q0)) {
            AdConfig adConfig3 = this.q;
            if (adConfig3 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig3;
            }
            webImpressionMinTimeViewed = adConfig.getViewability().getWebImpressionMinTimeViewed();
        } else if (wh.p.b("audio", getAdType())) {
            AdConfig adConfig4 = this.q;
            if (adConfig4 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig4;
            }
            webImpressionMinTimeViewed = adConfig.getViewability().getAudioImpressionMinTimeViewed();
        } else {
            AdConfig adConfig5 = this.q;
            if (adConfig5 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig5;
            }
            webImpressionMinTimeViewed = adConfig.getViewability().getWebImpressionMinTimeViewed();
        }
        this.i0 = webImpressionMinTimeViewed;
    }

    public final void s() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "setFallbackImpressionParams "));
        }
        r();
        q();
        t();
    }

    public final void setAdPodHandler(Z z) {
        this.V = z;
    }

    public final void setAdSize(String str) {
        wh.p.g(str, com.ironsource.a9.h.O);
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "setAdSize "));
        }
        O3 o3 = N3.a;
        this.b0 = (int) (N3.b() * Integer.parseInt(((String[]) new Regex("x").split(str, 0).toArray(new String[0]))[0]));
        this.e0 = ((int) (N3.b() * Integer.parseInt(((String[]) new Regex("x").split(str, 0).toArray(new String[0]))[1]))) * this.b0;
    }

    public void setAdType(String str) {
        this.P = str;
    }

    public final void setAllowAutoRedirection(boolean z) {
        this.U = z;
    }

    public final void setAndUpdateViewState(String str) {
        wh.p.g(str, com.ironsource.a9.h.P);
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((g5) f5Var).c(str2, Wa.a(this, str2, "TAG", "setAndUpdateViewState "));
        }
        this.o = str;
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str3 = P0;
            StringBuilder sbA = j6.a(str3, "TAG", "set state:");
            sbA.append(this.o);
            ((g5) f5Var2).a(str3, sbA.toString());
        }
        Locale locale = Locale.ENGLISH;
        wh.p.f(locale, "ENGLISH");
        String lowerCase = str.toLowerCase(locale);
        wh.p.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        f5 f5Var3 = this.i;
        if (f5Var3 != null) {
            String str4 = P0;
            wh.p.f(str4, "TAG");
            ((g5) f5Var3).a(str4, "fireStateChange " + this + ' ' + lowerCase);
        }
        b("window.mraidview.broadcastEvent('stateChange','" + lowerCase + "');");
    }

    public final void setBeaconUrl(String str) {
        this.w0 = str;
    }

    public final void setBlobProvider(Z1 z1) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "setBlobProvider "));
        }
        this.R = z1;
    }

    public final void setCloseAssetArea(Nd nd) {
        wh.p.g(nd, com.ironsource.a9.h.X);
        if (!this.H0) {
            Context context = getContext();
            wh.p.f(context, "getContext(...)");
            if (!y2.a(context)) {
                return;
            }
        }
        this.M0 = new Nd(0, nd.b, nd.c, 0);
    }

    public final void setCloseEndCardTracker(String str) {
        kd kdVarD;
        ad adVar;
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "setCloseEndCardTracker "));
        }
        InterfaceC0038x referenceContainer = getReferenceContainer();
        if (!(referenceContainer instanceof A8) || str == null) {
            return;
        }
        A8 a8 = (A8) referenceContainer;
        a8.getClass();
        wh.p.g(str, com.ironsource.a9.h.H);
        f5 f5Var2 = a8.W;
        if (f5Var2 != null) {
            String str3 = a8.X;
            ((g5) f5Var2).c(str3, k6.a(str3, "TAG", "Setting close end tracker with URL : ", str));
        }
        View videoContainerView = a8.getVideoContainerView();
        if (videoContainerView instanceof M8) {
            Object tag = ((M8) videoContainerView).getVideoView().getTag();
            C8 c8 = tag instanceof C8 ? (C8) tag : null;
            if (c8 == null || (kdVarD = c8.d()) == null || (adVar = ((jd) kdVarD).j) == null) {
                return;
            }
            u8 u8Var = new u8(str, 0, "closeEndCard", null);
            wh.p.g(u8Var, "tracker");
            adVar.f.add(u8Var);
        }
    }

    public final void setContentURL(String str) {
        this.c0 = str;
    }

    public void setCreativeId(String str) {
        this.M = str;
    }

    public final void setDisableBackButton(boolean z) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "setDisableBackButton "));
        }
        this.B = z;
    }

    public final void setEmbeddedBrowserJSCallbacks(S3 s3) {
        this.p0 = s3;
    }

    public void setExitAnimation(int i) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "setExitAnimation "));
        }
        this.K = i;
    }

    public void setFriendlyViews(Map<View, ? extends FriendlyObstructionPurpose> map) {
        this.Q = map;
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public void setFullScreenActivityContext(Activity activity) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "setFullScreenActivityContext "));
        }
        this.k = new WeakReference(activity);
        x();
        if (this.e || activity == null) {
            return;
        }
        Pd pd = this.y0;
        if (pd != null) {
            pd.a();
        }
        this.y0 = new Pd(activity, this.C0, this.i);
    }

    public final void setImmersiveMode(boolean z) {
        this.H0 = z;
    }

    public void setImpressionId(String str) {
        this.d = str;
    }

    public final void setLandingPageTelemetryControlInfoOnWebViewClient(t6 t6Var) {
        U3 u3 = this.o0;
        if (u3 == null) {
            return;
        }
        u3.i = t6Var;
        u3.j = new q6(t6Var, u3);
    }

    public final void setLandingScheme(String str) {
        wh.p.g(str, "<set-?>");
        this.f = str;
    }

    public final void setMarkupTypeAdUnit(String str) {
        wh.p.g(str, "<set-?>");
        this.D0 = str;
    }

    @UiThread
    public final void setOrientationProperties(K9 k9) {
        wh.p.g(k9, "orientationProperties");
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "setOrientationProperties "));
        }
        this.r0 = k9;
        x();
    }

    public final void setPlacementId(long j) {
        this.L = j;
    }

    public final void setPreloadView(boolean z) {
        this.T = z;
    }

    public void setReferenceContainer(InterfaceC0038x interfaceC0038x) {
        this.S = interfaceC0038x;
    }

    public final void setRenderViewEventListener(ab abVar) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "setRenderViewEventListener "));
        }
        this.m = abVar;
    }

    public final void setScrollable(boolean z) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "setScrollable "));
        }
        setScrollContainer(z);
        setVerticalScrollBarEnabled(z);
        setHorizontalScrollBarEnabled(z);
    }

    public final void setShouldFireLandingPageBeacons(boolean z) {
        this.x0 = z;
    }

    public void setTelemetryManagerMap(Map<String, S0> map) {
        this.A0 = map;
    }

    @VisibleForTesting
    public final void setUnloaded(boolean z) {
        this.z0 = z;
    }

    public final void setUseCustomClose(boolean z) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "setUseCustomClose " + this + ' ' + z);
        }
        this.x = z;
    }

    public void setViewTouchTimestamp(long j) {
        this.g = j;
    }

    public final void setWatermark(WatermarkData watermarkData) {
        wh.p.g(watermarkData, "watermarkData");
        if (getAdConfig().getWatermarkEnabled()) {
            byte[] bArrDecode = Base64.decode(watermarkData.getWatermarkBase64EncodedString(), 0);
            wh.p.f(bArrDecode, "decode(...)");
            getViewTreeObserver().addOnGlobalLayoutListener(new z6.c4(this, bArrDecode, watermarkData));
        } else {
            f5 f5Var = this.i;
            if (f5Var != null) {
                String str = P0;
                wh.p.f(str, "TAG");
                ((g5) f5Var).c(str, "Watermark disabled from config. ignoring...");
            }
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "stopLoading "));
        }
        if (this.D.get()) {
            return;
        }
        super.stopLoading();
    }

    public final void t() {
        byte interstitialImpressionType;
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "setFallbackImpressionType "));
        }
        String adType = getAdType();
        AdConfig adConfig = null;
        if (wh.p.b(adType, "banner")) {
            AdConfig adConfig2 = this.q;
            if (adConfig2 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig2;
            }
            interstitialImpressionType = adConfig.getViewability().getBannerImpressionType();
        } else if (wh.p.b(adType, "audio")) {
            AdConfig adConfig3 = this.q;
            if (adConfig3 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig3;
            }
            interstitialImpressionType = adConfig.getViewability().getAudioImpressionType();
        } else {
            AdConfig adConfig4 = this.q;
            if (adConfig4 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig4;
            }
            interstitialImpressionType = adConfig.getViewability().getInterstitialImpressionType();
        }
        this.j = interstitialImpressionType;
    }

    public final void u() {
        f5 f5Var;
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str = P0;
            ((g5) f5Var2).a(str, Wa.a(this, str, "TAG", "stopTrackingExposure "));
        }
        I i = this.v0;
        if (i != null) {
            if (!i.i.compareAndSet(true, false)) {
                f5 f5Var3 = i.d;
                if (f5Var3 != null) {
                    ((g5) f5Var3).c("AdExposureTracker", "Exposure tracking is already stopped");
                    return;
                }
                return;
            }
            Throwable th = Result.exceptionOrNull-impl(z2.a(new G(i)));
            if (th == null || (f5Var = i.d) == null) {
                return;
            }
            ((g5) f5Var).b("AdExposureTracker", "Error stopping exposure tracking - " + th.getMessage());
        }
    }

    public final void v() {
        new x2(this, !this.x, !this.A, this.i).a(this.M0);
    }

    public final void x() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "updateActivitiesOrientationProperties "));
        }
        Activity activity = (Activity) this.k.get();
        if (activity == null || !(activity instanceof InMobiAdActivity)) {
            return;
        }
        K9 k9 = this.r0;
        wh.p.g(k9, "orientationProperties");
        R4 r4 = ((InMobiAdActivity) activity).a;
        if (r4 == null) {
            wh.p.y("orientationHandler");
            r4 = null;
        }
        r4.a(k9);
    }

    public final void y() {
        ((ScheduledThreadPoolExecutor) m4.b.getValue()).execute(new z6.a4(this));
    }

    private final int getVisibilityTrackingMinPercentage() {
        AdConfig adConfig = null;
        if (wh.p.b("audio", getAdType())) {
            AdConfig adConfig2 = this.q;
            if (adConfig2 == null) {
                wh.p.y("mAdConfig");
            } else {
                adConfig = adConfig2;
            }
            return adConfig.getViewability().getAudioImpressionMinPercentageViewed();
        }
        AdConfig adConfig3 = this.q;
        if (adConfig3 == null) {
            wh.p.y("mAdConfig");
        } else {
            adConfig = adConfig3;
        }
        return adConfig.getViewability().getWebImpressionMinPercentageViewed();
    }

    public final int getArea() {
        return getHeight() * getWidth();
    }

    public final String getCreativeID() {
        String creativeId = getCreativeId();
        if (creativeId == null) {
            return RootConfig.DEFAULT_URL;
        }
        return creativeId;
    }

    public final boolean l() {
        if ((wh.p.b(getAdType(), "banner") && getAdConfig().getMraid3Config().getBannerEnabled()) || (wh.p.b(getAdType(), "int") && getAdConfig().getMraid3Config().getInterstitialEnabled())) {
            return true;
        }
        return false;
    }

    public final void setConfiguredArea(long j) {
        this.e0 = ((long) getWidth()) * ((long) getHeight());
    }

    public final void w() {
        getListener().d(this);
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "ad dismissed");
        }
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            ((g5) f5Var2).a();
        }
        n0 n0Var = this.s0;
        if (n0Var == null) {
            wh.p.y("adQualityManager");
            n0Var = null;
        }
        if (n0Var.d.get()) {
            n0Var.a("session end is already triggered");
            return;
        }
        if (!n0Var.a.getEnabled()) {
            n0Var.a("config kill switch - false. ad quality will skip");
        } else if (n0Var.g == null) {
            n0Var.a("setup not done. ignore trigger");
        } else {
            n0Var.d.set(true);
            n0Var.a(false);
        }
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public final void e() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "disableHardwareAcceleration called. "));
        }
        try {
            setLayerType(1, null);
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final void d(boolean z) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "processDisableCloseRegionRequest " + this + ' ' + z);
        }
        this.A = z;
        v();
    }

    public final void a(String str, String str2, boolean z) {
        Activity activity;
        wh.p.g(str, com.ironsource.a9.h.H);
        wh.p.g(str2, "templateInfoStr");
        try {
            JSONObject jSONObject = new JSONObject(str2);
            f5 f5Var = this.i;
            if (f5Var != null) {
                String str3 = P0;
                wh.p.f(str3, "TAG");
                ((g5) f5Var).a(str3, "report - " + getAdType() + " type - sdk - " + Build.VERSION.SDK_INT);
            }
            if (wh.p.b(getAdType(), "int") && Build.VERSION.SDK_INT >= 29 && (activity = (Activity) this.k.get()) != null) {
                ScheduledExecutorService scheduledExecutorService = e0.a;
                e0.a(activity, this, str, z, jSONObject, this.B0);
            } else {
                ScheduledExecutorService scheduledExecutorService2 = e0.a;
                e0.a(this, this, str, z, jSONObject, this.B0);
            }
        } catch (Exception e) {
            f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str4 = P0;
                wh.p.f(str4, "TAG");
                ((g5) f5Var2).a(str4, "issue wile reporting ad", e);
            }
        }
    }

    public final boolean d() {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "canRedirectExternally Called");
        }
        return !getRenderingConfig().getAutoRedirectionEnforcement() || (getViewTouchTimestamp() != -1 && SystemClock.elapsedRealtime() - getViewTouchTimestamp() < getRenderingConfig().getUserTouchResetTime());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
    
        if (r6.equals("html5video") == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a6, code lost:
    
        if (r6.equals("inlineVideo") == false) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e(java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ya.e(java.lang.String):boolean");
    }

    public static final void a(Ya ya) {
        f5 f5Var;
        wh.p.g(ya, "this$0");
        if (ya.isAttachedToWindow() || (f5Var = ya.i) == null) {
            return;
        }
        ((g5) f5Var).a();
    }

    public final void a(ab abVar, AdConfig adConfig) {
        AdConfig adConfig2;
        int otherNetworkLoadsLimit;
        AdConfig adConfig3;
        AdConfig adConfig4;
        WebViewClient webViewClient;
        wh.p.g(adConfig, "adConfig");
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "initialize "));
        }
        if (wh.p.b(this.D0, "htmlUrl")) {
            getSettings().setMixedContentMode(2);
        }
        this.q = adConfig;
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str2 = P0;
            ((g5) f5Var2).a(str2, Wa.a(this, str2, "TAG", "setImpressionParams "));
        }
        if (this.c == null) {
            s();
        } else {
            try {
                s();
                for (Hc hc : this.c) {
                    if (hc.a == 2) {
                        if (hc.b.containsKey("type")) {
                            Object obj = hc.b.get("type");
                            wh.p.e(obj, "null cannot be cast to non-null type kotlin.Int");
                            this.j = (byte) ((Integer) obj).intValue();
                        } else {
                            t();
                        }
                        if (hc.b.containsKey("time")) {
                            Object obj2 = hc.b.get("time");
                            wh.p.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                            this.i0 = ((Integer) obj2).intValue();
                        } else {
                            r();
                        }
                        if (hc.b.containsKey("view")) {
                            Object obj3 = hc.b.get("view");
                            wh.p.e(obj3, "null cannot be cast to non-null type kotlin.Int");
                            this.j0 = ((Integer) obj3).intValue();
                        } else {
                            q();
                        }
                        if (this.j == 2) {
                            if (hc.b.containsKey("pixel")) {
                                Object obj4 = hc.b.get("pixel");
                                wh.p.e(obj4, "null cannot be cast to non-null type kotlin.Int");
                                this.f0 = ((Integer) obj4).intValue();
                            } else {
                                t();
                            }
                            if (hc.b.containsKey("frame")) {
                                Object obj5 = hc.b.get("frame");
                                JSONArray jSONArray = obj5 instanceof JSONArray ? (JSONArray) obj5 : null;
                                if (jSONArray != null) {
                                    this.d0 = new int[jSONArray.length()];
                                    int length = jSONArray.length();
                                    for (int i = 0; i < length; i++) {
                                        int[] iArr = this.d0;
                                        if (iArr != null) {
                                            Object obj6 = jSONArray.get(i);
                                            wh.p.e(obj6, "null cannot be cast to non-null type kotlin.Int");
                                            iArr[i] = ((Integer) obj6).intValue();
                                        }
                                    }
                                }
                            } else {
                                t();
                            }
                        }
                    }
                }
            } catch (JSONException unused) {
                f5 f5Var3 = this.i;
                if (f5Var3 != null) {
                    String str3 = P0;
                    wh.p.f(str3, "TAG");
                    ((g5) f5Var3).b(str3, "Exception in parsing the impressionType and pixel frame");
                }
                s();
            } catch (Exception unused2) {
                f5 f5Var4 = this.i;
                if (f5Var4 != null) {
                    String str4 = P0;
                    wh.p.f(str4, "TAG");
                    ((g5) f5Var4).b(str4, "SDK encountered an unexpected error in parsing impression parameters");
                }
                s();
            }
        }
        this.m = abVar;
        ViewParent parent = getParent();
        this.l = new WeakReference(parent instanceof ViewGroup ? (ViewGroup) parent : null);
        setBackgroundColor(getRenderingConfig().getWebviewBackgroundColor());
        new a7(getMraidConfig().getUrl(), getMraidConfig().getMaxRetries(), getMraidConfig().getRetryInterval(), getMraidConfig().getExpiry(), this.i).a();
        setImportantForAccessibility(2);
        setScrollable(false);
        int i2 = Build.VERSION.SDK_INT;
        getSettings().setMediaPlaybackRequiresUserGesture(false);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(getAdConfig().getRendering().getEnableDomStorage());
        getSettings().setGeolocationEnabled(true);
        if (this.e) {
            f5 f5Var5 = this.i;
            if (f5Var5 != null) {
                String str5 = P0;
                wh.p.f(str5, "TAG");
                ((g5) f5Var5).c(str5, "view is in-app browser. Using EmbeddedBrowserViewClient.");
            }
            U3 u3 = new U3("IN_CUSTOM_BROWSER", Ma.a, Na.a, this.i);
            this.o0 = u3;
            webViewClient = u3;
        } else {
            f5 f5Var6 = this.i;
            if (f5Var6 != null) {
                String str6 = P0;
                wh.p.f(str6, "TAG");
                ((g5) f5Var6).c(str6, "view is ad. Using RenderViewClient");
            }
            Za za = new Za(this.O, this.i, new Oa(this));
            String adType = getAdType();
            if (wh.p.b(adType, "banner")) {
                AdConfig adConfig5 = this.q;
                if (adConfig5 == null) {
                    wh.p.y("mAdConfig");
                    adConfig4 = null;
                } else {
                    adConfig4 = adConfig5;
                }
                otherNetworkLoadsLimit = adConfig4.getRendering().getBannerNetworkLoadsLimit();
            } else if (wh.p.b(adType, "audio")) {
                AdConfig adConfig6 = this.q;
                if (adConfig6 == null) {
                    wh.p.y("mAdConfig");
                    adConfig3 = null;
                } else {
                    adConfig3 = adConfig6;
                }
                otherNetworkLoadsLimit = adConfig3.getRendering().getAudioNetworkLoadsLimit();
            } else {
                AdConfig adConfig7 = this.q;
                if (adConfig7 == null) {
                    wh.p.y("mAdConfig");
                    adConfig2 = null;
                } else {
                    adConfig2 = adConfig7;
                }
                otherNetworkLoadsLimit = adConfig2.getRendering().getOtherNetworkLoadsLimit();
            }
            ((W1) za).b = otherNetworkLoadsLimit;
            webViewClient = za;
        }
        setWebViewClient(webViewClient);
        if (this.e && getAdConfig().getEnableCookiesOnInAppBrowser()) {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.setAcceptCookie(true);
            cookieManager.setAcceptThirdPartyCookies(this, true);
        }
        setWebChromeClient(this.K0);
        if (!this.e) {
            X5 x5 = new X5(this.b, this);
            f5 f5Var7 = this.i;
            if (f5Var7 != null) {
                wh.p.g(f5Var7, "logger");
                x5.d = f5Var7;
            }
            InMobiNetworkBridge.onAddedJavascriptInterface(this, x5, "sdkController");
        }
        this.p = new f7(this, this.i);
        this.s0 = new n0(adConfig.getAdQuality(), this.i);
        if (i2 >= 29) {
            androidx.webkit.internal.l.a(this, (ScheduledThreadPoolExecutor) m4.b.getValue(), new db(this.i, this.O));
        }
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public final boolean c() {
        return this.D.get();
    }

    public final void c(String str) {
        fb fbVar = this.O;
        if (fbVar != null) {
            fbVar.b();
        }
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "loadDataInWebView "));
        }
        this.G = false;
        if (this.D.get()) {
            return;
        }
        wh.p.d(str);
        InMobiNetworkBridge.webviewLoadDataWithBaseURL(this, RootConfig.DEFAULT_URL, str, "text/html", "UTF-8", null);
    }

    public static final void c(Ya ya) {
        wh.p.g(ya, "this$0");
        synchronized (ya.n) {
            if (wh.p.b("Loading", ya.o)) {
                f5 f5Var = ya.i;
                if (f5Var != null) {
                    String str = P0;
                    wh.p.f(str, "TAG");
                    ((g5) f5Var).a(str, "updateWebViewLoaded " + ya);
                }
                ya.getListener().f(ya);
                ya.setAndUpdateViewState("Default");
                f5 f5Var2 = ya.i;
                if (f5Var2 != null) {
                    String str2 = P0;
                    wh.p.f(str2, "TAG");
                    ((g5) f5Var2).a(str2, "updateWebViewLoaded state changed to " + ya.o);
                }
            }
            ih.s sVar = ih.s.a;
        }
    }

    public final void b(String str) {
        wh.p.g(str, "js");
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            wh.p.f(str2, "TAG");
            ((g5) f5Var).c(str2, "injectJavaScript " + this + " - " + str);
        }
        wh.p.g(str, com.ironsource.a9.h.X);
        new Handler(getContainerContext().getMainLooper()).postAtFrontOfQueue(new z6.b4(this, str));
    }

    public final void b(String str, String str2) {
        wh.p.g(str2, com.ironsource.a9.h.H);
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str3 = P0;
            ((g5) f5Var).a(str3, Wa.a(this, str3, "TAG", "processMediaPlaybackRequest "));
        }
        if (this.z0) {
            f5 f5Var2 = this.i;
            if (f5Var2 != null) {
                String str4 = P0;
                wh.p.f(str4, "TAG");
                ((g5) f5Var2).b(str4, "Media playback is not allowed after unload! Ignoring request ...");
                return;
            }
            return;
        }
        if (1 != this.b) {
            f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str5 = P0;
                wh.p.f(str5, "TAG");
                ((g5) f5Var3).b(str5, "Media playback is only supported on full screen ads! Ignoring request ...");
                return;
            }
            return;
        }
        Activity activity = (Activity) this.k.get();
        if (activity == null) {
            f5 f5Var4 = this.i;
            if (f5Var4 != null) {
                String str6 = P0;
                wh.p.f(str6, "TAG");
                ((g5) f5Var4).b(str6, "Media playback is  not allowed before it is visible! Ignoring request ...");
            }
            a(str, "Media playback is  not allowed before it is visible! Ignoring request ...", "playVideo");
            return;
        }
        f7 f7Var = this.p;
        if (f7Var != null) {
            f7Var.a(str2, activity);
        }
    }

    public static final void b(Ya ya) {
        wh.p.g(ya, "this$0");
        ya.getListener().j(ya);
    }

    public final void b(String str, String str2, String str3) {
        wh.p.g(str2, "contentId");
        wh.p.g(str3, com.ironsource.a9.h.H);
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str4 = P0;
            ((g5) f5Var).c(str4, Wa.a(this, str4, "TAG", "processSaveContentRequest "));
        }
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str5 = P0;
            wh.p.f(str5, "TAG");
            ((g5) f5Var2).a(str5, "saveContent called: content ID: " + str2 + "; URL: " + str3);
        }
        if (!e("saveContent")) {
            f5 f5Var3 = this.i;
            if (f5Var3 != null) {
                String str6 = P0;
                wh.p.f(str6, "TAG");
                ((g5) f5Var3).b(str6, "saveContent called despite the fact that it is not supported");
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(com.ironsource.a9.h.H, str3);
                jSONObject.put(IronSourceConstants.EVENTS_ERROR_REASON, 7);
            } catch (JSONException unused) {
            }
            String string = jSONObject.toString();
            wh.p.f(string, "toString(...)");
            a(str, "sendSaveContentResult(\"saveContent_" + str2 + "\", 'failed', \"" + fi.y.K(string, "\"", "\\\"", false, 4, null) + "\");");
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(new za((byte) -1, str3));
        String string2 = UUID.randomUUID().toString();
        wh.p.f(string2, "toString(...)");
        C0026k c0026k = new C0026k(string2, hashSet, this.L0, str2, 2);
        c0026k.c = str;
        r1.a(c0026k);
    }

    public final void b(boolean z) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).c(str, Wa.a(this, str, "TAG", "fireNextAdShowComplete "));
        }
        String str2 = "window.imraidview.broadcastEvent('adShowSuccess'," + z + ");";
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str3 = P0;
            wh.p.f(str3, "TAG");
            ((g5) f5Var2).a(str3, str2 + " Index: " + getCurrentRenderingPodAdIndex());
        }
        b(str2);
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public final void a(byte b, Map map) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).a(str, "fireEvent " + this + " 2");
        }
    }

    public final void a(String str) {
        wh.p.g(str, "mraidApi");
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "sendFraudBeaconAndTelemetryEvent "));
        }
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str3 = P0;
            wh.p.f(str3, "TAG");
            ((g5) f5Var2).a(str3, "fireDetectAutoRedirectFraud " + this + ' ' + str);
        }
        b("window.mraidview.fireRedirectFraudBeacon('" + str + "')");
        String adType = getAdType();
        if (adType == null) {
            adType = "banner";
        }
        f5 f5Var3 = this.i;
        if (f5Var3 != null) {
            String str4 = P0;
            wh.p.f(str4, "TAG");
            ((g5) f5Var3).c(str4, "sendTelemetryForAutoRedirectFraud " + this + ' ' + str + ' ' + adType);
        }
        HashMap map = new HashMap();
        String creativeId = getCreativeId();
        if (creativeId != null) {
            map.put("creativeId", creativeId);
        }
        map.put("trigger", str);
        String impressionId = getImpressionId();
        if (impressionId != null) {
            map.put("impressionId", impressionId);
        }
        map.put("adType", adType);
        f5 f5Var4 = this.i;
        if (f5Var4 != null) {
            String str5 = P0;
            ((g5) f5Var4).a(str5, Wa.a(this, str5, "TAG", "processTelemetryEvent "));
        }
        getListener().a("BlockAutoRedirection", map);
    }

    public final void a(boolean z) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "fireNextAdLoadComplete "));
        }
        String str2 = "window.imraidview.broadcastEvent('adLoadSuccess'," + z + ");";
        f5 f5Var2 = this.i;
        if (f5Var2 != null) {
            String str3 = P0;
            wh.p.f(str3, "TAG");
            ((g5) f5Var2).c(str3, str2 + " Index: " + getCurrentRenderingPodAdIndex());
        }
        b(str2);
    }

    public final void a(String str, String str2, String str3) {
        wh.p.g(str2, "message");
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str4 = P0;
            wh.p.f(str4, "TAG");
            ((g5) f5Var).a(str4, "fireError " + this + " - " + str2 + " - " + str3);
        }
        if (str == null || str3 == null) {
            return;
        }
        a(str, "broadcastEvent('error',\"" + str2 + "\", \"" + str3 + "\")");
    }

    public final void a(String str, String str2) {
        wh.p.g(str2, "callback");
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str3 = P0;
            ((g5) f5Var).a(str3, Wa.a(this, str3, "TAG", "fireJavaScriptCallback "));
        }
        if (str == null) {
            return;
        }
        b(str + '.' + str2);
    }

    public static final void a(Ya ya, String str) {
        wh.p.g(ya, "this$0");
        wh.p.g(str, "$js");
        try {
            if (ya.D.get()) {
                return;
            }
            String str2 = "javascript:try{" + str + "}catch(e){}";
            f5 f5Var = ya.i;
            if (f5Var != null) {
                String str3 = P0;
                wh.p.f(str3, "TAG");
                ((g5) f5Var).a(str3, "Injecting javascript");
            }
            f5 f5Var2 = ya.i;
            if (f5Var2 != null) {
                String str4 = P0;
                wh.p.f(str4, "TAG");
                ((g5) f5Var2).c(str4, "evaluateScript " + ya);
            }
            ya.evaluateJavascript(str2, null);
        } catch (Exception e) {
            f5 f5Var3 = ya.i;
            if (f5Var3 != null) {
                String str5 = P0;
                ((g5) f5Var3).b(str5, Ed.a(e, j6.a(str5, "TAG", "SDK encountered an unexpected error injecting JavaScript in the Ad container; ")));
            }
        }
    }

    @Override // com.inmobi.media.InterfaceC0038x
    public final void a() {
        Z z;
        Activity fullScreenActivity;
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "dismissCurrentViewContainer "));
        }
        f7 f7Var = this.p;
        if (f7Var != null) {
            V6 v6 = f7Var.c;
            if (v6 != null) {
                v6.b();
            }
            f7Var.c = null;
        }
        if (wh.p.b("Default", this.o)) {
            setAndUpdateViewState("Hidden");
            ViewParent parent = getParent();
            if (1 == this.b) {
                f5 f5Var2 = this.i;
                if (f5Var2 != null) {
                    String str2 = P0;
                    ((g5) f5Var2).a(str2, Wa.a(this, str2, "TAG", "finishFullScreenActivity "));
                }
                SparseArray sparseArray = InMobiAdActivity.k;
                wh.p.g(this, "container");
                InMobiAdActivity.k.remove(hashCode());
                if (getFullScreenActivity() != null) {
                    Z z2 = this.V;
                    if (z2 == null || !z2.a(this)) {
                        Activity fullScreenActivity2 = getFullScreenActivity();
                        wh.p.e(fullScreenActivity2, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                        ((InMobiAdActivity) fullScreenActivity2).e = true;
                        Activity fullScreenActivity3 = getFullScreenActivity();
                        if (fullScreenActivity3 != null) {
                            fullScreenActivity3.finish();
                        }
                        if (this.K != -1 && (fullScreenActivity = getFullScreenActivity()) != null) {
                            fullScreenActivity.overridePendingTransition(0, this.K);
                        }
                    }
                } else {
                    if (wh.p.b("Default", this.o)) {
                        setAndUpdateViewState("Hidden");
                    }
                    w();
                }
            } else if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        if (this.z != qd.c || (z = this.V) == null) {
            return;
        }
        z.a(this, getFullScreenActivity());
    }

    public final void a(I9 i9) {
        wh.p.g(i9, com.ironsource.a9.h.n);
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "onOrientationUpdate "));
        }
    }

    public static final boolean a(Ya ya, JsResult jsResult) {
        f5 f5Var = ya.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(ya, str, "TAG", "shouldRenderPopup "));
        }
        if (ya.getRenderingConfig().shouldRenderPopup()) {
            return true;
        }
        jsResult.cancel();
        f5 f5Var2 = ya.i;
        if (f5Var2 != null) {
            String str2 = P0;
            ((g5) f5Var2).a(str2, Wa.a(ya, str2, "TAG", "firePopupBlockedEvent "));
        }
        ya.b("window.mraidview.popupBlocked('popupBlocked')");
        return false;
    }

    public static final void a(Ya ya, String str, String str2, String str3) {
        f5 f5Var = ya.i;
        if (f5Var != null) {
            String str4 = P0;
            wh.p.f(str4, "TAG");
            ((g5) f5Var).a(str4, "onUserLandingInitialized " + ya + " isInAppBrowser: " + ya.e);
        }
        ya.b("window.imraid.broadcastEvent('onUserLandingInitialized');");
        if (str2 == null) {
            return;
        }
        ya.a(str2, "broadcastEvent('" + str + "Successful','" + str3 + "');");
    }

    public final void a(JSONObject jSONObject) {
        wh.p.g(jSONObject, "jsonObject");
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            ((g5) f5Var).a(str, Wa.a(this, str, "TAG", "onCTLifeCycleEvent "));
        }
        b("window.imraid.broadcastEvent('onCTLifeCycleEvent', " + jSONObject + ");");
    }

    public final void a(String str, Map map) {
        wh.p.g(str, "trackerName");
        wh.p.g(map, "macros");
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str2 = P0;
            ((g5) f5Var).a(str2, Wa.a(this, str2, "TAG", "fireLandingPageTracker "));
        }
        getListener().a(this, str, map);
    }

    public final void a(boolean z, short s) {
        f5 f5Var = this.i;
        if (f5Var != null) {
            String str = P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "fireRenderProcessGoneTelemetry");
        }
        fb fbVar = this.O;
        if (fbVar != null) {
            Map mapM = kotlin.collections.a.m(new Pair[]{ih.i.a("source", "render_view_" + fbVar.a.a.b()), ih.i.a("isCrashed", Boolean.valueOf(z)), ih.i.a("creativeId", fbVar.a.f), ih.i.a(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(s))});
            ic icVar = ic.a;
            ic.b("WebViewRenderProcessGoneEvent", mapM, mc.a);
        }
    }
}
