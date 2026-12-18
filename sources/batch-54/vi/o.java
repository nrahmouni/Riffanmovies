package vi;

import java.util.List;
import kotlin.Result;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class o {
    public static final boolean a;

    static {
        Object obj;
        try {
            Result.a aVar = Result.Companion;
            obj = Result.constructor-impl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        if (Result.isSuccess-impl(obj)) {
            obj = Boolean.TRUE;
        }
        Object obj2 = Result.constructor-impl(obj);
        Boolean bool = Boolean.FALSE;
        if (Result.isFailure-impl(obj2)) {
            obj2 = bool;
        }
        a = ((Boolean) obj2).booleanValue();
    }

    public static final <T> v1<T> a(vh.l<? super di.c<?>, ? extends ri.b<T>> lVar) {
        wh.p.g(lVar, "factory");
        return a ? new s(lVar) : new w(lVar);
    }

    public static final <T> h1<T> b(vh.p<? super di.c<Object>, ? super List<? extends di.n>, ? extends ri.b<T>> pVar) {
        wh.p.g(pVar, "factory");
        return a ? new t(pVar) : new x(pVar);
    }
}
