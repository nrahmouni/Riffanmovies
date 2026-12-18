package kotlinx.coroutines.flow;

import ih.s;
import java.util.NoSuchElementException;
import ki.c;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import li.h;
import li.l;
import vh.p;

/* JADX INFO: compiled from: Reduce.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class FlowKt__ReduceKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Limit.kt */
    public static final class a<T> implements c<T> {
        public final /* synthetic */ Ref.ObjectRef a;

        public a(Ref.ObjectRef objectRef) {
            this.a = objectRef;
        }

        public Object emit(T t, mh.c<? super s> cVar) {
            this.a.element = t;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: compiled from: Reduce.kt */
    public static final class b<T> implements c {
        public final /* synthetic */ Ref.ObjectRef<Object> a;

        public b(Ref.ObjectRef<Object> objectRef) {
            this.a = objectRef;
        }

        public final Object emit(T t, mh.c<? super s> cVar) {
            Ref.ObjectRef<Object> objectRef = this.a;
            if (!(objectRef.element == l.a)) {
                throw new IllegalArgumentException("Flow has more than one element".toString());
            }
            objectRef.element = t;
            return s.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final <T> Object a(ki.b<? extends T> bVar, mh.c<? super T> cVar) {
        FlowKt__ReduceKt$first$1 flowKt__ReduceKt$first$1;
        Ref.ObjectRef objectRef;
        AbortFlowException e;
        c cVar2;
        if (cVar instanceof FlowKt__ReduceKt$first$1) {
            flowKt__ReduceKt$first$1 = (FlowKt__ReduceKt$first$1) cVar;
            int i = flowKt__ReduceKt$first$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(cVar);
            }
        } else {
            flowKt__ReduceKt$first$1 = new FlowKt__ReduceKt$first$1(cVar);
        }
        Object obj = flowKt__ReduceKt$first$1.result;
        Object objF = nh.a.f();
        int i2 = flowKt__ReduceKt$first$1.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = l.a;
            c aVar = new a(objectRef2);
            try {
                flowKt__ReduceKt$first$1.L$0 = objectRef2;
                flowKt__ReduceKt$first$1.L$1 = aVar;
                flowKt__ReduceKt$first$1.label = 1;
                if (bVar.collect(aVar, flowKt__ReduceKt$first$1) == objF) {
                    return objF;
                }
                objectRef = objectRef2;
            } catch (AbortFlowException e2) {
                objectRef = objectRef2;
                e = e2;
                cVar2 = aVar;
                h.a(e, cVar2);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar2 = (a) flowKt__ReduceKt$first$1.L$1;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$first$1.L$0;
            try {
                kotlin.c.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                h.a(e, cVar2);
            }
        }
        Object obj2 = objectRef.element;
        if (obj2 != l.a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final <T> Object b(ki.b<? extends T> bVar, p<? super T, ? super mh.c<? super Boolean>, ? extends Object> pVar, mh.c<? super T> cVar) {
        FlowKt__ReduceKt$first$3 flowKt__ReduceKt$first$3;
        p<? super T, ? super mh.c<? super Boolean>, ? extends Object> pVar2;
        Ref.ObjectRef objectRef;
        AbortFlowException e;
        c cVar2;
        if (cVar instanceof FlowKt__ReduceKt$first$3) {
            flowKt__ReduceKt$first$3 = (FlowKt__ReduceKt$first$3) cVar;
            int i = flowKt__ReduceKt$first$3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$first$3.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(cVar);
            }
        } else {
            flowKt__ReduceKt$first$3 = new FlowKt__ReduceKt$first$3(cVar);
        }
        Object obj = flowKt__ReduceKt$first$3.result;
        Object objF = nh.a.f();
        int i2 = flowKt__ReduceKt$first$3.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = l.a;
            c flowKt__ReduceKt$first$$inlined$collectWhile$2 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2(pVar, objectRef2);
            try {
                flowKt__ReduceKt$first$3.L$0 = pVar;
                flowKt__ReduceKt$first$3.L$1 = objectRef2;
                flowKt__ReduceKt$first$3.L$2 = flowKt__ReduceKt$first$$inlined$collectWhile$2;
                flowKt__ReduceKt$first$3.label = 1;
                if (bVar.collect(flowKt__ReduceKt$first$$inlined$collectWhile$2, flowKt__ReduceKt$first$3) == objF) {
                    return objF;
                }
                pVar2 = pVar;
                objectRef = objectRef2;
            } catch (AbortFlowException e2) {
                pVar2 = pVar;
                objectRef = objectRef2;
                e = e2;
                cVar2 = flowKt__ReduceKt$first$$inlined$collectWhile$2;
                h.a(e, cVar2);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar2 = (FlowKt__ReduceKt$first$$inlined$collectWhile$2) flowKt__ReduceKt$first$3.L$2;
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$first$3.L$1;
            pVar2 = (p) flowKt__ReduceKt$first$3.L$0;
            try {
                kotlin.c.b(obj);
            } catch (AbortFlowException e3) {
                e = e3;
                h.a(e, cVar2);
            }
        }
        Object obj2 = objectRef.element;
        if (obj2 != l.a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + pVar2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final <T> Object c(ki.b<? extends T> bVar, mh.c<? super T> cVar) {
        FlowKt__ReduceKt$single$1 flowKt__ReduceKt$single$1;
        Ref.ObjectRef objectRef;
        if (cVar instanceof FlowKt__ReduceKt$single$1) {
            flowKt__ReduceKt$single$1 = (FlowKt__ReduceKt$single$1) cVar;
            int i = flowKt__ReduceKt$single$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$single$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(cVar);
            }
        } else {
            flowKt__ReduceKt$single$1 = new FlowKt__ReduceKt$single$1(cVar);
        }
        Object obj = flowKt__ReduceKt$single$1.result;
        Object objF = nh.a.f();
        int i2 = flowKt__ReduceKt$single$1.label;
        if (i2 == 0) {
            kotlin.c.b(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = l.a;
            c bVar2 = new b(objectRef2);
            flowKt__ReduceKt$single$1.L$0 = objectRef2;
            flowKt__ReduceKt$single$1.label = 1;
            if (bVar.collect(bVar2, flowKt__ReduceKt$single$1) == objF) {
                return objF;
            }
            objectRef = objectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) flowKt__ReduceKt$single$1.L$0;
            kotlin.c.b(obj);
        }
        Object obj2 = objectRef.element;
        if (obj2 != l.a) {
            return obj2;
        }
        throw new NoSuchElementException("Flow is empty");
    }
}
