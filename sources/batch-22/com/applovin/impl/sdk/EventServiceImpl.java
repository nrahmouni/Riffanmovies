package com.applovin.impl.sdk;

import android.content.Intent;
import android.text.TextUtils;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.i4;
import com.applovin.impl.l4;
import com.applovin.impl.n1;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.AppLovinEventService;
import com.applovin.sdk.AppLovinSdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class EventServiceImpl implements AppLovinEventService {
    public static final List<String> ALLOW_PRE_INIT_EVENT_TYPES = Arrays.asList("landing", "paused", "resumed", "cf_start", "tos_ok", "gdpr_ok");
    private final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f92b = new AtomicBoolean();

    private void a(String str, Map map) {
        boolean zContains = ALLOW_PRE_INIT_EVENT_TYPES.contains(str);
        this.a.q0().a(new f6(this.a, zContains, "submitTrackEventPostback", new z(this, str, map, zContains)), r5.b.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str, Map map, Map map2) {
        Map map3 = CollectionUtils.map("AppLovin-Event", str);
        map3.put("AppLovin-SDK-Name", "AppLovin-MAX");
        com.applovin.impl.sdk.network.d.b bVarD = com.applovin.impl.sdk.network.d.b().d(b()).a(a()).a(map3).c(a(str, map, map2)).a(((Boolean) this.a.a(l4.L4)).booleanValue()).a(i4.a.a(((Integer) this.a.a(l4.W4)).intValue())).d(false);
        if (this.a.s0().c()) {
            bVarD.b(CollectionUtils.map("axon_test_code", "1"));
        }
        this.a.e0().e(bVarD.a());
    }

    private void c(String str, Map map, Map map2) {
        if (map.containsKey("items")) {
            Object obj = map.get("items");
            if (!(obj instanceof List)) {
                a("Invalid 'items' value: expected a list.");
                return;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof Map)) {
                    a("Invalid element in 'items': expected a map.");
                    return;
                }
            }
        }
        this.a.q0().a(new f6(this.a, false, "track_event:" + str, new y(this, str, map, map2)), r5.b.e);
    }

    public String toString() {
        return "EventService{}";
    }

    public void trackEvent(String str) {
        trackEvent(str, new HashMap());
    }

    private String d() {
        return ((String) this.a.a(l4.t0)) + "4.0/pix";
    }

    public void maybeTrackAppOpenEvent() {
        if (this.f92b.compareAndSet(false, true)) {
            this.a.G().trackEvent("landing");
        }
    }

    public void trackEvent(String str, Map<String, ?> map) {
        trackEvent(str, map, new HashMap());
    }

    public void trackEventSynchronously(String str) {
        this.a.O();
        if (o.a()) {
            this.a.O().a("AppLovinEventService", "Tracking event: \"" + str + "\" synchronously");
        }
        n1 n1Var = new n1(str, new HashMap());
        boolean zContains = this.a.c(l4.A0).contains(n1Var.c());
        Map mapA = a(n1Var, true, zContains);
        HashMap map = new HashMap(n1Var.d());
        if (((Boolean) this.a.a(l4.e5)).booleanValue() || ((Boolean) this.a.a(l4.Z4)).booleanValue()) {
            map.putAll(mapA);
            mapA = null;
        }
        this.a.e0().e(com.applovin.impl.sdk.network.d.b().d(d()).a(c()).b(mapA).c(map).a(a(n1Var, zContains)).c(((Boolean) this.a.a(l4.o5)).booleanValue()).a(((Boolean) this.a.a(l4.L4)).booleanValue()).a());
    }

    public EventServiceImpl(k kVar) {
        this.a = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Map map, boolean z) {
        n1 n1Var = new n1(str, map);
        boolean zContains = this.a.c(l4.A0).contains(n1Var.c());
        Map mapA = a(n1Var, false, zContains);
        HashMap map2 = new HashMap(n1Var.d());
        if (((Boolean) this.a.a(l4.e5)).booleanValue() || ((Boolean) this.a.a(l4.Z4)).booleanValue()) {
            map2.putAll(mapA);
            mapA = null;
        }
        this.a.e0().e(com.applovin.impl.sdk.network.d.b().d(d()).a(c()).a(a(n1Var, zContains)).b(mapA).c(map2).c(((Boolean) this.a.a(l4.o5)).booleanValue()).a(((Boolean) this.a.a(l4.L4)).booleanValue()).d(z).a(i4.a.a(((Integer) this.a.a(l4.V4)).intValue())).a());
    }

    public void trackCheckout(String str, Map<String, String> map) {
        Map<String, ?> map2 = CollectionUtils.map(map);
        map2.put("transaction_id", str);
        trackEvent("checkout", map2);
    }

    public void trackEvent(String str, Map<String, ?> map, Map<String, Object> map2) {
        if (TextUtils.isEmpty(str)) {
            a("Unable to track empty event");
        } else if (this.a.c(l4.B0).contains(str)) {
            c(str, map, map2);
        } else {
            a(str, map);
        }
    }

    public void trackInAppPurchase(Intent intent, Map<String, String> map) {
        Map<String, ?> map2 = CollectionUtils.map(map);
        try {
            map2.put("receipt_data", intent.getStringExtra("INAPP_PURCHASE_DATA"));
            map2.put("receipt_data_signature", intent.getStringExtra("INAPP_DATA_SIGNATURE"));
        } catch (Throwable th) {
            o.c("AppLovinEventService", "Unable to track in app purchase - invalid purchase intent", th);
            this.a.E().a("AppLovinEventService", "trackIAP", th);
        }
        trackEvent("iap", map2);
    }

    private String c() {
        return ((String) this.a.a(l4.u0)) + "4.0/pix";
    }

    private String b() {
        return ((String) this.a.a(l4.v0)) + "v1/app";
    }

    private void a(String str) {
        o.h("AppLovinEventService", str);
        if (a7.c(this.a)) {
            throw new IllegalArgumentException(str);
        }
    }

    private Map a(n1 n1Var, boolean z, boolean z2) {
        Map mapA = this.a.B().a(null, z, false);
        mapA.put("event_id", n1Var.b());
        mapA.put("ts", Long.toString(n1Var.a()));
        if (z2) {
            mapA.put("event", n1Var.c());
        } else {
            mapA.put("event", "postinstall");
            mapA.put("sub_event", n1Var.c());
        }
        return a7.a(mapA);
    }

    private Map a(n1 n1Var, boolean z) {
        HashMap map = new HashMap();
        if (z) {
            map.put("AppLovin-Event", n1Var.c());
        } else {
            map.put("AppLovin-Event", "postinstall");
            map.put("AppLovin-Sub-Event", n1Var.c());
        }
        return map;
    }

    private Map a(String str, Map map, Map map2) {
        HashMap map3 = new HashMap();
        n1 n1Var = new n1(str, map);
        map3.put("id", n1Var.b());
        map3.put("name", n1Var.c());
        map3.put("data", n1Var.d());
        map3.put("timestamp", com.applovin.impl.d1.a(n1Var.a()));
        Map mapD = this.a.B().D();
        map3.put("app_info", mapD);
        map3.put("device_info", this.a.B().n());
        CollectionUtils.putObjectToStringIfValid("dedupe_id", map2.get("dedupe_id"), map3);
        HashMap map4 = new HashMap();
        map4.put("connectEventKey", this.a.r());
        CollectionUtils.putStringIfValid("eventId", this.a.F(), map4);
        map4.put("version", AppLovinSdk.VERSION);
        map4.put("sdk_key", this.a.i0());
        map4.put("platform", this.a.B().x());
        if (((Boolean) this.a.a(l4.z3)).booleanValue()) {
            CollectionUtils.putStringIfValid("art", this.a.s(), map4);
        }
        HashMap map5 = new HashMap();
        map5.put("firstVisitTs", mapD.get("ia_v2"));
        map5.put("lastVisitTs", mapD.get("last_launch_ms"));
        map5.put("visitCount", mapD.get("app_launch_count"));
        map5.put("currentVisitStartTs", mapD.get("alts_ms"));
        map4.put("visitInfo", map5);
        map3.put("axon", map4);
        return map3;
    }

    private String a() {
        return ((String) this.a.a(l4.w0)) + "v1/app";
    }
}
