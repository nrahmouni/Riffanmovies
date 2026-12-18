package com.facebook.appevents;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import com.facebook.appevents.cloudbridge.AppEventsConversionsAPITransformerWebRequests;
import com.facebook.internal.FetchedAppSettingsManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: AppEventQueue.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class k {
    public static ScheduledFuture<?> f;
    public static final k a = new k();
    public static final String b = k.class.getName();
    public static final int c = 100;
    public static volatile c d = new c();
    public static final ScheduledExecutorService e = Executors.newSingleThreadScheduledExecutor();
    public static final Runnable g = new Runnable() { // from class: com.facebook.appevents.f
        @Override // java.lang.Runnable
        public final void run() {
            k.o();
        }
    };

    public static final void g(final AccessTokenAppIdPair accessTokenAppIdPair, final AppEvent appEvent) {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            wh.p.g(accessTokenAppIdPair, "accessTokenAppId");
            wh.p.g(appEvent, "appEvent");
            e.execute(new Runnable() { // from class: com.facebook.appevents.e
                @Override // java.lang.Runnable
                public final void run() {
                    k.h(accessTokenAppIdPair, appEvent);
                }
            });
        } catch (Throwable th) {
            g2.a.b(th, k.class);
        }
    }

    public static final void h(AccessTokenAppIdPair accessTokenAppIdPair, AppEvent appEvent) {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            wh.p.g(accessTokenAppIdPair, "$accessTokenAppId");
            wh.p.g(appEvent, "$appEvent");
            d.a(accessTokenAppIdPair, appEvent);
            if (AppEventsLogger.b.d() != AppEventsLogger.FlushBehavior.EXPLICIT_ONLY && d.d() > c) {
                n(FlushReason.EVENT_THRESHOLD);
            } else if (f == null) {
                f = e.schedule(g, 15L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            g2.a.b(th, k.class);
        }
    }

    public static final GraphRequest i(final AccessTokenAppIdPair accessTokenAppIdPair, final y yVar, boolean z, final w wVar) {
        if (g2.a.d(k.class)) {
            return null;
        }
        try {
            wh.p.g(accessTokenAppIdPair, "accessTokenAppId");
            wh.p.g(yVar, "appEvents");
            wh.p.g(wVar, "flushState");
            String applicationId = accessTokenAppIdPair.getApplicationId();
            com.facebook.internal.q qVarN = FetchedAppSettingsManager.n(applicationId, false);
            GraphRequest.c cVar = GraphRequest.n;
            wh.v vVar = wh.v.a;
            String str = String.format("%s/activities", Arrays.copyOf(new Object[]{applicationId}, 1));
            wh.p.f(str, "java.lang.String.format(format, *args)");
            final GraphRequest graphRequestA = cVar.A(null, str, null, null);
            graphRequestA.D(true);
            Bundle bundleU = graphRequestA.u();
            if (bundleU == null) {
                bundleU = new Bundle();
            }
            bundleU.putString("access_token", accessTokenAppIdPair.getAccessTokenString());
            String strD = x.b.d();
            if (strD != null) {
                bundleU.putString("device_token", strD);
            }
            String strK = o.c.k();
            if (strK != null) {
                bundleU.putString("install_referrer", strK);
            }
            graphRequestA.G(bundleU);
            int iE = yVar.e(graphRequestA, o1.t.l(), qVarN != null ? qVarN.l() : false, z);
            if (iE == 0) {
                return null;
            }
            wVar.c(wVar.a() + iE);
            graphRequestA.C(new GraphRequest.b() { // from class: com.facebook.appevents.g
                @Override // com.facebook.GraphRequest.b
                public final void a(o1.z zVar) {
                    k.j(accessTokenAppIdPair, graphRequestA, yVar, wVar, zVar);
                }
            });
            return graphRequestA;
        } catch (Throwable th) {
            g2.a.b(th, k.class);
            return null;
        }
    }

    public static final void j(AccessTokenAppIdPair accessTokenAppIdPair, GraphRequest graphRequest, y yVar, w wVar, o1.z zVar) {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            wh.p.g(accessTokenAppIdPair, "$accessTokenAppId");
            wh.p.g(graphRequest, "$postRequest");
            wh.p.g(yVar, "$appEvents");
            wh.p.g(wVar, "$flushState");
            wh.p.g(zVar, "response");
            q(accessTokenAppIdPair, graphRequest, zVar, yVar, wVar);
        } catch (Throwable th) {
            g2.a.b(th, k.class);
        }
    }

    public static final List<GraphRequest> k(c cVar, w wVar) {
        if (g2.a.d(k.class)) {
            return null;
        }
        try {
            wh.p.g(cVar, "appEventCollection");
            wh.p.g(wVar, "flushResults");
            boolean z = o1.t.z(o1.t.l());
            ArrayList arrayList = new ArrayList();
            for (AccessTokenAppIdPair accessTokenAppIdPair : cVar.f()) {
                y yVarC = cVar.c(accessTokenAppIdPair);
                if (yVarC == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                GraphRequest graphRequestI = i(accessTokenAppIdPair, yVarC, z, wVar);
                if (graphRequestI != null) {
                    arrayList.add(graphRequestI);
                    if (q1.b.a.f()) {
                        AppEventsConversionsAPITransformerWebRequests.l(graphRequestI);
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            g2.a.b(th, k.class);
            return null;
        }
    }

    public static final void l(final FlushReason flushReason) {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            wh.p.g(flushReason, "reason");
            e.execute(new Runnable() { // from class: com.facebook.appevents.h
                @Override // java.lang.Runnable
                public final void run() {
                    k.m(flushReason);
                }
            });
        } catch (Throwable th) {
            g2.a.b(th, k.class);
        }
    }

    public static final void m(FlushReason flushReason) {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            wh.p.g(flushReason, "$reason");
            n(flushReason);
        } catch (Throwable th) {
            g2.a.b(th, k.class);
        }
    }

    public static final void n(FlushReason flushReason) {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            wh.p.g(flushReason, "reason");
            d.b(d.a());
            try {
                w wVarU = u(flushReason, d);
                if (wVarU != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", wVarU.a());
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", wVarU.b());
                    LocalBroadcastManager.getInstance(o1.t.l()).sendBroadcast(intent);
                }
            } catch (Exception e2) {
                Log.w(b, "Caught unexpected exception while flushing app events: ", e2);
            }
        } catch (Throwable th) {
            g2.a.b(th, k.class);
        }
    }

    public static final void o() {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            f = null;
            if (AppEventsLogger.b.d() != AppEventsLogger.FlushBehavior.EXPLICIT_ONLY) {
                n(FlushReason.TIMER);
            }
        } catch (Throwable th) {
            g2.a.b(th, k.class);
        }
    }

    public static final Set<AccessTokenAppIdPair> p() {
        if (g2.a.d(k.class)) {
            return null;
        }
        try {
            return d.f();
        } catch (Throwable th) {
            g2.a.b(th, k.class);
            return null;
        }
    }

    public static final void q(final AccessTokenAppIdPair accessTokenAppIdPair, GraphRequest graphRequest, o1.z zVar, final y yVar, w wVar) {
        String string;
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            wh.p.g(accessTokenAppIdPair, "accessTokenAppId");
            wh.p.g(graphRequest, "request");
            wh.p.g(zVar, "response");
            wh.p.g(yVar, "appEvents");
            wh.p.g(wVar, "flushState");
            FacebookRequestError facebookRequestErrorB = zVar.b();
            String str = "Success";
            FlushResult flushResult = FlushResult.SUCCESS;
            boolean z = true;
            if (facebookRequestErrorB != null) {
                if (facebookRequestErrorB.b() == -1) {
                    str = "Failed: No Connectivity";
                    flushResult = FlushResult.NO_CONNECTIVITY;
                } else {
                    wh.v vVar = wh.v.a;
                    str = String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{zVar.toString(), facebookRequestErrorB.toString()}, 2));
                    wh.p.f(str, "java.lang.String.format(format, *args)");
                    flushResult = FlushResult.SERVER_ERROR;
                }
            }
            o1.t tVar = o1.t.a;
            if (o1.t.H(LoggingBehavior.APP_EVENTS)) {
                try {
                    string = new JSONArray((String) graphRequest.w()).toString(2);
                    wh.p.f(string, "{\n            val jsonArray = JSONArray(eventsJsonString)\n            jsonArray.toString(2)\n          }");
                } catch (JSONException unused) {
                    string = "<Can't encode events for debug logging>";
                }
                com.facebook.internal.a0.a aVar = com.facebook.internal.a0.e;
                LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                String str2 = b;
                wh.p.f(str2, "TAG");
                aVar.c(loggingBehavior, str2, "Flush completed\nParams: %s\n  Result: %s\n  Events JSON: %s", new Object[]{String.valueOf(graphRequest.q()), str, string});
            }
            if (facebookRequestErrorB == null) {
                z = false;
            }
            yVar.b(z);
            FlushResult flushResult2 = FlushResult.NO_CONNECTIVITY;
            if (flushResult == flushResult2) {
                o1.t.t().execute(new Runnable() { // from class: com.facebook.appevents.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        k.r(accessTokenAppIdPair, yVar);
                    }
                });
            }
            if (flushResult == FlushResult.SUCCESS || wVar.b() == flushResult2) {
                return;
            }
            wVar.setResult(flushResult);
        } catch (Throwable th) {
            g2.a.b(th, k.class);
        }
    }

    public static final void r(AccessTokenAppIdPair accessTokenAppIdPair, y yVar) {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            wh.p.g(accessTokenAppIdPair, "$accessTokenAppId");
            wh.p.g(yVar, "$appEvents");
            l.a(accessTokenAppIdPair, yVar);
        } catch (Throwable th) {
            g2.a.b(th, k.class);
        }
    }

    public static final void s() {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            e.execute(new Runnable() { // from class: com.facebook.appevents.i
                @Override // java.lang.Runnable
                public final void run() {
                    k.t();
                }
            });
        } catch (Throwable th) {
            g2.a.b(th, k.class);
        }
    }

    public static final void t() {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            l lVar = l.a;
            l.b(d);
            d = new c();
        } catch (Throwable th) {
            g2.a.b(th, k.class);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public static final w u(FlushReason flushReason, c cVar) {
        if (g2.a.d(k.class)) {
            return null;
        }
        try {
            wh.p.g(flushReason, "reason");
            wh.p.g(cVar, "appEventCollection");
            w wVar = new w();
            List<GraphRequest> listK = k(cVar, wVar);
            if (!(!listK.isEmpty())) {
                return null;
            }
            com.facebook.internal.a0.a aVar = com.facebook.internal.a0.e;
            LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
            String str = b;
            wh.p.f(str, "TAG");
            aVar.c(loggingBehavior, str, "Flushing %d events due to %s.", new Object[]{Integer.valueOf(wVar.a()), flushReason.toString()});
            Iterator<GraphRequest> it = listK.iterator();
            while (it.hasNext()) {
                it.next().k();
            }
            return wVar;
        } catch (Throwable th) {
            g2.a.b(th, k.class);
            return null;
        }
    }
}
