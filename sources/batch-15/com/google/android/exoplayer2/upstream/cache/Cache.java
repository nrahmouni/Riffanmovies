package com.google.android.exoplayer2.upstream.cache;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import d5.d;
import d5.e;
import java.io.IOException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public interface Cache {

    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(Throwable th) {
            super(th);
        }

        public CacheException(String str, Throwable th) {
            super(str, th);
        }
    }

    @WorkerThread
    void a(String str, e eVar) throws CacheException;

    long getCacheSpace();

    d getContentMetadata(String str);

    @WorkerThread
    d5.b startReadWrite(String str, long j) throws InterruptedException, CacheException;

    @Nullable
    @WorkerThread
    d5.b startReadWriteNonBlocking(String str, long j) throws CacheException;
}
