package hi;

import kotlin.Result;

/* JADX INFO: compiled from: DebugStrings.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class k0 {
    public static final String c(mh.c<?> cVar) {
        Object obj;
        if (cVar instanceof mi.i) {
            return cVar.toString();
        }
        try {
            Result.a aVar = Result.Companion;
            obj = Result.constructor-impl(cVar + '@' + b(cVar));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.c.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            obj = cVar.getClass().getName() + '@' + b(cVar);
        }
        return (String) obj;
    }

    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }
}
