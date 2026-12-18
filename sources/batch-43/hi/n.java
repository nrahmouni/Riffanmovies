package hi;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public interface n<T> extends mh.c<T> {
    void B(Object obj);

    Object F(Throwable th);

    void I(CoroutineDispatcher coroutineDispatcher, T t);

    void K(T t, vh.l<? super Throwable, ih.s> lVar);

    boolean d();

    @Override // mh.c
    /* synthetic */ kotlin.coroutines.d getContext();

    boolean isActive();

    boolean n(Throwable th);

    Object r(T t, Object obj, vh.l<? super Throwable, ih.s> lVar);

    void z(vh.l<? super Throwable, ih.s> lVar);
}
