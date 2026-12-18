package io.bidmachine.util.network;

import androidx.annotation.WorkerThread;
import java.net.URLConnection;
import wh.p;

/* JADX INFO: compiled from: RequestProcessor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface RequestProcessor {
    @WorkerThread
    default byte[] getBody() throws Throwable {
        return null;
    }

    default void setupConnection(URLConnection uRLConnection) throws Throwable {
        p.g(uRLConnection, "urlConnection");
    }
}
