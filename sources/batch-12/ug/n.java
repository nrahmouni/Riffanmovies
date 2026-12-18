package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableCollectSingle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class n<T, U> extends fg.t<U> implements og.b<U> {
    public final fg.p<T> a;
    public final Callable<? extends U> b;
    public final lg.b<? super U, ? super T> c;

    /* JADX INFO: compiled from: ObservableCollectSingle.java */
    public static final class a<T, U> implements fg.r<T>, jg.b {
        public final fg.u<? super U> a;
        public final lg.b<? super U, ? super T> b;
        public final U c;
        public jg.b d;
        public boolean e;

        public void dispose() {
            this.d.dispose();
        }

        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onSuccess(this.c);
        }

        public void onError(Throwable th) {
            if (this.e) {
                bh.a.s(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        public void onNext(T t) {
            if (this.e) {
                return;
            }
            try {
                this.b.accept(this.c, t);
            } catch (Throwable th) {
                this.d.dispose();
                onError(th);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.d, bVar)) {
                this.d = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.u<? super U> uVar, U u, lg.b<? super U, ? super T> bVar) {
            this.a = uVar;
            this.b = bVar;
            this.c = u;
        }
    }

    public fg.k<U> b() {
        return bh.a.n(new m(this.a, this.b, this.c));
    }

    public void m(fg.u<? super U> uVar) {
        try {
            this.a.subscribe(new a(uVar, ng.a.e(this.b.call(), "The initialSupplier returned a null value"), this.c));
        } catch (Throwable th) {
            EmptyDisposable.error(th, uVar);
        }
    }

    public n(fg.p<T> pVar, Callable<? extends U> callable, lg.b<? super U, ? super T> bVar) {
        this.a = pVar;
        this.b = callable;
        this.c = bVar;
    }
}
