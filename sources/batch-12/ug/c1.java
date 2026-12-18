package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableReduceMaybe.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c1<T> extends fg.g<T> {
    public final fg.p<T> a;
    public final lg.c<T, T, T> b;

    /* JADX INFO: compiled from: ObservableReduceMaybe.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.h<? super T> a;
        public final lg.c<T, T, T> b;
        public boolean c;
        public T d;
        public jg.b e;

        public void dispose() {
            this.e.dispose();
        }

        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            T t = this.d;
            this.d = null;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onComplete();
            }
        }

        public void onError(Throwable th) {
            if (this.c) {
                bh.a.s(th);
                return;
            }
            this.c = true;
            this.d = null;
            this.a.onError(th);
        }

        public void onNext(T t) {
            if (this.c) {
                return;
            }
            T t2 = this.d;
            if (t2 == null) {
                this.d = t;
                return;
            }
            try {
                this.d = (T) ng.a.e(this.b.apply(t2, t), "The reducer returned a null value");
            } catch (Throwable th) {
                kg.a.b(th);
                this.e.dispose();
                onError(th);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.e, bVar)) {
                this.e = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.h<? super T> hVar, lg.c<T, T, T> cVar) {
            this.a = hVar;
            this.b = cVar;
        }
    }

    public void d(fg.h<? super T> hVar) {
        this.a.subscribe(new a(hVar, this.b));
    }

    public c1(fg.p<T> pVar, lg.c<T, T, T> cVar) {
        this.a = pVar;
        this.b = cVar;
    }
}
