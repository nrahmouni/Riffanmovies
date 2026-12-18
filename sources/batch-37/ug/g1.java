package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableScanSeed.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g1<T, R> extends ug.a<T, R> {
    public final lg.c<R, ? super T, R> b;
    public final Callable<R> c;

    /* JADX INFO: compiled from: ObservableScanSeed.java */
    public static final class a<T, R> implements fg.r<T>, jg.b {
        public final fg.r<? super R> a;
        public final lg.c<R, ? super T, R> b;
        public R c;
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
            this.a.onComplete();
        }

        public void onError(Throwable th2) {
            if (this.e) {
                bh.a.s(th2);
            } else {
                this.e = true;
                this.a.onError(th2);
            }
        }

        public void onNext(T t3) {
            if (this.e) {
                return;
            }
            try {
                R r = (R) ng.a.e(this.b.apply(this.c, t3), "The accumulator returned a null value");
                this.c = r;
                this.a.onNext(r);
            } catch (Throwable th2) {
                kg.a.b(th2);
                this.d.dispose();
                onError(th2);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.d, bVar)) {
                this.d = bVar;
                this.a.onSubscribe(this);
                this.a.onNext(this.c);
            }
        }

        public a(fg.r<? super R> rVar, lg.c<R, ? super T, R> cVar, R r) {
            this.a = rVar;
            this.b = cVar;
            this.c = r;
        }
    }

    public void subscribeActual(fg.r<? super R> rVar) {
        try {
            ((ug.a) this).a.subscribe(new a(rVar, this.b, ng.a.e(this.c.call(), "The seed supplied is null")));
        } catch (Throwable th2) {
            kg.a.b(th2);
            EmptyDisposable.error(th2, rVar);
        }
    }

    public g1(fg.p<T> pVar, Callable<R> callable, lg.c<R, ? super T, R> cVar) {
        super(pVar);
        this.b = cVar;
        this.c = callable;
    }
}
