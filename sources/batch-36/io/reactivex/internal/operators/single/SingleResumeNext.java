package io.reactivex.internal.operators.single;

import fg.t;
import fg.u;
import fg.v;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import jg.b;
import lg.o;
import ng.a;
import pg.n;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class SingleResumeNext<T> extends t<T> {
    public final v<? extends T> a;
    public final o<? super Throwable, ? extends v<? extends T>> b;

    public static final class ResumeMainSingleObserver<T> extends AtomicReference<b> implements u<T>, b {
        private static final long serialVersionUID = -5314538511045349925L;
        public final u<? super T> downstream;
        public final o<? super Throwable, ? extends v<? extends T>> nextFunction;

        public void onError(Throwable th) {
            try {
                ((v) a.e(this.nextFunction.apply(th), "The nextFunction returned a null SingleSource.")).c(new n(this, this.downstream));
            } catch (Throwable th2) {
                kg.a.b(th2);
                this.downstream.onError(new CompositeException(new Throwable[]{th, th2}));
            }
        }

        public void onSuccess(T t) {
            this.downstream.onSuccess(t);
        }

        public ResumeMainSingleObserver(u<? super T> uVar, o<? super Throwable, ? extends v<? extends T>> oVar) {
            this.downstream = uVar;
            this.nextFunction = oVar;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.setOnce(this, bVar)) {
                this.downstream.onSubscribe(this);
            }
        }
    }

    public void m(u<? super T> uVar) {
        this.a.c(new ResumeMainSingleObserver(uVar, this.b));
    }

    public SingleResumeNext(v<? extends T> vVar, o<? super Throwable, ? extends v<? extends T>> oVar) {
        this.a = vVar;
        this.b = oVar;
    }
}
