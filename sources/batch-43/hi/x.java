package hi;

/* JADX INFO: compiled from: CompletableDeferred.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class x<T> extends t1 implements w<T> {
    public x(m1 m1Var) {
        super(true);
        p0(m1Var);
    }

    public boolean j0() {
        return true;
    }

    @Override // hi.w
    public boolean i(Throwable th) {
        return u0(new b0(th, false, 2, null));
    }

    public T h() {
        return (T) f0();
    }

    @Override // hi.w
    public boolean m(T t) {
        return u0(t);
    }

    public Object q(mh.c<? super T> cVar) {
        Object objR = R(cVar);
        nh.a.f();
        return objR;
    }
}
