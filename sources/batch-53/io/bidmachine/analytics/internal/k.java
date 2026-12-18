package io.bidmachine.analytics.internal;

import android.content.Context;
import io.bidmachine.analytics.AnalyticsConfig;
import io.bidmachine.analytics.MonitorConfig;
import io.bidmachine.analytics.ReaderConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class k {
    public static final k a = new k();
    private static final AtomicBoolean b = new AtomicBoolean(false);
    private static Map<String, ? extends j<?>> c = kotlin.collections.a.h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l f168d = new l();

    public static final class a implements f {
        private final String a;
        private final String b;

        public void a(Map<String, ? extends Object> map) {
            m.a.a(new Q(null, this.a, this.b, 0L, map, null, 41, null));
        }

        public void a(q0 q0Var) {
            m.a.a(new Q(null, this.a, this.b, 0L, null, q0Var, 25, null));
        }

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public static final class b implements h {
        private final String a;

        public void a(List<h.a> list) {
            ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
            for (h.a aVar : list) {
                String str = this.a;
                String strA = aVar.a();
                if (strA == null) {
                    strA = "";
                }
                arrayList.add(new h0(null, str, 0L, strA, new h0.a(aVar.c().getTag(), aVar.c().getPath()), aVar.b(), false, 69, null));
            }
            m.a.a(this.a, arrayList);
        }

        public b(String str) {
            this.a = str;
        }
    }

    private k() {
    }

    private final void b(Context context, String str, Set<String> set) {
        Object obj;
        Context applicationContext = context.getApplicationContext();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            j<?> jVar = c.get((String) it.next());
            if (jVar != null) {
                try {
                    Result.a aVar = Result.Companion;
                    jVar.c(applicationContext);
                    obj = Result.constructor-impl(ih.s.a);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.Companion;
                    obj = Result.constructor-impl(kotlin.c.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    a.a(jVar, str, th2);
                }
            }
        }
    }

    public final void b(Context context) {
        if (b.compareAndSet(false, true) && !s0.a(context)) {
            c = a(context);
        }
    }

    public final void a(Context context, AnalyticsConfig analyticsConfig) {
        a(context, analyticsConfig.getSessionId(), c.keySet());
        HashSet hashSet = new HashSet();
        a(analyticsConfig.getSessionId(), (List<MonitorConfig>) analyticsConfig.getMonitorConfigList(), hashSet);
        a((List<ReaderConfig>) analyticsConfig.getReaderConfigList(), hashSet);
        b(context, analyticsConfig.getSessionId(), hashSet);
    }

    private final void a(String str, List<MonitorConfig> list, Set<String> set) {
        Object obj;
        ih.s sVar;
        Iterator<MonitorConfig> it = list.iterator();
        while (it.hasNext()) {
            String name = it.next().getName();
            try {
                Result.a aVar = Result.Companion;
                j<?> jVar = c.get(name);
                if (jVar != null) {
                    if (jVar instanceof g) {
                        ((g) jVar).a(new g.a(new a(name, str)));
                    }
                    sVar = ih.s.a;
                } else {
                    sVar = null;
                }
                obj = Result.constructor-impl(sVar);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th));
            }
            if (Result.isSuccess-impl(obj)) {
                set.add(name);
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                a.a(name, str, th2);
            }
        }
    }

    private final void a(List<ReaderConfig> list, Set<String> set) {
        Object obj;
        ih.s sVar;
        for (ReaderConfig readerConfig : list) {
            String name = readerConfig.getName();
            try {
                Result.a aVar = Result.Companion;
                j<?> jVar = c.get(name);
                if (jVar != null) {
                    if (jVar instanceof i) {
                        ((i) jVar).a(new i.a(readerConfig.getInterval(), readerConfig.getRules(), new b(name)));
                    }
                    sVar = ih.s.a;
                } else {
                    sVar = null;
                }
                obj = Result.constructor-impl(sVar);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                obj = Result.constructor-impl(kotlin.c.a(th));
            }
            if (Result.isSuccess-impl(obj)) {
                set.add(name);
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                a.a(name, th2);
            }
        }
    }

    public final Map<String, j<?>> a(Context context) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Result.a aVar = Result.Companion;
            O o = new O();
            o.a(context);
            linkedHashMap.put(o.a(), o);
            obj = Result.constructor-impl(ih.s.a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            a.a("mimp", "", th2);
        }
        try {
            A a2 = new A();
            a2.a(context);
            linkedHashMap.put(a2.a(), a2);
            obj2 = Result.constructor-impl(ih.s.a);
        } catch (Throwable th3) {
            Result.a aVar3 = Result.Companion;
            obj2 = Result.constructor-impl(kotlin.c.a(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            a.a("isimp", "", th4);
        }
        try {
            z zVar = new z(context.getFilesDir().getParentFile());
            zVar.a(context);
            linkedHashMap.put(zVar.a(), zVar);
            obj3 = Result.constructor-impl(ih.s.a);
        } catch (Throwable th5) {
            Result.a aVar4 = Result.Companion;
            obj3 = Result.constructor-impl(kotlin.c.a(th5));
        }
        Throwable th6 = Result.exceptionOrNull-impl(obj3);
        if (th6 != null) {
            a.a("aints", th6);
        }
        try {
            v vVar = new v();
            vVar.a(context);
            linkedHashMap.put(vVar.a(), vVar);
            obj4 = Result.constructor-impl(ih.s.a);
        } catch (Throwable th7) {
            Result.a aVar5 = Result.Companion;
            obj4 = Result.constructor-impl(kotlin.c.a(th7));
        }
        Throwable th8 = Result.exceptionOrNull-impl(obj4);
        if (th8 != null) {
            a.a("aexs", th8);
        }
        try {
            H h2 = new H(f168d.a(), null, 2, null);
            h2.a(context);
            linkedHashMap.put(h2.a(), h2);
            obj5 = Result.constructor-impl(ih.s.a);
        } catch (Throwable th9) {
            Result.a aVar6 = Result.Companion;
            obj5 = Result.constructor-impl(kotlin.c.a(th9));
        }
        Throwable th10 = Result.exceptionOrNull-impl(obj5);
        if (th10 != null) {
            a.a("alog", th10);
        }
        try {
            d0 d0Var = new d0(f168d.b(), null, 2, null);
            d0Var.a(context);
            linkedHashMap.put(d0Var.a(), d0Var);
            obj6 = Result.constructor-impl(ih.s.a);
        } catch (Throwable th11) {
            Result.a aVar7 = Result.Companion;
            obj6 = Result.constructor-impl(kotlin.c.a(th11));
        }
        Throwable th12 = Result.exceptionOrNull-impl(obj6);
        if (th12 != null) {
            a.a("apur", th12);
        }
        return linkedHashMap;
    }

    private final void a(Context context, String str, Set<String> set) {
        Object obj;
        Context applicationContext = context.getApplicationContext();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            j<?> jVar = c.get((String) it.next());
            if (jVar != null) {
                try {
                    Result.a aVar = Result.Companion;
                    jVar.b(applicationContext);
                    obj = Result.constructor-impl(ih.s.a);
                } catch (Throwable th) {
                    Result.a aVar2 = Result.Companion;
                    obj = Result.constructor-impl(kotlin.c.a(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    a.a(jVar, str, th2);
                }
            }
        }
    }

    public final Map<String, Map<String, Object>> a(e.a aVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends j<?>> entry : c.entrySet()) {
            String key = entry.getKey();
            j<?> value = entry.getValue();
            if (value instanceof e) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                e eVar = (e) value;
                e.b bVarB = eVar.b();
                if (bVarB != null) {
                    linkedHashMap2.put("imd", Integer.valueOf(bVarB.a()));
                    linkedHashMap2.put("wp", Float.valueOf(bVarB.b()));
                    linkedHashMap2.put("agency", bVarB.c());
                }
                e.b bVarA = eVar.a(aVar);
                if (bVarA != null) {
                    linkedHashMap2.put("imimd", Integer.valueOf(bVarA.a()));
                    linkedHashMap2.put("imwp", Float.valueOf(bVarA.b()));
                    linkedHashMap2.put("imagency", bVarA.c());
                }
                linkedHashMap.put(key, linkedHashMap2);
            }
        }
        return linkedHashMap;
    }

    public final l a() {
        return f168d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, Throwable th) {
        m.a.a(new Q(null, str, str2, 0L, null, new q0(str, q0.a.b, s0.a(th)), 25, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, Throwable th) {
        m.a.a(new h0(null, str, 0L, "", new h0.a("", ""), new q0(str, q0.a.e, s0.a(th)), false, 69, null));
    }

    private final void a(j<?> jVar, String str, Throwable th) {
        if (jVar instanceof g) {
            a(jVar.a(), str, th);
        } else if (jVar instanceof i) {
            a(jVar.a(), th);
        }
    }
}
