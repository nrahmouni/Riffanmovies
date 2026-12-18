package ug;

/* JADX INFO: compiled from: ObservableDoAfterNext.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y<T> extends ug.a<T, T> {
    public final lg.g<? super T> b;

    /* JADX INFO: compiled from: ObservableDoAfterNext.java */
    public static final class a<T> extends pg.a<T, T> {
        public final lg.g<? super T> f;

        public void onNext(T t) {
            ((pg.a) this).a.onNext(t);
            if (((pg.a) this).e == 0) {
                try {
                    this.f.accept(t);
                } catch (Throwable th) {
                    c(th);
                }
            }
        }

        public T poll() throws Exception {
            T t = (T) ((pg.a) this).c.poll();
            if (t != null) {
                this.f.accept(t);
            }
            return t;
        }

        public a(fg.r<? super T> rVar, lg.g<? super T> gVar) {
            super(rVar);
            this.f = gVar;
        }

        public int requestFusion(int i) {
            return d(i);
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        this.a.subscribe(new a(rVar, this.b));
    }

    public y(fg.p<T> pVar, lg.g<? super T> gVar) {
        super(pVar);
        this.b = gVar;
    }
}
