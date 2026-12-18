package io.bidmachine.analytics.internal;

import android.content.Context;
import hi.i2;
import io.bidmachine.analytics.AnalyticsConfig;
import io.bidmachine.analytics.MonitorConfig;
import io.bidmachine.analytics.ReaderConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class m {
    public static final m a = new m();
    private static final p0 b;
    private static final hi.i0 c;
    private static c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static V f66e;
    private static l0 f;
    private static Map<String, X> g;
    private static Map<String, n0> h;
    private static final List<Q> i;

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.AnalyticsTrackerManager$cleanupMonitorRecords$1", f = "AnalyticsTrackerManager.kt", l = {}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements vh.p<hi.i0, mh.c<? super ih.s>, Object> {
        public int a;
        public final /* synthetic */ V b;
        public final /* synthetic */ String c;
        public final /* synthetic */ List<String> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(V v, String str, List<String> list, mh.c<? super a> cVar) {
            super(2, cVar);
            this.b = v;
            this.c = str;
            this.d = list;
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return new a(this.b, this.c, this.d, cVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super ih.s> cVar) {
            return ((a) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a == 0) {
                kotlin.c.b(obj);
                this.b.a(this.c, this.d);
                return ih.s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.AnalyticsTrackerManager$cleanupReaderRecords$1", f = "AnalyticsTrackerManager.kt", l = {}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements vh.p<hi.i0, mh.c<? super ih.s>, Object> {
        public int a;
        public final /* synthetic */ l0 b;
        public final /* synthetic */ List<String> c;
        public final /* synthetic */ List<h0.a> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(l0 l0Var, List<String> list, List<h0.a> list2, mh.c<? super b> cVar) {
            super(2, cVar);
            this.b = l0Var;
            this.c = list;
            this.d = list2;
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return new b(this.b, this.c, this.d, cVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super ih.s> cVar) {
            return ((b) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            nh.a.f();
            if (this.a == 0) {
                kotlin.c.b(obj);
                this.b.a(this.c, this.d);
                return ih.s.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private m() {
    }

    private final synchronized c a(Context context) {
        c cVar;
        cVar = d;
        if (cVar == null) {
            cVar = new c(context);
            d = cVar;
        }
        return cVar;
    }

    private final synchronized l0 b(c cVar) {
        l0 l0Var;
        l0 l0Var2 = f;
        l0Var = l0Var2;
        if (l0Var2 == null) {
            m0 m0Var = new m0(cVar);
            m0Var.b();
            f = m0Var;
            l0Var = m0Var;
        }
        return l0Var;
    }

    static {
        p0 p0VarA = p0.g.a();
        b = p0VarA;
        c = hi.j0.a(i2.b(null, 1, null).plus(p0VarA.b()));
        g = kotlin.collections.a.h();
        h = kotlin.collections.a.h();
        i = Collections.synchronizedList(new ArrayList());
    }

    private final void a(V v, String str, List<String> list) {
        hi.h.d(c, b.c(), null, new a(v, str, list, null), 2, null);
    }

    private final void a(l0 l0Var, List<String> list, List<h0.a> list2) {
        hi.h.d(c, b.c(), null, new b(l0Var, list, list2, null), 2, null);
    }

    public final void a(Context context, AnalyticsConfig analyticsConfig) {
        synchronized (this) {
            m mVar = a;
            c cVarA = mVar.a(context);
            V vA = mVar.a(cVarA);
            l0 l0VarB = mVar.b(cVarA);
            mVar.a(g);
            g = mVar.a(analyticsConfig, vA);
            h = mVar.a(context, analyticsConfig, l0VarB);
            mVar.a(analyticsConfig.getSessionId());
            String sessionId = analyticsConfig.getSessionId();
            List monitorConfigList = analyticsConfig.getMonitorConfigList();
            ArrayList arrayList = new ArrayList(jh.t.r(monitorConfigList, 10));
            Iterator it = monitorConfigList.iterator();
            while (it.hasNext()) {
                arrayList.add(((MonitorConfig) it.next()).getName());
            }
            mVar.a(vA, sessionId, arrayList);
            m mVar2 = a;
            List readerConfigList = analyticsConfig.getReaderConfigList();
            ArrayList arrayList2 = new ArrayList(jh.t.r(readerConfigList, 10));
            Iterator it2 = readerConfigList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ReaderConfig) it2.next()).getName());
            }
            List readerConfigList2 = analyticsConfig.getReaderConfigList();
            ArrayList<List> arrayList3 = new ArrayList(jh.t.r(readerConfigList2, 10));
            Iterator it3 = readerConfigList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((ReaderConfig) it3.next()).getRules());
            }
            ArrayList arrayList4 = new ArrayList();
            for (List<ReaderConfig.Rule> list : arrayList3) {
                ArrayList arrayList5 = new ArrayList(jh.t.r(list, 10));
                for (ReaderConfig.Rule rule : list) {
                    arrayList5.add(new h0.a(rule.getTag(), rule.getPath()));
                }
                jh.x.w(arrayList4, arrayList5);
            }
            mVar2.a(l0VarB, arrayList2, arrayList4);
            ih.s sVar = ih.s.a;
        }
    }

    private final Map<String, X> a(AnalyticsConfig analyticsConfig, V v) {
        List monitorConfigList = analyticsConfig.getMonitorConfigList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : monitorConfigList) {
            if (((MonitorConfig) obj).isReportEnabled()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jh.t.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new X(p0.g.a(), new X.b((MonitorConfig) it.next(), analyticsConfig.getSessionId(), analyticsConfig.getExtras()), v));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ci.i.b(jh.k0.e(jh.t.r(arrayList2, 10)), 16));
        for (Object obj2 : arrayList2) {
            linkedHashMap.put(((X) obj2).b(), obj2);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0087 */
    private final Map<String, n0> a(Context context, AnalyticsConfig analyticsConfig, l0 l0Var) {
        g0.a uVar;
        n0 n0Var;
        List<ReaderConfig> readerConfigList = analyticsConfig.getReaderConfigList();
        ArrayList arrayList = new ArrayList();
        for (ReaderConfig readerConfig : readerConfigList) {
            String name = readerConfig.getName();
            int iHashCode = name.hashCode();
            if (iHashCode != 2990623) {
                if (iHashCode != 2997059) {
                    if (iHashCode != 3001100) {
                        if (iHashCode == 92819013 && name.equals("aints")) {
                            uVar = new y(context.getFilesDir().getParentFile());
                            n0Var = new n0(p0.g.a(), new n0.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getExtras(), uVar), l0Var);
                        } else {
                            n0Var = null;
                        }
                    } else if (name.equals("apur")) {
                        uVar = new c0(k.a.a().b());
                        n0Var = new n0(p0.g.a(), new n0.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getExtras(), uVar), l0Var);
                    } else {
                        n0Var = null;
                    }
                } else if (name.equals("alog")) {
                    uVar = new E(k.a.a().a());
                    n0Var = new n0(p0.g.a(), new n0.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getExtras(), uVar), l0Var);
                } else {
                    n0Var = null;
                }
            } else if (name.equals("aexs")) {
                uVar = new u();
                n0Var = new n0(p0.g.a(), new n0.a(readerConfig, analyticsConfig.getSessionId(), analyticsConfig.getExtras(), uVar), l0Var);
            } else {
                n0Var = null;
            }
            if (n0Var != null) {
                arrayList.add(n0Var);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ci.i.b(jh.k0.e(jh.t.r(arrayList, 10)), 16));
        for (Object obj : arrayList) {
            linkedHashMap.put(((n0) obj).a(), obj);
        }
        return linkedHashMap;
    }

    private final void a(Map<String, X> map) {
        Iterator<T> it = map.values().iterator();
        while (it.hasNext()) {
            ((X) it.next()).a();
        }
    }

    private final V a(c cVar) {
        V v = f66e;
        if (v != null) {
            return v;
        }
        W w = new W(cVar);
        w.b();
        f66e = w;
        return w;
    }

    public final void a(Q q) {
        if (wh.p.b(q.e(), "")) {
            i.add(q);
            return;
        }
        X x = g.get(q.d());
        if (x != null) {
            x.b(q);
        }
    }

    private final void a(String str) {
        List<Q> list = i;
        List listB0 = jh.b0.B0(list);
        list.clear();
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            a.a(Q.a((Q) it.next(), null, null, str, 0L, null, null, 59, null));
        }
    }

    public final void a(h0 h0Var) {
        a(h0Var.d(), jh.r.b(h0Var));
    }

    public final void a(String str, List<h0> list) {
        n0 n0Var = h.get(str);
        if (n0Var != null) {
            n0Var.b(str, list);
        }
    }
}
