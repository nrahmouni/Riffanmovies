package kotlinx.coroutines;

import hi.k0;
import mi.n;
import mi.o;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: CoroutineDispatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class CoroutineDispatcher extends kotlin.coroutines.a implements kotlin.coroutines.c {
    public static final Key Key = new Key(null);

    /* JADX INFO: compiled from: CoroutineDispatcher.kt */
    public static final class Key extends kotlin.coroutines.b<kotlin.coroutines.c, CoroutineDispatcher> {
        public Key() {
            super(kotlin.coroutines.c.Z7, new l<kotlin.coroutines.d.b, CoroutineDispatcher>() { // from class: kotlinx.coroutines.CoroutineDispatcher.Key.1
                public final CoroutineDispatcher invoke(kotlin.coroutines.d.b bVar) {
                    if (bVar instanceof CoroutineDispatcher) {
                        return (CoroutineDispatcher) bVar;
                    }
                    return null;
                }
            });
        }

        public /* synthetic */ Key(wh.i iVar) {
            this();
        }
    }

    public abstract void dispatch(kotlin.coroutines.d dVar, Runnable runnable);

    public boolean isDispatchNeeded(kotlin.coroutines.d dVar) {
        return true;
    }

    public final CoroutineDispatcher plus(CoroutineDispatcher coroutineDispatcher) {
        return coroutineDispatcher;
    }

    public CoroutineDispatcher() {
        super(kotlin.coroutines.c.Z7);
    }

    public final <T> mh.c<T> interceptContinuation(mh.c<? super T> cVar) {
        return new mi.i(this, cVar);
    }

    public final void releaseInterceptedContinuation(mh.c<?> cVar) {
        p.e(cVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((mi.i) cVar).u();
    }

    public String toString() {
        return k0.a(this) + '@' + k0.b(this);
    }

    public void dispatchYield(kotlin.coroutines.d dVar, Runnable runnable) {
        dispatch(dVar, runnable);
    }

    @Override // kotlin.coroutines.a
    public <E extends kotlin.coroutines.d.b> E get(kotlin.coroutines.d.c<E> cVar) {
        return (E) kotlin.coroutines.c.a.a(this, cVar);
    }

    public CoroutineDispatcher limitedParallelism(int i) {
        o.a(i);
        return new n(this, i);
    }

    @Override // kotlin.coroutines.a
    public kotlin.coroutines.d minusKey(kotlin.coroutines.d.c<?> cVar) {
        return kotlin.coroutines.c.a.b(this, cVar);
    }
}
