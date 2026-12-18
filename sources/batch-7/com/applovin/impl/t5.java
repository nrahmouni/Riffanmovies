package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MaxNetworkResponseInfoImpl;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCodes;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class t5 extends w4 {
    private static final AtomicBoolean p = new AtomicBoolean();
    private final String g;
    private final MaxAdFormat h;
    private final JSONObject i;
    private final List j;
    private final com.applovin.impl.mediation.ads.a.a k;
    private final WeakReference l;
    private final String m;
    private long n;
    private final List o;

    public class b extends w4 {
        private final long g;
        private final int h;
        private final q2 i;
        private final List j;

        public class a extends z2 {
            public a(com.applovin.impl.mediation.ads.a.a aVar) {
                super(aVar);
            }

            public void onAdLoaded(MaxAd maxAd) {
                b.this.b("loaded ad");
                long jElapsedRealtime = SystemClock.elapsedRealtime() - b.this.g;
                com.applovin.impl.sdk.o unused = ((w4) b.this).c;
                if (com.applovin.impl.sdk.o.a()) {
                    ((w4) b.this).c.a(((w4) b.this).b, "Ad loaded in " + jElapsedRealtime + "ms for " + t5.this.h.getLabel() + " ad unit " + t5.this.g);
                }
                q2 q2Var = (q2) maxAd;
                b.this.a(q2Var, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, jElapsedRealtime, null);
                int i = b.this.h;
                while (true) {
                    i++;
                    if (i >= b.this.j.size()) {
                        t5.this.b(q2Var);
                        return;
                    } else {
                        b bVar = b.this;
                        bVar.a((q2) bVar.j.get(i), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1L, null);
                    }
                }
            }

            public void onAdLoadFailed(String str, MaxError maxError) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - b.this.g;
                com.applovin.impl.sdk.o unused = ((w4) b.this).c;
                if (com.applovin.impl.sdk.o.a()) {
                    ((w4) b.this).c.a(((w4) b.this).b, "Ad failed to load in " + jElapsedRealtime + " ms for " + t5.this.h.getLabel() + " ad unit " + t5.this.g + " with error: " + maxError);
                }
                b.this.b("failed to load ad: " + maxError.getCode());
                b bVar = b.this;
                bVar.a(bVar.i, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, jElapsedRealtime, maxError);
                if (b.this.h < b.this.j.size() - 1) {
                    b bVar2 = b.this;
                    ((w4) b.this).a.q0().a(new b(bVar2.h + 1, b.this.j), r5.b.c);
                } else {
                    t5.this.b(new MaxErrorImpl(MaxErrorCodes.MEDIATION_ADAPTER_LOAD_FAILED, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String str) {
        }

        private b(int i, List list) {
            super(((w4) t5.this).b, ((w4) t5.this).a, t5.this.g);
            this.g = SystemClock.elapsedRealtime();
            this.h = i;
            this.i = (q2) list.get(i);
            this.j = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Activity activityU0;
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Loading ad " + (this.h + 1) + " of " + this.j.size() + " from " + this.i.c() + " for " + t5.this.h.getLabel() + " ad unit " + t5.this.g);
            }
            b("started to load ad");
            Context context = (Context) t5.this.l.get();
            if (context instanceof Activity) {
                activityU0 = (Activity) context;
            } else {
                activityU0 = ((w4) this).a.u0();
            }
            ((w4) this).a.a0().b(this.i);
            ((w4) this).a.X().loadThirdPartyMediatedAd(t5.this.g, this.i, activityU0, new a(t5.this.k));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(q2 q2Var, MaxNetworkResponseInfo.AdLoadState adLoadState, long j, MaxError maxError) {
            t5.this.o.add(new MaxNetworkResponseInfoImpl(adLoadState, l3.a(q2Var.b()), q2Var.F(), q2Var.T(), j, q2Var.C(), maxError));
        }
    }

    public t5(String str, MaxAdFormat maxAdFormat, Map map, JSONObject jSONObject, Context context, com.applovin.impl.sdk.k kVar, com.applovin.impl.mediation.ads.a.a aVar) {
        super("TaskProcessMediationWaterfall", kVar, str);
        this.g = str;
        this.h = maxAdFormat;
        this.i = jSONObject;
        this.k = aVar;
        this.l = new WeakReference(context);
        this.m = JsonUtils.getString(jSONObject, "mcode", "");
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "ads", new JSONArray());
        this.j = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            this.j.add(q2.a(map, JsonUtils.getJSONObject(jSONArray, i, null), jSONObject, kVar));
        }
        this.o = new ArrayList(this.j.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        a7.a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", ((w4) this).a.u0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(q2 q2Var) {
        ((w4) this).a.a0().c(q2Var);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.n;
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.d(((w4) this).b, "Waterfall loaded in " + jElapsedRealtime + "ms from " + q2Var.c() + " for " + this.h.getLabel() + " ad unit " + this.g);
        }
        q2Var.a(new MaxAdWaterfallInfoImpl(q2Var, jElapsedRealtime, this.o, this.m));
        l2.f(this.k, q2Var);
    }

    @Override // java.lang.Runnable
    public void run() {
        MaxErrorImpl maxErrorImpl;
        this.n = SystemClock.elapsedRealtime();
        int i = 0;
        if (this.i.optBoolean("is_testing", false) && !((w4) this).a.s0().c() && p.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread(new qd(this));
        }
        if (this.j.size() > 0) {
            if (com.applovin.impl.sdk.o.a()) {
                ((w4) this).c.a(((w4) this).b, "Starting waterfall for " + this.h.getLabel() + " ad unit " + this.g + " with " + this.j.size() + " ad(s)...");
            }
            ((w4) this).a.q0().a(new b(i, this.j));
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.k(((w4) this).b, "No ads were returned from the server for " + this.h.getLabel() + " ad unit " + this.g);
        }
        a7.a(this.g, this.h, this.i, ((w4) this).a);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.i, "settings", new JSONObject());
        long j = JsonUtils.getLong(jSONObject, "alfdcs", 0L);
        if (l3.a(this.i, this.g, ((w4) this).a)) {
            maxErrorImpl = new MaxErrorImpl(-5603, "Ad Unit ID " + this.g + " is invalid or disabled.\nMake sure to use an Ad Unit ID from the MAX dashboard that is enabled and configured for the current application.\nFor more information, see https://developers.applovin.com/en/getting-started#step-2-create-an-ad-unit\nNote: New ad units cannot load ads until 30-60 minutes after they are created");
            if (a7.c(((w4) this).a) && ((Boolean) ((w4) this).a.a(l4.W5)).booleanValue()) {
                j = 0;
            }
        } else {
            maxErrorImpl = new MaxErrorImpl(MaxErrorCodes.NO_FILL, "MAX returned no eligible ads from any mediated networks for this app/device");
        }
        if (j > 0) {
            long millis = TimeUnit.SECONDS.toMillis(j);
            rd rdVar = new rd(this, maxErrorImpl);
            if (JsonUtils.getBoolean(jSONObject, "alfdcs_iba", Boolean.FALSE).booleanValue()) {
                c0.a(millis, ((w4) this).a, rdVar);
                return;
            } else {
                AppLovinSdkUtils.runOnUiThreadDelayed(rdVar, millis);
                return;
            }
        }
        b(maxErrorImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(MaxError maxError) {
        ArrayList arrayList = new ArrayList(this.o.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : this.o) {
            if (maxNetworkResponseInfo.getAdLoadState() == MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) {
                arrayList.add(maxNetworkResponseInfo);
            }
        }
        if (arrayList.size() > 0) {
            StringBuilder sb = new StringBuilder("======FAILED AD LOADS======");
            sb.append("\n");
            int i = 0;
            while (i < arrayList.size()) {
                MaxNetworkResponseInfo maxNetworkResponseInfo2 = (MaxNetworkResponseInfo) arrayList.get(i);
                i++;
                sb.append(i);
                sb.append(") ");
                sb.append(maxNetworkResponseInfo2.getMediatedNetwork().getName());
                sb.append("\n");
                sb.append("..code: ");
                sb.append(maxNetworkResponseInfo2.getError().getCode());
                sb.append("\n");
                sb.append("..message: ");
                sb.append(maxNetworkResponseInfo2.getError().getMessage());
                sb.append("\n");
            }
            ((MaxErrorImpl) maxError).setAdLoadFailureInfo(sb.toString());
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.n;
        if (com.applovin.impl.sdk.o.a()) {
            ((w4) this).c.d(((w4) this).b, "Waterfall failed in " + jElapsedRealtime + "ms for " + this.h.getLabel() + " ad unit " + this.g + " with error: " + maxError);
        }
        ((MaxErrorImpl) maxError).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.i, "waterfall_name", ""), JsonUtils.getString(this.i, "waterfall_test_name", ""), jElapsedRealtime, this.o, JsonUtils.optList(JsonUtils.getJSONArray(this.i, "mwf_info_urls", null), Collections.EMPTY_LIST), this.m));
        l2.a(this.k, this.g, maxError);
    }
}
