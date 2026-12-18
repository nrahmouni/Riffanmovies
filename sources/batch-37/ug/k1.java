package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableSkip.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class k1<T> extends ug.a<T, T> {
    public final long b;

    /* JADX INFO: compiled from: ObservableSkip.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super T> a;
        public long b;
        public jg.b c;

        public void dispose() {
            this.c.dispose();
        }

        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        public void onComplete() {
            this.a.onComplete();
        }

        public void onError(Throwable th2) {
            this.a.onError(th2);
        }

        public void onNext(T t3) {
            long j = this.b;
            if (j != 0) {
                this.b = j - 1;
            } else {
                this.a.onNext(t3);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super T> rVar, long j) {
            this.a = rVar;
            this.b = j;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar, this.b));
    }

    public k1(fg.p<T> pVar, long j) {
        super(pVar);
        this.b = j;
    }
}
