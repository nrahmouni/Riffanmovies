package fg;

/* JADX INFO: compiled from: Completable.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class a implements c {
    public abstract void f(b bVar);

    public static a c(c... cVarArr) {
        ng.a.e(cVarArr, "sources is null");
        if (cVarArr.length == 0) {
            return d();
        }
        return cVarArr.length == 1 ? h(cVarArr[0]) : bh.a.k(new qg.a(cVarArr, null));
    }

    public static a d() {
        return bh.a.k(qg.b.a);
    }

    public static a e(Throwable th) {
        ng.a.e(th, "error is null");
        return bh.a.k(new qg.c(th));
    }

    public static NullPointerException g(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    public static a h(c cVar) {
        ng.a.e(cVar, "source is null");
        return cVar instanceof a ? bh.a.k((a) cVar) : bh.a.k(new qg.d(cVar));
    }

    @Override // fg.c
    public final void a(b bVar) {
        ng.a.e(bVar, "s is null");
        try {
            b bVarV = bh.a.v(this, bVar);
            ng.a.e(bVarV, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            f(bVarV);
        } catch (NullPointerException e3) {
            throw e3;
        } catch (Throwable th) {
            kg.a.b(th);
            bh.a.s(th);
            throw g(th);
        }
    }
}
