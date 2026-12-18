package io.reactivex.internal.operators.observable;

import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import jg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class ObservableSkipLast<T> extends ug.a<T, T> {
    public final int b;

    public static final class SkipLastObserver<T> extends ArrayDeque<T> implements r<T>, b {
        private static final long serialVersionUID = -3807491841935125653L;
        public final r<? super T> downstream;
        public final int skip;
        public b upstream;

        public void dispose() {
            this.upstream.dispose();
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onComplete() {
            this.downstream.onComplete();
        }

        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        public void onNext(T t) {
            if (this.skip == size()) {
                this.downstream.onNext(poll());
            }
            offer(t);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public SkipLastObserver(r<? super T> rVar, int i) {
            super(i);
            this.downstream = rVar;
            this.skip = i;
        }
    }

    public void subscribeActual(r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new SkipLastObserver(rVar, this.b));
    }

    public ObservableSkipLast(p<T> pVar, int i) {
        super(pVar);
        this.b = i;
    }
}
