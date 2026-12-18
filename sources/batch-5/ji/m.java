package ji;

import ih.s;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface m<E> {

    /* JADX INFO: compiled from: Channel.kt */
    public static final class a {
        public static /* synthetic */ boolean a(m mVar, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return mVar.J(th);
        }
    }

    boolean A();

    boolean J(Throwable th);

    Object o(E e);

    Object w(E e, mh.c<? super s> cVar);

    void y(vh.l<? super Throwable, s> lVar);
}
