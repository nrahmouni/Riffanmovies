package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableElementAtSingle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class d0<T> extends fg.t<T> implements og.b<T> {
    public final fg.p<T> a;
    public final long b;
    public final T c;

    /* JADX INFO: compiled from: ObservableElementAtSingle.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.u<? super T> a;
        public final long b;
        public final T c;
        public jg.b d;
        public long e;
        public boolean f;

        public void dispose() {
            this.d.dispose();
        }

        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            T t = this.c;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        public void onError(Throwable th) {
            if (this.f) {
                bh.a.s(th);
            } else {
                this.f = true;
                this.a.onError(th);
            }
        }

        public void onNext(T t) {
            if (this.f) {
                return;
            }
            long j = this.e;
            if (j != this.b) {
                this.e = j + 1;
                return;
            }
            this.f = true;
            this.d.dispose();
            this.a.onSuccess(t);
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.d, bVar)) {
                this.d = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.u<? super T> uVar, long j, T t) {
            this.a = uVar;
            this.b = j;
            this.c = t;
        }
    }

    public fg.k<T> b() {
        return bh.a.n(new b0(this.a, this.b, this.c, true));
    }

    public void m(fg.u<? super T> uVar) {
        this.a.subscribe(new a(uVar, this.b, this.c));
    }

    public d0(fg.p<T> pVar, long j, T t) {
        this.a = pVar;
        this.b = j;
        this.c = t;
    }
}
