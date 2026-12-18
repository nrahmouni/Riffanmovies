package ji;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface l<E> {
    Object E(mh.c<? super E> cVar);

    void a(CancellationException cancellationException);

    c<E> iterator();

    Object p(mh.c<? super kotlinx.coroutines.channels.a<? extends E>> cVar);

    pi.e<kotlinx.coroutines.channels.a<E>> v();

    Object x();
}
