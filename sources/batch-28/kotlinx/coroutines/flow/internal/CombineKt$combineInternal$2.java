package kotlinx.coroutines.flow.internal;

import hi.i0;
import hi.p2;
import ih.s;
import java.util.concurrent.atomic.AtomicInteger;
import jh.d0;
import ji.m;
import ki.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import mh.c;
import oh.d;
import vh.a;
import vh.p;
import vh.q;

/* JADX INFO: compiled from: Combine.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@d(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", l = {54, 76, 79}, m = "invokeSuspend")
public final class CombineKt$combineInternal$2 extends SuspendLambda implements p<i0, c<? super s>, Object> {
    public final /* synthetic */ a<T[]> $arrayFactory;
    public final /* synthetic */ b<T>[] $flows;
    public final /* synthetic */ ki.c<R> $this_combineInternal;
    public final /* synthetic */ q<ki.c<? super R>, T[], c<? super s>, Object> $transform;
    public int I$0;
    public int I$1;
    private /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CombineKt$combineInternal$2(b<? extends T>[] bVarArr, a<T[]> aVar, q<? super ki.c<? super R>, ? super T[], ? super c<? super s>, ? extends Object> qVar, ki.c<? super R> cVar, c<? super CombineKt$combineInternal$2> cVar2) {
        super(2, cVar2);
        this.$flows = bVarArr;
        this.$arrayFactory = aVar;
        this.$transform = qVar;
        this.$this_combineInternal = cVar;
    }

    public final c<s> create(Object obj, c<?> cVar) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(this.$flows, this.$arrayFactory, this.$transform, this.$this_combineInternal, cVar);
        combineKt$combineInternal$2.L$0 = obj;
        return combineKt$combineInternal$2;
    }

    public final Object invoke(i0 i0Var, c<? super s> cVar) {
        return ((CombineKt$combineInternal$2) create(i0Var, cVar)).invokeSuspend(s.a);
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: Combine.kt */
    @d(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", l = {31}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<i0, c<? super s>, Object> {
        public final /* synthetic */ b<T>[] $flows;
        public final /* synthetic */ int $i;
        public final /* synthetic */ AtomicInteger $nonClosed;
        public final /* synthetic */ ji.a<d0<Object>> $resultChannel;
        public int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: Combine.kt */
        public static final class C00071<T> implements ki.c {
            public final /* synthetic */ ji.a<d0<Object>> a;
            public final /* synthetic */ int b;

            public C00071(ji.a<d0<Object>> aVar, int i) {
                this.a = aVar;
                this.b = i;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013 */
            public final Object emit(T t, c<? super s> cVar) {
                CombineKt$combineInternal$2$1$1$emit$1 combineKt$combineInternal$2$1$1$emit$1;
                if (cVar instanceof CombineKt$combineInternal$2$1$1$emit$1) {
                    combineKt$combineInternal$2$1$1$emit$1 = (CombineKt$combineInternal$2$1$1$emit$1) cVar;
                    int i = combineKt$combineInternal$2$1$1$emit$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        combineKt$combineInternal$2$1$1$emit$1.label = i - Integer.MIN_VALUE;
                    } else {
                        combineKt$combineInternal$2$1$1$emit$1 = new CombineKt$combineInternal$2$1$1$emit$1(this, cVar);
                    }
                } else {
                    combineKt$combineInternal$2$1$1$emit$1 = new CombineKt$combineInternal$2$1$1$emit$1(this, cVar);
                }
                Object obj = combineKt$combineInternal$2$1$1$emit$1.result;
                Object objF = nh.a.f();
                int i2 = combineKt$combineInternal$2$1$1$emit$1.label;
                if (i2 != 0) {
                    if (i2 == 1) {
                        kotlin.c.b(obj);
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.c.b(obj);
                    }
                    return s.a;
                }
                kotlin.c.b(obj);
                ji.a<d0<Object>> aVar = this.a;
                d0 d0Var = new d0(this.b, t);
                combineKt$combineInternal$2$1$1$emit$1.label = 1;
                if (aVar.w(d0Var, combineKt$combineInternal$2$1$1$emit$1) == objF) {
                    return objF;
                }
                combineKt$combineInternal$2$1$1$emit$1.label = 2;
                if (p2.a(combineKt$combineInternal$2$1$1$emit$1) == objF) {
                    return objF;
                }
                return s.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(b<? extends T>[] bVarArr, int i, AtomicInteger atomicInteger, ji.a<d0<Object>> aVar, c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$flows = bVarArr;
            this.$i = i;
            this.$nonClosed = atomicInteger;
            this.$resultChannel = aVar;
        }

        public final c<s> create(Object obj, c<?> cVar) {
            return new AnonymousClass1(this.$flows, this.$i, this.$nonClosed, this.$resultChannel, cVar);
        }

        public final Object invoke(i0 i0Var, c<? super s> cVar) {
            return ((AnonymousClass1) create(i0Var, cVar)).invokeSuspend(s.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = nh.a.f();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        kotlin.c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    kotlin.c.b(obj);
                    b[] bVarArr = this.$flows;
                    int i2 = this.$i;
                    b bVar = bVarArr[i2];
                    C00071 c00071 = new C00071(this.$resultChannel, i2);
                    this.label = 1;
                    if (bVar.collect(c00071, this) == objF) {
                        return objF;
                    }
                }
                if (this.$nonClosed.decrementAndGet() == 0) {
                    m.a.a(this.$resultChannel, null, 1, null);
                }
                return s.a;
            } catch (Throwable th) {
                if (this.$nonClosed.decrementAndGet() == 0) {
                    m.a.a(this.$resultChannel, null, 1, null);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00db */
    /* JADX WARN: Code duplicated, block: B:23:0x00dc */
    /* JADX WARN: Code duplicated, block: B:26:0x00e9 */
    /* JADX WARN: Code duplicated, block: B:28:0x00ec */
    /* JADX WARN: Code duplicated, block: B:30:0x00fc */
    /* JADX WARN: Code duplicated, block: B:33:0x0102 */
    /* JADX WARN: Code duplicated, block: B:36:0x0113 */
    /* JADX WARN: Code duplicated, block: B:38:0x011d */
    /* JADX WARN: Code duplicated, block: B:40:0x0133 */
    /* JADX WARN: Code duplicated, block: B:41:0x0134 */
    /* JADX WARN: Code duplicated, block: B:46:0x0168 */
    /* JADX WARN: Code duplicated, block: B:49:0x0111 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0134 -> B:20:0x00c7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: kjvsq2 in pass: RegionMakerVisitor
        ny4cht.kjvsq2: Regions stack size limit reached
        	at eate3n.ngr4dr.w888ba(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
        	at eate3n.ngr4dr.mye8t4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
        */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
