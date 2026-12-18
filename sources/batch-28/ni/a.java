package ni;

import ih.s;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import mh.c;
import mi.j;
import vh.l;
import vh.p;

/* JADX INFO: compiled from: Cancellable.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class a {
    public static final void a(c<?> cVar, Throwable th) throws Throwable {
        Result.a aVar = Result.Companion;
        cVar.resumeWith(Result.constructor-impl(kotlin.c.a(th)));
        throw th;
    }

    public static /* synthetic */ void e(p pVar, Object obj, c cVar, l lVar, int i, Object obj2) throws Throwable {
        if ((i & 4) != 0) {
            lVar = null;
        }
        d(pVar, obj, cVar, lVar);
    }

    public static final void b(c<? super s> cVar, c<?> cVar2) throws Throwable {
        try {
            c cVarD = IntrinsicsKt__IntrinsicsJvmKt.d(cVar);
            Result.a aVar = Result.Companion;
            j.c(cVarD, Result.constructor-impl(s.a), null, 2, null);
        } catch (Throwable th) {
            a(cVar2, th);
        }
    }

    public static final <T> void c(l<? super c<? super T>, ? extends Object> lVar, c<? super T> cVar) throws Throwable {
        try {
            c cVarD = IntrinsicsKt__IntrinsicsJvmKt.d(IntrinsicsKt__IntrinsicsJvmKt.a(lVar, cVar));
            Result.a aVar = Result.Companion;
            j.c(cVarD, Result.constructor-impl(s.a), null, 2, null);
        } catch (Throwable th) {
            a(cVar, th);
        }
    }

    public static final <R, T> void d(p<? super R, ? super c<? super T>, ? extends Object> pVar, R r, c<? super T> cVar, l<? super Throwable, s> lVar) throws Throwable {
        try {
            c cVarD = IntrinsicsKt__IntrinsicsJvmKt.d(IntrinsicsKt__IntrinsicsJvmKt.b(pVar, r, cVar));
            Result.a aVar = Result.Companion;
            j.b(cVarD, Result.constructor-impl(s.a), lVar);
        } catch (Throwable th) {
            a(cVar, th);
        }
    }
}
