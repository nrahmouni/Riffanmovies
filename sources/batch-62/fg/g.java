package fg;

import io.reactivex.internal.operators.maybe.MaybeTakeUntilMaybe;

/* JADX INFO: compiled from: Maybe.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class g<T> implements i<T> {
    public abstract void d(h<? super T> hVar);

    @Override // fg.i
    public final void a(h<? super T> hVar) {
        ng.a.e(hVar, "observer is null");
        h<? super T> hVarW = bh.a.w(this, hVar);
        ng.a.e(hVarW, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            d(hVarW);
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Throwable th) {
            kg.a.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final T c() {
        pg.f fVar = new pg.f();
        a(fVar);
        return (T) fVar.a();
    }

    public final <U> g<T> e(i<U> iVar) {
        ng.a.e(iVar, "other is null");
        return bh.a.m(new MaybeTakeUntilMaybe(this, iVar));
    }
}
