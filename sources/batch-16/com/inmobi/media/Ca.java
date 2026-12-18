package com.inmobi.media;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class Ca {
    public final Context a;
    public final long b;
    public final int c;
    public boolean d;
    public final D6 e;
    public final Fb f;
    public final List g;
    public final ConcurrentHashMap h;
    public final AtomicBoolean i;
    public String j;
    public final AtomicInteger k;

    public final void a(B6 b6, String str, String str2) throws JSONException {
        wh.p.g(b6, "logLevel");
        wh.p.g(str, "tag");
        wh.p.g(str2, "message");
        if (this.i.get()) {
            return;
        }
        SimpleDateFormat simpleDateFormat = E6.a;
        wh.p.g(b6, "logLevel");
        wh.p.g(str, "tag");
        wh.p.g(str2, "message");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scope", b6.name());
        jSONObject.put("timestamp", E6.a.format(new Date()));
        jSONObject.put("tag", str);
        jSONObject.put("data", str2);
        ScheduledExecutorService scheduledExecutorService = M6.a;
        z6.i iVar = new z6.i(this, b6, jSONObject);
        wh.p.g(iVar, "runnable");
        M6.a.submit(iVar);
    }

    public final void b() {
        Objects.toString(this.i);
        if ((this.d || this.f.a()) && !this.i.getAndSet(true)) {
            ScheduledExecutorService scheduledExecutorService = M6.a;
            z6.j jVar = new z6.j(this);
            wh.p.g(jVar, "runnable");
            M6.a.submit(jVar);
        }
    }

    public Ca(Context context, double d, B6 b6, long j, int i, boolean z) {
        wh.p.g(context, "context");
        wh.p.g(b6, "logLevel");
        this.a = context;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = new D6(b6);
        this.f = new Fb(d);
        this.g = Collections.synchronizedList(new ArrayList());
        this.h = new ConcurrentHashMap();
        this.i = new AtomicBoolean(false);
        this.j = "";
        this.k = new AtomicInteger(0);
    }

    public final String c() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        synchronized (this.h) {
            for (Map.Entry entry : this.h.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            ih.s sVar = ih.s.a;
        }
        jSONObject.put("vitals", jSONObject2);
        jSONObject.put("log", d());
        String string = jSONObject.toString();
        wh.p.f(string, "toString(...)");
        return string;
    }

    public final JSONArray d() {
        JSONArray jSONArray = new JSONArray();
        List list = this.g;
        wh.p.f(list, "logData");
        synchronized (list) {
            List list2 = this.g;
            wh.p.f(list2, "logData");
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                jSONArray.put((JSONObject) it.next());
            }
            ih.s sVar = ih.s.a;
        }
        return jSONArray;
    }

    public static final void b(Ca ca) {
        wh.p.g(ca, "this$0");
        Objects.toString(ca.i);
        ScheduledExecutorService scheduledExecutorService = M6.a;
        if (Result.exceptionOrNull-impl(L6.a(new Ba(ca, true))) != null) {
            try {
                Result.constructor-impl(ih.s.a);
            } catch (Throwable th) {
                Result.a aVar = Result.Companion;
                Result.constructor-impl(kotlin.c.a(th));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004b */
    public static final void a(Ca ca, B6 b6, JSONObject jSONObject) {
        wh.p.g(ca, "this$0");
        wh.p.g(b6, "$logLevel");
        wh.p.g(jSONObject, "$data");
        try {
            D6 d6 = ca.e;
            d6.getClass();
            wh.p.g(b6, "eventLogLevel");
            int iOrdinal = d6.a.ordinal();
            boolean z = true;
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (b6 != B6.STATE) {
                            z = false;
                        }
                    } else if (b6 != B6.ERROR && b6 != B6.STATE) {
                        z = false;
                    }
                } else if (b6 != B6.DEBUG && b6 != B6.ERROR && b6 != B6.STATE) {
                    z = false;
                }
            }
            if (z) {
                ca.g.add(jSONObject);
            }
        } catch (Exception e) {
            ca.getClass();
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final void a() {
        Objects.toString(this.i);
        if ((this.d || this.f.a()) && !this.i.get()) {
            ScheduledExecutorService scheduledExecutorService = M6.a;
            z6.k kVar = new z6.k(this);
            wh.p.g(kVar, "runnable");
            M6.a.submit(kVar);
        }
    }

    public static final void a(Ca ca) {
        wh.p.g(ca, "this$0");
        ca.k.getAndIncrement();
        Objects.toString(ca.i);
        ScheduledExecutorService scheduledExecutorService = M6.a;
        if (Result.exceptionOrNull-impl(L6.a(new Ba(ca, false))) != null) {
            try {
                Result.constructor-impl(ih.s.a);
            } catch (Throwable th) {
                Result.a aVar = Result.Companion;
                Result.constructor-impl(kotlin.c.a(th));
            }
        }
    }
}
