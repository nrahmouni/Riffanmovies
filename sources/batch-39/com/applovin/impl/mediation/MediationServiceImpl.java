package com.applovin.impl.mediation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.applovin.impl.a2;
import com.applovin.impl.a3;
import com.applovin.impl.a7;
import com.applovin.impl.b6;
import com.applovin.impl.g3;
import com.applovin.impl.g4;
import com.applovin.impl.h3;
import com.applovin.impl.h6;
import com.applovin.impl.i3;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.p4;
import com.applovin.impl.p5;
import com.applovin.impl.q2;
import com.applovin.impl.q4;
import com.applovin.impl.r4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t2;
import com.applovin.impl.w5;
import com.applovin.impl.y1;
import com.applovin.impl.y2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class MediationServiceImpl implements AppLovinBroadcastManager.Receiver {
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p4 f45c;
    private final AtomicReference d = new AtomicReference();

    public class b implements MaxAdListener, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, com.applovin.impl.mediation.ads.a.a {
        private final q2 a;
        private com.applovin.impl.mediation.ads.a.a b;

        public void a(com.applovin.impl.mediation.ads.a.a aVar) {
            this.b = aVar;
        }

        public void onAdClicked(MaxAd maxAd) {
            a(maxAd, (Bundle) null);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
            b(maxAd, null);
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            a(maxAd, maxError, (Bundle) null);
        }

        public void onAdDisplayed(MaxAd maxAd) {
            c(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
            d(maxAd, null);
        }

        public void onAdHidden(MaxAd maxAd) {
            e(maxAd, null);
        }

        public void onAdLoaded(MaxAd maxAd) {
            f(maxAd, null);
        }

        public void onAdRequestStarted(String str) {
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            a(maxAd, maxReward, (Bundle) null);
        }

        public b(q2 q2Var, com.applovin.impl.mediation.ads.a.a aVar) {
            this.a = q2Var;
            this.b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(MaxAd maxAd) {
            if (maxAd.getFormat().isFullscreenAd()) {
                MediationServiceImpl.this.a.I().b(maxAd);
            }
            l2.e(this.b, maxAd);
        }

        public void b(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            l2.b(this.b, maxAd);
        }

        public void c(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            com.applovin.impl.sdk.o unused = MediationServiceImpl.this.b;
            if (com.applovin.impl.sdk.o.a()) {
                MediationServiceImpl.this.b.a("MediationService", "Scheduling impression for ad via callback...");
            }
            MediationServiceImpl.this.processCallbackAdImpressionPostback(this.a, this.b);
            if (!((Boolean) MediationServiceImpl.this.a.a(g3.P7)).booleanValue() || this.a.u().compareAndSet(false, true)) {
                MediationServiceImpl.this.a.l().a(this.a, com.applovin.impl.sdk.g.c.d);
                MediationServiceImpl.this.a.u().b(this.a, "DID_DISPLAY");
                MediationServiceImpl.this.a.p().maybeSendAdEvent(this.a, "DID_DISPLAY");
                if (maxAd.getFormat().isFullscreenAd()) {
                    MediationServiceImpl.this.a.I().a(this.a);
                }
                l2.c(this.b, maxAd);
            }
        }

        public void d(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            l2.d(this.b, maxAd);
        }

        public void e(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            MediationServiceImpl.this.a.l().a(this.a, com.applovin.impl.sdk.g.c.e);
            MediationServiceImpl.this.a(this.a);
            AppLovinSdkUtils.runOnUiThreadDelayed(new q(this, maxAd), maxAd instanceof t2 ? ((t2) maxAd).e0() : 0L);
        }

        public void f(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            this.a.X();
            MediationServiceImpl.this.a.l().a(this.a, com.applovin.impl.sdk.g.c.c);
            MediationServiceImpl.this.b(this.a);
            l2.f(this.b, maxAd);
        }

        public void onAdLoadFailed(String str, MaxError maxError) {
            this.a.X();
            MediationServiceImpl.this.b(this.a, maxError, this.b);
        }

        public void a(MaxAd maxAd, Bundle bundle) {
            this.a.a(bundle);
            MediationServiceImpl.this.a.l().a(this.a, com.applovin.impl.sdk.g.c.f);
            MediationServiceImpl.this.a(this.a, this.b);
            l2.a(this.b, maxAd);
        }

        public void a(MaxAd maxAd, MaxError maxError, Bundle bundle) {
            this.a.a(bundle);
            MediationServiceImpl.this.a(this.a, maxError, this.b);
            if (maxAd.getFormat() == MaxAdFormat.REWARDED && (maxAd instanceof t2)) {
                ((t2) maxAd).c0();
            }
        }

        public void a(MaxAd maxAd, MaxReward maxReward, Bundle bundle) {
            this.a.a(bundle);
            l2.a(this.b, maxAd, maxReward);
            MediationServiceImpl.this.a.q0().a(new b6((t2) maxAd, MediationServiceImpl.this.a), r5.b.e);
        }
    }

    public void loadAd(String str, @Nullable String str2, MaxAdFormat maxAdFormat, com.applovin.impl.h hVar, Map<String, Object> map, Map<String, Object> map2, Context context, com.applovin.impl.mediation.ads.a.a aVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No Ad Unit ID specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("No listener specified");
        }
        if (TextUtils.isEmpty(this.a.V())) {
            com.applovin.impl.sdk.o.h("AppLovinSdk", "Mediation provider is null. Please set the mediation provider in the AppLovinSdkInitializationConfiguration.Builder when initializing the AppLovinSDK.");
        }
        if (!this.a.B0()) {
            com.applovin.impl.sdk.o.j("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        List adUnitIds = this.a.K() != null ? this.a.K().getAdUnitIds() : null;
        boolean zStartsWith = str.startsWith("test_mode");
        if (adUnitIds != null && adUnitIds.size() > 0 && !adUnitIds.contains(str) && !zStartsWith) {
            if (a7.c(this.a)) {
                String str3 = "Ad Unit ID " + str + " has not been initialized. When you use selective init, any ad units that you do not explicitly specify are excluded from serving ads for the current session. For more information visit our docs: https://developers.applovin.com/en/max/android/overview/advanced-settings#selective-init";
                if (((Boolean) this.a.a(l4.X5)).booleanValue()) {
                    throw new RuntimeException(str3);
                }
                if (com.applovin.impl.sdk.o.a()) {
                    this.b.b("MediationService", str3);
                }
            }
            this.a.E().a(y1.w0, "uninitialized_ad_unit_id", CollectionUtils.hashMap("ad_unit_id", str), "uninitialized_ad_unit_id" + str);
        }
        this.a.c();
        if (str.length() != 16 && !zStartsWith && !this.a.i0().startsWith("05TMD")) {
            com.applovin.impl.sdk.o.h("MediationService", "Ad unit ID provided for " + maxAdFormat.getLabel() + " is invalid (" + str + "). Expected length: 16 characters.\n\nStack trace:\n" + Log.getStackTraceString(new Throwable()));
        }
        if (!this.a.a(maxAdFormat)) {
            this.a.V0();
            l2.a(aVar, str, true);
            if (this.a.R() != null) {
                this.a.R().a(str, str2, maxAdFormat, hVar, map, map2, context, aVar);
                return;
            } else {
                this.a.Q().a(str, str2, maxAdFormat, hVar, map, map2, context, aVar);
                return;
            }
        }
        com.applovin.impl.sdk.o.h("MediationService", "Ad load failed due to disabled ad format " + maxAdFormat.getLabel());
        l2.a(aVar, str, new MaxErrorImpl(-1, "Disabled ad format " + maxAdFormat.getLabel()));
    }

    public void loadThirdPartyMediatedAd(String str, q2 q2Var, Activity activity, com.applovin.impl.mediation.ads.a.a aVar) {
        if (q2Var == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("MediationService", "Loading " + q2Var + "...");
        }
        this.a.P().a(y1.V, q2Var);
        this.a.l().a(q2Var, com.applovin.impl.sdk.g.c.b);
        this.a.u().b(q2Var, "WILL_LOAD");
        this.a.p().maybeSendAdEvent(q2Var, "WILL_LOAD");
        h hVarA = this.a.T().a(q2Var);
        if (hVarA == null) {
            String str2 = "Failed to load " + q2Var + ": adapter not loaded";
            com.applovin.impl.sdk.o.h("MediationService", str2);
            b(q2Var, new MaxErrorImpl(-5001, str2), aVar);
            return;
        }
        MaxAdapterParametersImpl maxAdapterParametersImplA = MaxAdapterParametersImpl.a(q2Var);
        g4 g4VarA = null;
        if (q2Var.V()) {
            g4VarA = this.a.S().a(q2Var, activity);
        } else if (q2Var.W()) {
            this.a.S().a(q2Var, activity);
        }
        g4 g4Var = g4VarA;
        q2 q2VarA = q2Var.a(hVarA);
        hVarA.a(str, q2VarA);
        q2VarA.Y();
        if (g4Var == null) {
            hVarA.a(str, maxAdapterParametersImplA, q2VarA, activity, new b(q2VarA, aVar));
            return;
        }
        Executor executor = g4.i;
        g4Var.a(executor, new j(this, q2Var, aVar));
        g4Var.a(executor, new k(this, hVarA, str, maxAdapterParametersImplA, q2VarA, activity, aVar));
    }

    public void processAdDisplayErrorPostbackForUserError(MaxError maxError, q2 q2Var) {
        a(maxError, q2Var, false);
    }

    public void processWaterfallInfoPostback(String str, MaxAdFormat maxAdFormat, MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl, @Nullable MaxError maxError, long j2, long j3) {
        HashMap map = new HashMap();
        CollectionUtils.putStringIfValid("ad_format", maxAdFormat.getLabel(), map);
        CollectionUtils.putStringIfValid("ad_unit_id", str, map);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(j3), map);
        if (maxError != null) {
            map.putAll(a2.a(maxError));
        }
        this.a.P().d(y1.Y, map);
        if (CollectionUtils.isEmpty(maxAdWaterfallInfoImpl.getPostbackUrls())) {
            return;
        }
        HashMap map2 = new HashMap(8);
        CollectionUtils.putStringIfValid("mcode", maxAdWaterfallInfoImpl.getMCode(), map2);
        CollectionUtils.putStringIfValid("ad_unit_id", str, map2);
        CollectionUtils.putStringIfValid("ad_format", maxAdFormat.getLabel(), map2);
        CollectionUtils.putStringIfValid("name", maxAdWaterfallInfoImpl.getName(), map2);
        CollectionUtils.putLongIfValid("request_latency_ms", Long.valueOf(j3), map2);
        CollectionUtils.putLongIfValid("request_start_timestamp_ms", Long.valueOf(j2), map2);
        CollectionUtils.putLongIfValid("wf_latency_ms", Long.valueOf(maxAdWaterfallInfoImpl.getLatencyMillis()), map2);
        List<MaxNetworkResponseInfo> networkResponses = maxAdWaterfallInfoImpl.getNetworkResponses();
        ArrayList arrayList = new ArrayList(networkResponses.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : networkResponses) {
            MaxMediatedNetworkInfo mediatedNetwork = maxNetworkResponseInfo.getMediatedNetwork();
            HashMap map3 = new HashMap(5);
            CollectionUtils.putStringIfValid("bcode", ((MaxNetworkResponseInfoImpl) maxNetworkResponseInfo).getBCode(), map3);
            map3.put("name", mediatedNetwork.getName());
            CollectionUtils.putLongIfValid("latency_ms", Long.valueOf(maxNetworkResponseInfo.getLatencyMillis()), map3);
            map3.put("load_state", Integer.valueOf(maxNetworkResponseInfo.getAdLoadState().ordinal()));
            MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxNetworkResponseInfo.getError();
            if (maxErrorImpl != null) {
                HashMap map4 = new HashMap(4);
                map4.put("error_code", Integer.valueOf(maxErrorImpl.getCode()));
                map4.put("error_message", maxErrorImpl.getMessage());
                map4.put("third_party_sdk_error_code", Integer.valueOf(maxErrorImpl.getMediatedNetworkErrorCode()));
                map4.put("third_party_sdk_error_message", maxErrorImpl.getMediatedNetworkErrorMessage());
                map3.put("error_info", map4);
            }
            arrayList.add(map3);
        }
        map2.put("ads_info", arrayList);
        a("mwf_info", maxAdWaterfallInfoImpl.getPostbackUrls(), Collections.EMPTY_MAP, map2, null, null, false);
    }

    public void showFullscreenAd(t2 t2Var, Activity activity, com.applovin.impl.mediation.ads.a.a aVar) {
        if (t2Var == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (activity == null && MaxAdFormat.APP_OPEN != t2Var.getFormat()) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.a.I().a(true);
        h hVarB = b(t2Var);
        long jK0 = t2Var.k0();
        if (com.applovin.impl.sdk.o.a()) {
            this.b.d("MediationService", "Showing ad " + t2Var.getAdUnitId() + " with delay of " + jK0 + "ms...");
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new i(this, t2Var, hVarB, activity, aVar), jK0);
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MaxAdapter.InitializationStatus.values().length];
            a = iArr;
            try {
                iArr[MaxAdapter.InitializationStatus.DOES_NOT_APPLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[MaxAdapter.InitializationStatus.NOT_INITIALIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[MaxAdapter.InitializationStatus.INITIALIZING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public void collectSignal(String str, MaxAdFormat maxAdFormat, r4 r4Var, Context context, q4.a aVar) {
        if (r4Var == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        q4 q4VarB = this.f45c.b(r4Var, str, maxAdFormat);
        if (q4VarB != null) {
            aVar.a(q4.a(q4VarB));
            return;
        }
        h hVarA = this.a.T().a(r4Var, r4Var.z());
        if (hVarA == null) {
            aVar.a(q4.a(r4Var, new MaxErrorImpl("Could not load adapter")));
            return;
        }
        g4 g4Var = new g4("SignalCollection:" + r4Var.c());
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Executor executor = g4.i;
        g4Var.a(executor, new m(this, jElapsedRealtime, hVarA, str, r4Var, maxAdFormat, aVar));
        w5.a(r4Var.m(), g4Var, new MaxErrorImpl(-5210, "The adapter (" + r4Var.c() + ") timed out collecting signal"), "MediationService", this.a);
        Activity activityU0 = context instanceof Activity ? (Activity) context : this.a.u0();
        MaxAdapterParametersImpl maxAdapterParametersImplA = MaxAdapterParametersImpl.a(r4Var, str, maxAdFormat);
        if (r4Var.v()) {
            g4 g4VarA = this.a.S().a(r4Var, activityU0);
            g4VarA.a(executor, new n(this, g4Var, hVarA, maxAdapterParametersImplA, r4Var, activityU0));
            g4VarA.a(executor, new o(this, hVarA, g4Var));
            return;
        }
        if (r4Var.w()) {
            g4 g4VarA2 = this.a.S().a(r4Var, activityU0);
            if (g4VarA2.d() && !r4Var.y()) {
                if (com.applovin.impl.sdk.o.a()) {
                    this.b.b("MediationService", "Skip collecting signal for failed-initialized adapter: " + hVarA.g());
                }
                g4Var.a(new MaxErrorImpl("Could not initialize adapter: " + ((String) g4VarA2.a())));
                return;
            }
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("MediationService", "Collecting signal for adapter: " + hVarA.g());
        }
        hVarA.a(maxAdapterParametersImplA, r4Var, activityU0, g4Var);
    }

    public void destroyAd(MaxAd maxAd) {
        if (maxAd instanceof q2) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.d("MediationService", "Destroying " + maxAd);
            }
            q2 q2Var = (q2) maxAd;
            h hVarA = q2Var.A();
            if (hVarA != null) {
                hVarA.a();
                q2Var.t();
            }
            this.a.j().c(q2Var.O());
            this.a.l().a(q2Var, com.applovin.impl.sdk.g.c.g);
        }
    }

    public JSONObject getAndResetCustomPostBodyData() {
        return (JSONObject) this.d.getAndSet(null);
    }

    public void processAdapterInitializationPostback(a3 a3Var, long j2, MaxAdapter.InitializationStatus initializationStatus, String str) {
        HashMap map = new HashMap(2);
        map.put("{INIT_STATUS}", String.valueOf(initializationStatus.getCode()));
        map.put("{INIT_TIME_MS}", String.valueOf(j2));
        a("minit", map, new MaxErrorImpl(str), a3Var);
        Map mapA = a2.a(a3Var);
        CollectionUtils.putStringIfValid("adapter_init_status", String.valueOf(initializationStatus.getCode()), mapA);
        CollectionUtils.putStringIfValid("error_message", str, mapA);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(j2), mapA);
        switch (a.a[initializationStatus.ordinal()]) {
            case 1:
            case 2:
            case 3:
                this.a.P().d(y1.O, mapA);
                break;
            case 4:
                this.a.P().d(y1.P, mapA);
                break;
            case 5:
            case 6:
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().k("MediationService", "Adapter init postback called while the adapter is not fully initialized.");
                }
                this.a.E().a(y1.d, "adapterNotInitializedForPostback", mapA);
                break;
        }
    }

    public void processRawAdImpression(q2 q2Var, com.applovin.impl.mediation.ads.a.a aVar) {
        this.a.u().b(q2Var, "WILL_DISPLAY");
        this.a.p().maybeSendAdEvent(q2Var, "WILL_DISPLAY");
        if (q2Var.M().endsWith("mimp")) {
            this.a.u().b(q2Var);
            l2.a(aVar, q2Var);
        }
        if (((Boolean) this.a.a(l4.n4)).booleanValue()) {
            this.a.Y().a(h3.d, i3.a(q2Var), Long.valueOf(System.currentTimeMillis() - this.a.L()));
        }
        HashMap map = new HashMap(2);
        if (q2Var instanceof t2) {
            map.put("{TIME_TO_SHOW_MS}", String.valueOf(((t2) q2Var).i0()));
        }
        String strEmptyIfNull = StringUtils.emptyIfNull(this.a.w0().e());
        if (!((Boolean) this.a.a(l4.x3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        a("mimp", map, q2Var);
        this.a.P().a(y1.Z, q2Var);
    }

    public void setCustomPostBodyData(JSONObject jSONObject) {
        this.d.set(jSONObject);
    }

    public MediationServiceImpl(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.b = kVar.O();
        this.f45c = new p4(kVar);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
    }

    public void onReceive(Intent intent, @Nullable Map<String, Object> map) {
        if ("com.applovin.render_process_gone".equals(intent.getAction())) {
            Object objA = this.a.I().a();
            if (objA instanceof q2) {
                a((MaxError) MaxAdapterError.WEBVIEW_ERROR, (q2) objA, true);
            }
        }
    }

    public void processCallbackAdImpressionPostback(q2 q2Var, com.applovin.impl.mediation.ads.a.a aVar) {
        if (q2Var.M().endsWith("cimp")) {
            this.a.u().b(q2Var);
            l2.a(aVar, q2Var);
        }
        HashMap map = new HashMap(1);
        String strEmptyIfNull = StringUtils.emptyIfNull(this.a.w0().e());
        if (!((Boolean) this.a.a(l4.x3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        a("mcimp", map, q2Var);
        this.a.P().a(y1.a0, q2Var);
    }

    public void processViewabilityAdImpressionPostback(y2 y2Var, long j2, com.applovin.impl.mediation.ads.a.a aVar) {
        if (y2Var.M().endsWith("vimp")) {
            this.a.u().b(y2Var);
            l2.a(aVar, y2Var);
        }
        HashMap map = new HashMap(3);
        map.put("{VIEWABILITY_FLAGS}", String.valueOf(j2));
        map.put("{USED_VIEWABILITY_TIMER}", String.valueOf(y2Var.j0()));
        String strEmptyIfNull = StringUtils.emptyIfNull(this.a.w0().e());
        if (!((Boolean) this.a.a(l4.x3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        a("mvimp", map, y2Var);
        this.a.P().a(y1.b0, y2Var);
    }

    private h b(t2 t2Var) {
        h hVarA = t2Var.A();
        if (hVarA != null) {
            return hVarA;
        }
        this.a.I().a(false);
        if (com.applovin.impl.sdk.o.a()) {
            this.b.k("MediationService", "Failed to show " + t2Var + ": adapter not found");
        }
        com.applovin.impl.sdk.o.h("MediationService", "There may be an integration problem with the adapter for Ad Unit ID '" + t2Var.getAdUnitId() + "'. Please check if you have a supported version of that SDK integrated into your project.");
        throw new IllegalStateException("Could not find adapter for provided ad");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var, h hVar, Activity activity, com.applovin.impl.mediation.ads.a.a aVar) {
        a(t2Var);
        hVar.b(t2Var, activity);
        a(t2Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var, h hVar, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, com.applovin.impl.mediation.ads.a.a aVar) {
        a(t2Var);
        hVar.a(t2Var, viewGroup, lifecycle, activity);
        a(t2Var, aVar);
    }

    public void showFullscreenAd(t2 t2Var, ViewGroup viewGroup, Lifecycle lifecycle, Activity activity, com.applovin.impl.mediation.ads.a.a aVar) {
        if (t2Var == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (activity != null) {
            this.a.I().a(true);
            h hVarB = b(t2Var);
            long jK0 = t2Var.k0();
            if (com.applovin.impl.sdk.o.a()) {
                this.b.d("MediationService", "Showing ad " + t2Var.getAdUnitId() + " with delay of " + jK0 + "ms...");
            }
            AppLovinSdkUtils.runOnUiThreadDelayed(new l(this, t2Var, hVarB, viewGroup, lifecycle, activity, aVar), jK0);
            return;
        }
        throw new IllegalArgumentException("No activity specified");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(q2 q2Var, MaxError maxError, MaxAdListener maxAdListener) {
        a(maxError, q2Var);
        destroyAd(q2Var);
        l2.a(maxAdListener, q2Var.getAdUnitId(), maxError);
    }

    private void a(t2 t2Var) {
        if (t2Var.getFormat() == MaxAdFormat.REWARDED) {
            this.a.q0().a(new h6(t2Var, this.a), r5.b.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(q2 q2Var) {
        this.a.u().b(q2Var, "DID_LOAD");
        this.a.p().maybeSendAdEvent(q2Var, "DID_LOAD");
        if (q2Var.M().endsWith("load")) {
            this.a.u().b(q2Var);
        }
        HashMap map = new HashMap(3);
        long jG = q2Var.G();
        map.put("{LOAD_TIME_MS}", String.valueOf(jG));
        if (q2Var.getFormat().isFullscreenAd()) {
            com.applovin.impl.sdk.n.a aVarB = this.a.I().b(q2Var.getAdUnitId());
            map.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(aVarB.a()));
            map.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(aVarB.b()));
        }
        a("load", map, q2Var);
        Map mapA = a2.a(q2Var);
        mapA.put("duration_ms", String.valueOf(jG));
        this.a.P().d(y1.W, mapA);
    }

    private void a(t2 t2Var, com.applovin.impl.mediation.ads.a.a aVar) {
        this.a.I().a(false);
        a(t2Var, (MaxAdListener) aVar);
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("MediationService", "Scheduling impression for ad manually...");
        }
        processRawAdImpression(t2Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(q2 q2Var, com.applovin.impl.mediation.ads.a.a aVar, String str) {
        String str2 = "Failed to load " + q2Var + ": adapter init failed with error: " + str;
        if (com.applovin.impl.sdk.o.a()) {
            this.b.k("MediationService", str2);
        }
        b(q2Var, new MaxErrorImpl(MaxAdapterError.NOT_INITIALIZED.getErrorCode(), "Adapter initialization failed"), aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h hVar, String str, MaxAdapterParametersImpl maxAdapterParametersImpl, q2 q2Var, Activity activity, com.applovin.impl.mediation.ads.a.a aVar) {
        hVar.a(str, maxAdapterParametersImpl, q2Var, activity, new b(q2Var, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j2, h hVar, String str, r4 r4Var, MaxAdFormat maxAdFormat, q4.a aVar, boolean z, String str2, MaxError maxError) {
        q4 q4VarA;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        if (z) {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.a("MediationService", "Signal collection successful from: " + hVar.g() + " for Ad Unit ID: " + str + " with signal: \"" + str2 + "\"");
            }
            q4VarA = q4.a(r4Var, hVar, str2, j2, jElapsedRealtime);
            this.f45c.a(q4VarA, r4Var, str, maxAdFormat);
            HashMap map = new HashMap();
            CollectionUtils.putStringIfValid("network_name", r4Var.c(), map);
            CollectionUtils.putStringIfValid("adapter_class", r4Var.b(), map);
            CollectionUtils.putStringIfValid("adapter_version", hVar.b(), map);
            CollectionUtils.putStringIfValid("duration_ms", String.valueOf(jElapsedRealtime), map);
            CollectionUtils.putStringIfValid("ad_format", String.valueOf(maxAdFormat.getLabel()), map);
            CollectionUtils.putStringIfValid("ad_unit_id", str, map);
            this.a.P().d(y1.Q, map);
        } else {
            if (com.applovin.impl.sdk.o.a()) {
                this.b.b("MediationService", "Signal collection failed from: " + hVar.g() + " for Ad Unit ID: " + str + " with error message: \"" + maxError.getMessage() + "\"");
            }
            q4VarA = q4.a(r4Var, hVar, maxError, j2, jElapsedRealtime);
            a(q4VarA, r4Var, hVar);
        }
        aVar.a(q4VarA);
        hVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(g4 g4Var, h hVar, MaxAdapterParametersImpl maxAdapterParametersImpl, r4 r4Var, Activity activity) {
        if (g4Var.c()) {
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.b.a("MediationService", "Collecting signal for now-initialized adapter: " + hVar.g());
        }
        hVar.a(maxAdapterParametersImpl, r4Var, activity, g4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h hVar, g4 g4Var, String str) {
        if (com.applovin.impl.sdk.o.a()) {
            this.b.b("MediationService", "Skip collecting signal for failed-initialized adapter: " + hVar.g());
        }
        g4Var.a(new MaxErrorImpl(-5204, "Could not initialize adapter: " + str));
    }

    private void a(t2 t2Var, MaxAdListener maxAdListener) {
        Long l = (Long) this.a.a(g3.r7);
        if (l.longValue() <= 0) {
            return;
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new p(this, t2Var, l, maxAdListener), l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(t2 t2Var, Long l, MaxAdListener maxAdListener) {
        if (t2Var.u().get()) {
            return;
        }
        String str = "Ad (" + t2Var.k() + ") has not been displayed after " + l + "ms. Failing ad display...";
        com.applovin.impl.sdk.o.h("MediationService", str);
        a(t2Var, new MaxErrorImpl(-1, str), maxAdListener);
        this.a.I().b(t2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q2 q2Var, MaxError maxError, MaxAdListener maxAdListener) {
        this.a.l().a(q2Var, com.applovin.impl.sdk.g.c.h);
        this.a.u().b(q2Var, "DID_FAIL_DISPLAY");
        this.a.p().maybeSendAdEvent(q2Var, "DID_FAIL_DISPLAY");
        a(maxError, q2Var, true);
        if (q2Var.u().compareAndSet(false, true)) {
            l2.a(maxAdListener, q2Var, maxError);
        }
    }

    private void a(MaxError maxError, q2 q2Var) {
        HashMap map = new HashMap(3);
        long jG = q2Var.G();
        map.put("{LOAD_TIME_MS}", String.valueOf(jG));
        if (q2Var.getFormat().isFullscreenAd()) {
            com.applovin.impl.sdk.n.a aVarB = this.a.I().b(q2Var.getAdUnitId());
            map.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(aVarB.a()));
            map.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(aVarB.b()));
        }
        a("mlerr", map, maxError, q2Var);
        Map mapA = a2.a(q2Var);
        mapA.putAll(a2.a(maxError));
        mapA.put("duration_ms", String.valueOf(jG));
        this.a.P().d(y1.X, mapA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q2 q2Var) {
        this.a.u().b(q2Var, "DID_HIDE");
        this.a.p().maybeSendAdEvent(q2Var, "DID_HIDE");
        HashMap map = new HashMap(1);
        String strEmptyIfNull = StringUtils.emptyIfNull(this.a.w0().e());
        if (!((Boolean) this.a.a(l4.x3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        a("mclose", map, q2Var);
        this.a.P().a(y1.d0, q2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q2 q2Var, com.applovin.impl.mediation.ads.a.a aVar) {
        this.a.u().b(q2Var, "DID_CLICKED");
        this.a.u().b(q2Var, "DID_CLICK");
        this.a.p().maybeSendAdEvent(q2Var, "DID_CLICK");
        if (q2Var.M().endsWith("click")) {
            this.a.u().b(q2Var);
            l2.a(aVar, q2Var);
        }
        HashMap map = new HashMap(1);
        String strEmptyIfNull = StringUtils.emptyIfNull(this.a.w0().e());
        if (!((Boolean) this.a.a(l4.x3)).booleanValue()) {
            strEmptyIfNull = "";
        }
        map.put("{CUID}", strEmptyIfNull);
        a("mclick", map, q2Var);
    }

    private void a(MaxError maxError, q2 q2Var, boolean z) {
        a("mierr", Collections.EMPTY_MAP, maxError, q2Var, z);
        if (!z || q2Var == null) {
            return;
        }
        this.a.P().a(y1.c0, q2Var, maxError);
    }

    private void a(q4 q4Var, r4 r4Var, h hVar) {
        long jB = q4Var.b();
        HashMap map = new HashMap(3);
        map.put("{LOAD_TIME_MS}", String.valueOf(jB));
        CollectionUtils.putStringIfValid("{ADAPTER_VERSION}", hVar.b(), map);
        CollectionUtils.putStringIfValid("{SDK_VERSION}", hVar.i(), map);
        a("serr", map, q4Var.c(), r4Var);
        Map mapA = a2.a(q4Var.c());
        CollectionUtils.putStringIfValid("network_name", r4Var.c(), mapA);
        CollectionUtils.putStringIfValid("adapter_class", r4Var.b(), mapA);
        CollectionUtils.putStringIfValid("adapter_version", hVar.b(), mapA);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(jB), mapA);
        this.a.P().d(y1.R, mapA);
    }

    private void a(String str, Map map, a3 a3Var) {
        a(str, map, (MaxError) null, a3Var);
    }

    private void a(String str, Map map, MaxError maxError, a3 a3Var) {
        a(str, map, maxError, a3Var, true);
    }

    private void a(String str, Map map, MaxError maxError, a3 a3Var, boolean z) {
        Map map2 = CollectionUtils.map(map);
        map2.put("{PLACEMENT}", z ? StringUtils.emptyIfNull(a3Var.getPlacement()) : "");
        map2.put("{CUSTOM_DATA}", z ? StringUtils.emptyIfNull(a3Var.e()) : "");
        if (a3Var instanceof q2) {
            map2.put("{CREATIVE_ID}", z ? StringUtils.emptyIfNull(((q2) a3Var).getCreativeId()) : "");
        }
        a(str, null, map2, null, maxError, a3Var, z);
    }

    private void a(String str, List list, Map map, Map map2, MaxError maxError, a3 a3Var, boolean z) {
        this.a.q0().a(new p5(str, list, map, map2, maxError, a3Var, this.a, z), r5.b.e);
    }
}
