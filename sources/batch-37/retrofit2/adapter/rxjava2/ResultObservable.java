package retrofit2.adapter.rxjava2;

import fg.k;
import fg.r;
import io.reactivex.exceptions.CompositeException;
import jg.b;
import kg.a;
import retrofit2.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class ResultObservable<T> extends k<Result<T>> {
    private final k<Response<T>> upstream;

    public static class ResultObserver<R> implements r<Response<R>> {
        private final r<? super Result<R>> observer;

        public void onComplete() {
            this.observer.onComplete();
        }

        public void onError(Throwable th2) {
            try {
                this.observer.onNext(Result.error(th2));
                this.observer.onComplete();
            } catch (Throwable th3) {
                try {
                    this.observer.onError(th3);
                } catch (Throwable th4) {
                    a.b(th4);
                    bh.a.s(new CompositeException(new Throwable[]{th3, th4}));
                }
            }
        }

        public void onNext(Response<R> response) {
            this.observer.onNext(Result.response(response));
        }

        public void onSubscribe(b bVar) {
            this.observer.onSubscribe(bVar);
        }

        public ResultObserver(r<? super Result<R>> rVar) {
            this.observer = rVar;
        }
    }

    public void subscribeActual(r<? super Result<T>> rVar) {
        this.upstream.subscribe(new ResultObserver(rVar));
    }

    public ResultObservable(k<Response<T>> kVar) {
        this.upstream = kVar;
    }
}
