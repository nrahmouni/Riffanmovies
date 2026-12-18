package ah;

import fg.r;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: DisposableObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class c<T> implements r<T>, jg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<jg.b> f21a = new AtomicReference<>();

    public void a() {
    }

    public final void dispose() {
        DisposableHelper.dispose(this.f21a);
    }

    public final boolean isDisposed() {
        return this.f21a.get() == DisposableHelper.DISPOSED;
    }

    @Override // fg.r
    public final void onSubscribe(jg.b bVar) {
        if (yg.e.c(this.f21a, bVar, getClass())) {
            a();
        }
    }
}
