package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ObservableTimeInterval.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class s1<T> extends ug.a<T, dh.b<T>> {
    public final fg.s b;
    public final TimeUnit c;

    /* JADX INFO: compiled from: ObservableTimeInterval.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super dh.b<T>> a;
        public final TimeUnit b;
        public final fg.s c;
        public long d;
        public jg.b e;

        public void dispose() {
            this.e.dispose();
        }

        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        public void onComplete() {
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            this.a.onError(th);
        }

        public void onNext(T t) {
            long jB = this.c.b(this.b);
            long j2 = this.d;
            this.d = jB;
            this.a.onNext(new dh.b(t, jB - j2, this.b));
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.e, bVar)) {
                this.e = bVar;
                this.d = this.c.b(this.b);
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super dh.b<T>> rVar, TimeUnit timeUnit, fg.s sVar) {
            this.a = rVar;
            this.c = sVar;
            this.b = timeUnit;
        }
    }

    public void subscribeActual(fg.r<? super dh.b<T>> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar, this.c, this.b));
    }

    public s1(fg.p<T> pVar, TimeUnit timeUnit, fg.s sVar) {
        super(pVar);
        this.b = sVar;
        this.c = timeUnit;
    }
}
