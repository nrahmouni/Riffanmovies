package kotlinx.coroutines.flow.internal;

import fi.r;
import hi.p1;
import ih.s;
import ki.c;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import li.f;
import li.j;
import nh.a;
import vh.p;
import vh.q;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class SafeCollector<T> extends ContinuationImpl implements c<T> {
    public final d collectContext;
    public final int collectContextSize;
    public final c<T> collector;
    private mh.c<? super s> completion;
    private d lastEmissionContext;

    public StackTraceElement getStackTraceElement() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SafeCollector(c<? super T> cVar, d dVar) {
        super(j.a, EmptyCoroutineContext.INSTANCE);
        this.collector = cVar;
        this.collectContext = dVar;
        this.collectContextSize = ((Number) dVar.fold(0, new p<Integer, d.b, Integer>() { // from class: kotlinx.coroutines.flow.internal.SafeCollector$collectContextSize$1
            public final Integer invoke(int i, d.b bVar) {
                return Integer.valueOf(i + 1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (d.b) obj2);
            }
        })).intValue();
    }

    public final void f(d dVar, d dVar2, T t3) {
        if (dVar2 instanceof f) {
            h((f) dVar2, t3);
        }
        SafeCollector_commonKt.a(this, dVar);
    }

    public oh.c getCallerFrame() {
        mh.c<? super s> cVar = this.completion;
        if (cVar instanceof oh.c) {
            return (oh.c) cVar;
        }
        return null;
    }

    public d getContext() {
        d dVar = this.lastEmissionContext;
        return dVar == null ? EmptyCoroutineContext.INSTANCE : dVar;
    }

    public final void h(f fVar, Object obj) {
        throw new IllegalStateException(r.j("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + fVar.a + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    public Object emit(T t3, mh.c<? super s> cVar) {
        try {
            Object objG = g(cVar, t3);
            if (objG == a.f()) {
                oh.f.c(cVar);
            }
            if (objG == a.f()) {
                return objG;
            }
            return s.a;
        } catch (Throwable th2) {
            this.lastEmissionContext = new f(th2, cVar.getContext());
            throw th2;
        }
    }

    public final Object g(mh.c<? super s> cVar, T t3) {
        d context = cVar.getContext();
        p1.h(context);
        d dVar = this.lastEmissionContext;
        if (dVar != context) {
            f(context, dVar, t3);
            this.lastEmissionContext = context;
        }
        this.completion = cVar;
        q qVarA = SafeCollectorKt.a();
        c<T> cVar2 = this.collector;
        wh.p.e(cVar2, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        wh.p.e(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = qVarA.invoke(cVar2, t3, this);
        if (!wh.p.b(objInvoke, a.f())) {
            this.completion = null;
        }
        return objInvoke;
    }

    public Object invokeSuspend(Object obj) {
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            this.lastEmissionContext = new f(th2, getContext());
        }
        mh.c<? super s> cVar = this.completion;
        if (cVar != null) {
            cVar.resumeWith(obj);
        }
        return a.f();
    }

    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
