package io.reactivex.internal.operators.observable;

import fg.k;
import fg.p;
import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicReference;
import jg.b;
import lg.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ObservablePublishSelector<T, R> extends ug.a<T, R> {
    public final o<? super k<T>, ? extends p<R>> b;

    public static final class TargetObserver<T, R> extends AtomicReference<b> implements r<R>, b {
        private static final long serialVersionUID = 854110278590336484L;
        public final r<? super R> downstream;
        public b upstream;

        public void dispose() {
            this.upstream.dispose();
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        public void onSubscribe(b bVar) {
            if (DisposableHelper.validate(this.upstream, bVar)) {
                this.upstream = bVar;
                this.downstream.onSubscribe(this);
            }
        }

        public TargetObserver(r<? super R> rVar) {
            this.downstream = rVar;
        }

        public void onComplete() {
            DisposableHelper.dispose(this);
            this.downstream.onComplete();
        }

        public void onError(Throwable th) {
            DisposableHelper.dispose(this);
            this.downstream.onError(th);
        }
    }

    public static final class a<T, R> implements r<T> {
        public final PublishSubject<T> a;
        public final AtomicReference<b> b;

        public void onComplete() {
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            this.a.onError(th);
        }

        public void onNext(T t) {
            this.a.onNext(t);
        }

        public void onSubscribe(b bVar) {
            DisposableHelper.setOnce(this.b, bVar);
        }

        public a(PublishSubject<T> publishSubject, AtomicReference<b> atomicReference) {
            this.a = publishSubject;
            this.b = atomicReference;
        }
    }

    public ObservablePublishSelector(p<T> pVar, o<? super k<T>, ? extends p<R>> oVar) {
        super(pVar);
        this.b = oVar;
    }

    public void subscribeActual(r<? super R> rVar) {
        PublishSubject publishSubjectD = PublishSubject.d();
        try {
            p pVar = (p) ng.a.e(this.b.apply(publishSubjectD), "The selector returned a null ObservableSource");
            TargetObserver targetObserver = new TargetObserver(rVar);
            pVar.subscribe(targetObserver);
            ((ug.a) this).a.subscribe(new a(publishSubjectD, targetObserver));
        } catch (Throwable th) {
            kg.a.b(th);
            EmptyDisposable.error(th, rVar);
        }
    }
}
