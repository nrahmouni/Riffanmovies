package yi;

import java.util.List;
import jh.s;
import kotlinx.serialization.modules.SerializersModuleCollector;
import ri.g;
import wh.i;

/* JADX INFO: compiled from: SerializersModule.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class c {
    public c() {
    }

    public /* synthetic */ c(i iVar) {
        this();
    }

    public abstract void a(SerializersModuleCollector serializersModuleCollector);

    public abstract <T> ri.b<T> b(di.c<T> cVar, List<? extends ri.b<?>> list);

    public abstract <T> ri.a<? extends T> d(di.c<? super T> cVar, String str);

    public abstract <T> g<T> e(di.c<? super T> cVar, T t);

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ri.b c(c cVar, di.c cVar2, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i & 2) != 0) {
            list = s.h();
        }
        return cVar.b(cVar2, list);
    }
}
