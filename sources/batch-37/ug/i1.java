package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableSingleMaybe.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i1<T> extends fg.g<T> {
    public final fg.p<T> a;

    /* JADX INFO: compiled from: ObservableSingleMaybe.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.h<? super T> a;
        public jg.b b;
        public T c;
        public boolean d;

        public void dispose() {
            this.b.dispose();
        }

        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            T t3 = this.c;
            this.c = null;
            if (t3 == null) {
                this.a.onComplete();
            } else {
                this.a.onSuccess(t3);
            }
        }

        public void onError(Throwable th2) {
            if (this.d) {
                bh.a.s(th2);
            } else {
                this.d = true;
                this.a.onError(th2);
            }
        }

        public void onNext(T t3) {
            if (this.d) {
                return;
            }
            if (this.c == null) {
                this.c = t3;
                return;
            }
            this.d = true;
            this.b.dispose();
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.b, bVar)) {
                this.b = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.h<? super T> hVar) {
            this.a = hVar;
        }
    }

    public void d(fg.h<? super T> hVar) {
        this.a.subscribe(new a(hVar));
    }

    public i1(fg.p<T> pVar) {
        this.a = pVar;
    }
}
