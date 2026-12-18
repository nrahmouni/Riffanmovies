package retrofit2.adapter.rxjava2;

import bh.a;
import fg.k;
import fg.r;
import io.reactivex.exceptions.CompositeException;
import jg.b;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class CallEnqueueObservable<T> extends k<Response<T>> {
    private final Call<T> originalCall;

    public static final class CallCallback<T> implements b, Callback<T> {
        private final Call<?> call;
        private volatile boolean disposed;
        private final r<? super Response<T>> observer;
        public boolean terminated = false;

        public void dispose() {
            this.disposed = true;
            this.call.cancel();
        }

        public boolean isDisposed() {
            return this.disposed;
        }

        public void onResponse(Call<T> call, Response<T> response) {
            if (this.disposed) {
                return;
            }
            try {
                this.observer.onNext(response);
                if (this.disposed) {
                    return;
                }
                this.terminated = true;
                this.observer.onComplete();
            } catch (Throwable th) {
                if (this.terminated) {
                    a.s(th);
                    return;
                }
                if (this.disposed) {
                    return;
                }
                try {
                    this.observer.onError(th);
                } catch (Throwable th2) {
                    kg.a.b(th2);
                    a.s(new CompositeException(new Throwable[]{th, th2}));
                }
            }
        }

        public CallCallback(Call<?> call, r<? super Response<T>> rVar) {
            this.call = call;
            this.observer = rVar;
        }

        public void onFailure(Call<T> call, Throwable th) {
            if (call.isCanceled()) {
                return;
            }
            try {
                this.observer.onError(th);
            } catch (Throwable th2) {
                kg.a.b(th2);
                a.s(new CompositeException(new Throwable[]{th, th2}));
            }
        }
    }

    public void subscribeActual(r<? super Response<T>> rVar) {
        Call callClone = this.originalCall.clone();
        CallCallback callCallback = new CallCallback(callClone, rVar);
        rVar.onSubscribe(callCallback);
        callClone.enqueue(callCallback);
    }

    public CallEnqueueObservable(Call<T> call) {
        this.originalCall = call;
    }
}
