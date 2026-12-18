package fg;

/* JADX INFO: compiled from: SingleObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface u<T> {
    void onError(Throwable th);

    void onSubscribe(jg.b bVar);

    void onSuccess(T t);
}
