package mh;

import ih.s;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import vh.l;
import wh.p;

/* JADX INFO: compiled from: Continuation.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class d {
    public static final <T> void a(l<? super c<? super T>, ? extends Object> lVar, c<? super T> cVar) {
        p.g(lVar, "<this>");
        p.g(cVar, "completion");
        c cVarD = IntrinsicsKt__IntrinsicsJvmKt.d(IntrinsicsKt__IntrinsicsJvmKt.a(lVar, cVar));
        Result.a aVar = Result.Companion;
        cVarD.resumeWith(Result.constructor-impl(s.a));
    }

    public static final <R, T> void b(vh.p<? super R, ? super c<? super T>, ? extends Object> pVar, R r, c<? super T> cVar) {
        p.g(pVar, "<this>");
        p.g(cVar, "completion");
        c cVarD = IntrinsicsKt__IntrinsicsJvmKt.d(IntrinsicsKt__IntrinsicsJvmKt.b(pVar, r, cVar));
        Result.a aVar = Result.Companion;
        cVarD.resumeWith(Result.constructor-impl(s.a));
    }
}
