package o5;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class e extends g {

    /* JADX INFO: compiled from: Futures.java */
    public static final class a<V> implements Runnable {
        public final Future<V> a;
        public final d<? super V> b;

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Future<V> future = this.a;
            if ((future instanceof p5.a) && (thA = p5.b.a((p5.a) future)) != null) {
                this.b.onFailure(thA);
                return;
            }
            try {
                this.b.onSuccess(e.b(this.a));
            } catch (ExecutionException e) {
                this.b.onFailure(e.getCause());
            } catch (Throwable th2) {
                this.b.onFailure(th2);
            }
        }

        public a(Future<V> future, d<? super V> dVar) {
            this.a = future;
            this.b = dVar;
        }

        public String toString() {
            return k5.g.b(this).h(this.b).toString();
        }
    }

    public static <V> void a(i<V> iVar, d<? super V> dVar, Executor executor) {
        k5.l.m(dVar);
        iVar.addListener(new a(iVar, dVar), executor);
    }

    public static <V> V b(Future<V> future) throws ExecutionException {
        k5.l.u(future.isDone(), "Future was expected to be done: %s", future);
        return (V) o.a(future);
    }
}
