package okhttp3.internal.cache;

import java.io.IOException;
import okio.Sink;

/* JADX INFO: compiled from: CacheRequest.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface CacheRequest {
    void abort();

    Sink body() throws IOException;
}
