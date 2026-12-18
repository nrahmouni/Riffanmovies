package pg;

import fg.u;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ResumeSingleObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class n<T> implements u<T> {
    public final AtomicReference<jg.b> a;
    public final u<? super T> b;

    public void onError(Throwable th) {
        this.b.onError(th);
    }

    public void onSubscribe(jg.b bVar) {
        DisposableHelper.replace(this.a, bVar);
    }

    public void onSuccess(T t) {
        this.b.onSuccess(t);
    }

    public n(AtomicReference<jg.b> atomicReference, u<? super T> uVar) {
        this.a = atomicReference;
        this.b = uVar;
    }
}
