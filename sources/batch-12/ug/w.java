package ug;

import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableDistinct.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class w<T, K> extends ug.a<T, T> {
    public final lg.o<? super T, K> b;
    public final Callable<? extends Collection<? super K>> c;

    /* JADX INFO: compiled from: ObservableDistinct.java */
    public static final class a<T, K> extends pg.a<T, T> {
        public final Collection<? super K> f;
        public final lg.o<? super T, K> g;

        public void clear() {
            this.f.clear();
            super.clear();
        }

        public void onComplete() {
            if (((pg.a) this).d) {
                return;
            }
            ((pg.a) this).d = true;
            this.f.clear();
            ((pg.a) this).a.onComplete();
        }

        public void onError(Throwable th) {
            if (((pg.a) this).d) {
                bh.a.s(th);
                return;
            }
            ((pg.a) this).d = true;
            this.f.clear();
            ((pg.a) this).a.onError(th);
        }

        public void onNext(T t) {
            if (((pg.a) this).d) {
                return;
            }
            if (((pg.a) this).e != 0) {
                ((pg.a) this).a.onNext(null);
                return;
            }
            try {
                if (this.f.add(ng.a.e(this.g.apply(t), "The keySelector returned a null key"))) {
                    ((pg.a) this).a.onNext(t);
                }
            } catch (Throwable th) {
                c(th);
            }
        }

        public T poll() throws Exception {
            T t;
            do {
                t = (T) ((pg.a) this).c.poll();
                if (t == null) {
                    break;
                }
            } while (!this.f.add((Object) ng.a.e(this.g.apply(t), "The keySelector returned a null key")));
            return t;
        }

        public a(fg.r<? super T> rVar, lg.o<? super T, K> oVar, Collection<? super K> collection) {
            super(rVar);
            this.g = oVar;
            this.f = collection;
        }

        public int requestFusion(int i) {
            return d(i);
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        try {
            this.a.subscribe(new a(rVar, this.b, (Collection) ng.a.e(this.c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            kg.a.b(th);
            EmptyDisposable.error(th, rVar);
        }
    }

    public w(fg.p<T> pVar, lg.o<? super T, K> oVar, Callable<? extends Collection<? super K>> callable) {
        super(pVar);
        this.b = oVar;
        this.c = callable;
    }
}
