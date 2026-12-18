package li;

import kotlinx.coroutines.flow.internal.UndispatchedContextCollector;
import kotlinx.coroutines.internal.ThreadContextKt;
import vh.p;
import wh.w;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class d {
    public static /* synthetic */ Object c(kotlin.coroutines.d dVar, Object obj, Object obj2, p pVar, mh.c cVar, int i, Object obj3) {
        if ((i & 4) != 0) {
            obj2 = ThreadContextKt.b(dVar);
        }
        return b(dVar, obj, obj2, pVar, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> ki.c<T> d(ki.c<? super T> cVar, kotlin.coroutines.d dVar) {
        return cVar instanceof m ? true : cVar instanceof k ? cVar : new UndispatchedContextCollector(cVar, dVar);
    }

    public static final <T, V> Object b(kotlin.coroutines.d dVar, V v, Object obj, p<? super V, ? super mh.c<? super T>, ? extends Object> pVar, mh.c<? super T> cVar) {
        Object objC = ThreadContextKt.c(dVar, obj);
        try {
            Object objInvoke = ((p) w.d(pVar, 2)).invoke(v, new n(cVar, dVar));
            ThreadContextKt.a(dVar, objC);
            if (objInvoke == nh.a.f()) {
                oh.f.c(cVar);
            }
            return objInvoke;
        } catch (Throwable th) {
            ThreadContextKt.a(dVar, objC);
            throw th;
        }
    }
}
