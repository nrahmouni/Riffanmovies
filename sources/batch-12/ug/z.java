package ug;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableDoOnEach.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z<T> extends ug.a<T, T> {
    public final lg.g<? super T> b;
    public final lg.g<? super Throwable> c;
    public final lg.a d;
    public final lg.a e;

    /* JADX INFO: compiled from: ObservableDoOnEach.java */
    public static final class a<T> implements fg.r<T>, jg.b {
        public final fg.r<? super T> a;
        public final lg.g<? super T> b;
        public final lg.g<? super Throwable> c;
        public final lg.a d;
        public final lg.a e;
        public jg.b f;
        public boolean g;

        public void dispose() {
            this.f.dispose();
        }

        public boolean isDisposed() {
            return this.f.isDisposed();
        }

        public void onComplete() {
            if (this.g) {
                return;
            }
            try {
                this.d.run();
                this.g = true;
                this.a.onComplete();
                try {
                    this.e.run();
                } catch (Throwable th) {
                    kg.a.b(th);
                    bh.a.s(th);
                }
            } catch (Throwable th2) {
                kg.a.b(th2);
                onError(th2);
            }
        }

        public void onError(Throwable th) {
            if (this.g) {
                bh.a.s(th);
                return;
            }
            this.g = true;
            try {
                this.c.accept(th);
            } catch (Throwable th2) {
                kg.a.b(th2);
                th = new CompositeException(new Throwable[]{th, th2});
            }
            this.a.onError(th);
            try {
                this.e.run();
            } catch (Throwable th3) {
                kg.a.b(th3);
                bh.a.s(th3);
            }
        }

        public void onNext(T t) {
            if (this.g) {
                return;
            }
            try {
                this.b.accept(t);
                this.a.onNext(t);
            } catch (Throwable th) {
                kg.a.b(th);
                this.f.dispose();
                onError(th);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.f, bVar)) {
                this.f = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super T> rVar, lg.g<? super T> gVar, lg.g<? super Throwable> gVar2, lg.a aVar, lg.a aVar2) {
            this.a = rVar;
            this.b = gVar;
            this.c = gVar2;
            this.d = aVar;
            this.e = aVar2;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        this.a.subscribe(new a(rVar, this.b, this.c, this.d, this.e));
    }

    public z(fg.p<T> pVar, lg.g<? super T> gVar, lg.g<? super Throwable> gVar2, lg.a aVar, lg.a aVar2) {
        super(pVar);
        this.b = gVar;
        this.c = gVar2;
        this.d = aVar;
        this.e = aVar2;
    }
}
