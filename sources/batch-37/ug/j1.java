package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableSingleSingle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j1<T> extends fg.t<T> {
    public final fg.p<? extends T> a;
    public final T b;

    /* JADX INFO: compiled from: ObservableSingleSingle.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.u<? super T> a;
        public final T b;
        public jg.b c;
        public T d;
        public boolean e;

        public void dispose() {
            this.c.dispose();
        }

        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            T t3 = this.d;
            this.d = null;
            if (t3 == null) {
                t3 = this.b;
            }
            if (t3 != null) {
                this.a.onSuccess(t3);
            } else {
                this.a.onError(new NoSuchElementException());
            }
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
            if (this.d == null) {
                this.d = t3;
                return;
            }
            this.e = true;
            this.c.dispose();
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.u<? super T> uVar, T t3) {
            this.a = uVar;
            this.b = t3;
        }
    }

    public void m(fg.u<? super T> uVar) {
        this.a.subscribe(new a(uVar, this.b));
    }

    public j1(fg.p<? extends T> pVar, T t3) {
        this.a = pVar;
        this.b = t3;
    }
}
