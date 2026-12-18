package io.reactivex.internal.operators.mixed;

import bh.a;
import fg.h;
import fg.i;
import fg.k;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import jg.b;
import lg.o;
import og.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ObservableConcatMapMaybe<T, R> extends k<R> {
    public final k<T> a;
    public final o<? super T, ? extends i<? extends R>> b;
    public final ErrorMode c;
    public final int d;

    public static final class ConcatMapMaybeMainObserver<T, R> extends AtomicInteger implements r<T>, b {
        public static final int STATE_ACTIVE = 1;
        public static final int STATE_INACTIVE = 0;
        public static final int STATE_RESULT_VALUE = 2;
        private static final long serialVersionUID = -9140123220065488293L;
        public volatile boolean cancelled;
        public volatile boolean done;
        public final r<? super R> downstream;
        public final ErrorMode errorMode;
        public final AtomicThrowable errors = new AtomicThrowable();
        public final ConcatMapMaybeObserver<R> inner = new ConcatMapMaybeObserver<>(this);
        public R item;
        public final o<? super T, ? extends i<? extends R>> mapper;
        public final g<T> queue;
        public volatile int state;
        public b upstream;

        public static final class ConcatMapMaybeObserver<R> extends AtomicReference<b> implements h<R> {
            private static final long serialVersionUID = -3051469169682093892L;
            public final ConcatMapMaybeMainObserver<?, R> parent;

            public void onComplete() {
                this.parent.innerComplete();
            }

            public void onError(Throwable th) {
                this.parent.innerError(th);
            }

            public void onSuccess(R r) {
                this.parent.innerSuccess(r);
            }

            public ConcatMapMaybeObserver(ConcatMapMaybeMainObserver<?, R> concatMapMaybeMainObserver) {
                this.parent = concatMapMaybeMainObserver;
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            public void onSubscribe(b bVar) {
                DisposableHelper.replace(this, bVar);
            }
        }

        public void dispose() {
            this.cancelled = true;
            this.upstream.dispose();
            this.inner.dispose();
            if (getAndIncrement() == 0) {
                this.queue.clear();
                this.item = null;
            }
        }

        public void innerComplete() {
            this.state = 0;
            drain();
        }

        public void onComplete() {
            this.done = true;
            drain();
        }

        public void innerError(Throwable th) {
            if (!this.errors.addThrowable(th)) {
                a.s(th);
                return;
            }
            if (this.errorMode != ErrorMode.END) {
                this.upstream.dispose();
            }
            this.state = 0;
            drain();
        }

        public void innerSuccess(R r) {
            this.item = r;
            this.state = 2;
            drain();
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onError(Throwable th) {
            if (!this.errors.addThrowable(th)) {
                a.s(th);
                return;
            }
            if (this.errorMode == ErrorMode.IMMEDIATE) {
                this.inner.dispose();
            }
            this.done = true;
            drain();
        }

        public void onNext(T t) {
            this.queue.offer(t);
            drain();
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public ConcatMapMaybeMainObserver(r<? super R> rVar, o<? super T, ? extends i<? extends R>> oVar, int i, ErrorMode errorMode) {
            this.downstream = rVar;
            this.mapper = oVar;
            this.errorMode = errorMode;
            this.queue = new wg.a(i);
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            r<? super R> rVar = this.downstream;
            ErrorMode errorMode = this.errorMode;
            g<T> gVar = this.queue;
            AtomicThrowable atomicThrowable = this.errors;
            int iAddAndGet = 1;
            while (true) {
                if (this.cancelled) {
                    gVar.clear();
                    this.item = null;
                } else {
                    int i = this.state;
                    if (atomicThrowable.get() != null && (errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i == 0))) {
                        break;
                    }
                    boolean z = false;
                    if (i == 0) {
                        boolean z2 = this.done;
                        Object objPoll = gVar.poll();
                        if (objPoll == null) {
                            z = true;
                        }
                        if (z2 && z) {
                            Throwable thTerminate = atomicThrowable.terminate();
                            if (thTerminate == null) {
                                rVar.onComplete();
                                return;
                            } else {
                                rVar.onError(thTerminate);
                                return;
                            }
                        }
                        if (!z) {
                            try {
                                i iVar = (i) ng.a.e(this.mapper.apply(objPoll), "The mapper returned a null MaybeSource");
                                this.state = 1;
                                iVar.a(this.inner);
                            } catch (Throwable th) {
                                kg.a.b(th);
                                this.upstream.dispose();
                                gVar.clear();
                                atomicThrowable.addThrowable(th);
                                rVar.onError(atomicThrowable.terminate());
                                return;
                            }
                        }
                    } else if (i == 2) {
                        R r = this.item;
                        this.item = null;
                        rVar.onNext(r);
                        this.state = 0;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            gVar.clear();
            this.item = null;
            rVar.onError(atomicThrowable.terminate());
        }
    }

    public void subscribeActual(r<? super R> rVar) {
        if (tg.a.b(this.a, this.b, rVar)) {
            return;
        }
        this.a.subscribe(new ConcatMapMaybeMainObserver(rVar, this.b, this.d, this.c));
    }

    public ObservableConcatMapMaybe(k<T> kVar, o<? super T, ? extends i<? extends R>> oVar, ErrorMode errorMode, int i) {
        this.a = kVar;
        this.b = oVar;
        this.c = errorMode;
        this.d = i;
    }
}
