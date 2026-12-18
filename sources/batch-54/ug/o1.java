package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: ObservableTake.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class o1<T> extends ug.a<T, T> {
    public final long b;

    /* JADX INFO: compiled from: ObservableTake.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super T> a;
        public boolean b;
        public jg.b c;
        public long d;

        public void dispose() {
            this.c.dispose();
        }

        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        public void onComplete() {
            if (this.b) {
                return;
            }
            this.b = true;
            this.c.dispose();
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            if (this.b) {
                bh.a.s(th);
                return;
            }
            this.b = true;
            this.c.dispose();
            this.a.onError(th);
        }

        public void onNext(T t) {
            if (this.b) {
                return;
            }
            long j4 = this.d;
            long j5 = j4 - 1;
            this.d = j5;
            if (j4 > 0) {
                boolean z = j5 == 0;
                this.a.onNext(t);
                if (z) {
                    onComplete();
                }
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                if (this.d != 0) {
                    this.a.onSubscribe(this);
                    return;
                }
                this.b = true;
                bVar.dispose();
                EmptyDisposable.complete(this.a);
            }
        }

        public a(fg.r<? super T> rVar, long j4) {
            this.a = rVar;
            this.d = j4;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar, this.b));
    }

    public o1(fg.p<T> pVar, long j4) {
        super(pVar);
        this.b = j4;
    }
}
