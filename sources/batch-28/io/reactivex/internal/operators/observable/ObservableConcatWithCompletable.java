package io.reactivex.internal.operators.observable;

import fg.c;
import fg.k;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import jg.b;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class ObservableConcatWithCompletable<T> extends ug.a<T, T> {
    public final c b;

    public static final class ConcatWithObserver<T> extends AtomicReference<b> implements r<T>, fg.b, b {
        private static final long serialVersionUID = -1953724749712440952L;
        public final r<? super T> downstream;
        public boolean inCompletable;
        public c other;

        public void onComplete() {
            if (this.inCompletable) {
                this.downstream.onComplete();
                return;
            }
            this.inCompletable = true;
            DisposableHelper.replace(this, null);
            c cVar = this.other;
            this.other = null;
            cVar.a(this);
        }

        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        public ConcatWithObserver(r<? super T> rVar, c cVar) {
            this.downstream = rVar;
            this.other = cVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar) && !this.inCompletable) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    public void subscribeActual(r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new ConcatWithObserver(rVar, this.b));
    }

    public ObservableConcatWithCompletable(k<T> kVar, c cVar) {
        super(kVar);
        this.b = cVar;
    }
}
