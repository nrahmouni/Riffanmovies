package io.reactivex.internal.operators.observable;

import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import lg.o;
import zg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ObservableGroupBy<T, K, V> extends ug.a<T, b<K, V>> {
    public final o<? super T, ? extends K> b;
    public final o<? super T, ? extends V> c;
    public final int d;
    public final boolean e;

    public static final class GroupByObserver<T, K, V> extends AtomicInteger implements r<T>, jg.b {
        public static final Object NULL_KEY = new Object();
        private static final long serialVersionUID = -3688291656102519502L;
        public final int bufferSize;
        public final boolean delayError;
        public final r<? super b<K, V>> downstream;
        public final o<? super T, ? extends K> keySelector;
        public jg.b upstream;
        public final o<? super T, ? extends V> valueSelector;
        public final AtomicBoolean cancelled = new AtomicBoolean();
        public final Map<Object, a<K, V>> groups = new ConcurrentHashMap();

        public void cancel(K k2) {
            if (k2 == null) {
                k2 = (K) NULL_KEY;
            }
            this.groups.remove(k2);
            if (decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }

        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }

        public boolean isDisposed() {
            return this.cancelled.get();
        }

        public void onComplete() {
            ArrayList arrayList = new ArrayList(this.groups.values());
            this.groups.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((a) it.next()).onComplete();
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th) {
            ArrayList arrayList = new ArrayList(this.groups.values());
            this.groups.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((a) it.next()).onError(th);
            }
            this.downstream.onError(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public void onNext(T t) {
            try {
                Object objApply = this.keySelector.apply(t);
                Object obj = objApply != null ? objApply : NULL_KEY;
                a<K, V> aVar = this.groups.get(obj);
                a aVar2 = aVar;
                if (aVar == null) {
                    if (this.cancelled.get()) {
                        return;
                    }
                    a<K, V> aVarB = a.b(objApply, this.bufferSize, this, this.delayError);
                    this.groups.put(obj, aVarB);
                    getAndIncrement();
                    this.downstream.onNext(aVarB);
                    aVar2 = aVarB;
                }
                try {
                    aVar2.onNext(ng.a.e(this.valueSelector.apply(t), "The value supplied is null"));
                } catch (Throwable th) {
                    kg.a.b(th);
                    this.upstream.dispose();
                    onError(th);
                }
            } catch (Throwable th2) {
                kg.a.b(th2);
                this.upstream.dispose();
                onError(th2);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public GroupByObserver(r<? super b<K, V>> rVar, o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2, int i, boolean z) {
            this.downstream = rVar;
            this.keySelector = oVar;
            this.valueSelector = oVar2;
            this.bufferSize = i;
            this.delayError = z;
            lazySet(1);
        }
    }

    public static final class State<T, K> extends AtomicInteger implements jg.b, p<T> {
        private static final long serialVersionUID = -3852313036005250360L;
        public final boolean delayError;
        public volatile boolean done;
        public Throwable error;
        public final K key;
        public final GroupByObserver<?, K, T> parent;
        public final wg.a<T> queue;
        public final AtomicBoolean cancelled = new AtomicBoolean();
        public final AtomicBoolean once = new AtomicBoolean();
        public final AtomicReference<r<? super T>> actual = new AtomicReference<>();

        public void onComplete() {
            this.done = true;
            drain();
        }

        public boolean checkTerminated(boolean z, boolean z2, r<? super T> rVar, boolean z3) {
            if (this.cancelled.get()) {
                this.queue.clear();
                this.parent.cancel(this.key);
                this.actual.lazySet(null);
                return true;
            }
            if (!z) {
                return false;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.error;
                this.actual.lazySet(null);
                if (th != null) {
                    rVar.onError(th);
                } else {
                    rVar.onComplete();
                }
                return true;
            }
            Throwable th2 = this.error;
            if (th2 != null) {
                this.queue.clear();
                this.actual.lazySet(null);
                rVar.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            this.actual.lazySet(null);
            rVar.onComplete();
            return true;
        }

        public void dispose() {
            if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
                this.actual.lazySet(null);
                this.parent.cancel(this.key);
            }
        }

        public boolean isDisposed() {
            return this.cancelled.get();
        }

        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        public void onNext(T t) {
            this.queue.offer(t);
            drain();
        }

        public void subscribe(r<? super T> rVar) {
            if (!this.once.compareAndSet(false, true)) {
                EmptyDisposable.error(new IllegalStateException("Only one Observer allowed!"), rVar);
                return;
            }
            rVar.onSubscribe(this);
            this.actual.lazySet(rVar);
            if (this.cancelled.get()) {
                this.actual.lazySet(null);
            } else {
                drain();
            }
        }

        public State(int i, GroupByObserver<?, K, T> groupByObserver, K k2, boolean z) {
            this.queue = new wg.a<>(i);
            this.parent = groupByObserver;
            this.key = k2;
            this.delayError = z;
        }

        public void drain() {
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            wg.a<T> aVar = this.queue;
            boolean z2 = this.delayError;
            r<? super T> rVar = this.actual.get();
            int iAddAndGet = 1;
            while (true) {
                if (rVar != null) {
                    while (true) {
                        boolean z3 = this.done;
                        Object objPoll = aVar.poll();
                        if (objPoll == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (checkTerminated(z3, z, rVar, z2)) {
                            return;
                        }
                        if (z) {
                            break;
                        } else {
                            rVar.onNext(objPoll);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (rVar == null) {
                    rVar = this.actual.get();
                }
            }
        }
    }

    public static final class a<K, T> extends b<K, T> {
        public final State<T, K> b;

        public static <T, K> a<K, T> b(K k2, int i, GroupByObserver<?, K, T> groupByObserver, boolean z) {
            return new a<>(k2, new State(i, groupByObserver, k2, z));
        }

        public void onComplete() {
            this.b.onComplete();
        }

        public void onError(Throwable th) {
            this.b.onError(th);
        }

        public void onNext(T t) {
            this.b.onNext(t);
        }

        public void subscribeActual(r<? super T> rVar) {
            this.b.subscribe(rVar);
        }

        public a(K k2, State<T, K> state) {
            super(k2);
            this.b = state;
        }
    }

    public void subscribeActual(r<? super b<K, V>> rVar) {
        this.a.subscribe(new GroupByObserver(rVar, this.b, this.c, this.d, this.e));
    }

    public ObservableGroupBy(p<T> pVar, o<? super T, ? extends K> oVar, o<? super T, ? extends V> oVar2, int i, boolean z) {
        super(pVar);
        this.b = oVar;
        this.c = oVar2;
        this.d = i;
        this.e = z;
    }
}
