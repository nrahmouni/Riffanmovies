package androidx.work;

import hi.n;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import mh.c;
import o5.i;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ListenableFutureKt$await$2$1 implements Runnable {
    public final /* synthetic */ n<R> $cancellableContinuation;
    public final /* synthetic */ i<R> $this_await;

    /* JADX WARN: Multi-variable type inference failed */
    public ListenableFutureKt$await$2$1(n<? super R> nVar, i<R> iVar) {
        this.$cancellableContinuation = nVar;
        this.$this_await = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.$cancellableContinuation.resumeWith(Result.constructor-impl(this.$this_await.get()));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                cause = th;
            }
            if (th instanceof CancellationException) {
                this.$cancellableContinuation.n(cause);
                return;
            }
            c cVar = this.$cancellableContinuation;
            Result.a aVar = Result.Companion;
            cVar.resumeWith(Result.constructor-impl(kotlin.c.a(cause)));
        }
    }
}
