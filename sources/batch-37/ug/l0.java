package ug;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Iterator;

/* JADX INFO: compiled from: ObservableFromIterable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class l0<T> extends fg.k<T> {
    public final Iterable<? extends T> a;

    /* JADX INFO: compiled from: ObservableFromIterable.java */
    public static final class a<T> extends pg.b<T> {
        public final fg.r<? super T> a;
        public final Iterator<? extends T> b;
        public volatile boolean c;
        public boolean d;
        public boolean e;
        public boolean f;

        @Override // og.h
        public void clear() {
            this.e = true;
        }

        public void dispose() {
            this.c = true;
        }

        @Override // og.d
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.d = true;
            return 1;
        }

        public boolean isDisposed() {
            return this.c;
        }

        @Override // og.h
        public boolean isEmpty() {
            return this.e;
        }

        @Override // og.h
        public T poll() {
            if (this.e) {
                return null;
            }
            if (!this.f) {
                this.f = true;
            } else if (!this.b.hasNext()) {
                this.e = true;
                return null;
            }
            return (T) ng.a.e(this.b.next(), "The iterator returned a null value");
        }

        public a(fg.r<? super T> rVar, Iterator<? extends T> it) {
            this.a = rVar;
            this.b = it;
        }

        public void a() {
            while (!isDisposed()) {
                try {
                    this.a.onNext(ng.a.e(this.b.next(), "The iterator returned a null value"));
                    if (isDisposed()) {
                        return;
                    }
                    try {
                        if (!this.b.hasNext()) {
                            if (!isDisposed()) {
                                this.a.onComplete();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th2) {
                        kg.a.b(th2);
                        this.a.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    kg.a.b(th3);
                    this.a.onError(th3);
                    return;
                }
            }
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        try {
            Iterator<? extends T> it = this.a.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.complete(rVar);
                    return;
                }
                a aVar = new a(rVar, it);
                rVar.onSubscribe(aVar);
                if (aVar.d) {
                    return;
                }
                aVar.a();
            } catch (Throwable th2) {
                kg.a.b(th2);
                EmptyDisposable.error(th2, rVar);
            }
        } catch (Throwable th3) {
            kg.a.b(th3);
            EmptyDisposable.error(th3, rVar);
        }
    }

    public l0(Iterable<? extends T> iterable) {
        this.a = iterable;
    }
}
