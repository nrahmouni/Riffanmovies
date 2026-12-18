package ug;

/* JADX INFO: compiled from: ObservableFilter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g0<T> extends ug.a<T, T> {
    public final lg.q<? super T> b;

    /* JADX INFO: compiled from: ObservableFilter.java */
    public static final class a<T> extends pg.a<T, T> {
        public final lg.q<? super T> f;

        public void onNext(T t3) {
            if (((pg.a) this).e != 0) {
                ((pg.a) this).a.onNext(null);
                return;
            }
            try {
                if (this.f.test(t3)) {
                    ((pg.a) this).a.onNext(t3);
                }
            } catch (Throwable th2) {
                c(th2);
            }
        }

        @Override // og.h
        public T poll() throws Exception {
            T tPoll;
            do {
                tPoll = ((pg.a) this).c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f.test(tPoll));
            return tPoll;
        }

        public a(fg.r<? super T> rVar, lg.q<? super T> qVar) {
            super(rVar);
            this.f = qVar;
        }

        @Override // og.d
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public void subscribeActual(fg.r<? super T> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar, this.b));
    }

    public g0(fg.p<T> pVar, lg.q<? super T> qVar) {
        super(pVar);
        this.b = qVar;
    }
}
