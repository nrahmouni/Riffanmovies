package rg;

import fg.k;
import fg.r;

/* JADX INFO: compiled from: FlowableFromObservable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d<T> extends fg.e<T> {
    public final k<T> b;

    /* JADX INFO: compiled from: FlowableFromObservable.java */
    public static final class a<T> implements r<T>, mm.c {
        public final mm.b<? super T> a;
        public jg.b b;

        public void request(long j2) {
        }

        public void cancel() {
            this.b.dispose();
        }

        public void onComplete() {
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            this.a.onError(th);
        }

        public void onNext(T t) {
            this.a.onNext(t);
        }

        public void onSubscribe(jg.b bVar) {
            this.b = bVar;
            this.a.onSubscribe(this);
        }

        public a(mm.b<? super T> bVar) {
            this.a = bVar;
        }
    }

    public void n(mm.b<? super T> bVar) {
        this.b.subscribe(new a(bVar));
    }

    public d(k<T> kVar) {
        this.b = kVar;
    }
}
