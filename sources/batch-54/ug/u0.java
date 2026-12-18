package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableLastSingle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class u0<T> extends fg.t<T> {
    public final fg.p<T> a;
    public final T b;

    /* JADX INFO: compiled from: ObservableLastSingle.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.u<? super T> a;
        public final T b;
        public jg.b c;
        public T d;

        public void dispose() {
            this.c.dispose();
            this.c = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.c == DisposableHelper.DISPOSED;
        }

        public void onComplete() {
            this.c = DisposableHelper.DISPOSED;
            T t = this.d;
            if (t != null) {
                this.d = null;
                this.a.onSuccess(t);
                return;
            }
            T t2 = this.b;
            if (t2 != null) {
                this.a.onSuccess(t2);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        public void onError(Throwable th) {
            this.c = DisposableHelper.DISPOSED;
            this.d = null;
            this.a.onError(th);
        }

        public void onNext(T t) {
            this.d = t;
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.u<? super T> uVar, T t) {
            this.a = uVar;
            this.b = t;
        }
    }

    public void m(fg.u<? super T> uVar) {
        this.a.subscribe(new a(uVar, this.b));
    }

    public u0(fg.p<T> pVar, T t) {
        this.a = pVar;
        this.b = t;
    }
}
