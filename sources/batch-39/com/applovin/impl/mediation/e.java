package com.applovin.impl.mediation;

import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.a7;
import com.applovin.impl.d5;
import com.applovin.impl.g3;
import com.applovin.impl.j5;
import com.applovin.impl.l2;
import com.applovin.impl.l4;
import com.applovin.impl.q2;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class e {
    private final com.applovin.impl.sdk.k a;
    private final Map b = new HashMap(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f47c = new Object();
    private final Map d = new HashMap(4);
    private final Object e = new Object();
    private final Map f = Collections.synchronizedMap(new HashMap(4));
    private final Map g = new HashMap();
    private final Object h = new Object();

    public class a implements d5.b {
        public final /* synthetic */ long a;
        public final /* synthetic */ Map b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48c;
        public final /* synthetic */ MaxAdFormat d;
        public final /* synthetic */ Map e;
        public final /* synthetic */ Map f;
        public final /* synthetic */ Context g;
        public final /* synthetic */ com.applovin.impl.mediation.ads.a.a h;

        public a(long j2, Map map, String str, MaxAdFormat maxAdFormat, Map map2, Map map3, Context context, com.applovin.impl.mediation.ads.a.a aVar) {
            this.a = j2;
            this.b = map;
            this.f48c = str;
            this.d = maxAdFormat;
            this.e = map2;
            this.f = map3;
            this.g = context;
            this.h = aVar;
        }

        public void a(JSONArray jSONArray) {
            this.b.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - this.a));
            this.b.put("calfc", Integer.valueOf(e.this.b(this.f48c)));
            j5 j5Var = new j5(this.f48c, this.d, this.e, this.f, this.b, jSONArray, this.g, e.this.a, this.h);
            if (((Boolean) e.this.a.a(g3.L7)).booleanValue()) {
                e.this.a.q0().a(j5Var, r5.b.c);
            } else {
                e.this.a.q0().a(j5Var);
            }
        }
    }

    public static class b implements com.applovin.impl.mediation.ads.a.a {
        private final com.applovin.impl.sdk.k a;
        private final WeakReference b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f49c;
        private final c d;
        private final MaxAdFormat e;
        private final Map f;
        private final Map g;
        private final Map h;
        private final int i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f50j;
        private long k;

        public /* synthetic */ b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j2, long j3, e eVar, com.applovin.impl.sdk.k kVar, Context context, a aVar) {
            this(map, map2, map3, cVar, maxAdFormat, j2, j3, eVar, kVar, context);
        }

        private void a(MaxAd maxAd) {
            Context contextO = (Context) this.b.get();
            if (contextO == null) {
                contextO = com.applovin.impl.sdk.k.o();
            }
            this.f50j = SystemClock.elapsedRealtime();
            this.k = System.currentTimeMillis();
            this.h.put("art", com.applovin.impl.h.c.b());
            this.f49c.a(maxAd.getAdUnitId(), maxAd.getFormat(), this.f, this.g, this.h, contextO, this);
        }

        public void onAdClicked(MaxAd maxAd) {
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        public void onAdDisplayed(MaxAd maxAd) {
        }

        public void onAdLoaded(MaxAd maxAd) {
            int sizeSafely;
            q2 q2Var = (q2) maxAd;
            q2Var.i(this.d.a);
            q2Var.a(SystemClock.elapsedRealtime() - this.f50j);
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) q2Var.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.a.X().processWaterfallInfoPostback(q2Var.getAdUnitId(), this.e, maxAdWaterfallInfoImpl, null, this.k, q2Var.getRequestLatencyMillis());
            }
            this.f49c.a(maxAd.getAdUnitId());
            this.d.f51c = 0;
            if (this.d.d == null) {
                this.f49c.a(q2Var);
                this.d.b.set(false);
                int iK = q2Var.K();
                synchronized (this.f49c.e) {
                    sizeSafely = CollectionUtils.getSizeSafely((Queue) this.f49c.d.get(maxAd.getAdUnitId()));
                }
                if (sizeSafely < iK) {
                    int i = sizeSafely + 1;
                    this.a.O();
                    if (com.applovin.impl.sdk.o.a()) {
                        this.a.O().a("MediationAdLoadManagerV2", "Preloading waterfall " + i + " of " + iK);
                    }
                    a(maxAd);
                    return;
                }
                return;
            }
            q2Var.A().c().a(this.d.d);
            this.d.d.onAdLoaded(q2Var);
            this.f49c.f.put(maxAd.getAdUnitId(), q2Var);
            if (q2Var.M().endsWith("load")) {
                this.d.d.onAdRevenuePaid(q2Var);
            }
            this.d.d = null;
            if ((!this.a.c(g3.B7).contains(maxAd.getAdUnitId()) && !this.a.a(g3.A7, maxAd.getFormat())) || this.a.s0().c() || this.a.s0().d()) {
                this.d.b.set(false);
                return;
            }
            int iK2 = q2Var.K();
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("MediationAdLoadManagerV2", "Preloading waterfall 1 of " + iK2);
            }
            a(maxAd);
        }

        public void onAdRequestStarted(String str) {
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        private b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j2, long j3, e eVar, com.applovin.impl.sdk.k kVar, Context context) {
            this.a = kVar;
            this.b = new WeakReference(context);
            this.f49c = eVar;
            this.d = cVar;
            this.e = maxAdFormat;
            this.g = map2;
            this.f = map;
            this.h = map3;
            this.f50j = j2;
            this.k = j3;
            if (CollectionUtils.getBoolean(map2, "disable_auto_retries")) {
                this.i = -1;
            } else if (maxAdFormat.isAdViewAd() && CollectionUtils.getBoolean(map2, "auto_refresh_stopped")) {
                this.i = Math.min(2, ((Integer) kVar.a(g3.E7)).intValue());
            } else {
                this.i = ((Integer) kVar.a(g3.E7)).intValue();
            }
        }

        public void onAdHidden(MaxAd maxAd) {
            throw new IllegalStateException("Wrong callback invoked for ad: " + maxAd);
        }

        public void onAdLoadFailed(String str, MaxError maxError) {
            this.f49c.d(str);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f50j;
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) maxError.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.a.X().processWaterfallInfoPostback(str, this.e, maxAdWaterfallInfoImpl, maxError, this.k, jElapsedRealtime);
            }
            boolean z = maxError.getCode() == -5603 && a7.c(this.a) && ((Boolean) this.a.a(l4.W5)).booleanValue();
            if (this.a.a(g3.F7, this.e) && this.d.f51c < this.i && !z) {
                c.e(this.d);
                int iPow = (int) Math.pow(2.0d, this.d.f51c);
                AppLovinSdkUtils.runOnUiThreadDelayed(new u(this, iPow, str), TimeUnit.SECONDS.toMillis(iPow));
                return;
            }
            this.d.f51c = 0;
            this.d.b.set(false);
            if (this.d.d != null) {
                MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxError;
                maxErrorImpl.setLoadTag(this.d.a);
                maxErrorImpl.setRequestLatencyMillis(jElapsedRealtime);
                l2.a(this.d.d, str, maxError);
                this.d.d = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(int i, String str) {
            this.g.put("retry_delay_sec", Integer.valueOf(i));
            this.g.put("retry_attempt", Integer.valueOf(this.d.f51c));
            Context contextO = (Context) this.b.get();
            if (contextO == null) {
                contextO = com.applovin.impl.sdk.k.o();
            }
            this.h.put("art", com.applovin.impl.h.e.b());
            this.h.put("era", Integer.valueOf(this.d.f51c));
            this.k = System.currentTimeMillis();
            this.f49c.a(str, this.e, this.f, this.g, this.h, contextO, this);
        }
    }

    public static class c {
        private final String a;
        private final AtomicBoolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f51c;
        private volatile com.applovin.impl.mediation.ads.a.a d;

        public /* synthetic */ c(String str, a aVar) {
            this(str);
        }

        private c(String str) {
            this.b = new AtomicBoolean();
            this.a = str;
        }

        public static /* synthetic */ int e(c cVar) {
            int i = cVar.f51c;
            cVar.f51c = i + 1;
            return i;
        }
    }

    private String b(String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (str2 != null) {
            str3 = "-" + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        return sb.toString();
    }

    private q2 f(String str) {
        synchronized (this.e) {
            Queue queue = (Queue) this.d.get(str);
            if (CollectionUtils.isEmpty(queue)) {
                return null;
            }
            return (q2) queue.poll();
        }
    }

    public Queue c(String str) {
        ArrayDeque arrayDeque = new ArrayDeque();
        q2 q2Var = (q2) this.f.get(str);
        if (q2Var != null) {
            arrayDeque.add(q2Var);
        }
        synchronized (this.f47c) {
            Queue queue = (Queue) this.d.get(str);
            if (queue != null) {
                arrayDeque.addAll(queue);
            }
        }
        return arrayDeque;
    }

    public void d(String str) {
        synchronized (this.h) {
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("MediationAdLoadManagerV2", "Incrementing ad load failures count for ad unit ID: " + str);
            }
            Integer num = (Integer) this.g.get(str);
            if (num == null) {
                num = 0;
            }
            this.g.put(str, Integer.valueOf(num.intValue() + 1));
        }
    }

    public boolean e(String str) {
        boolean z;
        synchronized (this.e) {
            z = !CollectionUtils.isEmpty((Queue) this.d.get(str));
        }
        return z;
    }

    public e(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
    }

    public int b(String str) {
        int iIntValue;
        synchronized (this.h) {
            Integer num = (Integer) this.g.get(str);
            iIntValue = num != null ? num.intValue() : 0;
        }
        return iIntValue;
    }

    public void a(String str, String str2, MaxAdFormat maxAdFormat, com.applovin.impl.h hVar, Map map, Map map2, Context context, com.applovin.impl.mediation.ads.a.a aVar) {
        q2 q2VarF = (this.a.s0().d() || a7.f(com.applovin.impl.sdk.k.o())) ? null : f(str);
        if (q2VarF != null) {
            q2VarF.i(str2);
            q2VarF.A().c().a(aVar);
            aVar.onAdLoaded(q2VarF);
            this.f.put(str, q2VarF);
            if (q2VarF.M().endsWith("load")) {
                aVar.onAdRevenuePaid(q2VarF);
            }
        }
        c cVarA = a(str, str2);
        if (!cVarA.b.compareAndSet(false, true)) {
            if (cVarA.d != null && cVarA.d != aVar) {
                com.applovin.impl.sdk.o.j("MediationAdLoadManagerV2", "Attempting to load ad for same ad unit id (" + str + ") while another ad load is already in progress!");
            }
            cVarA.d = aVar;
            return;
        }
        if (q2VarF == null) {
            cVarA.d = aVar;
        }
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        mapSynchronizedMap.put("art", hVar.b());
        if (StringUtils.isValidString(str2)) {
            mapSynchronizedMap.put("alt", str2);
        }
        a(str, maxAdFormat, map, map2, mapSynchronizedMap, context, new b(map, map2, mapSynchronizedMap, cVarA, maxAdFormat, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.a, context, null));
    }

    public void c(String str, String str2) {
        synchronized (this.f47c) {
            this.b.remove(b(str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, Context context, com.applovin.impl.mediation.ads.a.a aVar) {
        this.a.q0().a(new d5(str, maxAdFormat, map, context, this.a, new a(SystemClock.elapsedRealtime(), map3, str, maxAdFormat, map, map2, context, aVar)), r5.b.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(q2 q2Var) {
        synchronized (this.e) {
            Queue arrayDeque = (Queue) this.d.get(q2Var.getAdUnitId());
            if (arrayDeque == null) {
                arrayDeque = new ArrayDeque();
                this.d.put(q2Var.getAdUnitId(), arrayDeque);
            }
            arrayDeque.add(q2Var);
        }
    }

    private c a(String str, String str2) {
        c cVar;
        synchronized (this.f47c) {
            String strB = b(str, str2);
            cVar = (c) this.b.get(strB);
            if (cVar == null) {
                cVar = new c(str2, null);
                this.b.put(strB, cVar);
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        synchronized (this.h) {
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("MediationAdLoadManagerV2", "Clearing ad load failures count for ad unit ID: " + str);
            }
            this.g.remove(str);
        }
    }
}
