package fg;

import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.operators.single.SingleObserveOn;
import io.reactivex.internal.operators.single.SingleResumeNext;
import io.reactivex.internal.operators.single.SingleSubscribeOn;
import io.reactivex.internal.operators.single.SingleTakeUntil;
import io.reactivex.internal.operators.single.SingleToFlowable;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Single.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class t<T> implements v<T> {
    public abstract void m(u<? super T> uVar);

    public static <T> t<T> f(Throwable th) {
        ng.a.e(th, "error is null");
        return g(Functions.k(th));
    }

    public static <T> t<T> g(Callable<? extends Throwable> callable) {
        ng.a.e(callable, "errorSupplier is null");
        return bh.a.o(new vg.a(callable));
    }

    public static <T> t<T> s(e<T> eVar) {
        return bh.a.o(new rg.f(eVar, null));
    }

    public static <T> t<T> t(v<T> vVar) {
        ng.a.e(vVar, "source is null");
        return vVar instanceof t ? bh.a.o((t) vVar) : bh.a.o(new vg.b(vVar));
    }

    @Override // fg.v
    public final void c(u<? super T> uVar) {
        ng.a.e(uVar, "subscriber is null");
        u<? super T> uVarY = bh.a.y(this, uVar);
        ng.a.e(uVarY, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            m(uVarY);
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Throwable th) {
            kg.a.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final T d() {
        pg.f fVar = new pg.f();
        c(fVar);
        return (T) fVar.a();
    }

    public final <R> t<R> e(w<? super T, ? extends R> wVar) {
        return t(((w) ng.a.e(wVar, "transformer is null")).apply(this));
    }

    public final <R> t<R> h(lg.o<? super T, ? extends R> oVar) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.o(new vg.c(this, oVar));
    }

    public final t<T> i(s sVar) {
        ng.a.e(sVar, "scheduler is null");
        return bh.a.o(new SingleObserveOn(this, sVar));
    }

    public final t<T> j(lg.o<? super Throwable, ? extends v<? extends T>> oVar) {
        ng.a.e(oVar, "resumeFunctionInCaseOfError is null");
        return bh.a.o(new SingleResumeNext(this, oVar));
    }

    public final jg.b l(lg.g<? super T> gVar, lg.g<? super Throwable> gVar2) {
        ng.a.e(gVar, "onSuccess is null");
        ng.a.e(gVar2, "onError is null");
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(gVar, gVar2);
        c(consumerSingleObserver);
        return consumerSingleObserver;
    }

    public final t<T> n(s sVar) {
        ng.a.e(sVar, "scheduler is null");
        return bh.a.o(new SingleSubscribeOn(this, sVar));
    }

    public final <E> t<T> o(v<? extends E> vVar) {
        ng.a.e(vVar, "other is null");
        return p(new SingleToFlowable(vVar));
    }

    public final <E> t<T> p(mm.a<E> aVar) {
        ng.a.e(aVar, "other is null");
        return bh.a.o(new SingleTakeUntil(this, aVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e<T> q() {
        return this instanceof og.a ? ((og.a) this).a() : bh.a.l(new SingleToFlowable(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final k<T> r() {
        return this instanceof og.b ? ((og.b) this).b() : bh.a.n(new SingleToObservable(this));
    }

    public final t<T> k(lg.o<? super e<Throwable>, ? extends mm.a<?>> oVar) {
        return s(q().l(oVar));
    }
}
