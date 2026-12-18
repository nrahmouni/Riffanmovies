package hi;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public interface m1 extends kotlin.coroutines.d.b {
    public static final b X7 = b.a;

    /* JADX INFO: compiled from: Job.kt */
    public static final class a {
        public static /* synthetic */ void a(m1 m1Var, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            m1Var.a(cancellationException);
        }

        public static /* synthetic */ w0 d(m1 m1Var, boolean z, boolean z2, vh.l lVar, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            return m1Var.f(z, z2, lVar);
        }

        public static <R> R b(m1 m1Var, R r, vh.p<? super R, ? super kotlin.coroutines.d.b, ? extends R> pVar) {
            return (R) kotlin.coroutines.d.b.a.a(m1Var, r, pVar);
        }

        public static <E extends kotlin.coroutines.d.b> E c(m1 m1Var, kotlin.coroutines.d.c<E> cVar) {
            return (E) kotlin.coroutines.d.b.a.b(m1Var, cVar);
        }

        public static kotlin.coroutines.d e(m1 m1Var, kotlin.coroutines.d.c<?> cVar) {
            return kotlin.coroutines.d.b.a.c(m1Var, cVar);
        }

        public static kotlin.coroutines.d f(m1 m1Var, kotlin.coroutines.d dVar) {
            return kotlin.coroutines.d.b.a.d(m1Var, dVar);
        }
    }

    /* JADX INFO: compiled from: Job.kt */
    public static final class b implements kotlin.coroutines.d.c<m1> {
        public static final /* synthetic */ b a = new b();
    }

    CancellationException D();

    void a(CancellationException cancellationException);

    t c(v vVar);

    boolean d();

    w0 f(boolean z, boolean z2, vh.l<? super Throwable, ih.s> lVar);

    m1 getParent();

    boolean isActive();

    boolean isCancelled();

    w0 s(vh.l<? super Throwable, ih.s> lVar);

    boolean start();

    Object u(mh.c<? super ih.s> cVar);
}
