package fg;

/* JADX INFO: compiled from: CompletableObserver.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface b {
    void onComplete();

    void onError(Throwable th);

    void onSubscribe(jg.b bVar);
}
