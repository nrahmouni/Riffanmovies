package retrofit2.adapter.rxjava2;

import fg.k;
import fg.r;
import io.reactivex.exceptions.CompositeException;
import jg.b;
import kg.a;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class CallExecuteObservable<T> extends k<Response<T>> {
    private final Call<T> originalCall;

    public static final class CallDisposable implements b {
        private final Call<?> call;
        private volatile boolean disposed;

        public void dispose() {
            this.disposed = true;
            this.call.cancel();
        }

        public boolean isDisposed() {
            return this.disposed;
        }

        public CallDisposable(Call<?> call) {
            this.call = call;
        }
    }

    public void subscribeActual(r<? super Response<T>> rVar) {
        Throwable th2;
        boolean z;
        Call callClone = this.originalCall.clone();
        CallDisposable callDisposable = new CallDisposable(callClone);
        rVar.onSubscribe(callDisposable);
        try {
            Object objExecute = callClone.execute();
            if (!callDisposable.isDisposed()) {
                rVar.onNext(objExecute);
            }
            if (callDisposable.isDisposed()) {
                return;
            }
            try {
                rVar.onComplete();
            } catch (Throwable th3) {
                th2 = th3;
                z = true;
                a.b(th2);
                if (z) {
                    bh.a.s(th2);
                    return;
                }
                if (callDisposable.isDisposed()) {
                    return;
                }
                try {
                    rVar.onError(th2);
                } catch (Throwable th4) {
                    a.b(th4);
                    bh.a.s(new CompositeException(new Throwable[]{th2, th4}));
                }
            }
        } catch (Throwable th5) {
            th2 = th5;
            z = false;
        }
    }

    public CallExecuteObservable(Call<T> call) {
        this.originalCall = call;
    }
}
