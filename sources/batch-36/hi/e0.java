package hi;

import kotlin.Result;

/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e0 {
    public static final <T> Object a(Object obj, mh.c<? super T> cVar) {
        if (!(obj instanceof b0)) {
            return Result.constructor-impl(obj);
        }
        Result.a aVar = Result.Companion;
        return Result.constructor-impl(kotlin.c.a(((b0) obj).a));
    }

    public static /* synthetic */ Object d(Object obj, vh.l lVar, int i, Object obj2) {
        if ((i & 1) != 0) {
            lVar = null;
        }
        return c(obj, lVar);
    }

    public static final <T> Object b(Object obj, n<?> nVar) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            return new b0(th, false, 2, null);
        }
        return obj;
    }

    public static final <T> Object c(Object obj, vh.l<? super Throwable, ih.s> lVar) {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th == null) {
            if (lVar != null) {
                return new c0(obj, lVar);
            }
            return obj;
        }
        return new b0(th, false, 2, null);
    }
}
