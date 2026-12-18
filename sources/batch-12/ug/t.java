package ug;

import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t<T, U> extends fg.k<T> {
    public final fg.p<? extends T> a;
    public final fg.p<U> b;

    /* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
    public final class a implements fg.r<U> {
        public final SequentialDisposable a;
        public final fg.r<? super T> b;
        public boolean c;

        /* JADX INFO: renamed from: ug.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
        public final class C0033a implements fg.r<T> {
            public C0033a() {
            }

            public void onComplete() {
                a.this.b.onComplete();
            }

            public void onError(Throwable th) {
                a.this.b.onError(th);
            }

            public void onNext(T t) {
                a.this.b.onNext(t);
            }

            public void onSubscribe(jg.b bVar) {
                a.this.a.update(bVar);
            }
        }

        public a(SequentialDisposable sequentialDisposable, fg.r<? super T> rVar) {
            this.a = sequentialDisposable;
            this.b = rVar;
        }

        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            t.this.a.subscribe(new C0033a());
        }

        public void onError(Throwable th) {
            if (this.c) {
                bh.a.s(th);
            } else {
                this.c = true;
                this.b.onError(th);
            }
        }

        public void onSubscribe(jg.b bVar) {
            this.a.update(bVar);
        }

        public void onNext(U u) {
            onComplete();
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        rVar.onSubscribe(sequentialDisposable);
        this.b.subscribe(new a(sequentialDisposable, rVar));
    }

    public t(fg.p<? extends T> pVar, fg.p<U> pVar2) {
        this.a = pVar;
        this.b = pVar2;
    }
}
