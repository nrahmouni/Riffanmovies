package ug;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableMapNotification.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class x0<T, R> extends ug.a<T, fg.p<? extends R>> {
    public final lg.o<? super T, ? extends fg.p<? extends R>> b;
    public final lg.o<? super Throwable, ? extends fg.p<? extends R>> c;
    public final Callable<? extends fg.p<? extends R>> d;

    /* JADX INFO: compiled from: ObservableMapNotification.java */
    public static final class a<T, R> implements fg.r<T>, jg.b {
        public final fg.r<? super fg.p<? extends R>> a;
        public final lg.o<? super T, ? extends fg.p<? extends R>> b;
        public final lg.o<? super Throwable, ? extends fg.p<? extends R>> c;
        public final Callable<? extends fg.p<? extends R>> d;
        public jg.b e;

        public void dispose() {
            this.e.dispose();
        }

        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        public void onComplete() {
            try {
                this.a.onNext((fg.p) ng.a.e(this.d.call(), "The onComplete ObservableSource returned is null"));
                this.a.onComplete();
            } catch (Throwable th) {
                kg.a.b(th);
                this.a.onError(th);
            }
        }

        public void onError(Throwable th) {
            try {
                this.a.onNext((fg.p) ng.a.e(this.c.apply(th), "The onError ObservableSource returned is null"));
                this.a.onComplete();
            } catch (Throwable th2) {
                kg.a.b(th2);
                this.a.onError(new CompositeException(new Throwable[]{th, th2}));
            }
        }

        public void onNext(T t) {
            try {
                this.a.onNext((fg.p) ng.a.e(this.b.apply(t), "The onNext ObservableSource returned is null"));
            } catch (Throwable th) {
                kg.a.b(th);
                this.a.onError(th);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.e, bVar)) {
                this.e = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super fg.p<? extends R>> rVar, lg.o<? super T, ? extends fg.p<? extends R>> oVar, lg.o<? super Throwable, ? extends fg.p<? extends R>> oVar2, Callable<? extends fg.p<? extends R>> callable) {
            this.a = rVar;
            this.b = oVar;
            this.c = oVar2;
            this.d = callable;
        }
    }

    public void subscribeActual(fg.r<? super fg.p<? extends R>> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar, this.b, this.c, this.d));
    }

    public x0(fg.p<T> pVar, lg.o<? super T, ? extends fg.p<? extends R>> oVar, lg.o<? super Throwable, ? extends fg.p<? extends R>> oVar2, Callable<? extends fg.p<? extends R>> callable) {
        super(pVar);
        this.b = oVar;
        this.c = oVar2;
        this.d = callable;
    }
}
