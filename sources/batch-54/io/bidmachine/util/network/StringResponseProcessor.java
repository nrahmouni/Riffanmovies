package io.bidmachine.util.network;

import fi.y;
import java.net.URLConnection;
import wh.p;

/* JADX INFO: compiled from: StringResponseProcessor.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class StringResponseProcessor implements ResponseProcessor<String> {
    private final ByteResponseProcessor byteResponseProcessor = new ByteResponseProcessor();

    public String process(URLConnection uRLConnection) {
        p.g(uRLConnection, "urlConnection");
        return y.y(this.byteResponseProcessor.process(uRLConnection));
    }
}
