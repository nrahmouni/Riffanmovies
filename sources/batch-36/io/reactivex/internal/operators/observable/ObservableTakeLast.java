package io.reactivex.internal.operators.observable;

import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;
import jg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class ObservableTakeLast<T> extends ug.a<T, T> {
    public final int b;

    public static final class TakeLastObserver<T> extends ArrayDeque<T> implements r<T>, b {
        private static final long serialVersionUID = 7240042530241604978L;
        public volatile boolean cancelled;
        public final int count;
        public final r<? super T> downstream;
        public b upstream;

        public void dispose() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.dispose();
        }

        public boolean isDisposed() {
            return this.cancelled;
        }

        public void onComplete() {
            r<? super T> rVar = this.downstream;
            while (!this.cancelled) {
                T tPoll = poll();
                if (tPoll == null) {
                    if (this.cancelled) {
                        return;
                    }
                    rVar.onComplete();
                    return;
                }
                rVar.onNext(tPoll);
            }
        }

        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        public void onNext(T t) {
            if (this.count == size()) {
                poll();
            }
            offer(t);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public TakeLastObserver(r<? super T> rVar, int i) {
            this.downstream = rVar;
            this.count = i;
        }
    }

    public void subscribeActual(r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new TakeLastObserver(rVar, this.b));
    }

    public ObservableTakeLast(p<T> pVar, int i) {
        super(pVar);
        this.b = i;
    }
}
