package io.reactivex.internal.operators.observable;

import fg.c;
import fg.k;
import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import lg.o;
import og.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ObservableFlatMapCompletableCompletable<T> extends fg.a implements b<T> {
    public final p<T> a;
    public final o<? super T, ? extends c> b;
    public final boolean c;

    public static final class FlatMapCompletableMainObserver<T> extends AtomicInteger implements jg.b, r<T> {
        private static final long serialVersionUID = 8443155186132538303L;
        public final boolean delayErrors;
        public volatile boolean disposed;
        public final fg.b downstream;
        public final o<? super T, ? extends c> mapper;
        public jg.b upstream;
        public final AtomicThrowable errors = new AtomicThrowable();
        public final jg.a set = new jg.a();

        public final class InnerObserver extends AtomicReference<jg.b> implements fg.b, jg.b {
            private static final long serialVersionUID = 8606673141535671828L;

            public InnerObserver() {
            }

            public void onComplete() {
                FlatMapCompletableMainObserver.this.innerComplete(this);
            }

            public void onError(Throwable th) {
                FlatMapCompletableMainObserver.this.innerError(this, th);
            }

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            public boolean isDisposed() {
                return DisposableHelper.isDisposed(get());
            }

            public void onSubscribe(jg.b bVar) {
                DisposableHelper.setOnce(this, bVar);
            }
        }

        public void dispose() {
            this.disposed = true;
            this.upstream.dispose();
            this.set.dispose();
        }

        public void innerComplete(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver) {
            this.set.delete(innerObserver);
            onComplete();
        }

        public void innerError(FlatMapCompletableMainObserver<T>.InnerObserver innerObserver, Throwable th) {
            this.set.delete(innerObserver);
            onError(th);
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onError(Throwable th) {
            if (!this.errors.addThrowable(th)) {
                bh.a.s(th);
                return;
            }
            if (this.delayErrors) {
                if (decrementAndGet() == 0) {
                    this.downstream.onError(this.errors.terminate());
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                this.downstream.onError(this.errors.terminate());
            }
        }

        public void onNext(T t) {
            try {
                c cVar = (c) ng.a.e(this.mapper.apply(t), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.disposed || !this.set.b(innerObserver)) {
                    return;
                }
                cVar.a(innerObserver);
            } catch (Throwable th) {
                kg.a.b(th);
                this.upstream.dispose();
                onError(th);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public FlatMapCompletableMainObserver(fg.b bVar, o<? super T, ? extends c> oVar, boolean z) {
            this.downstream = bVar;
            this.mapper = oVar;
            this.delayErrors = z;
            lazySet(1);
        }

        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable thTerminate = this.errors.terminate();
                if (thTerminate != null) {
                    this.downstream.onError(thTerminate);
                } else {
                    this.downstream.onComplete();
                }
            }
        }
    }

    public k<T> b() {
        return bh.a.n(new ObservableFlatMapCompletable(this.a, this.b, this.c));
    }

    public void f(fg.b bVar) {
        this.a.subscribe(new FlatMapCompletableMainObserver(bVar, this.b, this.c));
    }

    public ObservableFlatMapCompletableCompletable(p<T> pVar, o<? super T, ? extends c> oVar, boolean z) {
        this.a = pVar;
        this.b = oVar;
        this.c = z;
    }
}
