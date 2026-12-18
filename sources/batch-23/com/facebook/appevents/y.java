package com.facebook.appevents;

import android.content.Context;
import android.os.Bundle;
import com.facebook.GraphRequest;
import com.facebook.appevents.internal.AppEventsLoggerUtility;
import com.facebook.internal.j0;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SessionEventsState.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class y {
    public static final a f = new a(null);
    public static final String g = y.class.getSimpleName();
    public static final int h = 1000;
    public final com.facebook.internal.b a;
    public final String b;
    public List<AppEvent> c;
    public final List<AppEvent> d;
    public int e;

    /* JADX INFO: compiled from: SessionEventsState.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public final synchronized void a(AppEvent appEvent) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            wh.p.g(appEvent, "event");
            if (this.c.size() + this.d.size() >= h) {
                this.e++;
            } else {
                this.c.add(appEvent);
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final synchronized void b(boolean z) {
        if (g2.a.d(this)) {
            return;
        }
        try {
            if (z) {
                this.c.addAll(this.d);
            }
            this.d.clear();
            this.e = 0;
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }

    public final synchronized int c() {
        if (g2.a.d(this)) {
            return 0;
        }
        try {
            return this.c.size();
        } catch (Throwable th) {
            g2.a.b(th, this);
            return 0;
        }
    }

    public final synchronized List<AppEvent> d() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            List<AppEvent> list = this.c;
            this.c = new ArrayList();
            return list;
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public y(com.facebook.internal.b bVar, String str) {
        wh.p.g(bVar, "attributionIdentifiers");
        wh.p.g(str, "anonymousAppDeviceGUID");
        this.a = bVar;
        this.b = str;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    public final int e(GraphRequest graphRequest, Context context, boolean z, boolean z2) {
        if (g2.a.d(this)) {
            return 0;
        }
        try {
            wh.p.g(graphRequest, "request");
            wh.p.g(context, "applicationContext");
            synchronized (this) {
                int i = this.e;
                t1.a aVar = t1.a.a;
                t1.a.d(this.c);
                this.d.addAll(this.c);
                this.c.clear();
                JSONArray jSONArray = new JSONArray();
                for (AppEvent appEvent : this.d) {
                    if (appEvent.isChecksumValid()) {
                        if (z || !appEvent.isImplicit()) {
                            jSONArray.put(appEvent.getJsonObject());
                        }
                    } else {
                        j0 j0Var = j0.a;
                        j0.e0(g, wh.p.p("Event with invalid checksum: ", appEvent));
                    }
                }
                if (jSONArray.length() == 0) {
                    return 0;
                }
                ih.s sVar = ih.s.a;
                f(graphRequest, context, i, jSONArray, z2);
                return jSONArray.length();
            }
        } catch (Throwable th) {
            g2.a.b(th, this);
            return 0;
        }
    }

    public final void f(GraphRequest graphRequest, Context context, int i, JSONArray jSONArray, boolean z) {
        JSONObject jSONObject;
        try {
            if (g2.a.d(this)) {
                return;
            }
            try {
                AppEventsLoggerUtility appEventsLoggerUtility = AppEventsLoggerUtility.a;
                jSONObject = AppEventsLoggerUtility.a(AppEventsLoggerUtility.GraphAPIActivityType.CUSTOM_APP_EVENTS, this.a, this.b, z, context);
                if (this.e > 0) {
                    jSONObject.put("num_skipped_events", i);
                }
            } catch (JSONException unused) {
                jSONObject = new JSONObject();
            }
            graphRequest.E(jSONObject);
            Bundle bundleU = graphRequest.u();
            String string = jSONArray.toString();
            wh.p.f(string, "events.toString()");
            bundleU.putString("custom_events", string);
            graphRequest.H(string);
            graphRequest.G(bundleU);
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
