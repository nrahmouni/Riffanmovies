package ei;

import java.util.Iterator;

/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class i<T> {
    public abstract Object a(T t, mh.c<? super ih.s> cVar);

    public abstract Object e(Iterator<? extends T> it, mh.c<? super ih.s> cVar);

    public final Object b(g<? extends T> gVar, mh.c<? super ih.s> cVar) {
        Object objE = e(gVar.iterator(), cVar);
        if (objE == nh.a.f()) {
            return objE;
        }
        return ih.s.a;
    }
}
