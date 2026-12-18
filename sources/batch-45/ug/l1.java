package ug;

import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableSkipUntil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class l1<T, U> extends ug.a<T, T> {
    public final fg.p<U> b;

    /* JADX INFO: compiled from: ObservableSkipUntil.java */
    public final class a implements fg.r<U> {
        public final ArrayCompositeDisposable a;
        public final b<T> b;
        public final ah.e<T> c;
        public jg.b d;

        public a(ArrayCompositeDisposable arrayCompositeDisposable, b<T> bVar, ah.e<T> eVar) {
            this.a = arrayCompositeDisposable;
            this.b = bVar;
            this.c = eVar;
        }

        public void onComplete() {
            this.b.d = true;
        }

        public void onError(Throwable th) {
            this.a.dispose();
            this.c.onError(th);
        }

        public void onNext(U u2) {
            this.d.dispose();
            this.b.d = true;
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.d, bVar)) {
                this.d = bVar;
                this.a.setResource(1, bVar);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableSkipUntil.java */
    public static final class b<T> implements fg.r<T> {
        public final fg.r<? super T> a;
        public final ArrayCompositeDisposable b;
        public jg.b c;
        public volatile boolean d;
        public boolean e;

        public void onComplete() {
            this.b.dispose();
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            this.b.dispose();
            this.a.onError(th);
        }

        public void onNext(T t) {
            if (this.e) {
                this.a.onNext(t);
            } else if (this.d) {
                this.e = true;
                this.a.onNext(t);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.c, bVar)) {
                this.c = bVar;
                this.b.setResource(0, bVar);
            }
        }

        public b(fg.r<? super T> rVar, ArrayCompositeDisposable arrayCompositeDisposable) {
            this.a = rVar;
            this.b = arrayCompositeDisposable;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        ah.e eVar = new ah.e(rVar);
        ArrayCompositeDisposable arrayCompositeDisposable = new ArrayCompositeDisposable(2);
        eVar.onSubscribe(arrayCompositeDisposable);
        b bVar = new b(eVar, arrayCompositeDisposable);
        this.b.subscribe(new a(arrayCompositeDisposable, bVar, eVar));
        ((ug.a) this).a.subscribe(bVar);
    }

    public l1(fg.p<T> pVar, fg.p<U> pVar2) {
        super(pVar);
        this.b = pVar2;
    }
}
