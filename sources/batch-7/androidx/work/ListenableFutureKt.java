package androidx.work;

import androidx.annotation.RestrictTo;
import hi.o;
import java.util.concurrent.ExecutionException;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import mh.c;
import nh.a;
import o5.i;
import oh.f;
import wh.n;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ListenableFutureKt {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final <R> Object await(i<R> iVar, c<? super R> cVar) throws Throwable {
        if (iVar.isDone()) {
            try {
                return iVar.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        }
        o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        iVar.addListener(new ListenableFutureKt$await$2$1(oVar, iVar), DirectExecutor.INSTANCE);
        Object objY = oVar.y();
        if (objY == a.f()) {
            f.c(cVar);
        }
        return objY;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    private static final <R> Object await$$forInline(i<R> iVar, c<? super R> cVar) throws Throwable {
        if (iVar.isDone()) {
            try {
                return iVar.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        }
        n.c(0);
        o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        iVar.addListener(new ListenableFutureKt$await$2$1(oVar, iVar), DirectExecutor.INSTANCE);
        Object objY = oVar.y();
        if (objY == a.f()) {
            f.c(cVar);
        }
        n.c(1);
        return objY;
    }
}
