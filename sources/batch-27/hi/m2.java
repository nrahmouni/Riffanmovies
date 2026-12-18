package hi;

import kotlin.Pair;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class m2<T> extends mi.z<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThreadLocal<Pair<kotlin.coroutines.d, Object>> f59e;
    private volatile boolean threadLocalIsSet;

    public final void X0(kotlin.coroutines.d dVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f59e.set(ih.i.a(dVar, obj));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m2(kotlin.coroutines.d dVar, mh.c<? super T> cVar) {
        n2 n2Var = n2.a;
        super(dVar.get(n2Var) == null ? dVar.plus(n2Var) : dVar, cVar);
        this.f59e = new ThreadLocal<>();
        if (cVar.getContext().get(kotlin.coroutines.c.Z7) instanceof CoroutineDispatcher) {
            return;
        }
        Object objC = ThreadContextKt.c(dVar, null);
        ThreadContextKt.a(dVar, objC);
        X0(dVar, objC);
    }

    @Override // mi.z
    public void S0(Object obj) {
        if (this.threadLocalIsSet) {
            Pair<kotlin.coroutines.d, Object> pair = this.f59e.get();
            if (pair != null) {
                ThreadContextKt.a((kotlin.coroutines.d) pair.component1(), pair.component2());
            }
            this.f59e.remove();
        }
        Object objA = e0.a(obj, this.d);
        mh.c<T> cVar = this.d;
        kotlin.coroutines.d context = cVar.getContext();
        Object objC = ThreadContextKt.c(context, null);
        m2 m2VarG = objC != ThreadContextKt.a ? CoroutineContextKt.g(cVar, context, objC) : null;
        try {
            this.d.resumeWith(objA);
            ih.s sVar = ih.s.a;
        } finally {
            if (m2VarG == null || m2VarG.W0()) {
                ThreadContextKt.a(context, objC);
            }
        }
    }

    public final boolean W0() {
        boolean z = this.threadLocalIsSet && this.f59e.get() == null;
        this.f59e.remove();
        return !z;
    }
}
