package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableToList.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class t1<T, U extends Collection<? super T>> extends ug.a<T, U> {
    public final Callable<U> b;

    /* JADX INFO: compiled from: ObservableToList.java */
    public static final class a<T, U extends Collection<? super T>> implements fg.r<T>, jg.b {
        public final fg.r<? super U> a;
        public jg.b b;
        public U c;

        public void onError(Throwable th) {
            this.c = null;
            this.a.onError(th);
        }

        public void dispose() {
            this.b.dispose();
        }

        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        public void onComplete() {
            U u = this.c;
            this.c = null;
            this.a.onNext(u);
            this.a.onComplete();
        }

        public void onNext(T t) {
            this.c.add(t);
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.b, bVar)) {
                this.b = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super U> rVar, U u) {
            this.a = rVar;
            this.c = u;
        }
    }

    public t1(fg.p<T> pVar, int i) {
        super(pVar);
        this.b = Functions.e(i);
    }

    public void subscribeActual(fg.r<? super U> rVar) {
        try {
            ((ug.a) this).a.subscribe(new a(rVar, (Collection) ng.a.e(this.b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            kg.a.b(th);
            EmptyDisposable.error(th, rVar);
        }
    }

    public t1(fg.p<T> pVar, Callable<U> callable) {
        super(pVar);
        this.b = callable;
    }
}
