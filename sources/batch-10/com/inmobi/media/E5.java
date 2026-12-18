package com.inmobi.media;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Result;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class E5 {
    public final long a;

    public final void a(String str, String str2, int i, long j) {
        wh.p.g(str, "message");
        wh.p.g(str2, "exitData");
        ScheduledExecutorService scheduledExecutorService = M6.a;
        z6.r rVar = new z6.r(this, j, str, i, str2);
        wh.p.g(rVar, "runnable");
        M6.a.submit(rVar);
    }

    public E5(long j) {
        this.a = j;
    }

    public static final void a(E5 e5, long j, String str, int i, String str2) {
        Object obj;
        Object obj2;
        E5 e6 = e5;
        wh.p.g(e6, "this$0");
        wh.p.g(str, "$message");
        wh.p.g(str2, "$exitData");
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = j5.a;
        ArrayList arrayList2 = new ArrayList();
        C5 c5 = new C5();
        ArrayList arrayList3 = new ArrayList();
        A6 a6D = Db.d();
        ArrayList arrayListA = R1.a(a6D, "hasLoggerFinished=0", null, null, null, null, Integer.valueOf(R1.a(a6D)), 30);
        B5 b5 = new B5(c5, arrayList3);
        wh.p.g(arrayListA, "<this>");
        wh.p.g(b5, "action");
        Iterator it = jh.b0.T(arrayListA).iterator();
        while (it.hasNext()) {
            b5.invoke(it.next());
        }
        h5 h5Var = new h5(arrayList2);
        wh.p.g(arrayList3, "<this>");
        wh.p.g(h5Var, "action");
        Iterator it2 = jh.b0.T(arrayList3).iterator();
        while (it2.hasNext()) {
            h5Var.invoke(it2.next());
        }
        arrayList.addAll(arrayList2);
        Iterator it3 = arrayList.iterator();
        wh.p.f(it3, "iterator(...)");
        while (it3.hasNext()) {
            Object next = it3.next();
            wh.p.f(next, "next(...)");
            H5 h5 = (H5) next;
            e5.getClass();
            long j2 = h5.a.c.b;
            if (j >= j2 && j - j2 <= e6.a) {
                String str3 = "Message - " + str + ", Reason - " + i + ", Timestamp - " + j + ", Data - " + str2;
                wh.p.g("IncompleteLogFinalizer", "tag");
                wh.p.g(str3, "message");
                try {
                    JSONArray jSONArray = h5.a.b;
                    B6 b6 = B6.c;
                    SimpleDateFormat simpleDateFormat = E6.a;
                    wh.p.g(b6, "logLevel");
                    wh.p.g("IncompleteLogFinalizer", "tag");
                    wh.p.g(str3, "message");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("scope", "ERROR");
                    jSONObject.put("timestamp", E6.a.format(new Date()));
                    jSONObject.put("tag", "IncompleteLogFinalizer");
                    jSONObject.put("data", str3);
                    jSONArray.put(jSONObject);
                } catch (Exception unused) {
                }
                String strValueOf = String.valueOf(i);
                wh.p.g("IncompleteLogFinalizer", "tag");
                wh.p.g("exitReason", "key");
                wh.p.g(strValueOf, "value");
                try {
                    h5.a.a.put("exitReason", strValueOf);
                } catch (Exception unused2) {
                }
                wh.p.g("IncompleteLogFinalizer", "tag");
                try {
                    Result.a aVar = Result.Companion;
                    JSONObject jSONObject2 = h5.a.a;
                    wh.p.g(jSONObject2, "<this>");
                    if (!wh.p.b(jSONObject2.toString(), "{}") && !y2.a(h5.a.b)) {
                        ScheduledExecutorService scheduledExecutorService = M6.a;
                        L6.a(new G5(h5));
                    }
                    obj = Result.constructor-impl(ih.s.a);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.Companion;
                    obj = Result.constructor-impl(kotlin.c.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    try {
                        d2 d2Var = new d2(th2);
                        w5 w5Var = w5.a;
                        wh.p.g(d2Var, "event");
                        w5.d.a(d2Var);
                        try {
                            ScheduledExecutorService scheduledExecutorService2 = M6.a;
                            obj2 = Result.constructor-impl(Result.box-impl(L6.a(new F5(h5))));
                        } catch (Throwable th3) {
                            Result.a aVar3 = Result.Companion;
                            obj2 = Result.constructor-impl(kotlin.c.a(th3));
                        }
                        Throwable th4 = Result.exceptionOrNull-impl(obj2);
                        if (th4 != null) {
                            try {
                                d2 d2Var2 = new d2(th4);
                                w5 w5Var2 = w5.a;
                                wh.p.g(d2Var2, "event");
                                w5.d.a(d2Var2);
                                obj2 = Result.constructor-impl(ih.s.a);
                            } catch (Throwable th5) {
                                Result.a aVar4 = Result.Companion;
                                obj2 = Result.constructor-impl(kotlin.c.a(th5));
                            }
                        }
                        Result.constructor-impl(Result.box-impl(obj2));
                    } catch (Throwable th6) {
                        Result.a aVar5 = Result.Companion;
                        Result.constructor-impl(kotlin.c.a(th6));
                    }
                }
            }
            e6 = e5;
        }
    }
}
