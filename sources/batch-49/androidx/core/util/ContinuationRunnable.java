package androidx.core.util;

import ih.s;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import wh.p;

/* JADX INFO: compiled from: Runnable.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class ContinuationRunnable extends AtomicBoolean implements Runnable {
    private final mh.c<s> continuation;

    @Override // java.lang.Runnable
    public void run() {
        if (compareAndSet(false, true)) {
            mh.c<s> cVar = this.continuation;
            Result.a aVar = Result.Companion;
            cVar.resumeWith(Result.constructor-impl(s.a));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContinuationRunnable(mh.c<? super s> cVar) {
        super(false);
        p.g(cVar, "continuation");
        this.continuation = cVar;
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "ContinuationRunnable(ran = " + get() + ')';
    }
}
