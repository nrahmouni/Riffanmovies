package io.reactivex.internal.operators.observable;

import androidx.lifecycle.e;
import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import jg.b;
import lg.o;
import og.c;
import og.g;
import og.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ObservableFlatMap<T, U> extends ug.a<T, U> {
    public final o<? super T, ? extends p<? extends U>> b;
    public final boolean c;
    public final int d;
    public final int e;

    public static final class InnerObserver<T, U> extends AtomicReference<b> implements r<U> {
        private static final long serialVersionUID = -4606175640614850599L;
        public volatile boolean done;
        public int fusionMode;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public final long f87id;
        public final MergeObserver<T, U> parent;
        public volatile h<U> queue;

        public void onComplete() {
            this.done = true;
            this.parent.drain();
        }

        public void onError(Throwable th) {
            if (!this.parent.errors.addThrowable(th)) {
                bh.a.s(th);
                return;
            }
            MergeObserver<T, U> mergeObserver = this.parent;
            if (!mergeObserver.delayErrors) {
                mergeObserver.disposeAll();
            }
            this.done = true;
            this.parent.drain();
        }

        public void onNext(U u) {
            if (this.fusionMode == 0) {
                this.parent.tryEmit(u, this);
            } else {
                this.parent.drain();
            }
        }

        public InnerObserver(MergeObserver<T, U> mergeObserver, long j2) {
            this.f87id = j2;
            this.parent = mergeObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar) && (bVar instanceof c)) {
                c cVar = (c) bVar;
                int iRequestFusion = cVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = cVar;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = cVar;
                }
            }
        }
    }

    public static final class MergeObserver<T, U> extends AtomicInteger implements b, r<T> {
        private static final long serialVersionUID = -2117620485640801370L;
        public final int bufferSize;
        public volatile boolean cancelled;
        public final boolean delayErrors;
        public volatile boolean done;
        public final r<? super U> downstream;
        public final AtomicThrowable errors = new AtomicThrowable();
        public long lastId;
        public int lastIndex;
        public final o<? super T, ? extends p<? extends U>> mapper;
        public final int maxConcurrency;
        public final AtomicReference<InnerObserver<?, ?>[]> observers;
        public volatile g<U> queue;
        public Queue<p<? extends U>> sources;
        public long uniqueId;
        public b upstream;
        public int wip;
        public static final InnerObserver<?, ?>[] EMPTY = new InnerObserver[0];
        public static final InnerObserver<?, ?>[] CANCELLED = new InnerObserver[0];

        public boolean tryEmitScalar(Callable<? extends U> callable) {
            try {
                U uCall = callable.call();
                if (uCall == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.downstream.onNext(uCall);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    g<U> aVar = this.queue;
                    if (aVar == null) {
                        aVar = this.maxConcurrency == Integer.MAX_VALUE ? new wg.a<>(this.bufferSize) : new SpscArrayQueue<>(this.maxConcurrency);
                        this.queue = aVar;
                    }
                    if (!aVar.offer(uCall)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    }
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                drainLoop();
                return true;
            } catch (Throwable th) {
                kg.a.b(th);
                this.errors.addThrowable(th);
                drain();
                return true;
            }
        }

        public boolean addInner(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver[] innerObserverArr2;
            do {
                innerObserverArr = this.observers.get();
                if (innerObserverArr == CANCELLED) {
                    innerObserver.dispose();
                    return false;
                }
                int length = innerObserverArr.length;
                innerObserverArr2 = new InnerObserver[length + 1];
                System.arraycopy(innerObserverArr, 0, innerObserverArr2, 0, length);
                innerObserverArr2[length] = innerObserver;
            } while (!e.a(this.observers, innerObserverArr, innerObserverArr2));
            return true;
        }

        public boolean checkTerminate() {
            if (this.cancelled) {
                return true;
            }
            Throwable th = (Throwable) this.errors.get();
            if (this.delayErrors || th == null) {
                return false;
            }
            disposeAll();
            Throwable thTerminate = this.errors.terminate();
            if (thTerminate != ExceptionHelper.a) {
                this.downstream.onError(thTerminate);
            }
            return true;
        }

        public void dispose() {
            Throwable thTerminate;
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            if (!disposeAll() || (thTerminate = this.errors.terminate()) == null || thTerminate == ExceptionHelper.a) {
                return;
            }
            bh.a.s(thTerminate);
        }

        public boolean disposeAll() {
            InnerObserver<?, ?>[] andSet;
            this.upstream.dispose();
            InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
            InnerObserver<?, ?>[] innerObserverArr2 = CANCELLED;
            if (innerObserverArr == innerObserverArr2 || (andSet = this.observers.getAndSet(innerObserverArr2)) == innerObserverArr2) {
                return false;
            }
            for (InnerObserver<?, ?> innerObserver : andSet) {
                innerObserver.dispose();
            }
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:118:0x00ea */
        /* JADX WARN: Code duplicated, block: B:134:0x00f1 */
        /* JADX WARN: Code duplicated, block: B:83:0x00eb */
        /* JADX WARN: Code duplicated, block: B:86:0x00f0 */
        /* JADX WARN: Multi-variable type inference failed */
        public void drainLoop() {
            int size;
            boolean z;
            r<? super U> rVar = this.downstream;
            int iAddAndGet = 1;
            while (!checkTerminate()) {
                g<U> gVar = this.queue;
                if (gVar != null) {
                    while (!checkTerminate()) {
                        Object objPoll = gVar.poll();
                        if (objPoll != null) {
                            rVar.onNext(objPoll);
                        }
                    }
                    return;
                }
                boolean z2 = this.done;
                g<U> gVar2 = this.queue;
                InnerObserver<?, ?>[] innerObserverArr = this.observers.get();
                int length = innerObserverArr.length;
                boolean z3 = false;
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        size = this.sources.size();
                    }
                } else {
                    size = 0;
                }
                if (z2 && ((gVar2 == null || gVar2.isEmpty()) && length == 0 && size == 0)) {
                    Throwable thTerminate = this.errors.terminate();
                    if (thTerminate != ExceptionHelper.a) {
                        if (thTerminate == null) {
                            rVar.onComplete();
                            return;
                        } else {
                            rVar.onError(thTerminate);
                            return;
                        }
                    }
                    return;
                }
                if (length != 0) {
                    long j2 = this.lastId;
                    int i = this.lastIndex;
                    if (length <= i || innerObserverArr[i].f87id != j2) {
                        if (length <= i) {
                            i = 0;
                        }
                        for (int i2 = 0; i2 < length && innerObserverArr[i].f87id != j2; i2++) {
                            i++;
                            if (i == length) {
                                i = 0;
                            }
                        }
                        this.lastIndex = i;
                        this.lastId = innerObserverArr[i].f87id;
                    }
                    boolean z4 = false;
                    for (int i3 = 0; i3 < length; i3++) {
                        if (checkTerminate()) {
                            return;
                        }
                        InnerObserver<T, U> innerObserver = innerObserverArr[i];
                        h<U> hVar = innerObserver.queue;
                        if (hVar != null) {
                            do {
                                try {
                                    Object objPoll2 = hVar.poll();
                                    if (objPoll2 == null) {
                                        z = innerObserver.done;
                                        h<U> hVar2 = innerObserver.queue;
                                        if (z && (hVar2 == null || hVar2.isEmpty())) {
                                            removeInner(innerObserver);
                                            if (checkTerminate()) {
                                                return;
                                            } else {
                                                z4 = true;
                                            }
                                        }
                                        i++;
                                        if (i == length) {
                                            i = 0;
                                        }
                                    } else {
                                        rVar.onNext(objPoll2);
                                    }
                                } catch (Throwable th) {
                                    kg.a.b(th);
                                    innerObserver.dispose();
                                    this.errors.addThrowable(th);
                                    if (checkTerminate()) {
                                        return;
                                    }
                                    removeInner(innerObserver);
                                    i++;
                                    if (i == length) {
                                        i = 0;
                                    }
                                    z4 = true;
                                }
                            } while (!checkTerminate());
                            return;
                        }
                        z = innerObserver.done;
                        h<U> hVar3 = innerObserver.queue;
                        if (z) {
                            removeInner(innerObserver);
                            if (checkTerminate()) {
                                return;
                            } else {
                                z4 = true;
                            }
                        }
                        i++;
                        if (i == length) {
                            i = 0;
                        }
                    }
                    this.lastIndex = i;
                    this.lastId = innerObserverArr[i].f87id;
                    z3 = z4;
                }
                if (!z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        p<? extends U> pVarPoll = this.sources.poll();
                        if (pVarPoll == null) {
                            this.wip--;
                        } else {
                            subscribeInner(pVarPoll);
                        }
                    }
                } else {
                    continue;
                }
            }
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            drain();
        }

        public void onError(Throwable th) {
            if (this.done) {
                bh.a.s(th);
            } else if (!this.errors.addThrowable(th)) {
                bh.a.s(th);
            } else {
                this.done = true;
                drain();
            }
        }

        public void onNext(T t) {
            if (this.done) {
                return;
            }
            try {
                p<? extends U> pVar = (p) ng.a.e(this.mapper.apply(t), "The mapper returned a null ObservableSource");
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        int i = this.wip;
                        if (i == this.maxConcurrency) {
                            this.sources.offer(pVar);
                            return;
                        }
                        this.wip = i + 1;
                    }
                }
                subscribeInner(pVar);
            } catch (Throwable th) {
                kg.a.b(th);
                this.upstream.dispose();
                onError(th);
            }
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void removeInner(InnerObserver<T, U> innerObserver) {
            InnerObserver<?, ?>[] innerObserverArr;
            InnerObserver<?, ?>[] innerObserverArr2;
            do {
                innerObserverArr = this.observers.get();
                int length = innerObserverArr.length;
                if (length == 0) {
                    return;
                }
                int i = -1;
                for (int i2 = 0; i2 < length; i2++) {
                    if (innerObserverArr[i2] == innerObserver) {
                        i = i2;
                        break;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerObserverArr2 = EMPTY;
                } else {
                    InnerObserver<?, ?>[] innerObserverArr3 = new InnerObserver[length - 1];
                    System.arraycopy(innerObserverArr, 0, innerObserverArr3, 0, i);
                    System.arraycopy(innerObserverArr, i + 1, innerObserverArr3, i, (length - i) - 1);
                    innerObserverArr2 = innerObserverArr3;
                }
            } while (!e.a(this.observers, innerObserverArr, innerObserverArr2));
        }

        public void subscribeInner(p<? extends U> pVar) {
            p<? extends U> pVarPoll;
            while (pVar instanceof Callable) {
                if (!tryEmitScalar((Callable) pVar) || this.maxConcurrency == Integer.MAX_VALUE) {
                    return;
                }
                boolean z = false;
                synchronized (this) {
                    pVarPoll = this.sources.poll();
                    if (pVarPoll == null) {
                        this.wip--;
                        z = true;
                    }
                }
                if (z) {
                    drain();
                    return;
                }
                pVar = pVarPoll;
            }
            long j2 = this.uniqueId;
            this.uniqueId = 1 + j2;
            InnerObserver<T, U> innerObserver = new InnerObserver<>(this, j2);
            if (addInner(innerObserver)) {
                pVar.subscribe(innerObserver);
            }
        }

        public MergeObserver(r<? super U> rVar, o<? super T, ? extends p<? extends U>> oVar, boolean z, int i, int i2) {
            this.downstream = rVar;
            this.mapper = oVar;
            this.delayErrors = z;
            this.maxConcurrency = i;
            this.bufferSize = i2;
            if (i != Integer.MAX_VALUE) {
                this.sources = new ArrayDeque(i);
            }
            this.observers = new AtomicReference<>(EMPTY);
        }

        public void drain() {
            if (getAndIncrement() == 0) {
                drainLoop();
            }
        }

        public void tryEmit(U u, InnerObserver<T, U> innerObserver) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.downstream.onNext(u);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                h aVar = innerObserver.queue;
                if (aVar == null) {
                    aVar = new wg.a(this.bufferSize);
                    innerObserver.queue = aVar;
                }
                aVar.offer(u);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            drainLoop();
        }
    }

    public void subscribeActual(r<? super U> rVar) {
        if (ObservableScalarXMap.b(((ug.a) this).a, rVar, this.b)) {
            return;
        }
        ((ug.a) this).a.subscribe(new MergeObserver(rVar, this.b, this.c, this.d, this.e));
    }

    public ObservableFlatMap(p<T> pVar, o<? super T, ? extends p<? extends U>> oVar, boolean z, int i, int i2) {
        super(pVar);
        this.b = oVar;
        this.c = z;
        this.d = i;
        this.e = i2;
    }
}
