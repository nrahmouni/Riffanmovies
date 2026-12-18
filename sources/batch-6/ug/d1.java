package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableReduceSeedSingle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d1<T, R> extends fg.t<R> {
    public final fg.p<T> a;
    public final R b;
    public final lg.c<R, ? super T, R> c;

    /* JADX INFO: compiled from: ObservableReduceSeedSingle.java */
    public static final class a<T, R> implements fg.r<T>, jg.b {
        public final fg.u<? super R> a;
        public final lg.c<R, ? super T, R> b;
        public R c;
        public jg.b d;

        public void dispose() {
            this.d.dispose();
        }

        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        public void onComplete() {
            R r = this.c;
            if (r != null) {
                this.c = null;
                this.a.onSuccess(r);
            }
        }

        public void onError(Throwable th2) {
            if (this.c == null) {
                bh.a.s(th2);
            } else {
                this.c = null;
                this.a.onError(th2);
            }
        }

        public void onNext(T t) {
            R r = this.c;
            if (r != null) {
                try {
                    this.c = (R) ng.a.e(this.b.apply(r, t), "The reducer returned a null value");
                } catch (Throwable th2) {
                    kg.a.b(th2);
                    this.d.dispose();
                    onError(th2);
                }
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.d, bVar)) {
                this.d = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.u<? super R> uVar, lg.c<R, ? super T, R> cVar, R r) {
            this.a = uVar;
            this.c = r;
            this.b = cVar;
        }
    }

    public void m(fg.u<? super R> uVar) {
        this.a.subscribe(new a(uVar, this.c, this.b));
    }

    public d1(fg.p<T> pVar, R r, lg.c<R, ? super T, R> cVar) {
        this.a = pVar;
        this.b = r;
        this.c = cVar;
    }
}
