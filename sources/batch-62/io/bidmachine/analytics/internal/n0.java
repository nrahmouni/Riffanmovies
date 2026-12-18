package io.bidmachine.analytics.internal;

import com.explorestack.protobuf.Struct;
import com.vungle.ads.internal.signals.SignalKey;
import hi.i2;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.media3.exoplayer.dash.manifest.BaseUrl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class n0 {
    private final a a;
    private final l0 b;
    private final String c;
    private final hi.i0 d;

    public static final class a {
        private final ReaderConfig a;
        private final String b;
        private final Struct c;
        private final g0.a d;

        public final g0.a a() {
            return this.d;
        }

        public final Struct b() {
            return this.c;
        }

        public final ReaderConfig c() {
            return this.a;
        }

        public a(ReaderConfig readerConfig, String str, Struct struct, g0.a aVar) {
            this.a = readerConfig;
            this.b = str;
            this.c = struct;
            this.d = aVar;
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.ReaderTracker", f = "ReaderTracker.kt", l = {53}, m = "sendRecords-gIAlu-s")
    public static final class b extends ContinuationImpl {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public b(mh.c<? super b> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= BaseUrl.PRIORITY_UNSET;
            Object objA = n0.this.a((String) null, this);
            return objA == nh.a.f() ? objA : Result.box-impl(objA);
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.ReaderTracker", f = "ReaderTracker.kt", l = {SignalKey.SESSION_ID}, m = "sendRecords")
    public static final class c extends ContinuationImpl {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public c(mh.c<? super c> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= BaseUrl.PRIORITY_UNSET;
            return n0.this.a((List<h0>) null, this);
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.ReaderTracker$sendRecords$4$1", f = "ReaderTracker.kt", l = {90}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements vh.p<hi.i0, mh.c<? super Result<? extends g0>>, Object> {
        public int a;
        public final /* synthetic */ List<h0> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List<h0> list, mh.c<? super d> cVar) {
            super(2, cVar);
            this.c = list;
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return n0.this.new d(this.c, cVar);
        }

        @Override // vh.p
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super Result<g0>> cVar) {
            return ((d) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object objF = nh.a.f();
            int i2 = this.a;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.c.b(obj);
                    objA = ((Result) obj).unbox-impl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                g0 g0Var = new g0(n0.this.a.c().getUrl(), n0.this.a.c().getName(), n0.this.a.b(), this.c, n0.this.a.a(), null, 32, null);
                this.a = 1;
                objA = g0Var.a(this);
                if (objA == objF) {
                    return objF;
                }
            }
            n0 n0Var = n0.this;
            List<h0> list = this.c;
            if (Result.isSuccess-impl(objA)) {
                l0 l0Var = n0Var.b;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((h0) obj2).b() != null) {
                        arrayList.add(obj2);
                    }
                }
                l0Var.b(arrayList);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    if (((h0) obj3).b() == null) {
                        arrayList2.add(obj3);
                    }
                }
                n0Var.b.c(arrayList2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    n0Var.a((h0) it.next());
                }
            }
            n0 n0Var2 = n0.this;
            List<h0> list2 = this.c;
            if (Result.exceptionOrNull-impl(objA) != null) {
                n0Var2.b.c(list2);
            }
            return Result.box-impl(objA);
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.tracker.ReaderTracker$trackReaderRecordList$1", f = "ReaderTracker.kt", l = {38, 40}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements vh.p<hi.i0, mh.c<? super ih.s>, Object> {
        public Object a;
        public int b;
        public final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ List<h0> f84e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, List<h0> list, mh.c<? super e> cVar) {
            super(2, cVar);
            this.d = str;
            this.f84e = list;
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            return n0.this.new e(this.d, this.f84e, cVar);
        }

        @Override // vh.p
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super ih.s> cVar) {
            return ((e) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        public final Object invokeSuspend(Object obj) {
            List arrayList;
            Object objF = nh.a.f();
            int i2 = this.b;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    arrayList = (List) this.a;
                    kotlin.c.b(obj);
                    ((Result) obj).unbox-impl();
                }
                return ih.s.a;
            }
            kotlin.c.b(obj);
            arrayList = new ArrayList();
            n0 n0Var = n0.this;
            String str = this.d;
            List<h0> list = this.f84e;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (((h0) obj2).b() != null) {
                    arrayList2.add(obj2);
                }
            }
            n0Var.a(str, arrayList2);
            List<h0> list2 = this.f84e;
            n0 n0Var2 = n0.this;
            for (h0 h0Var : list2) {
                if (Result.isFailure-impl(n0Var2.a(h0Var))) {
                    arrayList.add(h0Var);
                }
            }
            n0 n0Var3 = n0.this;
            String str2 = this.d;
            this.a = arrayList;
            this.b = 1;
            if (n0Var3.a(str2, this) == objF) {
                return objF;
            }
            if (!arrayList.isEmpty()) {
                n0 n0Var4 = n0.this;
                this.a = null;
                this.b = 2;
                if (n0Var4.a((List<h0>) arrayList, this) == objF) {
                    return objF;
                }
            }
            return ih.s.a;
        }
    }

    public final void b(String str, List<h0> list) {
        hi.h.d(this.d, null, null, new e(str, list, null), 3, null);
    }

    public n0(p0 p0Var, a aVar, l0 l0Var) {
        this.a = aVar;
        this.b = l0Var;
        this.c = aVar.c().getName();
        this.d = hi.j0.a(new kotlinx.coroutines.b("AnalyticsMonitor: " + aVar.c().getName()).plus(i2.b(null, 1, null)).plus(p0Var.c()));
    }

    public final String a() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(String str, List<h0> list) {
        try {
            Result.a aVar = Result.Companion;
            l0 l0Var = this.b;
            ArrayList arrayList = new ArrayList(jh.t.r(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((h0) it.next()).e());
            }
            return Result.constructor-impl(Result.box-impl(l0Var.a(str, arrayList)));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object a(List<h0> list, mh.c<? super ih.s> cVar) {
        c cVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i2 = cVar2.d;
            if ((i2 & BaseUrl.PRIORITY_UNSET) != 0) {
                cVar2.d = i2 - BaseUrl.PRIORITY_UNSET;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object obj = cVar2.b;
        Object objF = nh.a.f();
        int i4 = cVar2.d;
        if (i4 == 0) {
            kotlin.c.b(obj);
            Object objA = this.b.a(list);
            if (Result.isSuccess-impl(objA)) {
                hi.m0 m0VarB = hi.h.b(this.d, null, null, new d(list, null), 3, null);
                cVar2.a = objA;
                cVar2.d = 1;
                if (m0VarB.q(cVar2) == objF) {
                    return objF;
                }
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.c.b(obj);
        }
        return ih.s.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public final Object a(String str, mh.c<? super Result<? extends Result<? extends List<h0>>>> cVar) {
        b bVar;
        Object objA;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i2 = bVar.d;
            if ((i2 & BaseUrl.PRIORITY_UNSET) != 0) {
                bVar.d = i2 - BaseUrl.PRIORITY_UNSET;
            } else {
                bVar = new b(cVar);
            }
        } else {
            bVar = new b(cVar);
        }
        Object obj = bVar.b;
        Object objF = nh.a.f();
        int i4 = bVar.d;
        try {
            if (i4 == 0) {
                kotlin.c.b(obj);
                Result.a aVar = Result.Companion;
                objA = this.b.a(str);
                if (Result.isSuccess-impl(objA)) {
                    List<h0> list = (List) objA;
                    if (!list.isEmpty()) {
                        bVar.a = objA;
                        bVar.d = 1;
                        if (a(list, bVar) == objF) {
                            return objF;
                        }
                    }
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objA = bVar.a;
                kotlin.c.b(obj);
            }
            return Result.constructor-impl(Result.box-impl(objA));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object a(h0 h0Var) {
        try {
            Result.a aVar = Result.Companion;
            if (h0Var.b() == null) {
                Object objA = this.b.a(h0Var.d(), h0Var.e());
                if (Result.isFailure-impl(objA)) {
                    objA = null;
                }
                h0 h0Var2 = (h0) objA;
                if (h0Var2 != null) {
                    return this.b.a(h0.a(h0Var, h0Var2.c(), null, 0L, null, null, null, (this.a.c().getUniqueOnly() && wh.p.b(h0Var.a(), h0Var2.a())) ? false : true, 62, null));
                }
            }
            return this.b.b(h0Var);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            return Result.constructor-impl(kotlin.c.a(th));
        }
    }
}
