package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableHide.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class p0<T> extends ug.a<T, T> {

    /* JADX INFO: compiled from: ObservableHide.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super T> a;
        public jg.b b;

        public void dispose() {
            this.b.dispose();
        }

        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        public void onComplete() {
            this.a.onComplete();
        }

        public void onError(Throwable th2) {
            this.a.onError(th2);
        }

        public void onNext(T t3) {
            this.a.onNext(t3);
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.b, bVar)) {
                this.b = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super T> rVar) {
            this.a = rVar;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar));
    }

    public p0(fg.p<T> pVar) {
        super(pVar);
    }
}
