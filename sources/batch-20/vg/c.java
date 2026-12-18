package vg;

import fg.t;
import fg.u;
import fg.v;
import lg.o;

/* JADX INFO: compiled from: SingleMap.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class c<T, R> extends t<R> {
    public final v<? extends T> a;
    public final o<? super T, ? extends R> b;

    /* JADX INFO: compiled from: SingleMap.java */
    public static final class a<T, R> implements u<T> {
        public final u<? super R> a;
        public final o<? super T, ? extends R> b;

        public void onError(Throwable th) {
            this.a.onError(th);
        }

        public void onSubscribe(jg.b bVar) {
            this.a.onSubscribe(bVar);
        }

        public void onSuccess(T t) {
            try {
                this.a.onSuccess(ng.a.e(this.b.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                kg.a.b(th);
                onError(th);
            }
        }

        public a(u<? super R> uVar, o<? super T, ? extends R> oVar) {
            this.a = uVar;
            this.b = oVar;
        }
    }

    public void m(u<? super R> uVar) {
        this.a.c(new a(uVar, this.b));
    }

    public c(v<? extends T> vVar, o<? super T, ? extends R> oVar) {
        this.a = vVar;
        this.b = oVar;
    }
}
