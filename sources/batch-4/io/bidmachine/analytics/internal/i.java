package io.bidmachine.analytics.internal;

import android.content.Context;
import hi.i2;
import hi.m1;
import io.bidmachine.analytics.ReaderConfig;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class i extends j<a> {
    private final ih.h d = kotlin.b.b(d.a);
    private m1 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f25f;

    public static final class a {
        private final long a;
        private final List<ReaderConfig.Rule> b;
        private final h c;

        public final h a() {
            return this.c;
        }

        public final long b() {
            return this.a;
        }

        public final List<ReaderConfig.Rule> c() {
            return this.b;
        }

        public a(long j, List<ReaderConfig.Rule> list, h hVar) {
            this.a = j;
            this.b = list;
            this.c = hVar;
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.service.reader.AnalyticsReaderService$onEnable$1", f = "AnalyticsReaderService.kt", l = {38, 41}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements vh.p<hi.i0, mh.c<? super ih.s>, Object> {
        public Object a;
        public Object b;
        public Object c;
        public int d;
        private /* synthetic */ Object e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ a f26f;
        public final /* synthetic */ i g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, i iVar, mh.c<? super b> cVar) {
            super(2, cVar);
            this.f26f = aVar;
            this.g = iVar;
        }

        public final mh.c<ih.s> create(Object obj, mh.c<?> cVar) {
            b bVar = new b(this.f26f, this.g, cVar);
            bVar.e = obj;
            return bVar;
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final Object invoke(hi.i0 i0Var, mh.c<? super ih.s> cVar) {
            return ((b) create(i0Var, cVar)).invokeSuspend(ih.s.a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0066 */
        /* JADX WARN: Code duplicated, block: B:19:0x007c */
        /* JADX WARN: Code duplicated, block: B:20:0x007d */
        /* JADX WARN: Code duplicated, block: B:23:0x008a */
        /* JADX WARN: Code duplicated, block: B:26:0x008f */
        /* JADX WARN: Code duplicated, block: B:27:0x0092 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ba -> B:12:0x0046). Please report as a decompilation issue!!! */
        /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
            ny4cht.kjvsq2: Regions stack size limit reached
            	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
            	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = nh.a.f()
                int r1 = r11.d
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L3d
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r11.e
                hi.i0 r1 = (hi.i0) r1
                kotlin.c.b(r12)
                goto L45
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1f:
                java.lang.Object r1 = r11.c
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r5 = r11.b
                java.util.Collection r5 = (java.util.Collection) r5
                java.lang.Object r6 = r11.a
                io.bidmachine.analytics.internal.i r6 = (io.bidmachine.analytics.internal.i) r6
                java.lang.Object r7 = r11.e
                hi.i0 r7 = (hi.i0) r7
                kotlin.c.b(r12)
                kotlin.Result r12 = (kotlin.Result) r12
                java.lang.Object r12 = r12.unbox-impl()
                r8 = r5
                r5 = r1
                r1 = r0
                r0 = r11
                goto L84
            L3d:
                kotlin.c.b(r12)
                java.lang.Object r12 = r11.e
                r1 = r12
                hi.i0 r1 = (hi.i0) r1
            L45:
                r12 = r11
            L46:
                boolean r5 = hi.j0.g(r1)
                if (r5 == 0) goto Lbc
                io.bidmachine.analytics.internal.i$a r5 = r12.f26f
                java.util.List r5 = r5.c()
                io.bidmachine.analytics.internal.i r6 = r12.g
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
                java.util.Iterator r5 = r5.iterator()
                r10 = r5
                r5 = r1
                r1 = r10
            L60:
                boolean r8 = r1.hasNext()
                if (r8 == 0) goto L98
                java.lang.Object r8 = r1.next()
                io.bidmachine.analytics.ReaderConfig$Rule r8 = (io.bidmachine.analytics.ReaderConfig.Rule) r8
                r12.e = r5
                r12.a = r6
                r12.b = r7
                r12.c = r1
                r12.d = r3
                java.lang.Object r8 = io.bidmachine.analytics.internal.i.a(r6, r8, r12)
                if (r8 != r0) goto L7d
                return r0
            L7d:
                r10 = r0
                r0 = r12
                r12 = r8
                r8 = r7
                r7 = r5
                r5 = r1
                r1 = r10
            L84:
                boolean r9 = kotlin.Result.isFailure-impl(r12)
                if (r9 == 0) goto L8b
                r12 = r4
            L8b:
                io.bidmachine.analytics.internal.h$a r12 = (io.bidmachine.analytics.internal.h.a) r12
                if (r12 == 0) goto L92
                r8.add(r12)
            L92:
                r12 = r0
                r0 = r1
                r1 = r5
                r5 = r7
                r7 = r8
                goto L60
            L98:
                java.util.List r7 = (java.util.List) r7
                io.bidmachine.analytics.internal.i$a r1 = r12.f26f
                io.bidmachine.analytics.internal.h r1 = r1.a()
                r1.a(r7)
                io.bidmachine.analytics.internal.i$a r1 = r12.f26f
                long r6 = r1.b()
                r12.e = r5
                r12.a = r4
                r12.b = r4
                r12.c = r4
                r12.d = r2
                java.lang.Object r1 = hi.o0.a(r6, r12)
                if (r1 != r0) goto Lba
                return r0
            Lba:
                r1 = r5
                goto L46
            Lbc:
                ih.s r12 = ih.s.a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.analytics.internal.i.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @oh.d(c = "io.bidmachine.analytics.sdk.service.reader.AnalyticsReaderService", f = "AnalyticsReaderService.kt", l = {51}, m = "scan-gIAlu-s")
    public static final class c extends ContinuationImpl {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public c(mh.c<? super c> cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) throws Throwable {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            Object objB = i.this.b(null, this);
            return objB == nh.a.f() ? objB : Result.box-impl(objB);
        }
    }

    public static final class d extends Lambda implements vh.a<hi.i0> {
        public static final d a = new d();

        public d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public final hi.i0 invoke() {
            return hi.j0.a(i2.b(null, 1, null).plus(p0.g.a().c()));
        }
    }

    public abstract Object a(ReaderConfig.Rule rule, mh.c<? super String> cVar);

    public final hi.i0 b() {
        return (hi.i0) this.d.getValue();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public void b(a aVar) {
        this.f25f = aVar;
    }

    public void e(Context context) {
        m1 m1Var = this.e;
        if (m1Var != null) {
            m1.a.a(m1Var, null, 1, null);
        }
    }

    public void f(Context context) {
        m1 m1Var = this.e;
        if (m1Var != null) {
            m1.a.a(m1Var, null, 1, null);
        }
        a aVar = this.f25f;
        if (aVar == null) {
            return;
        }
        this.e = hi.h.d(b(), null, null, new b(aVar, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [io.bidmachine.analytics.internal.i$c, mh.c] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [io.bidmachine.analytics.internal.j] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [io.bidmachine.analytics.internal.i, java.lang.Object] */
    public final Object b(ReaderConfig.Rule rule, mh.c<? super Result<h.a>> cVar) throws Throwable {
        ?? cVar2;
        Throwable th;
        Object obj;
        ?? r0;
        q0.a aVar;
        String strA;
        if (cVar instanceof c) {
            c cVar3 = (c) cVar;
            int i = cVar3.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar3.e = i - Integer.MIN_VALUE;
                cVar2 = cVar3;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object objA = cVar2.c;
        Object objF = nh.a.f();
        int i2 = cVar2.e;
        try {
            if (i2 == 0) {
                kotlin.c.b(objA);
                try {
                    Result.a aVar2 = Result.Companion;
                    cVar2.a = this;
                    cVar2.b = rule;
                    cVar2.e = 1;
                    objA = a(rule, cVar2);
                    if (objA == objF) {
                        return objF;
                    }
                    cVar2 = this;
                } catch (Throwable th2) {
                    th = th2;
                    cVar2 = this;
                    Result.a aVar3 = Result.Companion;
                    obj = Result.constructor-impl(kotlin.c.a(th));
                    r0 = cVar2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rule = (ReaderConfig.Rule) cVar2.b;
                i iVar = (i) cVar2.a;
                kotlin.c.b(objA);
                cVar2 = iVar;
            }
            obj = Result.constructor-impl((String) objA);
            r0 = cVar2;
        } catch (Throwable th3) {
            th = th3;
        }
        ReaderConfig.Rule rule2 = rule;
        String str = (String) (Result.isFailure-impl(obj) ? null : obj);
        if (str != null) {
            return Result.constructor-impl(new h.a(rule2, str, null, 4, null));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj);
        if (th4 instanceof CancellationException) {
            throw th4;
        }
        if (th4 instanceof FileNotFoundException) {
            aVar = q0.a.f;
        } else {
            aVar = th4 instanceof SecurityException ? q0.a.h : q0.a.e;
        }
        if (th4 == null || (strA = s0.a(th4)) == null) {
            strA = "";
        }
        return Result.constructor-impl(new h.a(rule2, null, new q0(r0.a(), aVar, strA), 2, null));
    }
}
