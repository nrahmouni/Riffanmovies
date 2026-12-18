package io.bidmachine.util.network;

import java.net.URLConnection;
import wh.p;

/* JADX INFO: compiled from: ByteResponseProcessor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class ByteResponseProcessor implements ResponseProcessor<byte[]> {
    public byte[] process(URLConnection uRLConnection) throws Throwable {
        p.g(uRLConnection, "urlConnection");
        return NetworkUtilsKt.readBytes(uRLConnection);
    }
}
