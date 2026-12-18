package ug;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: compiled from: ObservableOnErrorNext.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a1<T> extends ug.a<T, T> {
    public final lg.o<? super Throwable, ? extends fg.p<? extends T>> b;
    public final boolean c;

    /* JADX INFO: compiled from: ObservableOnErrorNext.java */
    public static final class a<T> implements fg.r<T> {
        public final fg.r<? super T> a;
        public final lg.o<? super Throwable, ? extends fg.p<? extends T>> b;
        public final boolean c;
        public final SequentialDisposable d = new SequentialDisposable();
        public boolean e;
        public boolean f;

        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            this.e = true;
            this.a.onComplete();
        }

        public void onError(Throwable th) {
            if (this.e) {
                if (this.f) {
                    bh.a.s(th);
                    return;
                } else {
                    this.a.onError(th);
                    return;
                }
            }
            this.e = true;
            if (this.c && !(th instanceof Exception)) {
                this.a.onError(th);
                return;
            }
            try {
                fg.p pVar = (fg.p) this.b.apply(th);
                if (pVar != null) {
                    pVar.subscribe(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th);
                this.a.onError(nullPointerException);
            } catch (Throwable th2) {
                kg.a.b(th2);
                this.a.onError(new CompositeException(new Throwable[]{th, th2}));
            }
        }

        public void onNext(T t) {
            if (this.f) {
                return;
            }
            this.a.onNext(t);
        }

        public void onSubscribe(jg.b bVar) {
            this.d.replace(bVar);
        }

        public a(fg.r<? super T> rVar, lg.o<? super Throwable, ? extends fg.p<? extends T>> oVar, boolean z) {
            this.a = rVar;
            this.b = oVar;
            this.c = z;
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        a aVar = new a(rVar, this.b, this.c);
        rVar.onSubscribe(aVar.d);
        ((ug.a) this).a.subscribe(aVar);
    }

    public a1(fg.p<T> pVar, lg.o<? super Throwable, ? extends fg.p<? extends T>> oVar, boolean z) {
        super(pVar);
        this.b = oVar;
        this.c = z;
    }
}
