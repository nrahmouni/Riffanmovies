package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableTakeLastOne.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class p1<T> extends ug.a<T, T> {

    /* JADX INFO: compiled from: ObservableTakeLastOne.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super T> a;
        public jg.b b;
        public T c;

        public void dispose() {
            this.c = null;
            this.b.dispose();
        }

        public void onError(Throwable th) {
            this.c = null;
            this.a.onError(th);
        }

        public void a() {
            T t = this.c;
            if (t != null) {
                this.c = null;
                this.a.onNext(t);
            }
            this.a.onComplete();
        }

        public boolean isDisposed() {
            return this.b.isDisposed();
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

        public a(fg.r<? super T> rVar) {
            this.a = rVar;
        }

        public void onComplete() {
            a();
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar));
    }

    public p1(fg.p<T> pVar) {
        super(pVar);
    }
}
