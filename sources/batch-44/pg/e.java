package pg;

/* JADX INFO: compiled from: BlockingLastObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class e<T> extends c<T> {
    public void onError(Throwable th) {
        this.a = null;
        this.b = th;
        countDown();
    }

    public void onNext(T t) {
        this.a = t;
    }
}
