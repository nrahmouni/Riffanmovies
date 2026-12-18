package d0;

import com.danikula.videocache.ProxyCacheException;

/* JADX INFO: compiled from: Cache.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public interface a {
    long available() throws ProxyCacheException;

    void close() throws ProxyCacheException;

    void complete() throws ProxyCacheException;

    boolean d();

    void e(byte[] bArr, int i) throws ProxyCacheException;

    int f(byte[] bArr, long j, int i) throws ProxyCacheException;
}
