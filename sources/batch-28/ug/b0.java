package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableElementAt.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class b0<T> extends ug.a<T, T> {
    public final long b;
    public final T c;
    public final boolean d;

    /* JADX INFO: compiled from: ObservableElementAt.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super T> a;
        public final long b;
        public final T c;
        public final boolean d;
        public jg.b e;
        public long f;
        public boolean g;

        public void dispose() {
            this.e.dispose();
        }

        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        public void onComplete() {
            if (this.g) {
                return;
            }
            this.g = true;
            T t = this.c;
            if (t == null && this.d) {
                this.a.onError(new NoSuchElementException());
                return;
            }
            if (t != null) {
                this.a.onNext(t);
            }
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            if (this.g) {
                bh.a.s(th);
            } else {
                this.g = true;
                this.a.onError(th);
            }
        }

        public void onNext(T t) {
            if (this.g) {
                return;
            }
            long j = this.f;
            if (j != this.b) {
                this.f = j + 1;
                return;
            }
            this.g = true;
            this.e.dispose();
            this.a.onNext(t);
            this.a.onComplete();
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.e, bVar)) {
                this.e = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super T> rVar, long j, T t, boolean z) {
            this.a = rVar;
            this.b = j;
            this.c = t;
            this.d = z;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar, this.b, this.c, this.d));
    }

    public b0(fg.p<T> pVar, long j, T t, boolean z) {
        super(pVar);
        this.b = j;
        this.c = t;
        this.d = z;
    }
}
