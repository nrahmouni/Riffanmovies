package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableCountSingle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class p<T> extends fg.t<Long> implements og.b<Long> {
    public final fg.p<T> a;

    /* JADX INFO: compiled from: ObservableCountSingle.java */
    public static final class a implements fg.r<Object>, jg.b {
        public final fg.u<? super Long> a;
        public jg.b b;
        public long c;

        public void dispose() {
            this.b.dispose();
            this.b = DisposableHelper.DISPOSED;
        }

        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        public void onComplete() {
            this.b = DisposableHelper.DISPOSED;
            this.a.onSuccess(Long.valueOf(this.c));
        }

        public void onError(Throwable th) {
            this.b = DisposableHelper.DISPOSED;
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

        public a(fg.u<? super Long> uVar) {
            this.a = uVar;
        }
    }

    public fg.k<Long> b() {
        return bh.a.n(new o(this.a));
    }

    public void m(fg.u<? super Long> uVar) {
        this.a.subscribe(new a(uVar));
    }

    public p(fg.p<T> pVar) {
        this.a = pVar;
    }
}
