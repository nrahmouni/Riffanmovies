package mi;

import hi.x1;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class t {
    public static final t a;
    public static final boolean b;
    public static final x1 c;

    static {
        t tVar = new t();
        a = tVar;
        b = e0.f("kotlinx.coroutines.fast.service.loader", true);
        c = tVar.a();
    }

    public final x1 a() {
        Object next;
        x1 x1VarE;
        try {
            List<s> listC = b ? k.a.c() : SequencesKt___SequencesKt.F(ei.n.e(ServiceLoader.load(s.class, s.class.getClassLoader()).iterator()));
            Iterator<T> it = listC.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iA = ((s) next).a();
                    do {
                        Object next2 = it.next();
                        int iA2 = ((s) next2).a();
                        if (iA < iA2) {
                            next = next2;
                            iA = iA2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            s sVar = (s) next;
            return (sVar == null || (x1VarE = u.e(sVar, listC)) == null) ? u.b(null, null, 3, null) : x1VarE;
        } catch (Throwable th) {
            return u.b(th, null, 2, null);
        }
    }
}
