package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableToListSingle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class u1<T, U extends Collection<? super T>> extends fg.t<U> implements og.b<U> {
    public final fg.p<T> a;
    public final Callable<U> b;

    /* JADX INFO: compiled from: ObservableToListSingle.java */
    public static final class a<T, U extends Collection<? super T>> implements fg.r<T>, jg.b {
        public final fg.u<? super U> a;
        public U b;
        public jg.b c;

        public void onError(Throwable th) {
            this.b = null;
            this.a.onError(th);
        }

        public void dispose() {
            this.c.dispose();
        }

        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        public void onComplete() {
            U u = this.b;
            this.b = null;
            this.a.onSuccess(u);
        }

        public void onNext(T t) {
            this.b.add(t);
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.u<? super U> uVar, U u) {
            this.a = uVar;
            this.b = u;
        }
    }

    public u1(fg.p<T> pVar, int i) {
        this.a = pVar;
        this.b = Functions.e(i);
    }

    public fg.k<U> b() {
        return bh.a.n(new t1(this.a, this.b));
    }

    public void m(fg.u<? super U> uVar) {
        try {
            this.a.subscribe(new a(uVar, (Collection) ng.a.e(this.b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            kg.a.b(th);
            EmptyDisposable.error(th, uVar);
        }
    }

    public u1(fg.p<T> pVar, Callable<U> callable) {
        this.a = pVar;
        this.b = callable;
    }
}
