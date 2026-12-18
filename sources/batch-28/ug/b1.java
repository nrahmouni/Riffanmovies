package ug;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableOnErrorReturn.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b1<T> extends ug.a<T, T> {
    public final lg.o<? super Throwable, ? extends T> b;

    /* JADX INFO: compiled from: ObservableOnErrorReturn.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super T> a;
        public final lg.o<? super Throwable, ? extends T> b;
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

        public void onError(Throwable th) {
            try {
                Object objApply = this.b.apply(th);
                if (objApply != null) {
                    this.a.onNext(objApply);
                    this.a.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    this.a.onError(nullPointerException);
                }
            } catch (Throwable th2) {
                kg.a.b(th2);
                this.a.onError(new CompositeException(new Throwable[]{th, th2}));
            }
        }

        public void onNext(T t) {
            this.a.onNext(t);
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super T> rVar, lg.o<? super Throwable, ? extends T> oVar) {
            this.a = rVar;
            this.b = oVar;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar, this.b));
    }

    public b1(fg.p<T> pVar, lg.o<? super Throwable, ? extends T> oVar) {
        super(pVar);
        this.b = oVar;
    }
}
