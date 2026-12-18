package ug;

/* JADX INFO: compiled from: ObservableIgnoreElementsCompletable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class r0<T> extends fg.a implements og.b<T> {
    public final fg.p<T> a;

    /* JADX INFO: compiled from: ObservableIgnoreElementsCompletable.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.b a;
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

        public a(fg.b bVar) {
            this.a = bVar;
        }
    }

    public fg.k<T> b() {
        return bh.a.n(new q0(this.a));
    }

    public void f(fg.b bVar) {
        this.a.subscribe(new a(bVar));
    }

    public r0(fg.p<T> pVar) {
        this.a = pVar;
    }
}
