package ug;

/* JADX INFO: compiled from: ObservableLift.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class v0<R, T> extends a<T, R> {
    public final fg.o<? extends R, ? super T> b;

    public void subscribeActual(fg.r<? super R> rVar) {
        try {
            ((a) this).a.subscribe((fg.r) ng.a.e(this.b.a(rVar), "Operator " + this.b + " returned a null Observer"));
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            kg.a.b(th);
            bh.a.s(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public v0(fg.p<T> pVar, fg.o<? extends R, ? super T> oVar) {
        super(pVar);
        this.b = oVar;
    }
}
