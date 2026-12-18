package qg;

import io.reactivex.internal.disposables.EmptyDisposable;

/* JADX INFO: compiled from: CompletableError.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c extends fg.a {
    public final Throwable a;

    public void f(fg.b bVar) {
        EmptyDisposable.error(this.a, bVar);
    }

    public c(Throwable th) {
        this.a = th;
    }
}
