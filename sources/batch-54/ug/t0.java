package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableLastMaybe.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class t0<T> extends fg.g<T> {
    public final fg.p<T> a;

    /* JADX INFO: compiled from: ObservableLastMaybe.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.h<? super T> a;
        public jg.b b;
        public T c;

        public void dispose() {
            this.b.dispose();
            this.b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.b == DisposableHelper.DISPOSED;
        }

        public void onComplete() {
            this.b = DisposableHelper.DISPOSED;
            T t = this.c;
            if (t == null) {
                this.a.onComplete();
            } else {
                this.c = null;
                this.a.onSuccess(t);
            }
        }

        public void onError(Throwable th) {
            this.b = DisposableHelper.DISPOSED;
            this.c = null;
            this.a.onError(th);
        }

        public void onNext(T t) {
            this.c = t;
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.b, bVar)) {
                this.b = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.h<? super T> hVar) {
            this.a = hVar;
        }
    }

    public void d(fg.h<? super T> hVar) {
        this.a.subscribe(new a(hVar));
    }

    public t0(fg.p<T> pVar) {
        this.a = pVar;
    }
}
