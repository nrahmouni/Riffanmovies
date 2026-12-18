package hi;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: Future.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class k extends l {
    public final Future<?> a;

    @Override // hi.m
    public void g(Throwable th) {
        if (th != null) {
            this.a.cancel(false);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        g((Throwable) obj);
        return ih.s.a;
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.a + ']';
    }

    public k(Future<?> future) {
        this.a = future;
    }
}
