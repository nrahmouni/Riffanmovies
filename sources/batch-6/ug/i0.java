package ug;

/* JADX INFO: compiled from: ObservableFromArray.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i0<T> extends fg.k<T> {
    public final T[] a;

    /* JADX INFO: compiled from: ObservableFromArray.java */
    public static final class a<T> extends pg.b<T> {
        public final fg.r<? super T> a;
        public final T[] b;
        public int c;
        public boolean d;
        public volatile boolean e;

        public void dispose() {
            this.e = true;
        }

        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.d = true;
            return 1;
        }

        public void a() {
            T[] tArr = this.b;
            int length = tArr.length;
            for (int i = 0; i < length && !isDisposed(); i++) {
                T t = tArr[i];
                if (t == null) {
                    this.a.onError(new NullPointerException("The " + i + "th element is null"));
                    return;
                }
                this.a.onNext(t);
            }
            if (isDisposed()) {
                return;
            }
            this.a.onComplete();
        }

        public void clear() {
            this.c = this.b.length;
        }

        public boolean isDisposed() {
            return this.e;
        }

        public boolean isEmpty() {
            return this.c == this.b.length;
        }

        public T poll() {
            int i = this.c;
            T[] tArr = this.b;
            if (i == tArr.length) {
                return null;
            }
            this.c = i + 1;
            return (T) ng.a.e(tArr[i], "The array element is null");
        }

        public a(fg.r<? super T> rVar, T[] tArr) {
            this.a = rVar;
            this.b = tArr;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        a aVar = new a(rVar, this.a);
        rVar.onSubscribe(aVar);
        if (aVar.d) {
            return;
        }
        aVar.a();
    }

    public i0(T[] tArr) {
        this.a = tArr;
    }
}
