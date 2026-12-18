package kotlinx.coroutines.flow;

import ih.s;
import ki.b;
import ki.c;
import kotlin.jvm.internal.Ref;
import vh.l;
import vh.p;

/* JADX INFO: compiled from: Distinct.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class DistinctFlowImpl<T> implements b<T> {
    public final b<T> a;
    public final l<T, Object> b;
    public final p<Object, Object, Boolean> c;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.DistinctFlowImpl$collect$2, reason: invalid class name */
    /* JADX INFO: compiled from: Distinct.kt */
    public static final class AnonymousClass2<T> implements c {
        public final /* synthetic */ DistinctFlowImpl<T> a;
        public final /* synthetic */ Ref.ObjectRef<Object> b;
        public final /* synthetic */ c<T> c;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(DistinctFlowImpl<T> distinctFlowImpl, Ref.ObjectRef<Object> objectRef, c<? super T> cVar) {
            this.a = distinctFlowImpl;
            this.b = objectRef;
            this.c = cVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013 */
        public final Object emit(T t, mh.c<? super s> cVar) {
            DistinctFlowImpl$collect$2$emit$1 distinctFlowImpl$collect$2$emit$1;
            if (cVar instanceof DistinctFlowImpl$collect$2$emit$1) {
                distinctFlowImpl$collect$2$emit$1 = (DistinctFlowImpl$collect$2$emit$1) cVar;
                int i = distinctFlowImpl$collect$2$emit$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    distinctFlowImpl$collect$2$emit$1.label = i - Integer.MIN_VALUE;
                } else {
                    distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, cVar);
                }
            } else {
                distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, cVar);
            }
            Object obj = distinctFlowImpl$collect$2$emit$1.result;
            Object objF = nh.a.f();
            int i2 = distinctFlowImpl$collect$2$emit$1.label;
            if (i2 == 0) {
                kotlin.c.b(obj);
                Object objInvoke = this.a.b.invoke(t);
                Object obj2 = this.b.element;
                if (obj2 != li.l.a && ((Boolean) this.a.c.invoke(obj2, objInvoke)).booleanValue()) {
                    return s.a;
                }
                this.b.element = objInvoke;
                c<T> cVar2 = this.c;
                distinctFlowImpl$collect$2$emit$1.label = 1;
                if (cVar2.emit(t, distinctFlowImpl$collect$2$emit$1) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.c.b(obj);
            }
            return s.a;
        }
    }

    public Object collect(c<? super T> cVar, mh.c<? super s> cVar2) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = li.l.a;
        Object objCollect = this.a.collect(new AnonymousClass2(this, objectRef, cVar), cVar2);
        return objCollect == nh.a.f() ? objCollect : s.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DistinctFlowImpl(b<? extends T> bVar, l<? super T, ? extends Object> lVar, p<Object, Object, Boolean> pVar) {
        this.a = bVar;
        this.b = lVar;
        this.c = pVar;
    }
}
