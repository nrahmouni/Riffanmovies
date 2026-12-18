package io.reactivex.internal.operators.observable;

import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import jg.b;
import og.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class ObservableDoFinally<T> extends ug.a<T, T> {
    public final lg.a b;

    public static final class DoFinallyObserver<T> extends BasicIntQueueDisposable<T> implements r<T> {
        private static final long serialVersionUID = 4109457741734051389L;
        public final r<? super T> downstream;
        public final lg.a onFinally;
        public c<T> qd;
        public boolean syncFused;
        public b upstream;

        public void runFinally() {
            if (compareAndSet(0, 1)) {
                try {
                    this.onFinally.run();
                } catch (Throwable th) {
                    kg.a.b(th);
                    bh.a.s(th);
                }
            }
        }

        public void clear() {
            this.qd.clear();
        }

        public void dispose() {
            this.upstream.dispose();
            runFinally();
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public boolean isEmpty() {
            return this.qd.isEmpty();
        }

        public void onComplete() {
            this.downstream.onComplete();
            runFinally();
        }

        public void onError(Throwable th) {
            this.downstream.onError(th);
            runFinally();
        }

        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                if (bVar instanceof c) {
                    this.qd = (c) bVar;
                }
                this.downstream.onSubscribe(this);
            }
        }

        public T poll() throws Exception {
            T t = (T) this.qd.poll();
            if (t == null && this.syncFused) {
                runFinally();
            }
            return t;
        }

        public int requestFusion(int i) {
            c<T> cVar = this.qd;
            if (cVar == null || (i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = cVar.requestFusion(i);
            if (iRequestFusion != 0) {
                this.syncFused = iRequestFusion == 1;
            }
            return iRequestFusion;
        }

        public DoFinallyObserver(r<? super T> rVar, lg.a aVar) {
            this.downstream = rVar;
            this.onFinally = aVar;
        }
    }

    public void subscribeActual(r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new DoFinallyObserver(rVar, this.b));
    }

    public ObservableDoFinally(p<T> pVar, lg.a aVar) {
        super(pVar);
        this.b = aVar;
    }
}
