package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableAll.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class e<T> extends ug.a<T, Boolean> {
    public final lg.q<? super T> b;

    /* JADX INFO: compiled from: ObservableAll.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super Boolean> a;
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
            this.a.onNext(Boolean.TRUE);
            this.a.onComplete();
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
                this.a.onNext(Boolean.FALSE);
                this.a.onComplete();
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

        public a(fg.r<? super Boolean> rVar, lg.q<? super T> qVar) {
            this.a = rVar;
            this.b = qVar;
        }
    }

    public void subscribeActual(fg.r<? super Boolean> rVar) {
        this.a.subscribe(new a(rVar, this.b));
    }

    public e(fg.p<T> pVar, lg.q<? super T> qVar) {
        super(pVar);
        this.b = qVar;
    }
}
