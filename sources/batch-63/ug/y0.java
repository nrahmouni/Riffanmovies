package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableMaterialize.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class y0<T> extends ug.a<T, fg.j<T>> {

    /* JADX INFO: compiled from: ObservableMaterialize.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super fg.j<T>> a;
        public jg.b b;

        public void dispose() {
            this.b.dispose();
        }

        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        public void onNext(T t) {
            this.a.onNext(fg.j.c(t));
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.b, bVar)) {
                this.b = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super fg.j<T>> rVar) {
            this.a = rVar;
        }

        public void onComplete() {
            this.a.onNext(fg.j.a());
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            this.a.onNext(fg.j.b(th));
            this.a.onComplete();
        }
    }

    public void subscribeActual(fg.r<? super fg.j<T>> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar));
    }

    public y0(fg.p<T> pVar) {
        super(pVar);
    }
}
