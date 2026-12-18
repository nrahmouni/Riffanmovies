package fg;

import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.internal.operators.flowable.FlowableRetryWhen;
import io.reactivex.internal.operators.flowable.FlowableTakeUntil;
import io.reactivex.internal.operators.flowable.FlowableTimer;
import io.reactivex.internal.subscribers.StrictSubscriber;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Flowable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class e<T> implements mm.a<T> {
    public static final int a = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    public abstract void n(mm.b<? super T> bVar);

    public static int b() {
        return a;
    }

    public static <T> e<T> c() {
        return bh.a.l(rg.b.b);
    }

    public static <T> e<T> d(Throwable th) {
        ng.a.e(th, "throwable is null");
        return e(Functions.k(th));
    }

    public static <T> e<T> e(Callable<? extends Throwable> callable) {
        ng.a.e(callable, "errorSupplier is null");
        return bh.a.l(new rg.c(callable));
    }

    public static e<Long> q(long j, TimeUnit timeUnit, s sVar) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.l(new FlowableTimer(Math.max(0L, j), timeUnit, sVar));
    }

    public final void a(mm.b<? super T> bVar) {
        if (bVar instanceof f) {
            m((f) bVar);
        } else {
            ng.a.e(bVar, "s is null");
            m(new StrictSubscriber(bVar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> e<R> g(lg.o<? super T, ? extends mm.a<? extends R>> oVar, boolean z, int i2, int i4) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i2, "maxConcurrency");
        ng.a.f(i4, "bufferSize");
        if (!(this instanceof og.f)) {
            return bh.a.l(new FlowableFlatMap(this, oVar, z, i2, i4));
        }
        Object objCall = ((og.f) this).call();
        return objCall == null ? c() : rg.e.a(objCall, oVar);
    }

    public final e<T> i(int i2, boolean z, boolean z2) {
        ng.a.f(i2, "bufferSize");
        return bh.a.l(new FlowableOnBackpressureBuffer(this, i2, z2, z, Functions.c));
    }

    public final e<T> j() {
        return bh.a.l(new FlowableOnBackpressureDrop(this));
    }

    public final e<T> k() {
        return bh.a.l(new FlowableOnBackpressureLatest(this));
    }

    public final e<T> l(lg.o<? super e<Throwable>, ? extends mm.a<?>> oVar) {
        ng.a.e(oVar, "handler is null");
        return bh.a.l(new FlowableRetryWhen(this, oVar));
    }

    public final void m(f<? super T> fVar) {
        ng.a.e(fVar, "s is null");
        try {
            mm.b<? super T> bVarZ = bh.a.z(this, fVar);
            ng.a.e(bVarZ, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            n(bVarZ);
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Throwable th) {
            kg.a.b(th);
            bh.a.s(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final <U> e<T> o(mm.a<U> aVar) {
        ng.a.e(aVar, "other is null");
        return bh.a.l(new FlowableTakeUntil(this, aVar));
    }

    public static e<Long> p(long j, TimeUnit timeUnit) {
        return q(j, timeUnit, dh.a.a());
    }

    public final <R> e<R> f(lg.o<? super T, ? extends mm.a<? extends R>> oVar) {
        return g(oVar, false, b(), b());
    }

    public final e<T> h() {
        return i(b(), false, true);
    }
}
