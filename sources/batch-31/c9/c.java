package c9;

import fg.t;
import fg.v;
import lg.o;

/* JADX INFO: compiled from: RxUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c {

    /* JADX INFO: compiled from: RxUtils.java */
    public static class a<T> implements o<Throwable, t<T>> {
        public a() {
        }

        public /* synthetic */ a(b bVar) {
            this();
        }

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public t<T> apply(Throwable th) {
            return t.f(c9.a.a(th));
        }
    }

    public static <T> t<T> a(t<T> tVar) {
        return tVar.j(new a(null));
    }

    public static <T> v<T> b(t<T> tVar) {
        return tVar.n(dh.a.b()).i(ig.a.a());
    }
}
