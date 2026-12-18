package ug;

/* JADX INFO: compiled from: ObservableIgnoreElements.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class q0<T> extends ug.a<T, T> {

    /* JADX INFO: compiled from: ObservableIgnoreElements.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super T> a;
        public jg.b b;

        public void onNext(T t) {
        }

        public void dispose() {
            this.b.dispose();
        }

        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        public void onComplete() {
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            this.a.onError(th);
        }

        public void onSubscribe(jg.b bVar) {
            this.b = bVar;
            this.a.onSubscribe(this);
        }

        public a(fg.r<? super T> rVar) {
            this.a = rVar;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar));
    }

    public q0(fg.p<T> pVar) {
        super(pVar);
    }
}
