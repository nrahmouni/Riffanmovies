package ug;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;

/* JADX INFO: compiled from: ObservableZipIterable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class x1<T, U, V> extends fg.k<V> {
    public final fg.k<? extends T> a;
    public final Iterable<U> b;
    public final lg.c<? super T, ? super U, ? extends V> c;

    /* JADX INFO: compiled from: ObservableZipIterable.java */
    public static final class a<T, U, V> implements fg.r<T>, jg.b {
        public final fg.r<? super V> a;
        public final Iterator<U> b;
        public final lg.c<? super T, ? super U, ? extends V> c;
        public jg.b d;
        public boolean e;

        public void a(Throwable th) {
            this.e = true;
            this.d.dispose();
            this.a.onError(th);
        }

        public void dispose() {
            this.d.dispose();
        }

        public boolean isDisposed() {
            return this.d.isDisposed();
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
            try {
                try {
                    this.a.onNext(ng.a.e(this.c.apply(t, ng.a.e(this.b.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                    try {
                        if (this.b.hasNext()) {
                            return;
                        }
                        this.e = true;
                        this.d.dispose();
                        this.a.onComplete();
                    } catch (Throwable th) {
                        kg.a.b(th);
                        a(th);
                    }
                } catch (Throwable th2) {
                    kg.a.b(th2);
                    a(th2);
                }
            } catch (Throwable th3) {
                kg.a.b(th3);
                a(th3);
            }
        }

        public void onSubscribe(jg.b bVar) {
            if (DisposableHelper.validate(this.d, bVar)) {
                this.d = bVar;
                this.a.onSubscribe(this);
            }
        }

        public a(fg.r<? super V> rVar, Iterator<U> it, lg.c<? super T, ? super U, ? extends V> cVar) {
            this.a = rVar;
            this.b = it;
            this.c = cVar;
        }
    }

    public void subscribeActual(fg.r<? super V> rVar) {
        try {
            Iterator it = (Iterator) ng.a.e(this.b.iterator(), "The iterator returned by other is null");
            try {
                if (it.hasNext()) {
                    this.a.subscribe(new a(rVar, it, this.c));
                } else {
                    EmptyDisposable.complete(rVar);
                }
            } catch (Throwable th) {
                kg.a.b(th);
                EmptyDisposable.error(th, rVar);
            }
        } catch (Throwable th2) {
            kg.a.b(th2);
            EmptyDisposable.error(th2, rVar);
        }
    }

    public x1(fg.k<? extends T> kVar, Iterable<U> iterable, lg.c<? super T, ? super U, ? extends V> cVar) {
        this.a = kVar;
        this.b = iterable;
        this.c = cVar;
    }
}
