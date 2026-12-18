package hi;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: Await.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f {
    public static final <T> Object b(m0<? extends T>[] m0VarArr, mh.c<? super List<? extends T>> cVar) {
        return m0VarArr.length == 0 ? jh.s.h() : new e(m0VarArr).c(cVar);
    }

    public static final <T> Object a(Collection<? extends m0<? extends T>> collection, mh.c<? super List<? extends T>> cVar) {
        if (collection.isEmpty()) {
            return jh.s.h();
        }
        return new e((m0[]) collection.toArray(new m0[0])).c(cVar);
    }
}
