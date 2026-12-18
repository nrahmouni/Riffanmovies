package com.safedk.android.internal;

import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.partials.NetworkBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.SDKDependancy;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.Okio;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@SDKDependancy(packageName = "okio")
public class SafeDKSource implements Source {
    private static final String TAG = "SafeDKSource";
    private int bodyId;
    private final Source delegate;

    public static BufferedSource create(BufferedSource delegate, int bodyId) {
        return Okio.buffer(new SafeDKSource(delegate, bodyId));
    }

    private SafeDKSource(BufferedSource delegate, int bodyId) {
        this.delegate = delegate;
        this.bodyId = bodyId;
    }

    public long read(Buffer sink, long byteCount) throws IOException {
        try {
            long jForwardingSource_read = ForwardingSource_read(sink, byteCount);
            Logger.v(TAG, "retrofit read " + byteCount + " actual " + jForwardingSource_read);
            if (jForwardingSource_read > 0) {
                NetworkBridge.RequestInfo requestInfo = (NetworkBridge.RequestInfo) NetworkBridge.b.get(Integer.valueOf(this.bodyId));
                if (requestInfo != null) {
                    byte[] byteArray = sink.snapshot().toByteArray();
                    Logger.v(TAG, "retrofit read updating buffer" + byteArray);
                    requestInfo.a(byteArray, jForwardingSource_read);
                } else {
                    Logger.v(TAG, "retrofit read cant find bodyId " + this.bodyId);
                }
            }
            return jForwardingSource_read;
        } catch (IOException e2) {
            Logger.e(TAG, "retrofit SafeDKSource :" + e2.getMessage());
            throw e2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ForwardingSource_close();
        NetworkBridge.RequestInfo requestInfo = (NetworkBridge.RequestInfo) NetworkBridge.b.remove(Integer.valueOf(this.bodyId));
        requestInfo.c();
        Logger.v(TAG, "retrofit closing. package: " + requestInfo.a() + ", url: " + requestInfo.b() + ", value: ");
        CreativeInfoManager.a(requestInfo.a(), requestInfo.b(), requestInfo.c(), null);
    }

    public final Source delegate() {
        return this.delegate;
    }

    public long ForwardingSource_read(Buffer sink, long byteCount) throws IOException {
        return this.delegate.read(sink, byteCount);
    }

    public Timeout timeout() {
        return this.delegate.timeout();
    }

    public void ForwardingSource_close() throws IOException {
        this.delegate.close();
    }
}
