package ug;

/* JADX INFO: compiled from: ObservableMap.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class w0<T, U> extends ug.a<T, U> {
    public final lg.o<? super T, ? extends U> b;

    /* JADX INFO: compiled from: ObservableMap.java */
    public static final class a<T, U> extends pg.a<T, U> {
        public final lg.o<? super T, ? extends U> f;

        public void onNext(T t) {
            if (((pg.a) this).d) {
                return;
            }
            if (((pg.a) this).e != 0) {
                ((pg.a) this).a.onNext(null);
                return;
            }
            try {
                ((pg.a) this).a.onNext(ng.a.e(this.f.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                c(th);
            }
        }

        public U poll() throws Exception {
            Object objPoll = ((pg.a) this).c.poll();
            if (objPoll != null) {
                return (U) ng.a.e(this.f.apply(objPoll), "The mapper function returned a null value.");
            }
            return null;
        }

        public a(fg.r<? super U> rVar, lg.o<? super T, ? extends U> oVar) {
            super(rVar);
            this.f = oVar;
        }

        public int requestFusion(int i) {
            return d(i);
        }
    }

    public void subscribeActual(fg.r<? super U> rVar) {
        ((ug.a) this).a.subscribe(new a(rVar, this.b));
    }

    public w0(fg.p<T> pVar, lg.o<? super T, ? extends U> oVar) {
        super(pVar);
        this.b = oVar;
    }
}
