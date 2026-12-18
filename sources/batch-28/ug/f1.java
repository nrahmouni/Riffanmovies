package ug;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableScan.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class f1<T> extends ug.a<T, T> {
    public final lg.c<T, T, T> b;

    /* JADX INFO: compiled from: ObservableScan.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super T> a;
        public final lg.c<T, T, T> b;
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
            fg.r<? super T> rVar = this.a;
            T t2 = this.d;
            if (t2 == null) {
                this.d = t;
                rVar.onNext(t);
                return;
            }
            try {
                T t4 = (T) ng.a.e(this.b.apply(t2, t), "The value returned by the accumulator is null");
                this.d = t4;
                rVar.onNext(t4);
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

        public a(fg.r<? super T> rVar, lg.c<T, T, T> cVar) {
            this.a = rVar;
            this.b = cVar;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar, this.b));
    }

    public f1(fg.p<T> pVar, lg.c<T, T, T> cVar) {
        super(pVar);
        this.b = cVar;
    }
}
