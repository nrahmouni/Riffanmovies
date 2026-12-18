package ei;

import java.util.Iterator;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class n extends k {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a<T> implements g<T> {
        public final /* synthetic */ Iterator a;

        public a(Iterator it) {
            this.a = it;
        }

        public Iterator<T> iterator() {
            return this.a;
        }
    }

    public static final Object l(Object obj) {
        return obj;
    }

    public static final <T> g<T> e(Iterator<? extends T> it) {
        wh.p.g(it, "<this>");
        return f(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> g<T> f(g<? extends T> gVar) {
        wh.p.g(gVar, "<this>");
        return gVar instanceof ei.a ? gVar : new ei.a(gVar);
    }

    public static final <T> g<T> g() {
        return d.a;
    }

    public static final <T> g<T> h(T t, vh.l<? super T, ? extends T> lVar) {
        wh.p.g(lVar, "nextFunction");
        return t == null ? d.a : new f(new m(t), lVar);
    }

    public static final <T> g<T> i(vh.a<? extends T> aVar) {
        wh.p.g(aVar, "nextFunction");
        return f(new f(aVar, new l(aVar)));
    }

    public static final <T> g<T> j(vh.a<? extends T> aVar, vh.l<? super T, ? extends T> lVar) {
        wh.p.g(aVar, "seedFunction");
        wh.p.g(lVar, "nextFunction");
        return new f(aVar, lVar);
    }

    public static final Object k(vh.a aVar, Object obj) {
        wh.p.g(obj, "it");
        return aVar.invoke();
    }
}
