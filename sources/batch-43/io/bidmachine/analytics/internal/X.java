package io.bidmachine.analytics.internal;

import com.explorestack.protobuf.Struct;
import hi.i2;
import hi.m1;
import io.bidmachine.analytics.MonitorConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class X {
    public static final a g = new a(null);
    private final b a;
    private final V b;
    private final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final hi.i0 f188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m1 f189e;
    private final AtomicBoolean f = new AtomicBoolean(false);

    public static final class b {
        private final MonitorConfig a;
        private final String b;
        private final Struct c;

        public final Struct a() {
            return this.c;
        }

        public final MonitorConfig b() {
            return this.a;
        }

        public final String c() {
            return this.b;
        }

        public b(MonitorConfig monitorConfig, String str, Struct struct) {
            this.a = monitorConfig;
            this.b = str;
            this.c = struct;
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.MonitorTracker$forceSendAndDestroy$1$1", f = "MonitorTracker.kt", l = {44}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements vh.p<hi.i0, mh.c<? super ih.s>, Object> {
        public int a;
        public final /* synthetic */ List<Q> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<Q> list, mh.c<? super c> cVar) {
            super(2, cVar);
            this.c = list;
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return X.this.new c(this.c, cVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super ih.s> cVar) {
            return ((c) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                X x = X.this;
                List<Q> list = this.c;
                this.a = 1;
                if (x.a(list, this) == objF) {
                    return objF;
                }
            }
            return ih.s.a;
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.MonitorTracker$scheduleSend$1", f = "MonitorTracker.kt", l = {118, 120}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements vh.p<hi.i0, mh.c<? super ih.s>, Object> {
        public int a;

        public d(mh.c<? super d> cVar) {
            super(2, cVar);
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return X.this.new d(cVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super ih.s> cVar) {
            return ((d) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        kotlin.c.b(obj);
                        ((Result) obj).unbox-impl();
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                }
                return ih.s.a;
            }
            kotlin.c.b(obj);
            long interval = X.this.a.b().getInterval();
            this.a = 1;
            if (hi.o0.a(interval, this) == objF) {
                return objF;
            }
            X x = X.this;
            this.a = 2;
            if (x.a(0, this) == objF) {
                return objF;
            }
            return ih.s.a;
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.MonitorTracker", f = "MonitorTracker.kt", l = {102}, m = "sendRecords")
    public static final class e extends ContinuationImpl {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f191e;

        public e(mh.c<? super e> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.f191e |= Integer.MIN_VALUE;
            return X.this.a((List<Q>) null, this);
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.MonitorTracker$sendRecords$2$1$1", f = "MonitorTracker.kt", l = {94}, m = "invokeSuspend")
    public static final class f extends SuspendLambda implements vh.p<hi.i0, mh.c<? super Result<? extends P>>, Object> {
        public int a;
        public final /* synthetic */ List<Q> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<Q> list, mh.c<? super f> cVar) {
            super(2, cVar);
            this.c = list;
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return X.this.new f(this.c, cVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super Result<P>> cVar) {
            return ((f) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object objF = nh.a.f();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    kotlin.c.b(obj);
                    objA = ((Result) obj).unbox-impl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                P p = new P(X.this.a.b().getUrl(), X.this.a.b().getName(), X.this.a.a(), this.c, null, 16, null);
                this.a = 1;
                objA = p.a(this);
                if (objA == objF) {
                    return objF;
                }
            }
            X x = X.this;
            List<Q> list = this.c;
            if (Result.isSuccess-impl(objA)) {
                x.b.b(list);
            }
            X x2 = X.this;
            List<Q> list2 = this.c;
            if (Result.exceptionOrNull-impl(objA) != null) {
                x2.b.c(list2);
            }
            return Result.box-impl(objA);
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.MonitorTracker", f = "MonitorTracker.kt", l = {75}, m = "sendRecordsIfLimitReached-gIAlu-s")
    public static final class g extends ContinuationImpl {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f193e;

        public g(mh.c<? super g> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.f193e |= Integer.MIN_VALUE;
            Object objA = X.this.a(0, this);
            return objA == nh.a.f() ? objA : Result.box-impl(objA);
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.MonitorTracker$trackMonitorRecord$1", f = "MonitorTracker.kt", l = {55, 57}, m = "invokeSuspend")
    public static final class h extends SuspendLambda implements vh.p<hi.i0, mh.c<? super ih.s>, Object> {
        public int a;
        public final /* synthetic */ Q c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Q q, mh.c<? super h> cVar) {
            super(2, cVar);
            this.c = q;
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return X.this.new h(this.c, cVar);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super ih.s> cVar) {
            return ((h) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    ((Result) obj).unbox-impl();
                }
            } else {
                kotlin.c.b(obj);
                if (Result.isSuccess-impl(X.this.a(this.c))) {
                    X x = X.this;
                    int batchSize = x.a.b().getBatchSize();
                    this.a = 1;
                    if (x.a(batchSize, this) == objF) {
                        return objF;
                    }
                } else {
                    X x2 = X.this;
                    List listB = jh.r.b(this.c);
                    this.a = 2;
                    if (x2.a((List<Q>) listB, this) == objF) {
                        return objF;
                    }
                }
            }
            return ih.s.a;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public final String b() {
        return this.c;
    }

    public X(p0 p0Var, b bVar, V v) {
        this.a = bVar;
        this.b = v;
        this.c = bVar.b().getName();
        this.f188d = hi.j0.a(new kotlinx.coroutines.b("AnalyticsMonitor: " + bVar.b().getName()).plus(i2.b(null, 1, null)).plus(p0Var.c()));
    }

    public final void b(Q q) {
        if (this.f.get()) {
            return;
        }
        hi.j.d(this.f188d, null, null, new h(q, null), 3, null);
    }

    public final void a() {
        if (this.f.compareAndSet(false, true)) {
            Object objA = this.b.a(this.a.b().getName(), this.a.c());
            if (Result.isSuccess-impl(objA)) {
                hi.j.d(this.f188d, null, null, new c((List) objA, null), 3, null);
            }
        }
    }

    private final void a(boolean z) {
        m1 m1Var;
        if (this.f.get()) {
            return;
        }
        if (z || (m1Var = this.f189e) == null || !m1Var.isActive()) {
            m1 m1Var2 = this.f189e;
            if (m1Var2 != null) {
                m1.a.a(m1Var2, null, 1, null);
            }
            this.f189e = hi.j.d(this.f188d, null, null, new d(null), 3, null);
        }
    }

    public static /* synthetic */ void a(X x, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        x.a(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object a(List<Q> list, mh.c<? super ih.s> cVar) {
        e eVar;
        Object objA;
        X x;
        Object obj;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i = eVar.f191e;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.f191e = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(cVar);
            }
        } else {
            eVar = new e(cVar);
        }
        Object obj2 = eVar.c;
        Object objF = nh.a.f();
        int i2 = eVar.f191e;
        if (i2 == 0) {
            kotlin.c.b(obj2);
            objA = this.b.a(list);
            if (Result.isSuccess-impl(objA)) {
                List listK = jh.b0.K(list, this.a.b().getBatchSize());
                ArrayList arrayList = new ArrayList(jh.t.r(listK, 10));
                Iterator it = listK.iterator();
                while (it.hasNext()) {
                    arrayList.add(hi.j.b(this.f188d, null, null, new f((List) it.next(), null), 3, null));
                }
                eVar.a = this;
                eVar.b = objA;
                eVar.f191e = 1;
                if (hi.f.a(arrayList, eVar) == objF) {
                    return objF;
                }
                x = this;
                obj = objA;
            } else {
                x = this;
            }
            if (Result.exceptionOrNull-impl(objA) != null) {
                x.a(true);
            }
            return ih.s.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj = eVar.b;
        x = (X) eVar.a;
        kotlin.c.b(obj2);
        x.a(true);
        objA = obj;
        if (Result.exceptionOrNull-impl(objA) != null) {
            x.a(true);
        }
        return ih.s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object a(int i, mh.c<? super Result<? extends Result<? extends List<Q>>>> cVar) {
        g gVar;
        X x;
        Object obj;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i2 = gVar.f193e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.f193e = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(cVar);
            }
        } else {
            gVar = new g(cVar);
        }
        Object obj2 = gVar.c;
        Object objF = nh.a.f();
        int i3 = gVar.f193e;
        try {
            if (i3 == 0) {
                kotlin.c.b(obj2);
                Result.a aVar = Result.Companion;
                Object objA = this.b.a(this.a.b().getName(), this.a.c(), this.a.b().getBatchSize());
                if (Result.isSuccess-impl(objA)) {
                    List<Q> list = (List) objA;
                    if (!(!list.isEmpty()) || list.size() < i) {
                        a(this, false, 1, null);
                    } else {
                        gVar.a = this;
                        gVar.b = objA;
                        gVar.f193e = 1;
                        if (a(list, gVar) == objF) {
                            return objF;
                        }
                    }
                }
                x = this;
                obj = objA;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = gVar.b;
                x = (X) gVar.a;
                kotlin.c.b(obj2);
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                a(x, false, 1, null);
            }
            return Result.constructor-impl(Result.box-impl(obj));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(Q q) {
        try {
            Result.a aVar = Result.Companion;
            return this.b.a(q);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }
}
