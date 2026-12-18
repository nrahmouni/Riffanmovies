package fg;

/* JADX INFO: compiled from: Emitter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface d<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);
}
