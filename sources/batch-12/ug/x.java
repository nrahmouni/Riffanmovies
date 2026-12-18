package ug;

/* JADX INFO: compiled from: ObservableDistinctUntilChanged.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x<T, K> extends ug.a<T, T> {
    public final lg.o<? super T, K> b;
    public final lg.d<? super K, ? super K> c;

    /* JADX INFO: compiled from: ObservableDistinctUntilChanged.java */
    public static final class a<T, K> extends pg.a<T, T> {
        public final lg.o<? super T, K> f;
        public final lg.d<? super K, ? super K> g;
        public K h;
        public boolean i;

        public void onNext(T t) {
            if (((pg.a) this).d) {
                return;
            }
            if (((pg.a) this).e != 0) {
                ((pg.a) this).a.onNext(t);
                return;
            }
            try {
                K k2 = (K) this.f.apply(t);
                if (this.i) {
                    boolean zTest = this.g.test(this.h, k2);
                    this.h = k2;
                    if (zTest) {
                        return;
                    }
                } else {
                    this.i = true;
                    this.h = k2;
                }
                ((pg.a) this).a.onNext(t);
            } catch (Throwable th) {
                c(th);
            }
        }

        public T poll() throws Exception {
            while (true) {
                T t = (T) ((pg.a) this).c.poll();
                if (t == null) {
                    return null;
                }
                K k2 = (K) this.f.apply(t);
                if (!this.i) {
                    this.i = true;
                    this.h = k2;
                    return t;
                }
                if (!this.g.test(this.h, k2)) {
                    this.h = k2;
                    return t;
                }
                this.h = k2;
            }
        }

        public a(fg.r<? super T> rVar, lg.o<? super T, K> oVar, lg.d<? super K, ? super K> dVar) {
            super(rVar);
            this.f = oVar;
            this.g = dVar;
        }

        public int requestFusion(int i) {
            return d(i);
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        this.a.subscribe(new a(rVar, this.b, this.c));
    }

    public x(fg.p<T> pVar, lg.o<? super T, K> oVar, lg.d<? super K, ? super K> dVar) {
        super(pVar);
        this.b = oVar;
        this.c = dVar;
    }
}
