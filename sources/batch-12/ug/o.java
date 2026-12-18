package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableCount.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o<T> extends ug.a<T, Long> {

    /* JADX INFO: compiled from: ObservableCount.java */
    public static final class a implements fg.r<Object>, jg.b {
        public final fg.r<? super Long> a;
        public jg.b b;
        public long c;

        public void dispose() {
            this.b.dispose();
        }

        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        public void onComplete() {
            this.a.onNext(Long.valueOf(this.c));
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            this.a.onError(th);
        }

        public void onNext(Object obj) {
            this.c++;
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.b, bVar)) {
                this.b = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super Long> rVar) {
            this.a = rVar;
        }
    }

    public void subscribeActual(fg.r<? super Long> rVar) {
        this.a.subscribe(new a(rVar));
    }

    public o(fg.p<T> pVar) {
        super(pVar);
    }
}
