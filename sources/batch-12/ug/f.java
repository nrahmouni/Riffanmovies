package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableAllSingle.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f<T> extends fg.t<Boolean> implements og.b<Boolean> {
    public final fg.p<T> a;
    public final lg.q<? super T> b;

    /* JADX INFO: compiled from: ObservableAllSingle.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.u<? super Boolean> a;
        public final lg.q<? super T> b;
        public jg.b c;
        public boolean d;

        public void dispose() {
            this.c.dispose();
        }

        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onSuccess(Boolean.TRUE);
        }

        public void onError(Throwable th) {
            if (this.d) {
                bh.a.s(th);
            } else {
                this.d = true;
                this.a.onError(th);
            }
        }

        public void onNext(T t) {
            if (this.d) {
                return;
            }
            try {
                if (this.b.test(t)) {
                    return;
                }
                this.d = true;
                this.c.dispose();
                this.a.onSuccess(Boolean.FALSE);
            } catch (Throwable th) {
                kg.a.b(th);
                this.c.dispose();
                onError(th);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.u<? super Boolean> uVar, lg.q<? super T> qVar) {
            this.a = uVar;
            this.b = qVar;
        }
    }

    public fg.k<Boolean> b() {
        return bh.a.n(new e(this.a, this.b));
    }

    public void m(fg.u<? super Boolean> uVar) {
        this.a.subscribe(new a(uVar, this.b));
    }

    public f(fg.p<T> pVar, lg.q<? super T> qVar) {
        this.a = pVar;
        this.b = qVar;
    }
}
