package fg;

import io.bidmachine.media3.common.util.TimestampAdjuster;
import io.reactivex.BackpressureStrategy;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.ForEachWhileObserver;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureError;
import io.reactivex.internal.operators.mixed.ObservableConcatMapCompletable;
import io.reactivex.internal.operators.mixed.ObservableConcatMapMaybe;
import io.reactivex.internal.operators.mixed.ObservableConcatMapSingle;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapCompletable;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapMaybe;
import io.reactivex.internal.operators.mixed.ObservableSwitchMapSingle;
import io.reactivex.internal.operators.observable.BlockingObservableIterable;
import io.reactivex.internal.operators.observable.ObservableAmb;
import io.reactivex.internal.operators.observable.ObservableBuffer;
import io.reactivex.internal.operators.observable.ObservableBufferBoundary;
import io.reactivex.internal.operators.observable.ObservableCache;
import io.reactivex.internal.operators.observable.ObservableCombineLatest;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.observable.ObservableConcatMapEager;
import io.reactivex.internal.operators.observable.ObservableConcatWithCompletable;
import io.reactivex.internal.operators.observable.ObservableConcatWithMaybe;
import io.reactivex.internal.operators.observable.ObservableConcatWithSingle;
import io.reactivex.internal.operators.observable.ObservableCreate;
import io.reactivex.internal.operators.observable.ObservableDebounceTimed;
import io.reactivex.internal.operators.observable.ObservableDoFinally;
import io.reactivex.internal.operators.observable.ObservableFlatMap;
import io.reactivex.internal.operators.observable.ObservableFlatMapCompletableCompletable;
import io.reactivex.internal.operators.observable.ObservableFlatMapMaybe;
import io.reactivex.internal.operators.observable.ObservableFlatMapSingle;
import io.reactivex.internal.operators.observable.ObservableGroupBy;
import io.reactivex.internal.operators.observable.ObservableGroupJoin;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.internal.operators.observable.ObservableIntervalRange;
import io.reactivex.internal.operators.observable.ObservableJoin;
import io.reactivex.internal.operators.observable.ObservableMergeWithCompletable;
import io.reactivex.internal.operators.observable.ObservableMergeWithMaybe;
import io.reactivex.internal.operators.observable.ObservableMergeWithSingle;
import io.reactivex.internal.operators.observable.ObservableObserveOn;
import io.reactivex.internal.operators.observable.ObservablePublish;
import io.reactivex.internal.operators.observable.ObservablePublishSelector;
import io.reactivex.internal.operators.observable.ObservableRange;
import io.reactivex.internal.operators.observable.ObservableRangeLong;
import io.reactivex.internal.operators.observable.ObservableRepeat;
import io.reactivex.internal.operators.observable.ObservableRepeatUntil;
import io.reactivex.internal.operators.observable.ObservableRepeatWhen;
import io.reactivex.internal.operators.observable.ObservableReplay;
import io.reactivex.internal.operators.observable.ObservableRetryBiPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.internal.operators.observable.ObservableSampleTimed;
import io.reactivex.internal.operators.observable.ObservableSampleWithObservable;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.internal.operators.observable.ObservableSequenceEqualSingle;
import io.reactivex.internal.operators.observable.ObservableSkipLast;
import io.reactivex.internal.operators.observable.ObservableSkipLastTimed;
import io.reactivex.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.internal.operators.observable.ObservableSwitchMap;
import io.reactivex.internal.operators.observable.ObservableTakeLast;
import io.reactivex.internal.operators.observable.ObservableTakeLastTimed;
import io.reactivex.internal.operators.observable.ObservableTakeUntil;
import io.reactivex.internal.operators.observable.ObservableThrottleFirstTimed;
import io.reactivex.internal.operators.observable.ObservableThrottleLatest;
import io.reactivex.internal.operators.observable.ObservableTimeout;
import io.reactivex.internal.operators.observable.ObservableTimeoutTimed;
import io.reactivex.internal.operators.observable.ObservableTimer;
import io.reactivex.internal.operators.observable.ObservableUnsubscribeOn;
import io.reactivex.internal.operators.observable.ObservableUsing;
import io.reactivex.internal.operators.observable.ObservableWindow;
import io.reactivex.internal.operators.observable.ObservableWindowBoundary;
import io.reactivex.internal.operators.observable.ObservableWindowBoundarySupplier;
import io.reactivex.internal.operators.observable.ObservableWithLatestFrom;
import io.reactivex.internal.operators.observable.ObservableWithLatestFromMany;
import io.reactivex.internal.operators.observable.ObservableZip;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.HashMapSupplier;
import io.reactivex.observers.TestObserver;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import ug.a0;
import ug.a1;
import ug.b1;
import ug.c0;
import ug.c1;
import ug.d0;
import ug.d1;
import ug.e0;
import ug.e1;
import ug.f0;
import ug.f1;
import ug.g0;
import ug.g1;
import ug.h0;
import ug.h1;
import ug.i0;
import ug.i1;
import ug.j0;
import ug.j1;
import ug.k0;
import ug.k1;
import ug.l0;
import ug.l1;
import ug.m0;
import ug.m1;
import ug.n0;
import ug.n1;
import ug.o0;
import ug.o1;
import ug.p0;
import ug.p1;
import ug.q0;
import ug.q1;
import ug.r0;
import ug.r1;
import ug.s0;
import ug.s1;
import ug.t0;
import ug.t1;
import ug.u0;
import ug.u1;
import ug.v0;
import ug.v1;
import ug.w0;
import ug.w1;
import ug.x;
import ug.x0;
import ug.x1;
import ug.y;
import ug.y0;
import ug.z;
import ug.z0;

/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class k<T> implements p<T> {
    public static <T, R> k<R> combineLatest(lg.o<? super Object[], ? extends R> oVar, int i, p<? extends T>... pVarArr) {
        return combineLatest(pVarArr, oVar, i);
    }

    public static <T, R> k<R> combineLatestDelayError(p<? extends T>[] pVarArr, lg.o<? super Object[], ? extends R> oVar) {
        return combineLatestDelayError(pVarArr, oVar, bufferSize());
    }

    public static <T> k<T> concat(Iterable<? extends p<? extends T>> iterable) {
        ng.a.e(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(Functions.i(), bufferSize(), false);
    }

    public static <T> k<T> concatArray(p<? extends T>... pVarArr) {
        if (pVarArr.length == 0) {
            return empty();
        }
        return pVarArr.length == 1 ? wrap(pVarArr[0]) : bh.a.n(new ObservableConcatMap(fromArray(pVarArr), Functions.i(), bufferSize(), ErrorMode.BOUNDARY));
    }

    public static <T> k<T> concatArrayDelayError(p<? extends T>... pVarArr) {
        if (pVarArr.length == 0) {
            return empty();
        }
        return pVarArr.length == 1 ? wrap(pVarArr[0]) : concatDelayError(fromArray(pVarArr));
    }

    public static <T> k<T> concatArrayEager(p<? extends T>... pVarArr) {
        return concatArrayEager(bufferSize(), bufferSize(), pVarArr);
    }

    public static <T> k<T> concatArrayEagerDelayError(p<? extends T>... pVarArr) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), pVarArr);
    }

    public static <T> k<T> concatDelayError(Iterable<? extends p<? extends T>> iterable) {
        ng.a.e(iterable, "sources is null");
        return concatDelayError(fromIterable(iterable));
    }

    public static <T> k<T> concatEager(p<? extends p<? extends T>> pVar) {
        return concatEager(pVar, bufferSize(), bufferSize());
    }

    private k<T> doOnEach(lg.g<? super T> gVar, lg.g<? super Throwable> gVar2, lg.a aVar, lg.a aVar2) {
        ng.a.e(gVar, "onNext is null");
        ng.a.e(gVar2, "onError is null");
        ng.a.e(aVar, "onComplete is null");
        ng.a.e(aVar2, "onAfterTerminate is null");
        return bh.a.n(new z(this, gVar, gVar2, aVar, aVar2));
    }

    public static <T> k<T> error(Callable<? extends Throwable> callable) {
        ng.a.e(callable, "errorSupplier is null");
        return bh.a.n(new f0(callable));
    }

    public static <T> k<T> fromFuture(Future<? extends T> future) {
        ng.a.e(future, "future is null");
        return bh.a.n(new k0(future, 0L, null));
    }

    public static <T> k<T> generate(lg.g<d<T>> gVar) {
        ng.a.e(gVar, "generator  is null");
        return generate(Functions.s(), s0.m(gVar), Functions.g());
    }

    public static k<Long> interval(long j, long j2, TimeUnit timeUnit) {
        return interval(j, j2, timeUnit, dh.a.a());
    }

    public static k<Long> intervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit) {
        return intervalRange(j, j2, j3, j4, timeUnit, dh.a.a());
    }

    public static <T> k<T> just(T t) {
        ng.a.e(t, "The item is null");
        return bh.a.n(new io.reactivex.internal.operators.observable.a(t));
    }

    public static <T> k<T> merge(Iterable<? extends p<? extends T>> iterable, int i, int i2) {
        return fromIterable(iterable).flatMap(Functions.i(), false, i, i2);
    }

    public static <T> k<T> mergeArray(int i, int i2, p<? extends T>... pVarArr) {
        return fromArray(pVarArr).flatMap(Functions.i(), false, i, i2);
    }

    public static <T> k<T> mergeArrayDelayError(int i, int i2, p<? extends T>... pVarArr) {
        return fromArray(pVarArr).flatMap(Functions.i(), true, i, i2);
    }

    public static <T> k<T> mergeDelayError(Iterable<? extends p<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.i(), true);
    }

    public static <T> t<Boolean> sequenceEqual(p<? extends T> pVar, p<? extends T> pVar2) {
        return sequenceEqual(pVar, pVar2, ng.a.d(), bufferSize());
    }

    public static <T> k<T> switchOnNext(p<? extends p<? extends T>> pVar, int i) {
        ng.a.e(pVar, "sources is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableSwitchMap(pVar, Functions.i(), i, false));
    }

    public static <T> k<T> switchOnNextDelayError(p<? extends p<? extends T>> pVar) {
        return switchOnNextDelayError(pVar, bufferSize());
    }

    private k<T> timeout0(long j, TimeUnit timeUnit, p<? extends T> pVar, s sVar) {
        ng.a.e(timeUnit, "timeUnit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ObservableTimeoutTimed(this, j, timeUnit, sVar, pVar));
    }

    public static k<Long> timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, dh.a.a());
    }

    public static <T, D> k<T> using(Callable<? extends D> callable, lg.o<? super D, ? extends p<? extends T>> oVar, lg.g<? super D> gVar) {
        return using(callable, oVar, gVar, true);
    }

    public static <T, R> k<R> zip(Iterable<? extends p<? extends T>> iterable, lg.o<? super Object[], ? extends R> oVar) {
        ng.a.e(oVar, "zipper is null");
        ng.a.e(iterable, "sources is null");
        return bh.a.n(new ObservableZip(null, iterable, oVar, bufferSize(), false));
    }

    public static <T, R> k<R> zipArray(lg.o<? super Object[], ? extends R> oVar, boolean z, int i, p<? extends T>... pVarArr) {
        if (pVarArr.length == 0) {
            return empty();
        }
        ng.a.e(oVar, "zipper is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableZip(pVarArr, null, oVar, i, z));
    }

    public final T blockingFirst() {
        pg.d dVar = new pg.d();
        subscribe(dVar);
        T t = (T) dVar.a();
        if (t != null) {
            return t;
        }
        throw new NoSuchElementException();
    }

    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    public final T blockingLast() {
        pg.e eVar = new pg.e();
        subscribe(eVar);
        T t = (T) eVar.a();
        if (t != null) {
            return t;
        }
        throw new NoSuchElementException();
    }

    public final T blockingSingle() {
        T t = (T) singleElement().c();
        if (t != null) {
            return t;
        }
        throw new NoSuchElementException();
    }

    public final void blockingSubscribe() {
        ug.i.a(this);
    }

    public final k<List<T>> buffer(int i) {
        return buffer(i, i);
    }

    public final <R> k<R> concatMap(lg.o<? super T, ? extends p<? extends R>> oVar) {
        return concatMap(oVar, 2);
    }

    public final fg.a concatMapCompletable(lg.o<? super T, ? extends c> oVar) {
        return concatMapCompletable(oVar, 2);
    }

    public final fg.a concatMapCompletableDelayError(lg.o<? super T, ? extends c> oVar) {
        return concatMapCompletableDelayError(oVar, true, 2);
    }

    public final <R> k<R> concatMapDelayError(lg.o<? super T, ? extends p<? extends R>> oVar) {
        return concatMapDelayError(oVar, bufferSize(), true);
    }

    public final <R> k<R> concatMapEager(lg.o<? super T, ? extends p<? extends R>> oVar) {
        return concatMapEager(oVar, Integer.MAX_VALUE, bufferSize());
    }

    public final <R> k<R> concatMapEagerDelayError(lg.o<? super T, ? extends p<? extends R>> oVar, boolean z) {
        return concatMapEagerDelayError(oVar, Integer.MAX_VALUE, bufferSize(), z);
    }

    public final <U> k<U> concatMapIterable(lg.o<? super T, ? extends Iterable<? extends U>> oVar) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.n(new h0(this, oVar));
    }

    public final <R> k<R> concatMapMaybe(lg.o<? super T, ? extends i<? extends R>> oVar) {
        return concatMapMaybe(oVar, 2);
    }

    public final <R> k<R> concatMapMaybeDelayError(lg.o<? super T, ? extends i<? extends R>> oVar) {
        return concatMapMaybeDelayError(oVar, true, 2);
    }

    public final <R> k<R> concatMapSingle(lg.o<? super T, ? extends v<? extends R>> oVar) {
        return concatMapSingle(oVar, 2);
    }

    public final <R> k<R> concatMapSingleDelayError(lg.o<? super T, ? extends v<? extends R>> oVar) {
        return concatMapSingleDelayError(oVar, true, 2);
    }

    public final k<T> concatWith(p<? extends T> pVar) {
        ng.a.e(pVar, "other is null");
        return concat(this, pVar);
    }

    public final <U> k<T> debounce(lg.o<? super T, ? extends p<U>> oVar) {
        ng.a.e(oVar, "debounceSelector is null");
        return bh.a.n(new ug.q(this, oVar));
    }

    public final <U> k<T> delay(lg.o<? super T, ? extends p<U>> oVar) {
        ng.a.e(oVar, "itemDelay is null");
        return (k<T>) flatMap(s0.c(oVar));
    }

    public final <U> k<T> delaySubscription(p<U> pVar) {
        ng.a.e(pVar, "other is null");
        return bh.a.n(new ug.t(this, pVar));
    }

    public final k<T> distinct() {
        return distinct(Functions.i(), Functions.f());
    }

    public final k<T> distinctUntilChanged() {
        return distinctUntilChanged(Functions.i());
    }

    public final g<T> elementAt(long j) {
        if (j >= 0) {
            return bh.a.m(new c0(this, j));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    public final <R> k<R> flatMap(lg.o<? super T, ? extends p<? extends R>> oVar) {
        return flatMap((lg.o) oVar, false);
    }

    public final fg.a flatMapCompletable(lg.o<? super T, ? extends c> oVar) {
        return flatMapCompletable(oVar, false);
    }

    public final <U> k<U> flatMapIterable(lg.o<? super T, ? extends Iterable<? extends U>> oVar) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.n(new h0(this, oVar));
    }

    public final <R> k<R> flatMapMaybe(lg.o<? super T, ? extends i<? extends R>> oVar) {
        return flatMapMaybe(oVar, false);
    }

    public final <R> k<R> flatMapSingle(lg.o<? super T, ? extends v<? extends R>> oVar) {
        return flatMapSingle(oVar, false);
    }

    public final jg.b forEachWhile(lg.q<? super T> qVar) {
        return forEachWhile(qVar, Functions.f, Functions.c);
    }

    public final <K> k<zg.b<K, T>> groupBy(lg.o<? super T, ? extends K> oVar) {
        return (k<zg.b<K, T>>) groupBy(oVar, Functions.i(), false, bufferSize());
    }

    public final k<T> mergeWith(p<? extends T> pVar) {
        ng.a.e(pVar, "other is null");
        return merge(this, pVar);
    }

    public final k<T> observeOn(s sVar) {
        return observeOn(sVar, false, bufferSize());
    }

    public final k<T> onErrorResumeNext(lg.o<? super Throwable, ? extends p<? extends T>> oVar) {
        ng.a.e(oVar, "resumeFunction is null");
        return bh.a.n(new a1(this, oVar, false));
    }

    public final zg.a<T> publish() {
        return ObservablePublish.d(this);
    }

    public final g<T> reduce(lg.c<T, T, T> cVar) {
        ng.a.e(cVar, "reducer is null");
        return bh.a.m(new c1(this, cVar));
    }

    public final k<T> repeat() {
        return repeat(TimestampAdjuster.MODE_NO_OFFSET);
    }

    public final zg.a<T> replay() {
        return ObservableReplay.h(this);
    }

    public final k<T> retry() {
        return retry(TimestampAdjuster.MODE_NO_OFFSET, Functions.c());
    }

    public final k<T> sample(long j, TimeUnit timeUnit) {
        return sample(j, timeUnit, dh.a.a());
    }

    public final k<T> scan(lg.c<T, T, T> cVar) {
        ng.a.e(cVar, "accumulator is null");
        return bh.a.n(new f1(this, cVar));
    }

    public final k<T> skip(long j) {
        return j <= 0 ? bh.a.n(this) : bh.a.n(new k1(this, j));
    }

    public final k<T> skipLast(int i) {
        if (i >= 0) {
            return i == 0 ? bh.a.n(this) : bh.a.n(new ObservableSkipLast(this, i));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i);
    }

    public final k<T> sorted() {
        return toList().r().map(Functions.m(Functions.n())).flatMapIterable(Functions.i());
    }

    public final k<T> startWith(Iterable<? extends T> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    public final jg.b subscribe() {
        return subscribe(Functions.g(), Functions.f, Functions.c, Functions.g());
    }

    public abstract void subscribeActual(r<? super T> rVar);

    public final <R> k<R> switchMap(lg.o<? super T, ? extends p<? extends R>> oVar) {
        return switchMap(oVar, bufferSize());
    }

    public final <R> k<R> switchMapDelayError(lg.o<? super T, ? extends p<? extends R>> oVar) {
        return switchMapDelayError(oVar, bufferSize());
    }

    public final k<T> take(long j) {
        if (j >= 0) {
            return bh.a.n(new o1(this, j));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j);
    }

    public final k<T> takeLast(int i) {
        if (i >= 0) {
            if (i == 0) {
                return bh.a.n(new q0(this));
            }
            return i == 1 ? bh.a.n(new p1(this)) : bh.a.n(new ObservableTakeLast(this, i));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + i);
    }

    public final <U> k<T> takeUntil(p<U> pVar) {
        ng.a.e(pVar, "other is null");
        return bh.a.n(new ObservableTakeUntil(this, pVar));
    }

    public final TestObserver<T> test() {
        TestObserver<T> testObserver = new TestObserver<>();
        subscribe(testObserver);
        return testObserver;
    }

    public final k<T> throttleFirst(long j, TimeUnit timeUnit) {
        return throttleFirst(j, timeUnit, dh.a.a());
    }

    public final k<T> throttleLast(long j, TimeUnit timeUnit) {
        return sample(j, timeUnit);
    }

    public final k<T> throttleLatest(long j, TimeUnit timeUnit) {
        return throttleLatest(j, timeUnit, dh.a.a(), false);
    }

    public final k<T> throttleWithTimeout(long j, TimeUnit timeUnit) {
        return debounce(j, timeUnit);
    }

    public final k<dh.b<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, dh.a.a());
    }

    public final <V> k<T> timeout(lg.o<? super T, ? extends p<V>> oVar) {
        return timeout0(null, oVar, null);
    }

    public final k<dh.b<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, dh.a.a());
    }

    public final t<List<T>> toList() {
        return toList(16);
    }

    public final <K> t<Map<K, T>> toMap(lg.o<? super T, ? extends K> oVar) {
        ng.a.e(oVar, "keySelector is null");
        return (t<Map<K, T>>) collect(HashMapSupplier.asCallable(), Functions.D(oVar));
    }

    public final <K> t<Map<K, Collection<T>>> toMultimap(lg.o<? super T, ? extends K> oVar) {
        return (t<Map<K, Collection<T>>>) toMultimap(oVar, Functions.i(), HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    public final t<List<T>> toSortedList() {
        return toSortedList(Functions.o());
    }

    public final k<k<T>> window(long j) {
        return window(j, j, bufferSize());
    }

    public final <U, R> k<R> withLatestFrom(p<? extends U> pVar, lg.c<? super T, ? super U, ? extends R> cVar) {
        ng.a.e(pVar, "other is null");
        ng.a.e(cVar, "combiner is null");
        return bh.a.n(new ObservableWithLatestFrom(this, cVar, pVar));
    }

    public final <U, R> k<R> zipWith(Iterable<U> iterable, lg.c<? super T, ? super U, ? extends R> cVar) {
        ng.a.e(iterable, "other is null");
        ng.a.e(cVar, "zipper is null");
        return bh.a.n(new x1(this, iterable, cVar));
    }

    /* JADX INFO: compiled from: Observable.java */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BackpressureStrategy.values().length];
            a = iArr;
            try {
                iArr[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static <T> k<T> amb(Iterable<? extends p<? extends T>> iterable) {
        ng.a.e(iterable, "sources is null");
        return bh.a.n(new ObservableAmb(null, iterable));
    }

    public static <T> k<T> ambArray(p<? extends T>... pVarArr) {
        ng.a.e(pVarArr, "sources is null");
        int length = pVarArr.length;
        if (length == 0) {
            return empty();
        }
        return length == 1 ? wrap(pVarArr[0]) : bh.a.n(new ObservableAmb(pVarArr, null));
    }

    public static <T, R> k<R> combineLatest(Iterable<? extends p<? extends T>> iterable, lg.o<? super Object[], ? extends R> oVar) {
        return combineLatest(iterable, oVar, bufferSize());
    }

    public static <T, R> k<R> combineLatestDelayError(lg.o<? super Object[], ? extends R> oVar, int i, p<? extends T>... pVarArr) {
        return combineLatestDelayError(pVarArr, oVar, i);
    }

    public static <T> k<T> concatArrayEager(int i, int i2, p<? extends T>... pVarArr) {
        return fromArray(pVarArr).concatMapEagerDelayError(Functions.i(), i, i2, false);
    }

    public static <T> k<T> concatArrayEagerDelayError(int i, int i2, p<? extends T>... pVarArr) {
        return fromArray(pVarArr).concatMapEagerDelayError(Functions.i(), i, i2, true);
    }

    public static <T> k<T> concatEager(p<? extends p<? extends T>> pVar, int i, int i2) {
        return wrap(pVar).concatMapEager(Functions.i(), i, i2);
    }

    public static <T> k<T> create(n<T> nVar) {
        ng.a.e(nVar, "source is null");
        return bh.a.n(new ObservableCreate(nVar));
    }

    public static <T> k<T> defer(Callable<? extends p<? extends T>> callable) {
        ng.a.e(callable, "supplier is null");
        return bh.a.n(new ug.r(callable));
    }

    public static <T> k<T> empty() {
        return bh.a.n(e0.a);
    }

    public static <T> k<T> fromArray(T... tArr) {
        ng.a.e(tArr, "items is null");
        if (tArr.length == 0) {
            return empty();
        }
        return tArr.length == 1 ? just(tArr[0]) : bh.a.n(new i0(tArr));
    }

    public static <T> k<T> fromCallable(Callable<? extends T> callable) {
        ng.a.e(callable, "supplier is null");
        return bh.a.n(new j0(callable));
    }

    public static <T> k<T> fromIterable(Iterable<? extends T> iterable) {
        ng.a.e(iterable, "source is null");
        return bh.a.n(new l0(iterable));
    }

    public static <T> k<T> fromPublisher(mm.a<? extends T> aVar) {
        ng.a.e(aVar, "publisher is null");
        return bh.a.n(new m0(aVar));
    }

    public static k<Long> interval(long j, long j2, TimeUnit timeUnit, s sVar) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, sVar));
    }

    public static k<Long> intervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, s sVar) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        }
        if (j2 == 0) {
            return empty().delay(j3, timeUnit, sVar);
        }
        long j5 = j + (j2 - 1);
        if (j > 0 && j5 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ObservableIntervalRange(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, sVar));
    }

    public static <T> k<T> merge(Iterable<? extends p<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(Functions.i());
    }

    public static <T> k<T> mergeArray(p<? extends T>... pVarArr) {
        return fromArray(pVarArr).flatMap(Functions.i(), pVarArr.length);
    }

    public static <T> k<T> mergeArrayDelayError(p<? extends T>... pVarArr) {
        return fromArray(pVarArr).flatMap(Functions.i(), true, pVarArr.length);
    }

    public static <T> k<T> mergeDelayError(Iterable<? extends p<? extends T>> iterable, int i, int i2) {
        return fromIterable(iterable).flatMap(Functions.i(), true, i, i2);
    }

    public static <T> k<T> never() {
        return bh.a.n(z0.a);
    }

    public static k<Integer> range(int i, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + i2);
        }
        if (i2 == 0) {
            return empty();
        }
        if (i2 == 1) {
            return just(Integer.valueOf(i));
        }
        if (((long) i) + ((long) (i2 - 1)) <= 2147483647L) {
            return bh.a.n(new ObservableRange(i, i2));
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    public static k<Long> rangeLong(long j, long j2) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        }
        if (j2 == 0) {
            return empty();
        }
        if (j2 == 1) {
            return just(Long.valueOf(j));
        }
        long j3 = (j2 - 1) + j;
        if (j <= 0 || j3 >= 0) {
            return bh.a.n(new ObservableRangeLong(j, j2));
        }
        throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
    }

    public static <T> t<Boolean> sequenceEqual(p<? extends T> pVar, p<? extends T> pVar2, lg.d<? super T, ? super T> dVar) {
        return sequenceEqual(pVar, pVar2, dVar, bufferSize());
    }

    public static <T> k<T> switchOnNextDelayError(p<? extends p<? extends T>> pVar, int i) {
        ng.a.e(pVar, "sources is null");
        ng.a.f(i, "prefetch");
        return bh.a.n(new ObservableSwitchMap(pVar, Functions.i(), i, true));
    }

    public static k<Long> timer(long j, TimeUnit timeUnit, s sVar) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ObservableTimer(Math.max(j, 0L), timeUnit, sVar));
    }

    public static <T> k<T> unsafeCreate(p<T> pVar) {
        ng.a.e(pVar, "source is null");
        ng.a.e(pVar, "onSubscribe is null");
        if (pVar instanceof k) {
            throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
        }
        return bh.a.n(new n0(pVar));
    }

    public static <T, D> k<T> using(Callable<? extends D> callable, lg.o<? super D, ? extends p<? extends T>> oVar, lg.g<? super D> gVar, boolean z) {
        ng.a.e(callable, "resourceSupplier is null");
        ng.a.e(oVar, "sourceSupplier is null");
        ng.a.e(gVar, "disposer is null");
        return bh.a.n(new ObservableUsing(callable, oVar, gVar, z));
    }

    public static <T> k<T> wrap(p<T> pVar) {
        ng.a.e(pVar, "source is null");
        return pVar instanceof k ? bh.a.n((k) pVar) : bh.a.n(new n0(pVar));
    }

    public static <T, R> k<R> zipIterable(Iterable<? extends p<? extends T>> iterable, lg.o<? super Object[], ? extends R> oVar, boolean z, int i) {
        ng.a.e(oVar, "zipper is null");
        ng.a.e(iterable, "sources is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableZip(null, iterable, oVar, i, z));
    }

    public final t<Boolean> all(lg.q<? super T> qVar) {
        ng.a.e(qVar, "predicate is null");
        return bh.a.o(new ug.f(this, qVar));
    }

    public final k<T> ambWith(p<? extends T> pVar) {
        ng.a.e(pVar, "other is null");
        return ambArray(this, pVar);
    }

    public final t<Boolean> any(lg.q<? super T> qVar) {
        ng.a.e(qVar, "predicate is null");
        return bh.a.o(new ug.h(this, qVar));
    }

    public final <R> R as(l<T, ? extends R> lVar) {
        return (R) ((l) ng.a.e(lVar, "converter is null")).apply(this);
    }

    public final Iterable<T> blockingIterable(int i) {
        ng.a.f(i, "bufferSize");
        return new BlockingObservableIterable(this, i);
    }

    public final Iterable<T> blockingLatest() {
        return new ug.b(this);
    }

    public final Iterable<T> blockingMostRecent(T t) {
        return new ug.c(this, t);
    }

    public final Iterable<T> blockingNext() {
        return new ug.d(this);
    }

    public final void blockingSubscribe(lg.g<? super T> gVar) {
        ug.i.c(this, gVar, Functions.f, Functions.c);
    }

    public final k<List<T>> buffer(int i, int i2) {
        return (k<List<T>>) buffer(i, i2, ArrayListSupplier.asCallable());
    }

    public final <U> k<U> cast(Class<U> cls) {
        ng.a.e(cls, "clazz is null");
        return (k<U>) map(Functions.d(cls));
    }

    public final <U> t<U> collect(Callable<? extends U> callable, lg.b<? super U, ? super T> bVar) {
        ng.a.e(callable, "initialValueSupplier is null");
        ng.a.e(bVar, "collector is null");
        return bh.a.o(new ug.n(this, callable, bVar));
    }

    public final <U> t<U> collectInto(U u, lg.b<? super U, ? super T> bVar) {
        ng.a.e(u, "initialValue is null");
        return collect(Functions.k(u), bVar);
    }

    public final <R> k<R> compose(q<? super T, ? extends R> qVar) {
        return wrap(((q) ng.a.e(qVar, "composer is null")).apply(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> k<R> concatMap(lg.o<? super T, ? extends p<? extends R>> oVar, int i) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "prefetch");
        if (!(this instanceof og.f)) {
            return bh.a.n(new ObservableConcatMap(this, oVar, i, ErrorMode.IMMEDIATE));
        }
        Object objCall = ((og.f) this).call();
        return objCall == null ? empty() : ObservableScalarXMap.a(objCall, oVar);
    }

    public final fg.a concatMapCompletable(lg.o<? super T, ? extends c> oVar, int i) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "capacityHint");
        return bh.a.k(new ObservableConcatMapCompletable(this, oVar, ErrorMode.IMMEDIATE, i));
    }

    public final fg.a concatMapCompletableDelayError(lg.o<? super T, ? extends c> oVar, boolean z) {
        return concatMapCompletableDelayError(oVar, z, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> k<R> concatMapDelayError(lg.o<? super T, ? extends p<? extends R>> oVar, int i, boolean z) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "prefetch");
        if (!(this instanceof og.f)) {
            return bh.a.n(new ObservableConcatMap(this, oVar, i, z ? ErrorMode.END : ErrorMode.BOUNDARY));
        }
        Object objCall = ((og.f) this).call();
        return objCall == null ? empty() : ObservableScalarXMap.a(objCall, oVar);
    }

    public final <R> k<R> concatMapEager(lg.o<? super T, ? extends p<? extends R>> oVar, int i, int i2) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "maxConcurrency");
        ng.a.f(i2, "prefetch");
        return bh.a.n(new ObservableConcatMapEager(this, oVar, ErrorMode.IMMEDIATE, i, i2));
    }

    public final <R> k<R> concatMapEagerDelayError(lg.o<? super T, ? extends p<? extends R>> oVar, int i, int i2, boolean z) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "maxConcurrency");
        ng.a.f(i2, "prefetch");
        return bh.a.n(new ObservableConcatMapEager(this, oVar, z ? ErrorMode.END : ErrorMode.BOUNDARY, i, i2));
    }

    public final <R> k<R> concatMapMaybe(lg.o<? super T, ? extends i<? extends R>> oVar, int i) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "prefetch");
        return bh.a.n(new ObservableConcatMapMaybe(this, oVar, ErrorMode.IMMEDIATE, i));
    }

    public final <R> k<R> concatMapMaybeDelayError(lg.o<? super T, ? extends i<? extends R>> oVar, boolean z) {
        return concatMapMaybeDelayError(oVar, z, 2);
    }

    public final <R> k<R> concatMapSingle(lg.o<? super T, ? extends v<? extends R>> oVar, int i) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "prefetch");
        return bh.a.n(new ObservableConcatMapSingle(this, oVar, ErrorMode.IMMEDIATE, i));
    }

    public final <R> k<R> concatMapSingleDelayError(lg.o<? super T, ? extends v<? extends R>> oVar, boolean z) {
        return concatMapSingleDelayError(oVar, z, 2);
    }

    public final t<Boolean> contains(Object obj) {
        ng.a.e(obj, "element is null");
        return any(Functions.h(obj));
    }

    public final t<Long> count() {
        return bh.a.o(new ug.p(this));
    }

    public final k<T> defaultIfEmpty(T t) {
        ng.a.e(t, "defaultItem is null");
        return switchIfEmpty(just(t));
    }

    public final <T2> k<T2> dematerialize() {
        return bh.a.n(new ug.u(this));
    }

    public final <K> k<T> distinct(lg.o<? super T, K> oVar) {
        return distinct(oVar, Functions.f());
    }

    public final <K> k<T> distinctUntilChanged(lg.o<? super T, K> oVar) {
        ng.a.e(oVar, "keySelector is null");
        return bh.a.n(new x(this, oVar, ng.a.d()));
    }

    public final k<T> doAfterNext(lg.g<? super T> gVar) {
        ng.a.e(gVar, "onAfterNext is null");
        return bh.a.n(new y(this, gVar));
    }

    public final k<T> doAfterTerminate(lg.a aVar) {
        ng.a.e(aVar, "onFinally is null");
        return doOnEach(Functions.g(), Functions.g(), Functions.c, aVar);
    }

    public final k<T> doFinally(lg.a aVar) {
        ng.a.e(aVar, "onFinally is null");
        return bh.a.n(new ObservableDoFinally(this, aVar));
    }

    public final k<T> doOnLifecycle(lg.g<? super jg.b> gVar, lg.a aVar) {
        ng.a.e(gVar, "onSubscribe is null");
        ng.a.e(aVar, "onDispose is null");
        return bh.a.n(new a0(this, gVar, aVar));
    }

    public final k<T> doOnSubscribe(lg.g<? super jg.b> gVar) {
        return doOnLifecycle(gVar, Functions.c);
    }

    public final k<T> doOnTerminate(lg.a aVar) {
        ng.a.e(aVar, "onTerminate is null");
        return doOnEach(Functions.g(), Functions.a(aVar), aVar, Functions.c);
    }

    public final t<T> elementAtOrError(long j) {
        if (j >= 0) {
            return bh.a.o(new d0(this, j, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    public final k<T> filter(lg.q<? super T> qVar) {
        ng.a.e(qVar, "predicate is null");
        return bh.a.n(new g0(this, qVar));
    }

    public final t<T> first(T t) {
        return elementAt(0L, t);
    }

    public final g<T> firstElement() {
        return elementAt(0L);
    }

    public final t<T> firstOrError() {
        return elementAtOrError(0L);
    }

    public final <R> k<R> flatMap(lg.o<? super T, ? extends p<? extends R>> oVar, boolean z) {
        return flatMap(oVar, z, Integer.MAX_VALUE);
    }

    public final fg.a flatMapCompletable(lg.o<? super T, ? extends c> oVar, boolean z) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.k(new ObservableFlatMapCompletableCompletable(this, oVar, z));
    }

    public final <R> k<R> flatMapMaybe(lg.o<? super T, ? extends i<? extends R>> oVar, boolean z) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.n(new ObservableFlatMapMaybe(this, oVar, z));
    }

    public final <R> k<R> flatMapSingle(lg.o<? super T, ? extends v<? extends R>> oVar, boolean z) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.n(new ObservableFlatMapSingle(this, oVar, z));
    }

    public final jg.b forEachWhile(lg.q<? super T> qVar, lg.g<? super Throwable> gVar) {
        return forEachWhile(qVar, gVar, Functions.c);
    }

    public final <K> k<zg.b<K, T>> groupBy(lg.o<? super T, ? extends K> oVar, boolean z) {
        return (k<zg.b<K, T>>) groupBy(oVar, Functions.i(), z, bufferSize());
    }

    public final <TRight, TLeftEnd, TRightEnd, R> k<R> groupJoin(p<? extends TRight> pVar, lg.o<? super T, ? extends p<TLeftEnd>> oVar, lg.o<? super TRight, ? extends p<TRightEnd>> oVar2, lg.c<? super T, ? super k<TRight>, ? extends R> cVar) {
        ng.a.e(pVar, "other is null");
        ng.a.e(oVar, "leftEnd is null");
        ng.a.e(oVar2, "rightEnd is null");
        ng.a.e(cVar, "resultSelector is null");
        return bh.a.n(new ObservableGroupJoin(this, pVar, oVar, oVar2, cVar));
    }

    public final k<T> hide() {
        return bh.a.n(new p0(this));
    }

    public final fg.a ignoreElements() {
        return bh.a.k(new r0(this));
    }

    public final <TRight, TLeftEnd, TRightEnd, R> k<R> join(p<? extends TRight> pVar, lg.o<? super T, ? extends p<TLeftEnd>> oVar, lg.o<? super TRight, ? extends p<TRightEnd>> oVar2, lg.c<? super T, ? super TRight, ? extends R> cVar) {
        ng.a.e(pVar, "other is null");
        ng.a.e(oVar, "leftEnd is null");
        ng.a.e(oVar2, "rightEnd is null");
        ng.a.e(cVar, "resultSelector is null");
        return bh.a.n(new ObservableJoin(this, pVar, oVar, oVar2, cVar));
    }

    public final t<T> last(T t) {
        ng.a.e(t, "defaultItem is null");
        return bh.a.o(new u0(this, t));
    }

    public final g<T> lastElement() {
        return bh.a.m(new t0(this));
    }

    public final t<T> lastOrError() {
        return bh.a.o(new u0(this, null));
    }

    public final <R> k<R> lift(o<? extends R, ? super T> oVar) {
        ng.a.e(oVar, "onLift is null");
        return bh.a.n(new v0(this, oVar));
    }

    public final <R> k<R> map(lg.o<? super T, ? extends R> oVar) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.n(new w0(this, oVar));
    }

    public final k<j<T>> materialize() {
        return bh.a.n(new y0(this));
    }

    public final k<T> observeOn(s sVar, boolean z) {
        return observeOn(sVar, z, bufferSize());
    }

    public final <U> k<U> ofType(Class<U> cls) {
        ng.a.e(cls, "clazz is null");
        return filter(Functions.j(cls)).cast(cls);
    }

    public final k<T> onErrorReturn(lg.o<? super Throwable, ? extends T> oVar) {
        ng.a.e(oVar, "valueSupplier is null");
        return bh.a.n(new b1(this, oVar));
    }

    public final k<T> onErrorReturnItem(T t) {
        ng.a.e(t, "item is null");
        return onErrorReturn(Functions.l(t));
    }

    public final k<T> onExceptionResumeNext(p<? extends T> pVar) {
        ng.a.e(pVar, "next is null");
        return bh.a.n(new a1(this, Functions.l(pVar), true));
    }

    public final k<T> onTerminateDetach() {
        return bh.a.n(new ug.v(this));
    }

    public final <R> k<R> publish(lg.o<? super k<T>, ? extends p<R>> oVar) {
        ng.a.e(oVar, "selector is null");
        return bh.a.n(new ObservablePublishSelector(this, oVar));
    }

    public final <R> t<R> reduceWith(Callable<R> callable, lg.c<R, ? super T, R> cVar) {
        ng.a.e(callable, "seedSupplier is null");
        ng.a.e(cVar, "reducer is null");
        return bh.a.o(new e1(this, callable, cVar));
    }

    public final k<T> repeat(long j) {
        if (j >= 0) {
            return j == 0 ? empty() : bh.a.n(new ObservableRepeat(this, j));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j);
    }

    public final k<T> repeatUntil(lg.e eVar) {
        ng.a.e(eVar, "stop is null");
        return bh.a.n(new ObservableRepeatUntil(this, eVar));
    }

    public final k<T> repeatWhen(lg.o<? super k<Object>, ? extends p<?>> oVar) {
        ng.a.e(oVar, "handler is null");
        return bh.a.n(new ObservableRepeatWhen(this, oVar));
    }

    public final <R> k<R> replay(lg.o<? super k<T>, ? extends p<R>> oVar) {
        ng.a.e(oVar, "selector is null");
        return ObservableReplay.i(s0.g(this), oVar);
    }

    public final k<T> retry(lg.d<? super Integer, ? super Throwable> dVar) {
        ng.a.e(dVar, "predicate is null");
        return bh.a.n(new ObservableRetryBiPredicate(this, dVar));
    }

    public final k<T> retryUntil(lg.e eVar) {
        ng.a.e(eVar, "stop is null");
        return retry(TimestampAdjuster.MODE_NO_OFFSET, Functions.t(eVar));
    }

    public final k<T> retryWhen(lg.o<? super k<Throwable>, ? extends p<?>> oVar) {
        ng.a.e(oVar, "handler is null");
        return bh.a.n(new ObservableRetryWhen(this, oVar));
    }

    public final void safeSubscribe(r<? super T> rVar) {
        ng.a.e(rVar, "s is null");
        if (rVar instanceof ah.d) {
            subscribe(rVar);
        } else {
            subscribe(new ah.d(rVar));
        }
    }

    public final k<T> sample(long j, TimeUnit timeUnit, boolean z) {
        return sample(j, timeUnit, dh.a.a(), z);
    }

    public final <R> k<R> scanWith(Callable<R> callable, lg.c<R, ? super T, R> cVar) {
        ng.a.e(callable, "seedSupplier is null");
        ng.a.e(cVar, "accumulator is null");
        return bh.a.n(new g1(this, callable, cVar));
    }

    public final k<T> serialize() {
        return bh.a.n(new h1(this));
    }

    public final t<T> single(T t) {
        ng.a.e(t, "defaultItem is null");
        return bh.a.o(new j1(this, t));
    }

    public final g<T> singleElement() {
        return bh.a.m(new i1(this));
    }

    public final t<T> singleOrError() {
        return bh.a.o(new j1(this, null));
    }

    public final <U> k<T> skipUntil(p<U> pVar) {
        ng.a.e(pVar, "other is null");
        return bh.a.n(new l1(this, pVar));
    }

    public final k<T> skipWhile(lg.q<? super T> qVar) {
        ng.a.e(qVar, "predicate is null");
        return bh.a.n(new m1(this, qVar));
    }

    public final k<T> sorted(Comparator<? super T> comparator) {
        ng.a.e(comparator, "sortFunction is null");
        return toList().r().map(Functions.m(comparator)).flatMapIterable(Functions.i());
    }

    public final k<T> startWith(p<? extends T> pVar) {
        ng.a.e(pVar, "other is null");
        return concatArray(pVar, this);
    }

    public final jg.b subscribe(lg.g<? super T> gVar) {
        return subscribe(gVar, Functions.f, Functions.c, Functions.g());
    }

    public final k<T> subscribeOn(s sVar) {
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ObservableSubscribeOn(this, sVar));
    }

    public final k<T> switchIfEmpty(p<? extends T> pVar) {
        ng.a.e(pVar, "other is null");
        return bh.a.n(new n1(this, pVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> k<R> switchMap(lg.o<? super T, ? extends p<? extends R>> oVar, int i) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "bufferSize");
        if (!(this instanceof og.f)) {
            return bh.a.n(new ObservableSwitchMap(this, oVar, i, false));
        }
        Object objCall = ((og.f) this).call();
        return objCall == null ? empty() : ObservableScalarXMap.a(objCall, oVar);
    }

    public final fg.a switchMapCompletable(lg.o<? super T, ? extends c> oVar) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.k(new ObservableSwitchMapCompletable(this, oVar, false));
    }

    public final fg.a switchMapCompletableDelayError(lg.o<? super T, ? extends c> oVar) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.k(new ObservableSwitchMapCompletable(this, oVar, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> k<R> switchMapDelayError(lg.o<? super T, ? extends p<? extends R>> oVar, int i) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "bufferSize");
        if (!(this instanceof og.f)) {
            return bh.a.n(new ObservableSwitchMap(this, oVar, i, true));
        }
        Object objCall = ((og.f) this).call();
        return objCall == null ? empty() : ObservableScalarXMap.a(objCall, oVar);
    }

    public final <R> k<R> switchMapMaybe(lg.o<? super T, ? extends i<? extends R>> oVar) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.n(new ObservableSwitchMapMaybe(this, oVar, false));
    }

    public final <R> k<R> switchMapMaybeDelayError(lg.o<? super T, ? extends i<? extends R>> oVar) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.n(new ObservableSwitchMapMaybe(this, oVar, true));
    }

    public final <R> k<R> switchMapSingle(lg.o<? super T, ? extends v<? extends R>> oVar) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.n(new ObservableSwitchMapSingle(this, oVar, false));
    }

    public final <R> k<R> switchMapSingleDelayError(lg.o<? super T, ? extends v<? extends R>> oVar) {
        ng.a.e(oVar, "mapper is null");
        return bh.a.n(new ObservableSwitchMapSingle(this, oVar, true));
    }

    public final k<T> takeWhile(lg.q<? super T> qVar) {
        ng.a.e(qVar, "predicate is null");
        return bh.a.n(new r1(this, qVar));
    }

    public final k<T> throttleFirst(long j, TimeUnit timeUnit, s sVar) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ObservableThrottleFirstTimed(this, j, timeUnit, sVar));
    }

    public final k<T> throttleLast(long j, TimeUnit timeUnit, s sVar) {
        return sample(j, timeUnit, sVar);
    }

    public final k<T> throttleLatest(long j, TimeUnit timeUnit, boolean z) {
        return throttleLatest(j, timeUnit, dh.a.a(), z);
    }

    public final k<T> throttleWithTimeout(long j, TimeUnit timeUnit, s sVar) {
        return debounce(j, timeUnit, sVar);
    }

    public final k<dh.b<T>> timeInterval(s sVar) {
        return timeInterval(TimeUnit.MILLISECONDS, sVar);
    }

    public final <V> k<T> timeout(lg.o<? super T, ? extends p<V>> oVar, p<? extends T> pVar) {
        ng.a.e(pVar, "other is null");
        return timeout0(null, oVar, pVar);
    }

    public final k<dh.b<T>> timestamp(s sVar) {
        return timestamp(TimeUnit.MILLISECONDS, sVar);
    }

    public final <R> R to(lg.o<? super k<T>, R> oVar) {
        try {
            return (R) ((lg.o) ng.a.e(oVar, "converter is null")).apply(this);
        } catch (Throwable th) {
            kg.a.b(th);
            throw ExceptionHelper.d(th);
        }
    }

    public final e<T> toFlowable(BackpressureStrategy backpressureStrategy) {
        rg.d dVar = new rg.d(this);
        int i = a.a[backpressureStrategy.ordinal()];
        if (i == 1) {
            return dVar.j();
        }
        if (i == 2) {
            return dVar.k();
        }
        if (i != 3) {
            return i != 4 ? dVar.h() : bh.a.l(new FlowableOnBackpressureError(dVar));
        }
        return dVar;
    }

    public final Future<T> toFuture() {
        return (Future) subscribeWith(new pg.h());
    }

    public final t<List<T>> toList(int i) {
        ng.a.f(i, "capacityHint");
        return bh.a.o(new u1(this, i));
    }

    public final t<List<T>> toSortedList(Comparator<? super T> comparator) {
        ng.a.e(comparator, "comparator is null");
        return toList().h(Functions.m(comparator));
    }

    public final k<T> unsubscribeOn(s sVar) {
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ObservableUnsubscribeOn(this, sVar));
    }

    public final k<k<T>> window(long j, long j2) {
        return window(j, j2, bufferSize());
    }

    public static int bufferSize() {
        return e.b();
    }

    public static <T, R> k<R> combineLatest(Iterable<? extends p<? extends T>> iterable, lg.o<? super Object[], ? extends R> oVar, int i) {
        ng.a.e(iterable, "sources is null");
        ng.a.e(oVar, "combiner is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableCombineLatest(null, iterable, oVar, i << 1, false));
    }

    public static <T, R> k<R> combineLatestDelayError(p<? extends T>[] pVarArr, lg.o<? super Object[], ? extends R> oVar, int i) {
        ng.a.f(i, "bufferSize");
        ng.a.e(oVar, "combiner is null");
        if (pVarArr.length == 0) {
            return empty();
        }
        return bh.a.n(new ObservableCombineLatest(pVarArr, null, oVar, i << 1, true));
    }

    public static <T> k<T> concat(p<? extends p<? extends T>> pVar) {
        return concat(pVar, bufferSize());
    }

    public static <T> k<T> concatDelayError(p<? extends p<? extends T>> pVar) {
        return concatDelayError(pVar, bufferSize(), true);
    }

    public static <T> k<T> concatEager(Iterable<? extends p<? extends T>> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    public static <T> k<T> error(Throwable th) {
        ng.a.e(th, "e is null");
        return error((Callable<? extends Throwable>) Functions.k(th));
    }

    public static <T> k<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        ng.a.e(future, "future is null");
        ng.a.e(timeUnit, "unit is null");
        return bh.a.n(new k0(future, j, timeUnit));
    }

    public static <T> k<T> just(T t, T t2) {
        ng.a.e(t, "The first item is null");
        ng.a.e(t2, "The second item is null");
        return fromArray(t, t2);
    }

    public static <T> k<T> merge(Iterable<? extends p<? extends T>> iterable, int i) {
        return fromIterable(iterable).flatMap(Functions.i(), i);
    }

    public static <T> k<T> mergeDelayError(Iterable<? extends p<? extends T>> iterable, int i) {
        return fromIterable(iterable).flatMap(Functions.i(), true, i);
    }

    public static <T> t<Boolean> sequenceEqual(p<? extends T> pVar, p<? extends T> pVar2, lg.d<? super T, ? super T> dVar, int i) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(dVar, "isEqual is null");
        ng.a.f(i, "bufferSize");
        return bh.a.o(new ObservableSequenceEqualSingle(pVar, pVar2, dVar, i));
    }

    public final void blockingForEach(lg.g<? super T> gVar) {
        Iterator<T> it = blockingIterable().iterator();
        while (it.hasNext()) {
            try {
                gVar.accept(it.next());
            } catch (Throwable th) {
                kg.a.b(th);
                ((jg.b) it).dispose();
                throw ExceptionHelper.d(th);
            }
        }
    }

    public final T blockingSingle(T t) {
        return (T) single(t).d();
    }

    public final void blockingSubscribe(lg.g<? super T> gVar, lg.g<? super Throwable> gVar2) {
        ug.i.c(this, gVar, gVar2, Functions.c);
    }

    public final <U extends Collection<? super T>> k<U> buffer(int i, int i2, Callable<U> callable) {
        ng.a.f(i, "count");
        ng.a.f(i2, "skip");
        ng.a.e(callable, "bufferSupplier is null");
        return bh.a.n(new ObservableBuffer(this, i, i2, callable));
    }

    public final k<T> cache() {
        return ObservableCache.b(this);
    }

    public final k<T> cacheWithInitialCapacity(int i) {
        return ObservableCache.c(this, i);
    }

    public final fg.a concatMapCompletableDelayError(lg.o<? super T, ? extends c> oVar, boolean z, int i) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "prefetch");
        return bh.a.k(new ObservableConcatMapCompletable(this, oVar, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    public final <U> k<U> concatMapIterable(lg.o<? super T, ? extends Iterable<? extends U>> oVar, int i) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "prefetch");
        return (k<U>) concatMap(s0.a(oVar), i);
    }

    public final <R> k<R> concatMapMaybeDelayError(lg.o<? super T, ? extends i<? extends R>> oVar, boolean z, int i) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "prefetch");
        return bh.a.n(new ObservableConcatMapMaybe(this, oVar, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    public final <R> k<R> concatMapSingleDelayError(lg.o<? super T, ? extends v<? extends R>> oVar, boolean z, int i) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "prefetch");
        return bh.a.n(new ObservableConcatMapSingle(this, oVar, z ? ErrorMode.END : ErrorMode.BOUNDARY, i));
    }

    public final k<T> concatWith(v<? extends T> vVar) {
        ng.a.e(vVar, "other is null");
        return bh.a.n(new ObservableConcatWithSingle(this, vVar));
    }

    public final k<T> debounce(long j, TimeUnit timeUnit) {
        return debounce(j, timeUnit, dh.a.a());
    }

    public final k<T> delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, dh.a.a(), false);
    }

    public final k<T> delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, dh.a.a());
    }

    public final <K> k<T> distinct(lg.o<? super T, K> oVar, Callable<? extends Collection<? super K>> callable) {
        ng.a.e(oVar, "keySelector is null");
        ng.a.e(callable, "collectionSupplier is null");
        return bh.a.n(new ug.w(this, oVar, callable));
    }

    public final k<T> doOnComplete(lg.a aVar) {
        return doOnEach(Functions.g(), Functions.g(), aVar, Functions.c);
    }

    public final k<T> doOnDispose(lg.a aVar) {
        return doOnLifecycle(Functions.g(), aVar);
    }

    public final k<T> doOnError(lg.g<? super Throwable> gVar) {
        lg.g<? super T> gVarG = Functions.g();
        lg.a aVar = Functions.c;
        return doOnEach(gVarG, gVar, aVar, aVar);
    }

    public final k<T> doOnNext(lg.g<? super T> gVar) {
        lg.g<? super Throwable> gVarG = Functions.g();
        lg.a aVar = Functions.c;
        return doOnEach(gVar, gVarG, aVar, aVar);
    }

    public final t<T> elementAt(long j, T t) {
        if (j >= 0) {
            ng.a.e(t, "defaultItem is null");
            return bh.a.o(new d0(this, j, t));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    public final <R> k<R> flatMap(lg.o<? super T, ? extends p<? extends R>> oVar, boolean z, int i) {
        return flatMap(oVar, z, i, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <U, V> k<V> flatMapIterable(lg.o<? super T, ? extends Iterable<? extends U>> oVar, lg.c<? super T, ? super U, ? extends V> cVar) {
        ng.a.e(oVar, "mapper is null");
        ng.a.e(cVar, "resultSelector is null");
        return (k<V>) flatMap(s0.a(oVar), cVar, false, bufferSize(), bufferSize());
    }

    public final jg.b forEach(lg.g<? super T> gVar) {
        return subscribe(gVar);
    }

    public final jg.b forEachWhile(lg.q<? super T> qVar, lg.g<? super Throwable> gVar, lg.a aVar) {
        ng.a.e(qVar, "onNext is null");
        ng.a.e(gVar, "onError is null");
        ng.a.e(aVar, "onComplete is null");
        ForEachWhileObserver forEachWhileObserver = new ForEachWhileObserver(qVar, gVar, aVar);
        subscribe(forEachWhileObserver);
        return forEachWhileObserver;
    }

    public final <K, V> k<zg.b<K, V>> groupBy(lg.o<? super T, ? extends K> oVar, lg.o<? super T, ? extends V> oVar2) {
        return groupBy(oVar, oVar2, false, bufferSize());
    }

    public final t<Boolean> isEmpty() {
        return all(Functions.b());
    }

    public final k<T> mergeWith(v<? extends T> vVar) {
        ng.a.e(vVar, "other is null");
        return bh.a.n(new ObservableMergeWithSingle(this, vVar));
    }

    public final k<T> observeOn(s sVar, boolean z, int i) {
        ng.a.e(sVar, "scheduler is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableObserveOn(this, sVar, z, i));
    }

    public final k<T> onErrorResumeNext(p<? extends T> pVar) {
        ng.a.e(pVar, "next is null");
        return onErrorResumeNext(Functions.l(pVar));
    }

    public final <R> t<R> reduce(R r, lg.c<R, ? super T, R> cVar) {
        ng.a.e(r, "seed is null");
        ng.a.e(cVar, "reducer is null");
        return bh.a.o(new d1(this, r, cVar));
    }

    public final k<T> sample(long j, TimeUnit timeUnit, s sVar) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ObservableSampleTimed(this, j, timeUnit, sVar, false));
    }

    public final <R> k<R> scan(R r, lg.c<R, ? super T, R> cVar) {
        ng.a.e(r, "seed is null");
        return scanWith(Functions.k(r), cVar);
    }

    public final k<T> share() {
        return publish().c();
    }

    public final k<T> skip(long j, TimeUnit timeUnit) {
        return skipUntil(timer(j, timeUnit));
    }

    public final k<T> startWithArray(T... tArr) {
        k kVarFromArray = fromArray(tArr);
        if (kVarFromArray == empty()) {
            return bh.a.n(this);
        }
        return concatArray(kVarFromArray, this);
    }

    public final jg.b subscribe(lg.g<? super T> gVar, lg.g<? super Throwable> gVar2) {
        return subscribe(gVar, gVar2, Functions.c, Functions.g());
    }

    public final <E extends r<? super T>> E subscribeWith(E e2) {
        subscribe(e2);
        return e2;
    }

    public final k<T> take(long j, TimeUnit timeUnit) {
        return takeUntil(timer(j, timeUnit));
    }

    public final k<T> takeUntil(lg.q<? super T> qVar) {
        ng.a.e(qVar, "predicate is null");
        return bh.a.n(new q1(this, qVar));
    }

    public final TestObserver<T> test(boolean z) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z) {
            testObserver.dispose();
        }
        subscribe(testObserver);
        return testObserver;
    }

    public final k<T> throttleLatest(long j, TimeUnit timeUnit, s sVar) {
        return throttleLatest(j, timeUnit, sVar, false);
    }

    public final k<dh.b<T>> timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, dh.a.a());
    }

    public final k<dh.b<T>> timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, dh.a.a());
    }

    public final <K, V> t<Map<K, V>> toMap(lg.o<? super T, ? extends K> oVar, lg.o<? super T, ? extends V> oVar2) {
        ng.a.e(oVar, "keySelector is null");
        ng.a.e(oVar2, "valueSelector is null");
        return (t<Map<K, V>>) collect(HashMapSupplier.asCallable(), Functions.E(oVar, oVar2));
    }

    public final k<k<T>> window(long j, long j2, int i) {
        ng.a.g(j, "count");
        ng.a.g(j2, "skip");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableWindow(this, j, j2, i));
    }

    public static <T> k<T> concat(p<? extends p<? extends T>> pVar, int i) {
        ng.a.e(pVar, "sources is null");
        ng.a.f(i, "prefetch");
        return bh.a.n(new ObservableConcatMap(pVar, Functions.i(), i, ErrorMode.IMMEDIATE));
    }

    public static <T> k<T> concatDelayError(p<? extends p<? extends T>> pVar, int i, boolean z) {
        ng.a.e(pVar, "sources is null");
        ng.a.f(i, "prefetch is null");
        return bh.a.n(new ObservableConcatMap(pVar, Functions.i(), i, z ? ErrorMode.END : ErrorMode.BOUNDARY));
    }

    public static <T> k<T> concatEager(Iterable<? extends p<? extends T>> iterable, int i, int i2) {
        return fromIterable(iterable).concatMapEagerDelayError(Functions.i(), i, i2, false);
    }

    public static <T> k<T> merge(p<? extends p<? extends T>> pVar) {
        ng.a.e(pVar, "sources is null");
        return bh.a.n(new ObservableFlatMap(pVar, Functions.i(), false, Integer.MAX_VALUE, bufferSize()));
    }

    public static <T> k<T> mergeDelayError(p<? extends p<? extends T>> pVar) {
        ng.a.e(pVar, "sources is null");
        return bh.a.n(new ObservableFlatMap(pVar, Functions.i(), true, Integer.MAX_VALUE, bufferSize()));
    }

    public static <T> k<T> switchOnNext(p<? extends p<? extends T>> pVar) {
        return switchOnNext(pVar, bufferSize());
    }

    private <U, V> k<T> timeout0(p<U> pVar, lg.o<? super T, ? extends p<V>> oVar, p<? extends T> pVar2) {
        ng.a.e(oVar, "itemTimeoutIndicator is null");
        return bh.a.n(new ObservableTimeout(this, pVar, oVar, pVar2));
    }

    public static <T, R> k<R> zip(p<? extends p<? extends T>> pVar, lg.o<? super Object[], ? extends R> oVar) {
        ng.a.e(oVar, "zipper is null");
        ng.a.e(pVar, "sources is null");
        return bh.a.n(new t1(pVar, 16).flatMap(s0.n(oVar)));
    }

    public final void blockingSubscribe(lg.g<? super T> gVar, lg.g<? super Throwable> gVar2, lg.a aVar) {
        ug.i.c(this, gVar, gVar2, aVar);
    }

    public final k<T> debounce(long j, TimeUnit timeUnit, s sVar) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ObservableDebounceTimed(this, j, timeUnit, sVar));
    }

    public final k<T> delay(long j, TimeUnit timeUnit, boolean z) {
        return delay(j, timeUnit, dh.a.a(), z);
    }

    public final k<T> delaySubscription(long j, TimeUnit timeUnit, s sVar) {
        return delaySubscription(timer(j, timeUnit, sVar));
    }

    public final k<T> distinctUntilChanged(lg.d<? super T, ? super T> dVar) {
        ng.a.e(dVar, "comparer is null");
        return bh.a.n(new x(this, Functions.i(), dVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> k<R> flatMap(lg.o<? super T, ? extends p<? extends R>> oVar, boolean z, int i, int i2) {
        ng.a.e(oVar, "mapper is null");
        ng.a.f(i, "maxConcurrency");
        ng.a.f(i2, "bufferSize");
        if (this instanceof og.f) {
            Object objCall = ((og.f) this).call();
            if (objCall == null) {
                return empty();
            }
            return ObservableScalarXMap.a(objCall, oVar);
        }
        return bh.a.n(new ObservableFlatMap(this, oVar, z, i, i2));
    }

    public final <K, V> k<zg.b<K, V>> groupBy(lg.o<? super T, ? extends K> oVar, lg.o<? super T, ? extends V> oVar2, boolean z) {
        return groupBy(oVar, oVar2, z, bufferSize());
    }

    public final <R> k<R> replay(lg.o<? super k<T>, ? extends p<R>> oVar, int i) {
        ng.a.e(oVar, "selector is null");
        ng.a.f(i, "bufferSize");
        return ObservableReplay.i(s0.h(this, i), oVar);
    }

    public final k<T> retry(long j) {
        return retry(j, Functions.c());
    }

    public final k<T> skip(long j, TimeUnit timeUnit, s sVar) {
        return skipUntil(timer(j, timeUnit, sVar));
    }

    public final k<T> skipLast(long j, TimeUnit timeUnit) {
        return skipLast(j, timeUnit, dh.a.c(), false, bufferSize());
    }

    public final k<T> startWith(T t) {
        ng.a.e(t, "item is null");
        return concatArray(just(t), this);
    }

    public final jg.b subscribe(lg.g<? super T> gVar, lg.g<? super Throwable> gVar2, lg.a aVar) {
        return subscribe(gVar, gVar2, aVar, Functions.g());
    }

    public final k<T> take(long j, TimeUnit timeUnit, s sVar) {
        return takeUntil(timer(j, timeUnit, sVar));
    }

    public final k<T> throttleLatest(long j, TimeUnit timeUnit, s sVar, boolean z) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ObservableThrottleLatest(this, j, timeUnit, sVar, z));
    }

    public final k<dh.b<T>> timeInterval(TimeUnit timeUnit, s sVar) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new s1(this, timeUnit, sVar));
    }

    public final k<T> timeout(long j, TimeUnit timeUnit) {
        return timeout0(j, timeUnit, null, dh.a.a());
    }

    public final k<dh.b<T>> timestamp(TimeUnit timeUnit, s sVar) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return (k<dh.b<T>>) map(Functions.u(timeUnit, sVar));
    }

    public final <U extends Collection<? super T>> t<U> toList(Callable<U> callable) {
        ng.a.e(callable, "collectionSupplier is null");
        return bh.a.o(new u1(this, callable));
    }

    public final t<List<T>> toSortedList(Comparator<? super T> comparator, int i) {
        ng.a.e(comparator, "comparator is null");
        return toList(i).h(Functions.m(comparator));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T1, T2, R> k<R> withLatestFrom(p<T1> pVar, p<T2> pVar2, lg.h<? super T, ? super T1, ? super T2, R> hVar) {
        ng.a.e(pVar, "o1 is null");
        ng.a.e(pVar2, "o2 is null");
        ng.a.e(hVar, "combiner is null");
        return withLatestFrom((p<?>[]) new p[]{pVar, pVar2}, Functions.w(hVar));
    }

    public final <U, R> k<R> zipWith(p<? extends U> pVar, lg.c<? super T, ? super U, ? extends R> cVar) {
        ng.a.e(pVar, "other is null");
        return zip(this, pVar, cVar);
    }

    public static <T, S> k<T> generate(Callable<S> callable, lg.b<S, d<T>> bVar) {
        ng.a.e(bVar, "generator  is null");
        return generate(callable, s0.l(bVar), Functions.g());
    }

    public static k<Long> interval(long j, TimeUnit timeUnit) {
        return interval(j, j, timeUnit, dh.a.a());
    }

    public final T blockingFirst(T t) {
        pg.d dVar = new pg.d();
        subscribe(dVar);
        T t2 = (T) dVar.a();
        return t2 != null ? t2 : t;
    }

    public final T blockingLast(T t) {
        pg.e eVar = new pg.e();
        subscribe(eVar);
        T t2 = (T) eVar.a();
        return t2 != null ? t2 : t;
    }

    public final void blockingSubscribe(r<? super T> rVar) {
        ug.i.b(this, rVar);
    }

    public final k<T> concatWith(i<? extends T> iVar) {
        ng.a.e(iVar, "other is null");
        return bh.a.n(new ObservableConcatWithMaybe(this, iVar));
    }

    public final k<T> delay(long j, TimeUnit timeUnit, s sVar) {
        return delay(j, timeUnit, sVar, false);
    }

    public final <K, V> k<zg.b<K, V>> groupBy(lg.o<? super T, ? extends K> oVar, lg.o<? super T, ? extends V> oVar2, boolean z, int i) {
        ng.a.e(oVar, "keySelector is null");
        ng.a.e(oVar2, "valueSelector is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableGroupBy(this, oVar, oVar2, i, z));
    }

    public final k<T> mergeWith(i<? extends T> iVar) {
        ng.a.e(iVar, "other is null");
        return bh.a.n(new ObservableMergeWithMaybe(this, iVar));
    }

    public final k<T> retry(long j, lg.q<? super Throwable> qVar) {
        if (j >= 0) {
            ng.a.e(qVar, "predicate is null");
            return bh.a.n(new ObservableRetryPredicate(this, j, qVar));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j);
    }

    public final k<T> skipLast(long j, TimeUnit timeUnit, boolean z) {
        return skipLast(j, timeUnit, dh.a.c(), z, bufferSize());
    }

    public final jg.b subscribe(lg.g<? super T> gVar, lg.g<? super Throwable> gVar2, lg.a aVar, lg.g<? super jg.b> gVar3) {
        ng.a.e(gVar, "onNext is null");
        ng.a.e(gVar2, "onError is null");
        ng.a.e(aVar, "onComplete is null");
        ng.a.e(gVar3, "onSubscribe is null");
        LambdaObserver lambdaObserver = new LambdaObserver(gVar, gVar2, aVar, gVar3);
        subscribe(lambdaObserver);
        return lambdaObserver;
    }

    public final k<T> takeLast(long j, long j2, TimeUnit timeUnit) {
        return takeLast(j, j2, timeUnit, dh.a.c(), false, bufferSize());
    }

    public final k<T> timeout(long j, TimeUnit timeUnit, p<? extends T> pVar) {
        ng.a.e(pVar, "other is null");
        return timeout0(j, timeUnit, pVar, dh.a.a());
    }

    public final <K, V> t<Map<K, Collection<V>>> toMultimap(lg.o<? super T, ? extends K> oVar, lg.o<? super T, ? extends V> oVar2) {
        return toMultimap(oVar, oVar2, HashMapSupplier.asCallable(), ArrayListSupplier.asFunction());
    }

    public static <T> k<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit, s sVar) {
        ng.a.e(sVar, "scheduler is null");
        return fromFuture(future, j, timeUnit).subscribeOn(sVar);
    }

    public static k<Long> interval(long j, TimeUnit timeUnit, s sVar) {
        return interval(j, j, timeUnit, sVar);
    }

    public static <T> k<T> just(T t, T t2, T t3) {
        ng.a.e(t, "The first item is null");
        ng.a.e(t2, "The second item is null");
        ng.a.e(t3, "The third item is null");
        return fromArray(t, t2, t3);
    }

    public static <T> k<T> merge(p<? extends p<? extends T>> pVar, int i) {
        ng.a.e(pVar, "sources is null");
        ng.a.f(i, "maxConcurrency");
        return bh.a.n(new ObservableFlatMap(pVar, Functions.i(), false, i, bufferSize()));
    }

    public static <T> k<T> mergeDelayError(p<? extends p<? extends T>> pVar, int i) {
        ng.a.e(pVar, "sources is null");
        ng.a.f(i, "maxConcurrency");
        return bh.a.n(new ObservableFlatMap(pVar, Functions.i(), true, i, bufferSize()));
    }

    public final k<T> delay(long j, TimeUnit timeUnit, s sVar, boolean z) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ug.s(this, j, timeUnit, sVar, z));
    }

    public final k<T> doOnEach(lg.g<? super j<T>> gVar) {
        ng.a.e(gVar, "consumer is null");
        return doOnEach(Functions.r(gVar), Functions.q(gVar), Functions.p(gVar), Functions.c);
    }

    public final k<T> sample(long j, TimeUnit timeUnit, s sVar, boolean z) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return bh.a.n(new ObservableSampleTimed(this, j, timeUnit, sVar, z));
    }

    public final k<T> skipLast(long j, TimeUnit timeUnit, s sVar) {
        return skipLast(j, timeUnit, sVar, false, bufferSize());
    }

    public final k<T> takeLast(long j, long j2, TimeUnit timeUnit, s sVar) {
        return takeLast(j, j2, timeUnit, sVar, false, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> t<Map<K, V>> toMap(lg.o<? super T, ? extends K> oVar, lg.o<? super T, ? extends V> oVar2, Callable<? extends Map<K, V>> callable) {
        ng.a.e(oVar, "keySelector is null");
        ng.a.e(oVar2, "valueSelector is null");
        ng.a.e(callable, "mapSupplier is null");
        return (t<Map<K, V>>) collect(callable, Functions.E(oVar, oVar2));
    }

    public final t<List<T>> toSortedList(int i) {
        return toSortedList(Functions.o(), i);
    }

    public final <U, R> k<R> zipWith(p<? extends U> pVar, lg.c<? super T, ? super U, ? extends R> cVar, boolean z) {
        return zip(this, pVar, cVar, z);
    }

    public static <T, R> k<R> combineLatest(p<? extends T>[] pVarArr, lg.o<? super Object[], ? extends R> oVar) {
        return combineLatest(pVarArr, oVar, bufferSize());
    }

    public static <T> k<T> concat(p<? extends T> pVar, p<? extends T> pVar2) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        return concatArray(pVar, pVar2);
    }

    public static <T, S> k<T> generate(Callable<S> callable, lg.b<S, d<T>> bVar, lg.g<? super S> gVar) {
        ng.a.e(bVar, "generator  is null");
        return generate(callable, s0.l(bVar), gVar);
    }

    public final <U extends Collection<? super T>> k<U> buffer(int i, Callable<U> callable) {
        return buffer(i, i, callable);
    }

    public final k<T> concatWith(c cVar) {
        ng.a.e(cVar, "other is null");
        return bh.a.n(new ObservableConcatWithCompletable(this, cVar));
    }

    public final k<T> mergeWith(c cVar) {
        ng.a.e(cVar, "other is null");
        return bh.a.n(new ObservableMergeWithCompletable(this, cVar));
    }

    public final <R> k<R> replay(lg.o<? super k<T>, ? extends p<R>> oVar, int i, long j, TimeUnit timeUnit) {
        return replay(oVar, i, j, timeUnit, dh.a.a());
    }

    public final k<T> skipLast(long j, TimeUnit timeUnit, s sVar, boolean z) {
        return skipLast(j, timeUnit, sVar, z, bufferSize());
    }

    public final k<T> takeLast(long j, long j2, TimeUnit timeUnit, s sVar, boolean z, int i) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        ng.a.f(i, "bufferSize");
        if (j >= 0) {
            return bh.a.n(new ObservableTakeLastTimed(this, j, j2, timeUnit, sVar, i, z));
        }
        throw new IndexOutOfBoundsException("count >= 0 required but it was " + j);
    }

    public final k<T> timeout(long j, TimeUnit timeUnit, s sVar, p<? extends T> pVar) {
        ng.a.e(pVar, "other is null");
        return timeout0(j, timeUnit, pVar, sVar);
    }

    public final k<k<T>> window(long j, long j2, TimeUnit timeUnit) {
        return window(j, j2, timeUnit, dh.a.a(), bufferSize());
    }

    public final <U, R> k<R> zipWith(p<? extends U> pVar, lg.c<? super T, ? super U, ? extends R> cVar, boolean z, int i) {
        return zip(this, pVar, cVar, z, i);
    }

    public static <T, R> k<R> combineLatest(p<? extends T>[] pVarArr, lg.o<? super Object[], ? extends R> oVar, int i) {
        ng.a.e(pVarArr, "sources is null");
        if (pVarArr.length == 0) {
            return empty();
        }
        ng.a.e(oVar, "combiner is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableCombineLatest(pVarArr, null, oVar, i << 1, false));
    }

    public static <T, R> k<R> combineLatestDelayError(Iterable<? extends p<? extends T>> iterable, lg.o<? super Object[], ? extends R> oVar) {
        return combineLatestDelayError(iterable, oVar, bufferSize());
    }

    public static <T> t<Boolean> sequenceEqual(p<? extends T> pVar, p<? extends T> pVar2, int i) {
        return sequenceEqual(pVar, pVar2, ng.a.d(), i);
    }

    public final k<List<T>> buffer(long j, long j2, TimeUnit timeUnit) {
        return (k<List<T>>) buffer(j, j2, timeUnit, dh.a.a(), ArrayListSupplier.asCallable());
    }

    public final <R> k<R> replay(lg.o<? super k<T>, ? extends p<R>> oVar, int i, long j, TimeUnit timeUnit, s sVar) {
        ng.a.e(oVar, "selector is null");
        ng.a.f(i, "bufferSize");
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return ObservableReplay.i(s0.i(this, i, j, timeUnit, sVar), oVar);
    }

    public final k<T> retry(lg.q<? super Throwable> qVar) {
        return retry(TimestampAdjuster.MODE_NO_OFFSET, qVar);
    }

    public final k<T> skipLast(long j, TimeUnit timeUnit, s sVar, boolean z, int i) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableSkipLastTimed(this, j, timeUnit, sVar, i << 1, z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> t<Map<K, Collection<V>>> toMultimap(lg.o<? super T, ? extends K> oVar, lg.o<? super T, ? extends V> oVar2, Callable<? extends Map<K, Collection<V>>> callable, lg.o<? super K, ? extends Collection<? super V>> oVar3) {
        ng.a.e(oVar, "keySelector is null");
        ng.a.e(oVar2, "valueSelector is null");
        ng.a.e(callable, "mapSupplier is null");
        ng.a.e(oVar3, "collectionFactory is null");
        return (t<Map<K, Collection<V>>>) collect(callable, Functions.F(oVar, oVar2, oVar3));
    }

    public final k<k<T>> window(long j, long j2, TimeUnit timeUnit, s sVar) {
        return window(j, j2, timeUnit, sVar, bufferSize());
    }

    public static <T, R> k<R> combineLatestDelayError(Iterable<? extends p<? extends T>> iterable, lg.o<? super Object[], ? extends R> oVar, int i) {
        ng.a.e(iterable, "sources is null");
        ng.a.e(oVar, "combiner is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableCombineLatest(null, iterable, oVar, i << 1, true));
    }

    public static <T> k<T> fromFuture(Future<? extends T> future, s sVar) {
        ng.a.e(sVar, "scheduler is null");
        return fromFuture(future).subscribeOn(sVar);
    }

    public static <T, S> k<T> generate(Callable<S> callable, lg.c<S, d<T>, S> cVar) {
        return generate(callable, cVar, Functions.g());
    }

    public static <T> k<T> merge(p<? extends T> pVar, p<? extends T> pVar2) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        return fromArray(pVar, pVar2).flatMap(Functions.i(), false, 2);
    }

    public static <T> k<T> mergeDelayError(p<? extends T> pVar, p<? extends T> pVar2) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        return fromArray(pVar, pVar2).flatMap(Functions.i(), true, 2);
    }

    public static <T1, T2, R> k<R> zip(p<? extends T1> pVar, p<? extends T2> pVar2, lg.c<? super T1, ? super T2, ? extends R> cVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        return zipArray(Functions.v(cVar), false, bufferSize(), pVar, pVar2);
    }

    public final k<List<T>> buffer(long j, long j2, TimeUnit timeUnit, s sVar) {
        return (k<List<T>>) buffer(j, j2, timeUnit, sVar, ArrayListSupplier.asCallable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <U, V> k<T> delay(p<U> pVar, lg.o<? super T, ? extends p<V>> oVar) {
        return delaySubscription(pVar).delay(oVar);
    }

    public final <U> k<T> sample(p<U> pVar) {
        ng.a.e(pVar, "sampler is null");
        return bh.a.n(new ObservableSampleWithObservable(this, pVar, false));
    }

    public final k<T> timeout(long j, TimeUnit timeUnit, s sVar) {
        return timeout0(j, timeUnit, null, sVar);
    }

    public final k<k<T>> window(long j, long j2, TimeUnit timeUnit, s sVar, int i) {
        ng.a.g(j, "timespan");
        ng.a.g(j2, "timeskip");
        ng.a.f(i, "bufferSize");
        ng.a.e(sVar, "scheduler is null");
        ng.a.e(timeUnit, "unit is null");
        return bh.a.n(new w1(this, j, j2, timeUnit, sVar, TimestampAdjuster.MODE_NO_OFFSET, i, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T1, T2, T3, R> k<R> withLatestFrom(p<T1> pVar, p<T2> pVar2, p<T3> pVar3, lg.i<? super T, ? super T1, ? super T2, ? super T3, R> iVar) {
        ng.a.e(pVar, "o1 is null");
        ng.a.e(pVar2, "o2 is null");
        ng.a.e(pVar3, "o3 is null");
        ng.a.e(iVar, "combiner is null");
        return withLatestFrom((p<?>[]) new p[]{pVar, pVar2, pVar3}, Functions.x(iVar));
    }

    public static <T> k<T> concat(p<? extends T> pVar, p<? extends T> pVar2, p<? extends T> pVar3) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        return concatArray(pVar, pVar2, pVar3);
    }

    public static <T, S> k<T> generate(Callable<S> callable, lg.c<S, d<T>, S> cVar, lg.g<? super S> gVar) {
        ng.a.e(callable, "initialState is null");
        ng.a.e(cVar, "generator  is null");
        ng.a.e(gVar, "disposeState is null");
        return bh.a.n(new o0(callable, cVar, gVar));
    }

    public static <T> k<T> just(T t, T t2, T t3, T t4) {
        ng.a.e(t, "The first item is null");
        ng.a.e(t2, "The second item is null");
        ng.a.e(t3, "The third item is null");
        ng.a.e(t4, "The fourth item is null");
        return fromArray(t, t2, t3, t4);
    }

    public final <U extends Collection<? super T>> k<U> buffer(long j, long j2, TimeUnit timeUnit, s sVar, Callable<U> callable) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        ng.a.e(callable, "bufferSupplier is null");
        return bh.a.n(new ug.l(this, j, j2, timeUnit, sVar, callable, Integer.MAX_VALUE, false));
    }

    public final <U, V> k<T> timeout(p<U> pVar, lg.o<? super T, ? extends p<V>> oVar) {
        ng.a.e(pVar, "firstTimeoutIndicator is null");
        return timeout0(pVar, oVar, null);
    }

    public final k<T> doOnEach(r<? super T> rVar) {
        ng.a.e(rVar, "observer is null");
        return doOnEach(s0.f(rVar), s0.e(rVar), s0.d(rVar), Functions.c);
    }

    public final <U> k<T> sample(p<U> pVar, boolean z) {
        ng.a.e(pVar, "sampler is null");
        return bh.a.n(new ObservableSampleWithObservable(this, pVar, z));
    }

    public final void subscribe(r<? super T> rVar) {
        ng.a.e(rVar, "observer is null");
        try {
            r<? super T> rVarX = bh.a.x(this, rVar);
            ng.a.e(rVarX, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(rVarX);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th) {
            kg.a.b(th);
            bh.a.s(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public static <T> k<T> merge(p<? extends T> pVar, p<? extends T> pVar2, p<? extends T> pVar3) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        return fromArray(pVar, pVar2, pVar3).flatMap(Functions.i(), false, 3);
    }

    public static <T> k<T> mergeDelayError(p<? extends T> pVar, p<? extends T> pVar2, p<? extends T> pVar3) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        return fromArray(pVar, pVar2, pVar3).flatMap(Functions.i(), true, 3);
    }

    public static <T1, T2, R> k<R> zip(p<? extends T1> pVar, p<? extends T2> pVar2, lg.c<? super T1, ? super T2, ? extends R> cVar, boolean z) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        return zipArray(Functions.v(cVar), z, bufferSize(), pVar, pVar2);
    }

    public final <R> k<R> flatMap(lg.o<? super T, ? extends p<? extends R>> oVar, lg.o<? super Throwable, ? extends p<? extends R>> oVar2, Callable<? extends p<? extends R>> callable) {
        ng.a.e(oVar, "onNextMapper is null");
        ng.a.e(oVar2, "onErrorMapper is null");
        ng.a.e(callable, "onCompleteSupplier is null");
        return merge(new x0(this, oVar, oVar2, callable));
    }

    public final k<T> takeLast(long j, TimeUnit timeUnit) {
        return takeLast(j, timeUnit, dh.a.c(), false, bufferSize());
    }

    public final <U, V> k<T> timeout(p<U> pVar, lg.o<? super T, ? extends p<V>> oVar, p<? extends T> pVar2) {
        ng.a.e(pVar, "firstTimeoutIndicator is null");
        ng.a.e(pVar2, "other is null");
        return timeout0(pVar, oVar, pVar2);
    }

    public final k<T> takeLast(long j, TimeUnit timeUnit, boolean z) {
        return takeLast(j, timeUnit, dh.a.c(), z, bufferSize());
    }

    public final <K, V> t<Map<K, Collection<V>>> toMultimap(lg.o<? super T, ? extends K> oVar, lg.o<? super T, ? extends V> oVar2, Callable<Map<K, Collection<V>>> callable) {
        return toMultimap(oVar, oVar2, callable, ArrayListSupplier.asFunction());
    }

    public static <T1, T2, R> k<R> combineLatest(p<? extends T1> pVar, p<? extends T2> pVar2, lg.c<? super T1, ? super T2, ? extends R> cVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        return combineLatest(Functions.v(cVar), bufferSize(), pVar, pVar2);
    }

    public static <T> k<T> concat(p<? extends T> pVar, p<? extends T> pVar2, p<? extends T> pVar3, p<? extends T> pVar4) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        return concatArray(pVar, pVar2, pVar3, pVar4);
    }

    public final k<List<T>> buffer(long j, TimeUnit timeUnit) {
        return buffer(j, timeUnit, dh.a.a(), Integer.MAX_VALUE);
    }

    public final <R> k<R> replay(lg.o<? super k<T>, ? extends p<R>> oVar, int i, s sVar) {
        ng.a.e(oVar, "selector is null");
        ng.a.e(sVar, "scheduler is null");
        ng.a.f(i, "bufferSize");
        return ObservableReplay.i(s0.h(this, i), s0.k(oVar, sVar));
    }

    public final k<T> takeLast(long j, TimeUnit timeUnit, s sVar) {
        return takeLast(j, timeUnit, sVar, false, bufferSize());
    }

    public static <T> k<T> just(T t, T t2, T t3, T t4, T t5) {
        ng.a.e(t, "The first item is null");
        ng.a.e(t2, "The second item is null");
        ng.a.e(t3, "The third item is null");
        ng.a.e(t4, "The fourth item is null");
        ng.a.e(t5, "The fifth item is null");
        return fromArray(t, t2, t3, t4, t5);
    }

    public static <T1, T2, R> k<R> zip(p<? extends T1> pVar, p<? extends T2> pVar2, lg.c<? super T1, ? super T2, ? extends R> cVar, boolean z, int i) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        return zipArray(Functions.v(cVar), z, i, pVar, pVar2);
    }

    public final k<List<T>> buffer(long j, TimeUnit timeUnit, int i) {
        return buffer(j, timeUnit, dh.a.a(), i);
    }

    public final k<T> takeLast(long j, TimeUnit timeUnit, s sVar, boolean z) {
        return takeLast(j, timeUnit, sVar, z, bufferSize());
    }

    public final k<k<T>> window(long j, TimeUnit timeUnit) {
        return window(j, timeUnit, dh.a.a(), TimestampAdjuster.MODE_NO_OFFSET, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T1, T2, T3, T4, R> k<R> withLatestFrom(p<T1> pVar, p<T2> pVar2, p<T3> pVar3, p<T4> pVar4, lg.j<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> jVar) {
        ng.a.e(pVar, "o1 is null");
        ng.a.e(pVar2, "o2 is null");
        ng.a.e(pVar3, "o3 is null");
        ng.a.e(pVar4, "o4 is null");
        ng.a.e(jVar, "combiner is null");
        return withLatestFrom((p<?>[]) new p[]{pVar, pVar2, pVar3, pVar4}, Functions.y(jVar));
    }

    public static <T> k<T> merge(p<? extends T> pVar, p<? extends T> pVar2, p<? extends T> pVar3, p<? extends T> pVar4) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        return fromArray(pVar, pVar2, pVar3, pVar4).flatMap(Functions.i(), false, 4);
    }

    public static <T> k<T> mergeDelayError(p<? extends T> pVar, p<? extends T> pVar2, p<? extends T> pVar3, p<? extends T> pVar4) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        return fromArray(pVar, pVar2, pVar3, pVar4).flatMap(Functions.i(), true, 4);
    }

    public final k<List<T>> buffer(long j, TimeUnit timeUnit, s sVar, int i) {
        return (k<List<T>>) buffer(j, timeUnit, sVar, i, ArrayListSupplier.asCallable(), false);
    }

    public final <R> k<R> flatMap(lg.o<? super T, ? extends p<? extends R>> oVar, lg.o<Throwable, ? extends p<? extends R>> oVar2, Callable<? extends p<? extends R>> callable, int i) {
        ng.a.e(oVar, "onNextMapper is null");
        ng.a.e(oVar2, "onErrorMapper is null");
        ng.a.e(callable, "onCompleteSupplier is null");
        return merge(new x0(this, oVar, oVar2, callable), i);
    }

    public final k<T> takeLast(long j, TimeUnit timeUnit, s sVar, boolean z, int i) {
        return takeLast(TimestampAdjuster.MODE_NO_OFFSET, j, timeUnit, sVar, z, i);
    }

    public final k<k<T>> window(long j, TimeUnit timeUnit, long j2) {
        return window(j, timeUnit, dh.a.a(), j2, false);
    }

    public static <T1, T2, T3, R> k<R> combineLatest(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, lg.h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        return combineLatest(Functions.w(hVar), bufferSize(), pVar, pVar2, pVar3);
    }

    public final <U extends Collection<? super T>> k<U> buffer(long j, TimeUnit timeUnit, s sVar, int i, Callable<U> callable, boolean z) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        ng.a.e(callable, "bufferSupplier is null");
        ng.a.f(i, "count");
        return bh.a.n(new ug.l(this, j, j, timeUnit, sVar, callable, i, z));
    }

    public final k<k<T>> window(long j, TimeUnit timeUnit, long j2, boolean z) {
        return window(j, timeUnit, dh.a.a(), j2, z);
    }

    public static <T1, T2, T3, R> k<R> zip(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, lg.h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        return zipArray(Functions.w(hVar), false, bufferSize(), pVar, pVar2, pVar3);
    }

    public final k<k<T>> window(long j, TimeUnit timeUnit, s sVar) {
        return window(j, timeUnit, sVar, TimestampAdjuster.MODE_NO_OFFSET, false);
    }

    public final k<k<T>> window(long j, TimeUnit timeUnit, s sVar, long j2) {
        return window(j, timeUnit, sVar, j2, false);
    }

    public final <R> k<R> flatMap(lg.o<? super T, ? extends p<? extends R>> oVar, int i) {
        return flatMap((lg.o) oVar, false, i, bufferSize());
    }

    public final <R> k<R> replay(lg.o<? super k<T>, ? extends p<R>> oVar, long j, TimeUnit timeUnit) {
        return replay(oVar, j, timeUnit, dh.a.a());
    }

    public final k<k<T>> window(long j, TimeUnit timeUnit, s sVar, long j2, boolean z) {
        return window(j, timeUnit, sVar, j2, z, bufferSize());
    }

    public static <T1, T2, T3, T4, R> k<R> combineLatest(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, lg.i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        return combineLatest(Functions.x(iVar), bufferSize(), pVar, pVar2, pVar3, pVar4);
    }

    public static <T> k<T> just(T t, T t2, T t3, T t4, T t5, T t6) {
        ng.a.e(t, "The first item is null");
        ng.a.e(t2, "The second item is null");
        ng.a.e(t3, "The third item is null");
        ng.a.e(t4, "The fourth item is null");
        ng.a.e(t5, "The fifth item is null");
        ng.a.e(t6, "The sixth item is null");
        return fromArray(t, t2, t3, t4, t5, t6);
    }

    public final <U, R> k<R> flatMap(lg.o<? super T, ? extends p<? extends U>> oVar, lg.c<? super T, ? super U, ? extends R> cVar) {
        return flatMap(oVar, cVar, false, bufferSize(), bufferSize());
    }

    public final <R> k<R> replay(lg.o<? super k<T>, ? extends p<R>> oVar, long j, TimeUnit timeUnit, s sVar) {
        ng.a.e(oVar, "selector is null");
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return ObservableReplay.i(s0.j(this, j, timeUnit, sVar), oVar);
    }

    public final k<k<T>> window(long j, TimeUnit timeUnit, s sVar, long j2, boolean z, int i) {
        ng.a.f(i, "bufferSize");
        ng.a.e(sVar, "scheduler is null");
        ng.a.e(timeUnit, "unit is null");
        ng.a.g(j2, "count");
        return bh.a.n(new w1(this, j, j, timeUnit, sVar, j2, i, z));
    }

    public static <T1, T2, T3, T4, R> k<R> zip(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, lg.i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        return zipArray(Functions.x(iVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4);
    }

    public final k<List<T>> buffer(long j, TimeUnit timeUnit, s sVar) {
        return (k<List<T>>) buffer(j, timeUnit, sVar, Integer.MAX_VALUE, ArrayListSupplier.asCallable(), false);
    }

    public final <U, R> k<R> flatMap(lg.o<? super T, ? extends p<? extends U>> oVar, lg.c<? super T, ? super U, ? extends R> cVar, boolean z) {
        return flatMap(oVar, cVar, z, bufferSize(), bufferSize());
    }

    public final <R> k<R> withLatestFrom(p<?>[] pVarArr, lg.o<? super Object[], R> oVar) {
        ng.a.e(pVarArr, "others is null");
        ng.a.e(oVar, "combiner is null");
        return bh.a.n(new ObservableWithLatestFromMany(this, pVarArr, oVar));
    }

    public final <TOpening, TClosing> k<List<T>> buffer(p<? extends TOpening> pVar, lg.o<? super TOpening, ? extends p<? extends TClosing>> oVar) {
        return (k<List<T>>) buffer(pVar, oVar, ArrayListSupplier.asCallable());
    }

    public final <U, R> k<R> flatMap(lg.o<? super T, ? extends p<? extends U>> oVar, lg.c<? super T, ? super U, ? extends R> cVar, boolean z, int i) {
        return flatMap(oVar, cVar, z, i, bufferSize());
    }

    public final <TOpening, TClosing, U extends Collection<? super T>> k<U> buffer(p<? extends TOpening> pVar, lg.o<? super TOpening, ? extends p<? extends TClosing>> oVar, Callable<U> callable) {
        ng.a.e(pVar, "openingIndicator is null");
        ng.a.e(oVar, "closingIndicator is null");
        ng.a.e(callable, "bufferSupplier is null");
        return bh.a.n(new ObservableBufferBoundary(this, pVar, oVar, callable));
    }

    public final <U, R> k<R> flatMap(lg.o<? super T, ? extends p<? extends U>> oVar, lg.c<? super T, ? super U, ? extends R> cVar, boolean z, int i, int i2) {
        ng.a.e(oVar, "mapper is null");
        ng.a.e(cVar, "combiner is null");
        return flatMap(s0.b(oVar, cVar), z, i, i2);
    }

    public final <R> k<R> replay(lg.o<? super k<T>, ? extends p<R>> oVar, s sVar) {
        ng.a.e(oVar, "selector is null");
        ng.a.e(sVar, "scheduler is null");
        return ObservableReplay.i(s0.g(this), s0.k(oVar, sVar));
    }

    public final <R> k<R> withLatestFrom(Iterable<? extends p<?>> iterable, lg.o<? super Object[], R> oVar) {
        ng.a.e(iterable, "others is null");
        ng.a.e(oVar, "combiner is null");
        return bh.a.n(new ObservableWithLatestFromMany(this, iterable, oVar));
    }

    public static <T1, T2, T3, T4, T5, R> k<R> combineLatest(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, p<? extends T5> pVar5, lg.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        ng.a.e(pVar5, "source5 is null");
        return combineLatest(Functions.y(jVar), bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5);
    }

    public final <B> k<k<T>> window(p<B> pVar) {
        return window(pVar, bufferSize());
    }

    public static <T1, T2, T3, T4, T5, R> k<R> zip(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, p<? extends T5> pVar5, lg.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        ng.a.e(pVar5, "source5 is null");
        return zipArray(Functions.y(jVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5);
    }

    public final <U, R> k<R> flatMap(lg.o<? super T, ? extends p<? extends U>> oVar, lg.c<? super T, ? super U, ? extends R> cVar, int i) {
        return flatMap(oVar, cVar, false, i, bufferSize());
    }

    public final <B> k<k<T>> window(p<B> pVar, int i) {
        ng.a.e(pVar, "boundary is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableWindowBoundary(this, pVar, i));
    }

    public static <T> k<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7) {
        ng.a.e(t, "The first item is null");
        ng.a.e(t2, "The second item is null");
        ng.a.e(t3, "The third item is null");
        ng.a.e(t4, "The fourth item is null");
        ng.a.e(t5, "The fifth item is null");
        ng.a.e(t6, "The sixth item is null");
        ng.a.e(t7, "The seventh item is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7);
    }

    public final <B> k<List<T>> buffer(p<B> pVar) {
        return (k<List<T>>) buffer(pVar, ArrayListSupplier.asCallable());
    }

    public final <B> k<List<T>> buffer(p<B> pVar, int i) {
        ng.a.f(i, "initialCapacity");
        return (k<List<T>>) buffer(pVar, Functions.e(i));
    }

    public final zg.a<T> replay(int i) {
        ng.a.f(i, "bufferSize");
        return ObservableReplay.d(this, i);
    }

    public final <U, V> k<k<T>> window(p<U> pVar, lg.o<? super U, ? extends p<V>> oVar) {
        return window(pVar, oVar, bufferSize());
    }

    public final <B, U extends Collection<? super T>> k<U> buffer(p<B> pVar, Callable<U> callable) {
        ng.a.e(pVar, "boundary is null");
        ng.a.e(callable, "bufferSupplier is null");
        return bh.a.n(new ug.k(this, pVar, callable));
    }

    public final <U, V> k<k<T>> window(p<U> pVar, lg.o<? super U, ? extends p<V>> oVar, int i) {
        ng.a.e(pVar, "openingIndicator is null");
        ng.a.e(oVar, "closingIndicator is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new v1(this, pVar, oVar, i));
    }

    public static <T1, T2, T3, T4, T5, T6, R> k<R> combineLatest(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, p<? extends T5> pVar5, p<? extends T6> pVar6, lg.k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        ng.a.e(pVar5, "source5 is null");
        ng.a.e(pVar6, "source6 is null");
        return combineLatest(Functions.z(kVar), bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6);
    }

    public final zg.a<T> replay(int i, long j, TimeUnit timeUnit) {
        return replay(i, j, timeUnit, dh.a.a());
    }

    public static <T1, T2, T3, T4, T5, T6, R> k<R> zip(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, p<? extends T5> pVar5, p<? extends T6> pVar6, lg.k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        ng.a.e(pVar5, "source5 is null");
        ng.a.e(pVar6, "source6 is null");
        return zipArray(Functions.z(kVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6);
    }

    public final zg.a<T> replay(int i, long j, TimeUnit timeUnit, s sVar) {
        ng.a.f(i, "bufferSize");
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return ObservableReplay.f(this, j, timeUnit, sVar, i);
    }

    public final <B> k<List<T>> buffer(Callable<? extends p<B>> callable) {
        return (k<List<T>>) buffer(callable, ArrayListSupplier.asCallable());
    }

    public final <B, U extends Collection<? super T>> k<U> buffer(Callable<? extends p<B>> callable, Callable<U> callable2) {
        ng.a.e(callable, "boundarySupplier is null");
        ng.a.e(callable2, "bufferSupplier is null");
        return bh.a.n(new ug.j(this, callable, callable2));
    }

    public final <B> k<k<T>> window(Callable<? extends p<B>> callable) {
        return window(callable, bufferSize());
    }

    public static <T> k<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8) {
        ng.a.e(t, "The first item is null");
        ng.a.e(t2, "The second item is null");
        ng.a.e(t3, "The third item is null");
        ng.a.e(t4, "The fourth item is null");
        ng.a.e(t5, "The fifth item is null");
        ng.a.e(t6, "The sixth item is null");
        ng.a.e(t7, "The seventh item is null");
        ng.a.e(t8, "The eighth item is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7, t8);
    }

    public final <B> k<k<T>> window(Callable<? extends p<B>> callable, int i) {
        ng.a.e(callable, "boundary is null");
        ng.a.f(i, "bufferSize");
        return bh.a.n(new ObservableWindowBoundarySupplier(this, callable, i));
    }

    public final zg.a<T> replay(int i, s sVar) {
        ng.a.f(i, "bufferSize");
        return ObservableReplay.j(replay(i), sVar);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> k<R> combineLatest(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, p<? extends T5> pVar5, p<? extends T6> pVar6, p<? extends T7> pVar7, lg.l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        ng.a.e(pVar5, "source5 is null");
        ng.a.e(pVar6, "source6 is null");
        ng.a.e(pVar7, "source7 is null");
        return combineLatest(Functions.A(lVar), bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7);
    }

    public final zg.a<T> replay(long j, TimeUnit timeUnit) {
        return replay(j, timeUnit, dh.a.a());
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> k<R> zip(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, p<? extends T5> pVar5, p<? extends T6> pVar6, p<? extends T7> pVar7, lg.l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        ng.a.e(pVar5, "source5 is null");
        ng.a.e(pVar6, "source6 is null");
        ng.a.e(pVar7, "source7 is null");
        return zipArray(Functions.A(lVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7);
    }

    public final zg.a<T> replay(long j, TimeUnit timeUnit, s sVar) {
        ng.a.e(timeUnit, "unit is null");
        ng.a.e(sVar, "scheduler is null");
        return ObservableReplay.e(this, j, timeUnit, sVar);
    }

    public final zg.a<T> replay(s sVar) {
        ng.a.e(sVar, "scheduler is null");
        return ObservableReplay.j(replay(), sVar);
    }

    public static <T> k<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9) {
        ng.a.e(t, "The first item is null");
        ng.a.e(t2, "The second item is null");
        ng.a.e(t3, "The third item is null");
        ng.a.e(t4, "The fourth item is null");
        ng.a.e(t5, "The fifth item is null");
        ng.a.e(t6, "The sixth item is null");
        ng.a.e(t7, "The seventh item is null");
        ng.a.e(t8, "The eighth item is null");
        ng.a.e(t9, "The ninth item is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7, t8, t9);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> k<R> combineLatest(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, p<? extends T5> pVar5, p<? extends T6> pVar6, p<? extends T7> pVar7, p<? extends T8> pVar8, lg.m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        ng.a.e(pVar5, "source5 is null");
        ng.a.e(pVar6, "source6 is null");
        ng.a.e(pVar7, "source7 is null");
        ng.a.e(pVar8, "source8 is null");
        return combineLatest(Functions.B(mVar), bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> k<R> zip(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, p<? extends T5> pVar5, p<? extends T6> pVar6, p<? extends T7> pVar7, p<? extends T8> pVar8, lg.m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        ng.a.e(pVar5, "source5 is null");
        ng.a.e(pVar6, "source6 is null");
        ng.a.e(pVar7, "source7 is null");
        ng.a.e(pVar8, "source8 is null");
        return zipArray(Functions.B(mVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8);
    }

    public static <T> k<T> just(T t, T t2, T t3, T t4, T t5, T t6, T t7, T t8, T t9, T t10) {
        ng.a.e(t, "The first item is null");
        ng.a.e(t2, "The second item is null");
        ng.a.e(t3, "The third item is null");
        ng.a.e(t4, "The fourth item is null");
        ng.a.e(t5, "The fifth item is null");
        ng.a.e(t6, "The sixth item is null");
        ng.a.e(t7, "The seventh item is null");
        ng.a.e(t8, "The eighth item is null");
        ng.a.e(t9, "The ninth item is null");
        ng.a.e(t10, "The tenth item is null");
        return fromArray(t, t2, t3, t4, t5, t6, t7, t8, t9, t10);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> k<R> combineLatest(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, p<? extends T5> pVar5, p<? extends T6> pVar6, p<? extends T7> pVar7, p<? extends T8> pVar8, p<? extends T9> pVar9, lg.n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        ng.a.e(pVar5, "source5 is null");
        ng.a.e(pVar6, "source6 is null");
        ng.a.e(pVar7, "source7 is null");
        ng.a.e(pVar8, "source8 is null");
        ng.a.e(pVar9, "source9 is null");
        return combineLatest(Functions.C(nVar), bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, pVar9);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> k<R> zip(p<? extends T1> pVar, p<? extends T2> pVar2, p<? extends T3> pVar3, p<? extends T4> pVar4, p<? extends T5> pVar5, p<? extends T6> pVar6, p<? extends T7> pVar7, p<? extends T8> pVar8, p<? extends T9> pVar9, lg.n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        ng.a.e(pVar, "source1 is null");
        ng.a.e(pVar2, "source2 is null");
        ng.a.e(pVar3, "source3 is null");
        ng.a.e(pVar4, "source4 is null");
        ng.a.e(pVar5, "source5 is null");
        ng.a.e(pVar6, "source6 is null");
        ng.a.e(pVar7, "source7 is null");
        ng.a.e(pVar8, "source8 is null");
        ng.a.e(pVar9, "source9 is null");
        return zipArray(Functions.C(nVar), false, bufferSize(), pVar, pVar2, pVar3, pVar4, pVar5, pVar6, pVar7, pVar8, pVar9);
    }
}
