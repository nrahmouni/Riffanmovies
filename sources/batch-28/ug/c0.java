package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableElementAtMaybe.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class c0<T> extends fg.g<T> implements og.b<T> {
    public final fg.p<T> a;
    public final long b;

    /* JADX INFO: compiled from: ObservableElementAtMaybe.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.h<? super T> a;
        public final long b;
        public jg.b c;
        public long d;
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
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            if (this.e) {
                bh.a.s(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        public void onNext(T t) {
            if (this.e) {
                return;
            }
            long j = this.d;
            if (j != this.b) {
                this.d = j + 1;
                return;
            }
            this.e = true;
            this.c.dispose();
            this.a.onSuccess(t);
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.h<? super T> hVar, long j) {
            this.a = hVar;
            this.b = j;
        }
    }

    public fg.k<T> b() {
        return bh.a.n(new b0(this.a, this.b, null, false));
    }

    public void d(fg.h<? super T> hVar) {
        this.a.subscribe(new a(hVar, this.b));
    }

    public c0(fg.p<T> pVar, long j) {
        this.a = pVar;
        this.b = j;
    }
}
