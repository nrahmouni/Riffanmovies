package ug;

import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: compiled from: ObservableSwitchIfEmpty.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class n1<T> extends ug.a<T, T> {
    public final fg.p<? extends T> b;

    /* JADX INFO: compiled from: ObservableSwitchIfEmpty.java */
    public static final class a<T> implements fg.r<T> {
        public final fg.r<? super T> a;
        public final fg.p<? extends T> b;
        public boolean d = true;
        public final SequentialDisposable c = new SequentialDisposable();

        public void onComplete() {
            if (!this.d) {
                this.a.onComplete();
            } else {
                this.d = false;
                this.b.subscribe(this);
            }
        }

        public void onError(Throwable th) {
            this.a.onError(th);
        }

        public void onNext(T t) {
            if (this.d) {
                this.d = false;
            }
            this.a.onNext(t);
        }

        public void onSubscribe(jg.b bVar) {
            this.c.update(bVar);
        }

        public a(fg.r<? super T> rVar, fg.p<? extends T> pVar) {
            this.a = rVar;
            this.b = pVar;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        a aVar = new a(rVar, this.b);
        rVar.onSubscribe(aVar.c);
        ((ug.a) this).a.subscribe(aVar);
    }

    public n1(fg.p<T> pVar, fg.p<? extends T> pVar2) {
        super(pVar);
        this.b = pVar2;
    }
}
